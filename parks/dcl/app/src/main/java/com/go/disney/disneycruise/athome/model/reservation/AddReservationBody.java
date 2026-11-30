package com.go.disney.disneycruise.athome.model.reservation;

/* JADX INFO: loaded from: classes5.dex */
public class AddReservationBody {
    private String dateOfBirth;
    private String id;
    private String lastName;

    public AddReservationBody(String id, String dateOfBirth, String lastName) {
        this.id = id;
        this.dateOfBirth = dateOfBirth;
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
