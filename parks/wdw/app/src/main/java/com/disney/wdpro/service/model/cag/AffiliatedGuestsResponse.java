package com.disney.wdpro.service.model.cag;

import com.disney.wdpro.sag.data.service.metadata.payment.model.FraudIdentificationInfo;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClientImpl;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "", "<init>", "()V", "guests", "", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "getGuests", "()Ljava/util/List;", FraudIdentificationInfo.CUSTOMER_TYPE_GUEST, "Links", "Link", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AffiliatedGuestsResponse {

    @SerializedName(FriendsAndFamilyApiClientImpl.SEG_GUEST)
    @Nullable
    private final List<Guest> guests;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0018\u00010\u0015R\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "", "<init>", "()V", SpecialEventsApiClientImpl.PARAM_CATEGORY, "", "getCategory", "()Ljava/lang/String;", "subType", "getSubType", "type", "getType", "firstName", "getFirstName", "lastName", "getLastName", "guestType", "getGuestType", "mepSerialNumber", "getMepSerialNumber", "links", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getLinks", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "entitlementId", "getEntitlementId", "visualId", "getVisualId", "setVisualId", "(Ljava/lang/String;)V", "xbandId", "", "getXbandId", "()Ljava/util/List;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Guest {

        @NotNull
        public static final String SUBTYPE_GUEST = "GUEST";

        @NotNull
        public static final String SUBTYPE_PARTNER = "PARTNER";

        @NotNull
        public static final String SUBTYPE_PRIMARY = "PRIMARY";

        @Nullable
        private final String category;

        @Nullable
        private final String entitlementId;

        @Nullable
        private final String firstName;

        @Nullable
        private final String guestType;

        @Nullable
        private final String lastName;

        @Nullable
        private final Links links;

        @Nullable
        private final String mepSerialNumber;

        @Nullable
        private final String subType;

        @Nullable
        private final String type;

        @Nullable
        private String visualId;

        @SerializedName(CastAsGuestApiClientImpl.XBAND_EXTERNAL_NUMBER)
        @Nullable
        private final List<String> xbandId;

        @Nullable
        public final String getCategory() {
            return this.category;
        }

        @Nullable
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        public final String getGuestType() {
            return this.guestType;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        public final Links getLinks() {
            return this.links;
        }

        @Nullable
        public final String getMepSerialNumber() {
            return this.mepSerialNumber;
        }

        @Nullable
        public final String getSubType() {
            return this.subType;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getVisualId() {
            return this.visualId;
        }

        @Nullable
        public final List<String> getXbandId() {
            return this.xbandId;
        }

        public final void setVisualId(@Nullable String str) {
            this.visualId = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "", "<init>", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", APIConstants.JsonKeys.HREF, "", "getHref", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Link {

        @Nullable
        private final String href;

        public Link() {
        }

        @Nullable
        public final String getHref() {
            return this.href;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Links;", "", "<init>", "(Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;)V", "wdproAvatar", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse;", "getWdproAvatar", "()Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Link;", FriendsAndFamilyApiClientImpl.SEG_GUEST, "getGuest", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Links {

        @Nullable
        private final Link guest;

        @Nullable
        private final Link wdproAvatar;

        public Links() {
        }

        @Nullable
        public final Link getGuest() {
            return this.guest;
        }

        @Nullable
        public final Link getWdproAvatar() {
            return this.wdproAvatar;
        }
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }
}
