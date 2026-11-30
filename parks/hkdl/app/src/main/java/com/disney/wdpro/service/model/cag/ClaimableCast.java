package com.disney.wdpro.service.model.cag;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0018\u00010\u000bR\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0018\u00010\u0013R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "Ljava/io/Serializable;", "<init>", "()V", "pernr", "", "getPernr", "()Ljava/lang/String;", "partnerEntitlementAvailable", "getPartnerEntitlementAvailable", FriendsAndFamilyApiClientImpl.SEG_GUEST, "Lcom/disney/wdpro/service/model/cag/ClaimableCast$Guest;", "getGuest", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast$Guest;", "entitlementId", "getEntitlementId", "guestType", "getGuestType", "links", "Lcom/disney/wdpro/service/model/cag/ClaimableCast$TicketLinks;", "getLinks", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast$TicketLinks;", "atsCode", "getAtsCode", "TicketLinks", "Guest", "GuestLinks", "Link", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClaimableCast implements Serializable {
    private final String entitlementId;
    private final Guest guest;
    private final String guestType;
    private final TicketLinks links;
    private final String partnerEntitlementAvailable;
    private final String pernr;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/cag/ClaimableCast$Guest;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", "links", "Lcom/disney/wdpro/service/model/cag/ClaimableCast$GuestLinks;", "Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "getLinks", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast$GuestLinks;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Guest implements Serializable {
        private final GuestLinks links;

        public Guest() {
        }

        public final GuestLinks getLinks() {
            return this.links;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/ClaimableCast$GuestLinks;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", "assign", "Lcom/disney/wdpro/service/model/cag/ClaimableCast$Link;", "Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "getAssign", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast$Link;", "atsGuest", "getAtsGuest", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GuestLinks implements Serializable {
        private final Link assign;
        private final Link atsGuest;

        public GuestLinks() {
        }

        public final Link getAssign() {
            return this.assign;
        }

        public final Link getAtsGuest() {
            return this.atsGuest;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/cag/ClaimableCast$Link;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", APIConstants.JsonKeys.HREF, "", "getHref", "()Ljava/lang/String;", "setHref", "(Ljava/lang/String;)V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Link implements Serializable {
        private String href;

        public Link() {
        }

        public final String getHref() {
            return this.href;
        }

        public final void setHref(String str) {
            this.href = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/cag/ClaimableCast$TicketLinks;", "Ljava/io/Serializable;", "<init>", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", "ticketProduct", "Lcom/disney/wdpro/service/model/cag/ClaimableCast$Link;", "Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "getTicketProduct", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast$Link;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TicketLinks implements Serializable {
        private final Link ticketProduct;

        public TicketLinks() {
        }

        public final Link getTicketProduct() {
            return this.ticketProduct;
        }
    }

    public final String getAtsCode() {
        Link ticketProduct;
        String href;
        String string;
        String strTakeLast;
        TicketLinks ticketLinks = this.links;
        return (ticketLinks == null || (ticketProduct = ticketLinks.getTicketProduct()) == null || (href = ticketProduct.getHref()) == null || (string = StringsKt.trim(href).toString()) == null || (strTakeLast = StringsKt.takeLast(string, 5)) == null) ? "" : strTakeLast;
    }

    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public final Guest getGuest() {
        return this.guest;
    }

    public final String getGuestType() {
        return this.guestType;
    }

    public final TicketLinks getLinks() {
        return this.links;
    }

    public final String getPartnerEntitlementAvailable() {
        return this.partnerEntitlementAvailable;
    }

    public final String getPernr() {
        return this.pernr;
    }
}
