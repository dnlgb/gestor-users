#!/usr/bin/env bash

set -euo pipefail

PROJECT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
ENV_FILE="$PROJECT_DIR/.env"

if [[ ! -f "$ENV_FILE" ]]; then
  printf 'Error: no se encontró el archivo .env en la raíz del proyecto.\n' >&2
  printf 'Crea .env a partir de .env.example y completa las variables localmente.\n' >&2
  exit 1
fi

line_number=0
has_db_url=0
has_db_username=0
has_db_password=0
has_jwt_secret=0

while IFS= read -r line || [[ -n "$line" ]]; do
  line_number=$((line_number + 1))
  line="${line%$'\r'}"
  line="${line#"${line%%[![:space:]]*}"}"

  [[ -z "$line" || "$line" == \#* ]] && continue

  if [[ "$line" == export[[:space:]]* ]]; then
    line="${line#export}"
    line="${line#"${line%%[![:space:]]*}"}"
  fi

  if [[ "$line" != *=* ]]; then
    printf 'Error: formato inválido en .env, línea %s. Se esperaba CLAVE=VALOR.\n' "$line_number" >&2
    exit 1
  fi

  key="${line%%=*}"
  value="${line#*=}"
  key="${key#"${key%%[![:space:]]*}"}"
  key="${key%"${key##*[![:space:]]}"}"

  if [[ ! "$key" =~ ^[A-Za-z_][A-Za-z0-9_]*$ ]]; then
    printf 'Error: nombre de variable inválido en .env, línea %s.\n' "$line_number" >&2
    exit 1
  fi

  quote="${value:0:1}"
  if [[ "$quote" == '"' || "$quote" == "'" ]]; then
    last_character="${value:$((${#value} - 1)):1}"
    if [[ "$last_character" != "$quote" || ${#value} -lt 2 ]]; then
      printf 'Error: comillas sin cerrar en .env, línea %s.\n' "$line_number" >&2
      exit 1
    fi
    value="${value:1:${#value}-2}"
  else
    value="${value#"${value%%[![:space:]]*}"}"
    value="${value%"${value##*[![:space:]]}"}"
  fi

  printf -v "$key" '%s' "$value"
  export "$key"

  case "$key" in
    DB_URL) has_db_url=1 ;;
    DB_USERNAME) has_db_username=1 ;;
    DB_PASSWORD) has_db_password=1 ;;
    JWT_SECRET) has_jwt_secret=1 ;;
  esac
done < "$ENV_FILE"

missing=()
[[ $has_db_url -eq 1 && -n "${DB_URL:-}" ]] || missing+=(DB_URL)
[[ $has_db_username -eq 1 && -n "${DB_USERNAME:-}" ]] || missing+=(DB_USERNAME)
[[ $has_db_password -eq 1 && -n "${DB_PASSWORD:-}" ]] || missing+=(DB_PASSWORD)
[[ $has_jwt_secret -eq 1 && -n "${JWT_SECRET:-}" ]] || missing+=(JWT_SECRET)

if (( ${#missing[@]} > 0 )); then
  printf 'Error: faltan variables requeridas o están vacías en .env: %s\n' "${missing[*]}" >&2
  exit 1
fi

cd "$PROJECT_DIR"
exec ./mvnw spring-boot:run
