# Makefile for ICU Drug Calculator Project
.PHONY: clean build run test

clean:
docker-compose down --volumes
rm -rf target/

test: 
mvn test

run: 
docker-compose up -d
sleep 5 # Wait for services to start
mvn exec:java -Dexec.mainClass="com.icu.drugcalculator.ui.WebApplicationInitializer"
docker-compose down --volumes