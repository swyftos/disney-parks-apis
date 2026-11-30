package com.go.disney.disneycruise.chat.data.database.entities;

import com.couchbase.lite.internal.core.C4Replicator;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.google.gson.annotations.SerializedName;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: loaded from: classes5.dex */
public class Contact {

    @SerializedName("addedToRoster")
    private boolean addedToRoster;

    @SerializedName(BlockContactsIQ.ELEMENT)
    private boolean block;

    @SerializedName("coppaRestricted")
    private boolean coppaRestricted;

    @SerializedName("guestId")
    private long guestId;
    private int hierarchyOrder;

    @SerializedName("chatNumber")
    private String id;

    @SerializedName("nickname")
    private String nickname;

    @SerializedName("nicknameOverridden")
    private boolean nicknameOverridden;
    private String nicknameUpdateDate;

    @SerializedName("pin")
    private Integer pin;

    @SerializedName(Presence.ELEMENT)
    private String presence;

    @SerializedName("stateroom")
    private long stateroom;

    @SerializedName("status")
    private String status;

    @SerializedName("type")
    private String type;

    @SerializedName(C4Replicator.REPLICATOR_AUTH_USER_NAME)
    private String userName;
    private String workgroupId;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPresence() {
        return this.presence;
    }

    public void setPresence(String presence) {
        this.presence = presence;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isBlock() {
        return this.block;
    }

    public void setBlock(boolean block) {
        this.block = block;
    }

    public long getStateroom() {
        return this.stateroom;
    }

    public void setStateroom(long stateroom) {
        this.stateroom = stateroom;
    }

    public long getGuestId() {
        return this.guestId;
    }

    public void setGuestId(long guestId) {
        this.guestId = guestId;
    }

    public boolean isCoppaRestricted() {
        return this.coppaRestricted;
    }

    public void setCoppaRestricted(boolean coppaRestricted) {
        this.coppaRestricted = coppaRestricted;
    }

    public boolean isNicknameOverridden() {
        return this.nicknameOverridden;
    }

    public void setNicknameOverridden(boolean nicknameOverridden) {
        this.nicknameOverridden = nicknameOverridden;
    }

    public Integer getPin() {
        return this.pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }

    public boolean isAddedToRoster() {
        return this.addedToRoster;
    }

    public void setAddedToRoster(boolean addedToRoster) {
        this.addedToRoster = addedToRoster;
    }

    public boolean isContactActive() {
        return AccountStatus.ACTIVE.name().equalsIgnoreCase(this.status) && !isBlock();
    }

    public int getHierarchyOrder() {
        return this.hierarchyOrder;
    }

    public void setHierarchyOrder(int hierarchyOrder) {
        this.hierarchyOrder = hierarchyOrder;
    }

    public String getWorkgroupId() {
        return this.workgroupId;
    }

    public void setWorkgroupId(String workgroupId) {
        this.workgroupId = workgroupId;
    }

    public String getNicknameUpdateDate() {
        return this.nicknameUpdateDate;
    }

    public void setNicknameUpdateDate(String nicknameUpdateDate) {
        this.nicknameUpdateDate = nicknameUpdateDate;
    }

    public String toString() {
        return "{chatNumber: " + this.id + ", username: " + this.userName + ", nickname: " + this.nickname + ", type: " + this.type + ", status: " + this.status + "}";
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Contact)) {
            return ((Contact) obj).getId().equals(this.id);
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
