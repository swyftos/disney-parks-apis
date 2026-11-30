package com.disney.hkdluilib.qrcodecard;

import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006'"}, d2 = {"Lcom/disney/hkdluilib/qrcodecard/QRCodeCardDisplayModel;", "", "qrImageUrl", "", "isQrImageUrlError", "", "title", "isTitleVisible", "subtitle", "containerContentDescription", "qrImageContentDescription", "titleContentDescription", "subtitleContentDescription", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQrImageUrl", "()Ljava/lang/String;", "()Z", "getTitle", "getSubtitle", "getContainerContentDescription", "getQrImageContentDescription", "getTitleContentDescription", "getSubtitleContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QRCodeCardDisplayModel {
    public static final int $stable = 0;
    private final String containerContentDescription;
    private final boolean isQrImageUrlError;
    private final boolean isTitleVisible;
    private final String qrImageContentDescription;
    private final String qrImageUrl;
    private final String subtitle;
    private final String subtitleContentDescription;
    private final String title;
    private final String titleContentDescription;

    public QRCodeCardDisplayModel(String str, boolean z, String str2, boolean z2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "qrImageUrl");
        this.qrImageUrl = str;
        this.isQrImageUrlError = z;
        this.title = str2;
        this.isTitleVisible = z2;
        this.subtitle = str3;
        this.containerContentDescription = str4;
        this.qrImageContentDescription = str5;
        this.titleContentDescription = str6;
        this.subtitleContentDescription = str7;
    }

    public static /* synthetic */ QRCodeCardDisplayModel copy$default(QRCodeCardDisplayModel qRCodeCardDisplayModel, String str, boolean z, String str2, boolean z2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qRCodeCardDisplayModel.qrImageUrl;
        }
        if ((i & 2) != 0) {
            z = qRCodeCardDisplayModel.isQrImageUrlError;
        }
        if ((i & 4) != 0) {
            str2 = qRCodeCardDisplayModel.title;
        }
        if ((i & 8) != 0) {
            z2 = qRCodeCardDisplayModel.isTitleVisible;
        }
        if ((i & 16) != 0) {
            str3 = qRCodeCardDisplayModel.subtitle;
        }
        if ((i & 32) != 0) {
            str4 = qRCodeCardDisplayModel.containerContentDescription;
        }
        if ((i & 64) != 0) {
            str5 = qRCodeCardDisplayModel.qrImageContentDescription;
        }
        if ((i & Barcode.ITF) != 0) {
            str6 = qRCodeCardDisplayModel.titleContentDescription;
        }
        if ((i & 256) != 0) {
            str7 = qRCodeCardDisplayModel.subtitleContentDescription;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        String str13 = str2;
        return qRCodeCardDisplayModel.copy(str, z, str13, z2, str12, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQrImageUrl() {
        return this.qrImageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsQrImageUrlError() {
        return this.isQrImageUrlError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsTitleVisible() {
        return this.isTitleVisible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQrImageContentDescription() {
        return this.qrImageContentDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final QRCodeCardDisplayModel copy(String qrImageUrl, boolean isQrImageUrlError, String title, boolean isTitleVisible, String subtitle, String containerContentDescription, String qrImageContentDescription, String titleContentDescription, String subtitleContentDescription) {
        Intrinsics.checkNotNullParameter(qrImageUrl, "qrImageUrl");
        return new QRCodeCardDisplayModel(qrImageUrl, isQrImageUrlError, title, isTitleVisible, subtitle, containerContentDescription, qrImageContentDescription, titleContentDescription, subtitleContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeCardDisplayModel)) {
            return false;
        }
        QRCodeCardDisplayModel qRCodeCardDisplayModel = (QRCodeCardDisplayModel) other;
        return Intrinsics.areEqual(this.qrImageUrl, qRCodeCardDisplayModel.qrImageUrl) && this.isQrImageUrlError == qRCodeCardDisplayModel.isQrImageUrlError && Intrinsics.areEqual(this.title, qRCodeCardDisplayModel.title) && this.isTitleVisible == qRCodeCardDisplayModel.isTitleVisible && Intrinsics.areEqual(this.subtitle, qRCodeCardDisplayModel.subtitle) && Intrinsics.areEqual(this.containerContentDescription, qRCodeCardDisplayModel.containerContentDescription) && Intrinsics.areEqual(this.qrImageContentDescription, qRCodeCardDisplayModel.qrImageContentDescription) && Intrinsics.areEqual(this.titleContentDescription, qRCodeCardDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, qRCodeCardDisplayModel.subtitleContentDescription);
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getQrImageContentDescription() {
        return this.qrImageContentDescription;
    }

    public final String getQrImageUrl() {
        return this.qrImageUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        int iHashCode = ((this.qrImageUrl.hashCode() * 31) + Boolean.hashCode(this.isQrImageUrlError)) * 31;
        String str = this.title;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isTitleVisible)) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.containerContentDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qrImageContentDescription;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.titleContentDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subtitleContentDescription;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isQrImageUrlError() {
        return this.isQrImageUrlError;
    }

    public final boolean isTitleVisible() {
        return this.isTitleVisible;
    }

    public String toString() {
        return "QRCodeCardDisplayModel(qrImageUrl=" + this.qrImageUrl + ", isQrImageUrlError=" + this.isQrImageUrlError + ", title=" + this.title + ", isTitleVisible=" + this.isTitleVisible + ", subtitle=" + this.subtitle + ", containerContentDescription=" + this.containerContentDescription + ", qrImageContentDescription=" + this.qrImageContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ")";
    }

    public /* synthetic */ QRCodeCardDisplayModel(String str, boolean z, String str2, boolean z2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i & 8) != 0 ? false : z2, str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & Barcode.ITF) != 0 ? null : str6, (i & 256) != 0 ? null : str7);
    }
}
