all: build

build:
	@echo 'Building lsm-engine-java...'
	@mvn clean install

test:
	@echo 'Running tests...'
	@make test_runner

integration-tests:
	@echo 'Running integration tests...'
	@./tests/integration-tests.sh

clean:
	@echo 'Cleaning up...'
	@mvn clean
	@rm -rf tests/target
