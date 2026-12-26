all:
	javac -d build/classes/java/main src/main/java/com/example/lsm/**/*.java
	mvn clean install

test:
	mvn test
	./tests/test_runner