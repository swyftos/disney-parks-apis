package com.go.disney.disneycruise.onboard.data.guest.model;

import com.couchbase.lite.internal.core.C4Replicator;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class GuestChatInfo {

    @SerializedName("status")
    private AccountStatus accountStatus;

    @SerializedName("chatNumber")
    private String chatNumber;

    @SerializedName("type")
    private String type;

    @SerializedName(C4Replicator.REPLICATOR_AUTH_USER_NAME)
    private String username;

    public String getChatNumber() {
        return this.chatNumber;
    }

    public void setChatNumber(String chatNumber) {
        this.chatNumber = chatNumber;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public AccountStatus getAccountStatus() {
        return this.accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }
}
