
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY src ./src

RUN javac -d out src/module-info.java src/hospital/*.java

CMD ["java", "--module-path", "out", "-m", "HospitalAppointmentBooking/hospital.Main"]