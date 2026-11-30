package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\u001d\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010)\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010,R\u0013\u00103\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b4\u0010\u0011¨\u0006G"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "Ljava/io/Serializable;", "nameLabel", "", "ticketLabel", "qRCodeIsDynamic", "", "qRCodeIconCode", "usable", "unUsableImage", "ticketVid", "availableNumberLabel", "idNoLabel", "ticketQRCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNameLabel", "()Ljava/lang/String;", "getTicketLabel", "getQRCodeIsDynamic", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getQRCodeIconCode", "getUsable", "getUnUsableImage", "getTicketVid", "getAvailableNumberLabel", "getIdNoLabel", "getTicketQRCode", "showRefreshLayout", "getShowRefreshLayout", "()Z", "setShowRefreshLayout", "(Z)V", "currentTime", "", "getCurrentTime", "()Ljava/lang/Long;", "setCurrentTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "qrCodeTagIcon", "getQrCodeTagIcon", "setQrCodeTagIcon", "(Ljava/lang/String;)V", "qrCode", "getQrCode", "setQrCode", "businessId", "getBusinessId", "setBusinessId", "qrCodeVid", "getQrCodeVid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RedeemInfo implements Serializable {
    private final String availableNumberLabel;
    private String businessId;
    private Long currentTime;
    private final String idNoLabel;
    private final String nameLabel;
    private final String qRCodeIconCode;
    private final Boolean qRCodeIsDynamic;
    private String qrCode;
    private String qrCodeTagIcon;
    private boolean showRefreshLayout;
    private final String ticketLabel;
    private final String ticketQRCode;
    private final String ticketVid;
    private final String unUsableImage;
    private final Boolean usable;

    public RedeemInfo() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public RedeemInfo(String str, String str2, Boolean bool, String str3, Boolean bool2, String str4, String str5, String str6, String str7, String str8) {
        this.nameLabel = str;
        this.ticketLabel = str2;
        this.qRCodeIsDynamic = bool;
        this.qRCodeIconCode = str3;
        this.usable = bool2;
        this.unUsableImage = str4;
        this.ticketVid = str5;
        this.availableNumberLabel = str6;
        this.idNoLabel = str7;
        this.ticketQRCode = str8;
    }

    public /* synthetic */ RedeemInfo(String str, String str2, Boolean bool, String str3, Boolean bool2, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8);
    }

    public static /* synthetic */ RedeemInfo copy$default(RedeemInfo redeemInfo, String str, String str2, Boolean bool, String str3, Boolean bool2, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = redeemInfo.nameLabel;
        }
        if ((i & 2) != 0) {
            str2 = redeemInfo.ticketLabel;
        }
        if ((i & 4) != 0) {
            bool = redeemInfo.qRCodeIsDynamic;
        }
        if ((i & 8) != 0) {
            str3 = redeemInfo.qRCodeIconCode;
        }
        if ((i & 16) != 0) {
            bool2 = redeemInfo.usable;
        }
        if ((i & 32) != 0) {
            str4 = redeemInfo.unUsableImage;
        }
        if ((i & 64) != 0) {
            str5 = redeemInfo.ticketVid;
        }
        if ((i & 128) != 0) {
            str6 = redeemInfo.availableNumberLabel;
        }
        if ((i & 256) != 0) {
            str7 = redeemInfo.idNoLabel;
        }
        if ((i & 512) != 0) {
            str8 = redeemInfo.ticketQRCode;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        Boolean bool3 = bool2;
        String str13 = str4;
        return redeemInfo.copy(str, str2, bool, str3, bool3, str13, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNameLabel() {
        return this.nameLabel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTicketQRCode() {
        return this.ticketQRCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTicketLabel() {
        return this.ticketLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getQRCodeIsDynamic() {
        return this.qRCodeIsDynamic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQRCodeIconCode() {
        return this.qRCodeIconCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getUsable() {
        return this.usable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUnUsableImage() {
        return this.unUsableImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTicketVid() {
        return this.ticketVid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvailableNumberLabel() {
        return this.availableNumberLabel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIdNoLabel() {
        return this.idNoLabel;
    }

    public final RedeemInfo copy(String nameLabel, String ticketLabel, Boolean qRCodeIsDynamic, String qRCodeIconCode, Boolean usable, String unUsableImage, String ticketVid, String availableNumberLabel, String idNoLabel, String ticketQRCode) {
        return new RedeemInfo(nameLabel, ticketLabel, qRCodeIsDynamic, qRCodeIconCode, usable, unUsableImage, ticketVid, availableNumberLabel, idNoLabel, ticketQRCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemInfo)) {
            return false;
        }
        RedeemInfo redeemInfo = (RedeemInfo) other;
        return Intrinsics.areEqual(this.nameLabel, redeemInfo.nameLabel) && Intrinsics.areEqual(this.ticketLabel, redeemInfo.ticketLabel) && Intrinsics.areEqual(this.qRCodeIsDynamic, redeemInfo.qRCodeIsDynamic) && Intrinsics.areEqual(this.qRCodeIconCode, redeemInfo.qRCodeIconCode) && Intrinsics.areEqual(this.usable, redeemInfo.usable) && Intrinsics.areEqual(this.unUsableImage, redeemInfo.unUsableImage) && Intrinsics.areEqual(this.ticketVid, redeemInfo.ticketVid) && Intrinsics.areEqual(this.availableNumberLabel, redeemInfo.availableNumberLabel) && Intrinsics.areEqual(this.idNoLabel, redeemInfo.idNoLabel) && Intrinsics.areEqual(this.ticketQRCode, redeemInfo.ticketQRCode);
    }

    public final String getAvailableNumberLabel() {
        return this.availableNumberLabel;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final Long getCurrentTime() {
        return this.currentTime;
    }

    public final String getIdNoLabel() {
        return this.idNoLabel;
    }

    public final String getNameLabel() {
        return this.nameLabel;
    }

    public final String getQRCodeIconCode() {
        return this.qRCodeIconCode;
    }

    public final Boolean getQRCodeIsDynamic() {
        return this.qRCodeIsDynamic;
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public final String getQrCodeTagIcon() {
        return this.qrCodeTagIcon;
    }

    public final String getQrCodeVid() {
        String str = this.ticketQRCode;
        return (str == null || str.length() == 0) ? this.ticketVid : this.ticketQRCode;
    }

    public final boolean getShowRefreshLayout() {
        return this.showRefreshLayout;
    }

    public final String getTicketLabel() {
        return this.ticketLabel;
    }

    public final String getTicketQRCode() {
        return this.ticketQRCode;
    }

    public final String getTicketVid() {
        return this.ticketVid;
    }

    public final String getUnUsableImage() {
        return this.unUsableImage;
    }

    public final Boolean getUsable() {
        return this.usable;
    }

    public int hashCode() {
        String str = this.nameLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ticketLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.qRCodeIsDynamic;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.qRCodeIconCode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.usable;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.unUsableImage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ticketVid;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.availableNumberLabel;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.idNoLabel;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ticketQRCode;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setCurrentTime(Long l) {
        this.currentTime = l;
    }

    public final void setQrCode(String str) {
        this.qrCode = str;
    }

    public final void setQrCodeTagIcon(String str) {
        this.qrCodeTagIcon = str;
    }

    public final void setShowRefreshLayout(boolean z) {
        this.showRefreshLayout = z;
    }

    public String toString() {
        return "RedeemInfo(nameLabel=" + this.nameLabel + ", ticketLabel=" + this.ticketLabel + ", qRCodeIsDynamic=" + this.qRCodeIsDynamic + ", qRCodeIconCode=" + this.qRCodeIconCode + ", usable=" + this.usable + ", unUsableImage=" + this.unUsableImage + ", ticketVid=" + this.ticketVid + ", availableNumberLabel=" + this.availableNumberLabel + ", idNoLabel=" + this.idNoLabel + ", ticketQRCode=" + this.ticketQRCode + ")";
    }
}
