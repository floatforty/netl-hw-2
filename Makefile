.PHONY: build run clean

COM=javac
JVM=java

CustomsService.class:
	$(COM) ru/netology/service/CustomsService.java

Main.class: CustomsService.class
	$(COM) Main.java

build: CustomsService.class Main.class

run: build
	$(JVM) Main

clean:
	rm -f ./Main.class ./ru/netology/service/CustomsService.class