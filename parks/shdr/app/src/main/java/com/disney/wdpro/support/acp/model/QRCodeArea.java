package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/QRCodeArea;", "Ljava/io/Serializable;", "backgroundColor", "", "membersIcon", "qrCodeIcon", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundColor", "()Ljava/lang/String;", "getMembersIcon", "getQrCodeIcon", "getTextColor", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QRCodeArea implements Serializable {
    private final String backgroundColor;
    private final String membersIcon;
    private final String qrCodeIcon;
    private final String textColor;

    public QRCodeArea() {
        this(null, null, null, null, 15, null);
    }

    public QRCodeArea(String str, String str2, String str3, String str4) {
        this.backgroundColor = str;
        this.membersIcon = str2;
        this.qrCodeIcon = str3;
        this.textColor = str4;
    }

    public /* synthetic */ QRCodeArea(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ QRCodeArea copy$default(QRCodeArea qRCodeArea, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qRCodeArea.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = qRCodeArea.membersIcon;
        }
        if ((i & 4) != 0) {
            str3 = qRCodeArea.qrCodeIcon;
        }
        if ((i & 8) != 0) {
            str4 = qRCodeArea.textColor;
        }
        return qRCodeArea.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMembersIcon() {
        return this.membersIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQrCodeIcon() {
        return this.qrCodeIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final QRCodeArea copy(String backgroundColor, String membersIcon, String qrCodeIcon, String textColor) {
        return new QRCodeArea(backgroundColor, membersIcon, qrCodeIcon, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeArea)) {
            return false;
        }
        QRCodeArea qRCodeArea = (QRCodeArea) other;
        return Intrinsics.areEqual(this.backgroundColor, qRCodeArea.backgroundColor) && Intrinsics.areEqual(this.membersIcon, qRCodeArea.membersIcon) && Intrinsics.areEqual(this.qrCodeIcon, qRCodeArea.qrCodeIcon) && Intrinsics.areEqual(this.textColor, qRCodeArea.textColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getMembersIcon() {
        return this.membersIcon;
    }

    public final String getQrCodeIcon() {
        return this.qrCodeIcon;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.membersIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qrCodeIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "QRCodeArea(backgroundColor=" + this.backgroundColor + ", membersIcon=" + this.membersIcon + ", qrCodeIcon=" + this.qrCodeIcon + ", textColor=" + this.textColor + ")";
    }
}
