package com.disney.wdpro.ma.detail.cms.dynamicdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;", "", "loadingScreenErrorTitle", "", "loadingScreenErrorMessage", "cancelErrorTitle", "cancelErrorMessage", "detailsErrorTitle", "detailsErrorMessage", "outOfDateErrorTitle", "outOfDateErrorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoadingScreenErrorTitle", "()Ljava/lang/String;", "getLoadingScreenErrorMessage", "getCancelErrorTitle", "getCancelErrorMessage", "getDetailsErrorTitle", "getDetailsErrorMessage", "getOutOfDateErrorTitle", "getOutOfDateErrorMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSErrorBanners {

    @Nullable
    private final String cancelErrorMessage;

    @Nullable
    private final String cancelErrorTitle;

    @Nullable
    private final String detailsErrorMessage;

    @Nullable
    private final String detailsErrorTitle;

    @Nullable
    private final String loadingScreenErrorMessage;

    @Nullable
    private final String loadingScreenErrorTitle;

    @Nullable
    private final String outOfDateErrorMessage;

    @Nullable
    private final String outOfDateErrorTitle;

    public MADetailCMSErrorBanners(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.loadingScreenErrorTitle = str;
        this.loadingScreenErrorMessage = str2;
        this.cancelErrorTitle = str3;
        this.cancelErrorMessage = str4;
        this.detailsErrorTitle = str5;
        this.detailsErrorMessage = str6;
        this.outOfDateErrorTitle = str7;
        this.outOfDateErrorMessage = str8;
    }

    public static /* synthetic */ MADetailCMSErrorBanners copy$default(MADetailCMSErrorBanners mADetailCMSErrorBanners, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mADetailCMSErrorBanners.loadingScreenErrorTitle;
        }
        if ((i & 2) != 0) {
            str2 = mADetailCMSErrorBanners.loadingScreenErrorMessage;
        }
        if ((i & 4) != 0) {
            str3 = mADetailCMSErrorBanners.cancelErrorTitle;
        }
        if ((i & 8) != 0) {
            str4 = mADetailCMSErrorBanners.cancelErrorMessage;
        }
        if ((i & 16) != 0) {
            str5 = mADetailCMSErrorBanners.detailsErrorTitle;
        }
        if ((i & 32) != 0) {
            str6 = mADetailCMSErrorBanners.detailsErrorMessage;
        }
        if ((i & 64) != 0) {
            str7 = mADetailCMSErrorBanners.outOfDateErrorTitle;
        }
        if ((i & 128) != 0) {
            str8 = mADetailCMSErrorBanners.outOfDateErrorMessage;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return mADetailCMSErrorBanners.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoadingScreenErrorTitle() {
        return this.loadingScreenErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoadingScreenErrorMessage() {
        return this.loadingScreenErrorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCancelErrorTitle() {
        return this.cancelErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCancelErrorMessage() {
        return this.cancelErrorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetailsErrorTitle() {
        return this.detailsErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDetailsErrorMessage() {
        return this.detailsErrorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOutOfDateErrorTitle() {
        return this.outOfDateErrorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOutOfDateErrorMessage() {
        return this.outOfDateErrorMessage;
    }

    @NotNull
    public final MADetailCMSErrorBanners copy(@Nullable String loadingScreenErrorTitle, @Nullable String loadingScreenErrorMessage, @Nullable String cancelErrorTitle, @Nullable String cancelErrorMessage, @Nullable String detailsErrorTitle, @Nullable String detailsErrorMessage, @Nullable String outOfDateErrorTitle, @Nullable String outOfDateErrorMessage) {
        return new MADetailCMSErrorBanners(loadingScreenErrorTitle, loadingScreenErrorMessage, cancelErrorTitle, cancelErrorMessage, detailsErrorTitle, detailsErrorMessage, outOfDateErrorTitle, outOfDateErrorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSErrorBanners)) {
            return false;
        }
        MADetailCMSErrorBanners mADetailCMSErrorBanners = (MADetailCMSErrorBanners) other;
        return Intrinsics.areEqual(this.loadingScreenErrorTitle, mADetailCMSErrorBanners.loadingScreenErrorTitle) && Intrinsics.areEqual(this.loadingScreenErrorMessage, mADetailCMSErrorBanners.loadingScreenErrorMessage) && Intrinsics.areEqual(this.cancelErrorTitle, mADetailCMSErrorBanners.cancelErrorTitle) && Intrinsics.areEqual(this.cancelErrorMessage, mADetailCMSErrorBanners.cancelErrorMessage) && Intrinsics.areEqual(this.detailsErrorTitle, mADetailCMSErrorBanners.detailsErrorTitle) && Intrinsics.areEqual(this.detailsErrorMessage, mADetailCMSErrorBanners.detailsErrorMessage) && Intrinsics.areEqual(this.outOfDateErrorTitle, mADetailCMSErrorBanners.outOfDateErrorTitle) && Intrinsics.areEqual(this.outOfDateErrorMessage, mADetailCMSErrorBanners.outOfDateErrorMessage);
    }

    @Nullable
    public final String getCancelErrorMessage() {
        return this.cancelErrorMessage;
    }

    @Nullable
    public final String getCancelErrorTitle() {
        return this.cancelErrorTitle;
    }

    @Nullable
    public final String getDetailsErrorMessage() {
        return this.detailsErrorMessage;
    }

    @Nullable
    public final String getDetailsErrorTitle() {
        return this.detailsErrorTitle;
    }

    @Nullable
    public final String getLoadingScreenErrorMessage() {
        return this.loadingScreenErrorMessage;
    }

    @Nullable
    public final String getLoadingScreenErrorTitle() {
        return this.loadingScreenErrorTitle;
    }

    @Nullable
    public final String getOutOfDateErrorMessage() {
        return this.outOfDateErrorMessage;
    }

    @Nullable
    public final String getOutOfDateErrorTitle() {
        return this.outOfDateErrorTitle;
    }

    public int hashCode() {
        String str = this.loadingScreenErrorTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingScreenErrorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cancelErrorTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cancelErrorMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.detailsErrorTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.detailsErrorMessage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.outOfDateErrorTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.outOfDateErrorMessage;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MADetailCMSErrorBanners(loadingScreenErrorTitle=" + this.loadingScreenErrorTitle + ", loadingScreenErrorMessage=" + this.loadingScreenErrorMessage + ", cancelErrorTitle=" + this.cancelErrorTitle + ", cancelErrorMessage=" + this.cancelErrorMessage + ", detailsErrorTitle=" + this.detailsErrorTitle + ", detailsErrorMessage=" + this.detailsErrorMessage + ", outOfDateErrorTitle=" + this.outOfDateErrorTitle + ", outOfDateErrorMessage=" + this.outOfDateErrorMessage + ")";
    }
}
