#!/bin/sh
# Prepara en publico/ la web tal y como se publica: los HTML de templates/ en la raíz y static/ en /static/.
# Lo ejecuta Render. Necesita API_URL: la dirección del backend (https://..., sin "/" al final).
set -eu

API_URL="${API_URL:-}"
API_URL="${API_URL%/}"
case "$API_URL" in
  https://*[!A-Za-z0-9.:/-]*) echo "API_URL tiene caracteres no válidos: $API_URL" >&2; exit 1 ;;
  https://?*) ;;
  *) echo "Falta API_URL (la dirección del backend, con https://)" >&2; exit 1 ;;
esac

rm -rf publico
mkdir publico
cp templates/*.html publico/
cp -R static publico/static

sed "s|const API_PUBLICADA = \"\";|const API_PUBLICADA = \"$API_URL\";|" static/js/main.js > publico/static/js/main.js
grep -qF "const API_PUBLICADA = \"$API_URL\";" publico/static/js/main.js || {
  echo "No encuentro API_PUBLICADA en static/js/main.js" >&2; exit 1; }

echo "Web preparada en publico/ (API: $API_URL)"
