package com.go.disney.disneycruise.chat.model;

import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContact {
    private boolean blocked;
    private boolean contactActive;
    private String contactId;
    private long guestId;
    private String nickname;
    private Integer pin;
    private String status;

    public String getContactId() {
        return this.contactId;
    }

    public void setContactId(String contactId) {
        this.contactId = contactId;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public AccountStatus getStatusAsAccountStatus() {
        return AccountStatus.findByStatus(this.status);
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getGuestId() {
        return this.guestId;
    }

    public void setGuestId(long guestId) {
        this.guestId = guestId;
    }

    public void setContactActive(boolean contactActive) {
        this.contactActive = contactActive;
    }

    public boolean isBlocked() {
        return this.blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public Integer getPin() {
        return this.pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ChatContact)) {
            return ((ChatContact) obj).getContactId().equals(this.contactId);
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
