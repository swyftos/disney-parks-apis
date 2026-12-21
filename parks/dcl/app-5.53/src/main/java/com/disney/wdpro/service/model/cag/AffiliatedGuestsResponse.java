package com.disney.wdpro.service.model.cag;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: AffiliatedGuestsResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "", "()V", "guests", "", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "getGuests", "()Ljava/util/List;", "Guest", "Link", "Links", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AffiliatedGuestsResponse {

    @SerializedName("guest")
    private final List<Guest> guests;

    public final List<Guest> getGuests() {
        return this.guests;
    }

    /* JADX INFO: compiled from: AffiliatedGuestsResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\b\u0018\u00010\u0010R\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0006R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "", "()V", "category", "", "getCategory", "()Ljava/lang/String;", "entitlementId", "getEntitlementId", "firstName", "getFirstName", "guestType", "getGuestType", "lastName", "getLastName", "links", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getLinks", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "mepSerialNumber", "getMepSerialNumber", "subType", "getSubType", "type", "getType", "visualId", "getVisualId", "setVisualId", "(Ljava/lang/String;)V", "xbandId", "", "getXbandId", "()Ljava/util/List;", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Guest {
        public static final String SUBTYPE_GUEST = "GUEST";
        public static final String SUBTYPE_PARTNER = "PARTNER";
        public static final String SUBTYPE_PRIMARY = "PRIMARY";
        private final String category;
        private final String entitlementId;
        private final String firstName;
        private final String guestType;
        private final String lastName;
        private final Links links;
        private final String mepSerialNumber;
        private final String subType;
        private final String type;
        private String visualId;

        @SerializedName("xband-external-number")
        private final List<String> xbandId;

        public final String getCategory() {
            return this.category;
        }

        public final String getSubType() {
            return this.subType;
        }

        public final String getType() {
            return this.type;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final String getGuestType() {
            return this.guestType;
        }

        public final String getMepSerialNumber() {
            return this.mepSerialNumber;
        }

        public final Links getLinks() {
            return this.links;
        }

        public final String getEntitlementId() {
            return this.entitlementId;
        }

        public final String getVisualId() {
            return this.visualId;
        }

        public final void setVisualId(String str) {
            this.visualId = str;
        }

        public final List<String> getXbandId() {
            return this.xbandId;
        }
    }

    /* JADX INFO: compiled from: AffiliatedGuestsResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0018\u00010\u0004R\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0018\u00010\u0004R\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", "guest", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getGuest", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "wdproAvatar", "getWdproAvatar", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class Links {
        private final Link guest;
        private final Link wdproAvatar;

        public Links() {
        }

        public final Link getWdproAvatar() {
            return this.wdproAvatar;
        }

        public final Link getGuest() {
            return this.guest;
        }
    }

    /* JADX INFO: compiled from: AffiliatedGuestsResponse.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", "href", "", "getHref", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class Link {
        private final String href;

        public Link() {
        }

        public final String getHref() {
            return this.href;
        }
    }
}
