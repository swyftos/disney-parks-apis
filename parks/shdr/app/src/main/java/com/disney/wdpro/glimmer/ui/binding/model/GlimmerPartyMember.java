package com.disney.wdpro.glimmer.ui.binding.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0097\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u00066"}, d2 = {"Lcom/disney/wdpro/glimmer/ui/binding/model/GlimmerPartyMember;", "", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "", "originalVid", "guestName", "message", "Lcom/disney/wdpro/glimmer/ui/binding/model/ErrorMessageTypes;", "ticketName", "ticketTypeName", "ticketAgeGroupName", "passImageUrl", "productTypeId", "annualPass", "", "validStartDate", "Ljava/util/Date;", "validEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/glimmer/ui/binding/model/ErrorMessageTypes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Date;Ljava/util/Date;)V", "getVid", "()Ljava/lang/String;", "getOriginalVid", "getGuestName", "getMessage", "()Lcom/disney/wdpro/glimmer/ui/binding/model/ErrorMessageTypes;", "getTicketName", "getTicketTypeName", "getTicketAgeGroupName", "getPassImageUrl", "getProductTypeId", "getAnnualPass", "()Z", "getValidStartDate", "()Ljava/util/Date;", "getValidEndDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerPartyMember {
    private final boolean annualPass;
    private final String guestName;
    private final ErrorMessageTypes message;
    private final String originalVid;
    private final String passImageUrl;
    private final String productTypeId;
    private final String ticketAgeGroupName;
    private final String ticketName;
    private final String ticketTypeName;
    private final Date validEndDate;
    private final Date validStartDate;
    private final String vid;

    public GlimmerPartyMember(String str, String str2, String str3, ErrorMessageTypes errorMessageTypes, String str4, String str5, String str6, String str7, String str8, boolean z, Date date, Date date2) {
        this.vid = str;
        this.originalVid = str2;
        this.guestName = str3;
        this.message = errorMessageTypes;
        this.ticketName = str4;
        this.ticketTypeName = str5;
        this.ticketAgeGroupName = str6;
        this.passImageUrl = str7;
        this.productTypeId = str8;
        this.annualPass = z;
        this.validStartDate = date;
        this.validEndDate = date2;
    }

    public static /* synthetic */ GlimmerPartyMember copy$default(GlimmerPartyMember glimmerPartyMember, String str, String str2, String str3, ErrorMessageTypes errorMessageTypes, String str4, String str5, String str6, String str7, String str8, boolean z, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerPartyMember.vid;
        }
        if ((i & 2) != 0) {
            str2 = glimmerPartyMember.originalVid;
        }
        if ((i & 4) != 0) {
            str3 = glimmerPartyMember.guestName;
        }
        if ((i & 8) != 0) {
            errorMessageTypes = glimmerPartyMember.message;
        }
        if ((i & 16) != 0) {
            str4 = glimmerPartyMember.ticketName;
        }
        if ((i & 32) != 0) {
            str5 = glimmerPartyMember.ticketTypeName;
        }
        if ((i & 64) != 0) {
            str6 = glimmerPartyMember.ticketAgeGroupName;
        }
        if ((i & 128) != 0) {
            str7 = glimmerPartyMember.passImageUrl;
        }
        if ((i & 256) != 0) {
            str8 = glimmerPartyMember.productTypeId;
        }
        if ((i & 512) != 0) {
            z = glimmerPartyMember.annualPass;
        }
        if ((i & 1024) != 0) {
            date = glimmerPartyMember.validStartDate;
        }
        if ((i & 2048) != 0) {
            date2 = glimmerPartyMember.validEndDate;
        }
        Date date3 = date;
        Date date4 = date2;
        String str9 = str8;
        boolean z2 = z;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return glimmerPartyMember.copy(str, str2, str3, errorMessageTypes, str12, str13, str10, str11, str9, z2, date3, date4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAnnualPass() {
        return this.annualPass;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Date getValidStartDate() {
        return this.validStartDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Date getValidEndDate() {
        return this.validEndDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOriginalVid() {
        return this.originalVid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorMessageTypes getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTicketTypeName() {
        return this.ticketTypeName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketAgeGroupName() {
        return this.ticketAgeGroupName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPassImageUrl() {
        return this.passImageUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final GlimmerPartyMember copy(String vid, String originalVid, String guestName, ErrorMessageTypes message, String ticketName, String ticketTypeName, String ticketAgeGroupName, String passImageUrl, String productTypeId, boolean annualPass, Date validStartDate, Date validEndDate) {
        return new GlimmerPartyMember(vid, originalVid, guestName, message, ticketName, ticketTypeName, ticketAgeGroupName, passImageUrl, productTypeId, annualPass, validStartDate, validEndDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerPartyMember)) {
            return false;
        }
        GlimmerPartyMember glimmerPartyMember = (GlimmerPartyMember) other;
        return Intrinsics.areEqual(this.vid, glimmerPartyMember.vid) && Intrinsics.areEqual(this.originalVid, glimmerPartyMember.originalVid) && Intrinsics.areEqual(this.guestName, glimmerPartyMember.guestName) && this.message == glimmerPartyMember.message && Intrinsics.areEqual(this.ticketName, glimmerPartyMember.ticketName) && Intrinsics.areEqual(this.ticketTypeName, glimmerPartyMember.ticketTypeName) && Intrinsics.areEqual(this.ticketAgeGroupName, glimmerPartyMember.ticketAgeGroupName) && Intrinsics.areEqual(this.passImageUrl, glimmerPartyMember.passImageUrl) && Intrinsics.areEqual(this.productTypeId, glimmerPartyMember.productTypeId) && this.annualPass == glimmerPartyMember.annualPass && Intrinsics.areEqual(this.validStartDate, glimmerPartyMember.validStartDate) && Intrinsics.areEqual(this.validEndDate, glimmerPartyMember.validEndDate);
    }

    public final boolean getAnnualPass() {
        return this.annualPass;
    }

    public final String getGuestName() {
        return this.guestName;
    }

    public final ErrorMessageTypes getMessage() {
        return this.message;
    }

    public final String getOriginalVid() {
        return this.originalVid;
    }

    public final String getPassImageUrl() {
        return this.passImageUrl;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final String getTicketAgeGroupName() {
        return this.ticketAgeGroupName;
    }

    public final String getTicketName() {
        return this.ticketName;
    }

    public final String getTicketTypeName() {
        return this.ticketTypeName;
    }

    public final Date getValidEndDate() {
        return this.validEndDate;
    }

    public final Date getValidStartDate() {
        return this.validStartDate;
    }

    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        String str = this.vid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.originalVid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ErrorMessageTypes errorMessageTypes = this.message;
        int iHashCode4 = (iHashCode3 + (errorMessageTypes == null ? 0 : errorMessageTypes.hashCode())) * 31;
        String str4 = this.ticketName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ticketTypeName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ticketAgeGroupName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.passImageUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.productTypeId;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.annualPass)) * 31;
        Date date = this.validStartDate;
        int iHashCode10 = (iHashCode9 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.validEndDate;
        return iHashCode10 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerPartyMember(vid=" + this.vid + ", originalVid=" + this.originalVid + ", guestName=" + this.guestName + ", message=" + this.message + ", ticketName=" + this.ticketName + ", ticketTypeName=" + this.ticketTypeName + ", ticketAgeGroupName=" + this.ticketAgeGroupName + ", passImageUrl=" + this.passImageUrl + ", productTypeId=" + this.productTypeId + ", annualPass=" + this.annualPass + ", validStartDate=" + this.validStartDate + ", validEndDate=" + this.validEndDate + ")";
    }
}
