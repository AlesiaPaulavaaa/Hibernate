.PHONY: help up down restart logs clean build run

help:
	@echo "Available commands:"
	@echo "  make up       - Start Docker containers"
	@echo "  make down     - Stop Docker containers"
	@echo "  make restart  - Restart Docker containers"
	@echo "  make logs     - Show container logs"
	@echo "  make clean    - Clean Gradle build"
	@echo "  make build    - Build the application"
	@echo "  make run      - Run the application"
	@echo "  make psql     - Connect to PostgreSQL"

up:
	docker-compose up -d

down:
	docker-compose down

restart:
	docker-compose restart

logs:
	docker-compose logs -f

clean:
	./gradlew clean

build:
	./gradlew clean build

run:
	./gradlew clean run

psql:
	docker exec -it bank-postgres psql -U postgres -d bank_db

test:
	./gradlew test

all: up build run