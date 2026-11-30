package com.go.disney.disneycruise.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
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
}
