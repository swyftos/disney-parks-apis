package com.go.disney.disneycruise.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AuthenticationInfo implements Serializable {
    private int age;
    private String castawayId;
    private long chatNumber;
    private long guestId;
    private boolean isCoppaRestricted;
    private boolean isPrimary;
    private String jid;
    private String nickname;
    private String openfireToken;
    private String personId;
    private String region;
    private long stateroom;
    private String token;

    public String getToken() {
        return this.token;
    }

    public boolean isPrimary() {
        return this.isPrimary;
    }

    public long getGuestId() {
        return this.guestId;
    }

    public String getCastawayId() {
        return this.castawayId;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getJid() {
        return this.jid;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOpenfireToken() {
        return this.openfireToken;
    }

    public long getChatNumber() {
        return this.chatNumber;
    }

    public boolean isCoppaRestricted() {
        return this.isCoppaRestricted;
    }

    public long getStateroom() {
        return this.stateroom;
    }

    public int getAge() {
        return this.age;
    }

    public String getRegion() {
        return this.region;
    }
}
