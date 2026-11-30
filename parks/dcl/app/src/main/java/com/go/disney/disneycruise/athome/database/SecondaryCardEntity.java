package com.go.disney.disneycruise.athome.database;

/* JADX INFO: loaded from: classes5.dex */
public class SecondaryCardEntity {
    private int cardType;
    private int id;
    private String stateroomConfirmationNumber;

    public SecondaryCardEntity() {
    }

    public SecondaryCardEntity(String number, int cardType) {
        this.stateroomConfirmationNumber = number;
        this.cardType = cardType;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCardType() {
        return this.cardType;
    }

    public void setCardType(int cardType) {
        this.cardType = cardType;
    }

    public String getStateroomConfirmationNumber() {
        return this.stateroomConfirmationNumber;
    }

    public void setStateroomConfirmationNumber(String stateroomConfirmationNumber) {
        this.stateroomConfirmationNumber = stateroomConfirmationNumber;
    }
}
