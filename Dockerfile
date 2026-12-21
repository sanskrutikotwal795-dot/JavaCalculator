FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src/ ./

RUN javac Calculator.java CalculatorTest.java

CMD ["java", "CalculatorTest"]
