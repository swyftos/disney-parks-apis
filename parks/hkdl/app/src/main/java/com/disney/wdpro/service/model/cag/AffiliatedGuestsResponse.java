package com.disney.wdpro.service.model.cag;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import com.disney.wdpro.service.utils.Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "", "<init>", "()V", APIConstants.JsonKeys.GUESTS, "", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "getGuests", "()Ljava/util/List;", "Guest", "Links", "Link", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AffiliatedGuestsResponse {

    @SerializedName(FriendsAndFamilyApiClientImpl.SEG_GUEST)
    private final List<Guest> guests;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0018\u00010\u0015R\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "", "<init>", "()V", "category", "", "getCategory", "()Ljava/lang/String;", "subType", "getSubType", "type", "getType", Constants.FIRST_NAME, "getFirstName", Constants.LAST_NAME, "getLastName", "guestType", "getGuestType", "mepSerialNumber", "getMepSerialNumber", "links", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getLinks", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "entitlementId", "getEntitlementId", "visualId", "getVisualId", "setVisualId", "(Ljava/lang/String;)V", "xbandId", "", "getXbandId", "()Ljava/util/List;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @SerializedName(CastAsGuestApiClientImpl.XBAND_EXTERNAL_NUMBER)
        private final List<String> xbandId;

        public final String getCategory() {
            return this.category;
        }

        public final String getEntitlementId() {
            return this.entitlementId;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getGuestType() {
            return this.guestType;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final Links getLinks() {
            return this.links;
        }

        public final String getMepSerialNumber() {
            return this.mepSerialNumber;
        }

        public final String getSubType() {
            return this.subType;
        }

        public final String getType() {
            return this.type;
        }

        public final String getVisualId() {
            return this.visualId;
        }

        public final List<String> getXbandId() {
            return this.xbandId;
        }

        public final void setVisualId(String str) {
            this.visualId = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "", "<init>", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", APIConstants.JsonKeys.HREF, "", "getHref", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Link {
        private final String href;

        public Link() {
        }

        public final String getHref() {
            return this.href;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "", "<init>", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", "wdproAvatar", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getWdproAvatar", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", FriendsAndFamilyApiClientImpl.SEG_GUEST, "getGuest", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Links {
        private final Link guest;
        private final Link wdproAvatar;

        public Links() {
        }

        public final Link getGuest() {
            return this.guest;
        }

        public final Link getWdproAvatar() {
            return this.wdproAvatar;
        }
    }

    public final List<Guest> getGuests() {
        return this.guests;
    }
}
