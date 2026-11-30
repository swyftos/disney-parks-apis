package com.disney.wdpro.bookingservices.model;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class UserIdentifier {
    private String id;
    private String idType;
    private UserType type;

    public enum UserType {
        TRAVEL_AGENT,
        GUEST,
        CAST,
        OFFLINE_GUEST
    }

    public UserIdentifier(UserType userType, String str, String str2) {
        this.id = str2;
        this.type = userType;
        this.idType = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UserIdentifier userIdentifier = (UserIdentifier) obj;
            if (this.type == userIdentifier.type && Objects.equals(this.idType, userIdentifier.idType) && Objects.equals(this.id, userIdentifier.id)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.idType, this.id);
    }
}
