# MySQL para Render (servicio privado: no se llega desde Internet). Ver GUIA.md, sección 12.
FROM mysql:8.4
# Ajustado a una máquina de 512 MB
CMD ["mysqld", \
     "--character-set-server=utf8mb4", \
     "--collation-server=utf8mb4_unicode_ci", \
     "--performance-schema=OFF", \
     "--innodb-buffer-pool-size=96M", \
     "--max-connections=40", \
     "--mysqlx=OFF", \
     "--skip-log-bin"]
