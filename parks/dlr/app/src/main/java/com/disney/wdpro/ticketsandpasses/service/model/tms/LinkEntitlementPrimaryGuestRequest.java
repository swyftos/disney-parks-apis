package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.google.common.collect.n1;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class LinkEntitlementPrimaryGuestRequest {
    private List<EntitlementLinkingRequests> entitlementLinkingRequests;

    @SerializedName("guest_type")
    private GuestType guestType;
    private String profileId;

    public static class Builder {
        private String firstName;
        private GuestType guestType;
        private String lastName;
        private String profileId;
        private String visualId;

        public LinkEntitlementPrimaryGuestRequest build() {
            return new LinkEntitlementPrimaryGuestRequest(this);
        }

        public Builder firstName(String str) {
            this.firstName = str;
            return this;
        }

        public Builder guestType(GuestType guestType) {
            this.guestType = guestType;
            return this;
        }

        public Builder lastName(String str) {
            this.lastName = str;
            return this;
        }

        public Builder profileId(String str) {
            this.profileId = str;
            return this;
        }

        public Builder visualId(String str) {
            this.visualId = str;
            return this;
        }
    }

    static class EntitlementLinkingRequests {
        private Name name;
        private String visualId;

        static class Name {
            private String firstName;
            private String lastName;

            Name(String str, String str2) {
                this.firstName = str;
                this.lastName = str2;
            }
        }

        EntitlementLinkingRequests(String str, Name name) {
            this.visualId = str;
            this.name = name;
        }
    }

    public enum GuestType {
        PRIMARY,
        SHARED
    }

    public static Builder builder() {
        return new Builder();
    }

    private LinkEntitlementPrimaryGuestRequest(Builder builder) {
        this.profileId = builder.profileId;
        this.guestType = builder.guestType;
        this.entitlementLinkingRequests = n1.l(new EntitlementLinkingRequests[]{new EntitlementLinkingRequests(builder.visualId, new EntitlementLinkingRequests.Name(builder.firstName, builder.lastName))});
    }
}
