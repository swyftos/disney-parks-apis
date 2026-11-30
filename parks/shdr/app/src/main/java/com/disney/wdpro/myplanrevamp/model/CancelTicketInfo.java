package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\"\u001a\u00020\tHÆ\u0003Jl\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "Ljava/io/Serializable;", "ticketVid", "", "entitlementId", "displayName", "ticketCategoryName", "imageUrl", "ticketIsPass", "", "entrancePhotoVisible", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)V", "getTicketVid", "()Ljava/lang/String;", "getEntitlementId", "getDisplayName", "getTicketCategoryName", "getImageUrl", "getTicketIsPass", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEntrancePhotoVisible", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancelTicketInfo implements Serializable {
    private final String displayName;
    private final String entitlementId;
    private final Boolean entrancePhotoVisible;
    private final String imageUrl;
    private boolean isSelected;
    private final String ticketCategoryName;
    private final Boolean ticketIsPass;
    private final String ticketVid;

    public CancelTicketInfo() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }

    public CancelTicketInfo(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, boolean z) {
        this.ticketVid = str;
        this.entitlementId = str2;
        this.displayName = str3;
        this.ticketCategoryName = str4;
        this.imageUrl = str5;
        this.ticketIsPass = bool;
        this.entrancePhotoVisible = bool2;
        this.isSelected = z;
    }

    public /* synthetic */ CancelTicketInfo(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? Boolean.FALSE : bool, (i & 64) != 0 ? Boolean.FALSE : bool2, (i & 128) != 0 ? true : z);
    }

    public static /* synthetic */ CancelTicketInfo copy$default(CancelTicketInfo cancelTicketInfo, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cancelTicketInfo.ticketVid;
        }
        if ((i & 2) != 0) {
            str2 = cancelTicketInfo.entitlementId;
        }
        if ((i & 4) != 0) {
            str3 = cancelTicketInfo.displayName;
        }
        if ((i & 8) != 0) {
            str4 = cancelTicketInfo.ticketCategoryName;
        }
        if ((i & 16) != 0) {
            str5 = cancelTicketInfo.imageUrl;
        }
        if ((i & 32) != 0) {
            bool = cancelTicketInfo.ticketIsPass;
        }
        if ((i & 64) != 0) {
            bool2 = cancelTicketInfo.entrancePhotoVisible;
        }
        if ((i & 128) != 0) {
            z = cancelTicketInfo.isSelected;
        }
        Boolean bool3 = bool2;
        boolean z2 = z;
        String str6 = str5;
        Boolean bool4 = bool;
        return cancelTicketInfo.copy(str, str2, str3, str4, str6, bool4, bool3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTicketVid() {
        return this.ticketVid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTicketCategoryName() {
        return this.ticketCategoryName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getTicketIsPass() {
        return this.ticketIsPass;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getEntrancePhotoVisible() {
        return this.entrancePhotoVisible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final CancelTicketInfo copy(String ticketVid, String entitlementId, String displayName, String ticketCategoryName, String imageUrl, Boolean ticketIsPass, Boolean entrancePhotoVisible, boolean isSelected) {
        return new CancelTicketInfo(ticketVid, entitlementId, displayName, ticketCategoryName, imageUrl, ticketIsPass, entrancePhotoVisible, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelTicketInfo)) {
            return false;
        }
        CancelTicketInfo cancelTicketInfo = (CancelTicketInfo) other;
        return Intrinsics.areEqual(this.ticketVid, cancelTicketInfo.ticketVid) && Intrinsics.areEqual(this.entitlementId, cancelTicketInfo.entitlementId) && Intrinsics.areEqual(this.displayName, cancelTicketInfo.displayName) && Intrinsics.areEqual(this.ticketCategoryName, cancelTicketInfo.ticketCategoryName) && Intrinsics.areEqual(this.imageUrl, cancelTicketInfo.imageUrl) && Intrinsics.areEqual(this.ticketIsPass, cancelTicketInfo.ticketIsPass) && Intrinsics.areEqual(this.entrancePhotoVisible, cancelTicketInfo.entrancePhotoVisible) && this.isSelected == cancelTicketInfo.isSelected;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public final Boolean getEntrancePhotoVisible() {
        return this.entrancePhotoVisible;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getTicketCategoryName() {
        return this.ticketCategoryName;
    }

    public final Boolean getTicketIsPass() {
        return this.ticketIsPass;
    }

    public final String getTicketVid() {
        return this.ticketVid;
    }

    public int hashCode() {
        String str = this.ticketVid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entitlementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ticketCategoryName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.ticketIsPass;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.entrancePhotoVisible;
        return ((iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "CancelTicketInfo(ticketVid=" + this.ticketVid + ", entitlementId=" + this.entitlementId + ", displayName=" + this.displayName + ", ticketCategoryName=" + this.ticketCategoryName + ", imageUrl=" + this.imageUrl + ", ticketIsPass=" + this.ticketIsPass + ", entrancePhotoVisible=" + this.entrancePhotoVisible + ", isSelected=" + this.isSelected + ")";
    }
}
