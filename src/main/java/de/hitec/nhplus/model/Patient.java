package de.hitec.nhplus.model;

import de.hitec.nhplus.utils.DateConverter;

import java.time.LocalDate;

/**
 * Patients live in a NURSING home and are treated by nurses.
 */
public class Patient extends Person {
    private final long pid;
    private String dateOfBirth;
    private String careLevel;
    private String roomNumber;
    private String assets;

    /**
     * Constructor to initiate an object of class <code>Patient</code> with the given parameter. Use this constructor
     * to initiate objects, which are not persisted yet, because it will not have a patient id (pid).
     *
     * @param firstName First name of the patient.
     * @param surname Last name of the patient.
     * @param dateOfBirth Date of birth of the patient.
     * @param careLevel Care level of the patient.
     * @param roomNumber Room number of the patient.
     * @param assets Assets of the patient.
     */
    public Patient(String firstName, String surname, LocalDate dateOfBirth, String careLevel, String roomNumber, String assets) {
        super(firstName, surname);
        this.pid = 0;
        this.dateOfBirth = DateConverter.convertLocalDateToString(dateOfBirth);
        this.careLevel = careLevel;
        this.roomNumber = roomNumber;
        this.assets = assets;
    }

    /**
     * Constructor to initiate an object of class <code>Patient</code> with the given parameter. Use this constructor
     * to initiate objects, which are already persisted and have a patient id (pid).
     *
     * @param pid Patient id.
     * @param firstName First name of the patient.
     * @param surname Last name of the patient.
     * @param dateOfBirth Date of birth of the patient.
     * @param careLevel Care level of the patient.
     * @param roomNumber Room number of the patient.
     * @param assets Assets of the patient.
     */
    public Patient(long pid, String firstName, String surname, LocalDate dateOfBirth, String careLevel, String roomNumber, String assets) {
        super(firstName, surname);
        this.pid = pid;
        this.dateOfBirth = DateConverter.convertLocalDateToString(dateOfBirth);
        this.careLevel = careLevel;
        this.roomNumber = roomNumber;
        this.assets = assets;
    }

    public long getPid() {
        return pid;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Stores the given string as new <code>birthOfDate</code>.
     *
     * @param dateOfBirth as string in the following format: YYYY-MM-DD.
     */
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getCareLevel() {
        return careLevel;
    }

    public void setCareLevel(String careLevel) {
        this.careLevel = careLevel;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getAssets() {
        return assets;
    }

    public void setAssets(String assets) {
        this.assets = assets;
    }

    @Override
    public String toString() {
        return "Patient" + "\nPID: " + this.getPid() +
                "\nFirstname: " + this.getFirstName() +
                "\nSurname: " + this.getSurname() +
                "\nBirthday: " + this.getDateOfBirth() +
                "\nCarelevel: " + this.getCareLevel() +
                "\nRoomnumber: " + this.getRoomNumber() +
                "\nAssets: " + this.getAssets() +
                "\n";
    }
}