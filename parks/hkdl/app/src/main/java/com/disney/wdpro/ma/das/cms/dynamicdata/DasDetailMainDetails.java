package com.disney.wdpro.ma.das.cms.dynamicdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDetails;", "", "allDay", "", "arriveBetween", "cancelButtonLabel", "facets", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainFacets;", "healthAdvisoryMessage", "locationButtonLabel", "nonStandardDasTitle", "otherInformationTitle", "partyTitleDas", "ticketRedemptionInfo", "validOn", "validStarting", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainFacets;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAllDay", "()Ljava/lang/String;", "getArriveBetween", "getCancelButtonLabel", "getFacets", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainFacets;", "getHealthAdvisoryMessage", "getLocationButtonLabel", "getNonStandardDasTitle", "getOtherInformationTitle", "getPartyTitleDas", "getTicketRedemptionInfo", "getValidOn", "getValidStarting", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasDetailMainDetails {
    private final String allDay;
    private final String arriveBetween;
    private final String cancelButtonLabel;
    private final DasDetailMainFacets facets;
    private final String healthAdvisoryMessage;
    private final String locationButtonLabel;
    private final String nonStandardDasTitle;
    private final String otherInformationTitle;
    private final String partyTitleDas;
    private final String ticketRedemptionInfo;
    private final String validOn;
    private final String validStarting;

    public DasDetailMainDetails(String str, String str2, String str3, DasDetailMainFacets dasDetailMainFacets, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.allDay = str;
        this.arriveBetween = str2;
        this.cancelButtonLabel = str3;
        this.facets = dasDetailMainFacets;
        this.healthAdvisoryMessage = str4;
        this.locationButtonLabel = str5;
        this.nonStandardDasTitle = str6;
        this.otherInformationTitle = str7;
        this.partyTitleDas = str8;
        this.ticketRedemptionInfo = str9;
        this.validOn = str10;
        this.validStarting = str11;
    }

    public static /* synthetic */ DasDetailMainDetails copy$default(DasDetailMainDetails dasDetailMainDetails, String str, String str2, String str3, DasDetailMainFacets dasDetailMainFacets, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasDetailMainDetails.allDay;
        }
        if ((i & 2) != 0) {
            str2 = dasDetailMainDetails.arriveBetween;
        }
        if ((i & 4) != 0) {
            str3 = dasDetailMainDetails.cancelButtonLabel;
        }
        if ((i & 8) != 0) {
            dasDetailMainFacets = dasDetailMainDetails.facets;
        }
        if ((i & 16) != 0) {
            str4 = dasDetailMainDetails.healthAdvisoryMessage;
        }
        if ((i & 32) != 0) {
            str5 = dasDetailMainDetails.locationButtonLabel;
        }
        if ((i & 64) != 0) {
            str6 = dasDetailMainDetails.nonStandardDasTitle;
        }
        if ((i & 128) != 0) {
            str7 = dasDetailMainDetails.otherInformationTitle;
        }
        if ((i & 256) != 0) {
            str8 = dasDetailMainDetails.partyTitleDas;
        }
        if ((i & 512) != 0) {
            str9 = dasDetailMainDetails.ticketRedemptionInfo;
        }
        if ((i & 1024) != 0) {
            str10 = dasDetailMainDetails.validOn;
        }
        if ((i & 2048) != 0) {
            str11 = dasDetailMainDetails.validStarting;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str4;
        String str19 = str5;
        return dasDetailMainDetails.copy(str, str2, str3, dasDetailMainFacets, str18, str19, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAllDay() {
        return this.allDay;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTicketRedemptionInfo() {
        return this.ticketRedemptionInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidStarting() {
        return this.validStarting;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DasDetailMainFacets getFacets() {
        return this.facets;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPartyTitleDas() {
        return this.partyTitleDas;
    }

    public final DasDetailMainDetails copy(String allDay, String arriveBetween, String cancelButtonLabel, DasDetailMainFacets facets, String healthAdvisoryMessage, String locationButtonLabel, String nonStandardDasTitle, String otherInformationTitle, String partyTitleDas, String ticketRedemptionInfo, String validOn, String validStarting) {
        return new DasDetailMainDetails(allDay, arriveBetween, cancelButtonLabel, facets, healthAdvisoryMessage, locationButtonLabel, nonStandardDasTitle, otherInformationTitle, partyTitleDas, ticketRedemptionInfo, validOn, validStarting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasDetailMainDetails)) {
            return false;
        }
        DasDetailMainDetails dasDetailMainDetails = (DasDetailMainDetails) other;
        return Intrinsics.areEqual(this.allDay, dasDetailMainDetails.allDay) && Intrinsics.areEqual(this.arriveBetween, dasDetailMainDetails.arriveBetween) && Intrinsics.areEqual(this.cancelButtonLabel, dasDetailMainDetails.cancelButtonLabel) && Intrinsics.areEqual(this.facets, dasDetailMainDetails.facets) && Intrinsics.areEqual(this.healthAdvisoryMessage, dasDetailMainDetails.healthAdvisoryMessage) && Intrinsics.areEqual(this.locationButtonLabel, dasDetailMainDetails.locationButtonLabel) && Intrinsics.areEqual(this.nonStandardDasTitle, dasDetailMainDetails.nonStandardDasTitle) && Intrinsics.areEqual(this.otherInformationTitle, dasDetailMainDetails.otherInformationTitle) && Intrinsics.areEqual(this.partyTitleDas, dasDetailMainDetails.partyTitleDas) && Intrinsics.areEqual(this.ticketRedemptionInfo, dasDetailMainDetails.ticketRedemptionInfo) && Intrinsics.areEqual(this.validOn, dasDetailMainDetails.validOn) && Intrinsics.areEqual(this.validStarting, dasDetailMainDetails.validStarting);
    }

    public final String getAllDay() {
        return this.allDay;
    }

    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    public final String getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    public final DasDetailMainFacets getFacets() {
        return this.facets;
    }

    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    public final String getPartyTitleDas() {
        return this.partyTitleDas;
    }

    public final String getTicketRedemptionInfo() {
        return this.ticketRedemptionInfo;
    }

    public final String getValidOn() {
        return this.validOn;
    }

    public final String getValidStarting() {
        return this.validStarting;
    }

    public int hashCode() {
        String str = this.allDay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.arriveBetween;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cancelButtonLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DasDetailMainFacets dasDetailMainFacets = this.facets;
        int iHashCode4 = (iHashCode3 + (dasDetailMainFacets == null ? 0 : dasDetailMainFacets.hashCode())) * 31;
        String str4 = this.healthAdvisoryMessage;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.locationButtonLabel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nonStandardDasTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.otherInformationTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.partyTitleDas;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ticketRedemptionInfo;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.validOn;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.validStarting;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "DasDetailMainDetails(allDay=" + this.allDay + ", arriveBetween=" + this.arriveBetween + ", cancelButtonLabel=" + this.cancelButtonLabel + ", facets=" + this.facets + ", healthAdvisoryMessage=" + this.healthAdvisoryMessage + ", locationButtonLabel=" + this.locationButtonLabel + ", nonStandardDasTitle=" + this.nonStandardDasTitle + ", otherInformationTitle=" + this.otherInformationTitle + ", partyTitleDas=" + this.partyTitleDas + ", ticketRedemptionInfo=" + this.ticketRedemptionInfo + ", validOn=" + this.validOn + ", validStarting=" + this.validStarting + ")";
    }
}
