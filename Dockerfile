FROM quay.io/wildfly/wildfly:latest

# (Opcionalno) Ako hoćeš, ostavi Postgres modul - ne smeta,
# ali ga railmetrics-core zasad neće koristiti
# COPY docker/postgres-module /opt/jboss/wildfly/modules/system/layers/base/org/postgresql/main

# NE trebaju nam više ni CLI skripte za datasource tokom build-a
# COPY docker/postgres-ds.cli /opt/jboss/wildfly/bin/postgres-ds.cli
# RUN /opt/jboss/wildfly/bin/jboss-cli.sh --file=/opt/jboss/wildfly/bin/postgres-ds.cli

# Kopiramo samo naš WAR
COPY target/railmetrics-core.war /opt/jboss/wildfly/standalone/deployments/railmetrics-core.war

EXPOSE 8080
