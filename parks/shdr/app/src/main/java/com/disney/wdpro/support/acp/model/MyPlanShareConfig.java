package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanShareConfig;", "Ljava/io/Serializable;", "noSharableItemsToast", "", "dialogBeforeShareTitle", "dialogBeforeShareContent", "dialogBeforeShareConfirmTitle", "dialogBeforeShareCancelTitle", "shareMenuTitle", "shareGeneralToast", "maxShareCountToast", "noSharableItemsInHistoryToast", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNoSharableItemsToast", "()Ljava/lang/String;", "getDialogBeforeShareTitle", "getDialogBeforeShareContent", "getDialogBeforeShareConfirmTitle", "getDialogBeforeShareCancelTitle", "getShareMenuTitle", "getShareGeneralToast", "getMaxShareCountToast", "getNoSharableItemsInHistoryToast", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanShareConfig implements Serializable {
    private final String dialogBeforeShareCancelTitle;
    private final String dialogBeforeShareConfirmTitle;
    private final String dialogBeforeShareContent;
    private final String dialogBeforeShareTitle;
    private final String maxShareCountToast;
    private final String noSharableItemsInHistoryToast;
    private final String noSharableItemsToast;
    private final String shareGeneralToast;
    private final String shareMenuTitle;

    public MyPlanShareConfig() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public MyPlanShareConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.noSharableItemsToast = str;
        this.dialogBeforeShareTitle = str2;
        this.dialogBeforeShareContent = str3;
        this.dialogBeforeShareConfirmTitle = str4;
        this.dialogBeforeShareCancelTitle = str5;
        this.shareMenuTitle = str6;
        this.shareGeneralToast = str7;
        this.maxShareCountToast = str8;
        this.noSharableItemsInHistoryToast = str9;
    }

    public /* synthetic */ MyPlanShareConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
    }

    public static /* synthetic */ MyPlanShareConfig copy$default(MyPlanShareConfig myPlanShareConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanShareConfig.noSharableItemsToast;
        }
        if ((i & 2) != 0) {
            str2 = myPlanShareConfig.dialogBeforeShareTitle;
        }
        if ((i & 4) != 0) {
            str3 = myPlanShareConfig.dialogBeforeShareContent;
        }
        if ((i & 8) != 0) {
            str4 = myPlanShareConfig.dialogBeforeShareConfirmTitle;
        }
        if ((i & 16) != 0) {
            str5 = myPlanShareConfig.dialogBeforeShareCancelTitle;
        }
        if ((i & 32) != 0) {
            str6 = myPlanShareConfig.shareMenuTitle;
        }
        if ((i & 64) != 0) {
            str7 = myPlanShareConfig.shareGeneralToast;
        }
        if ((i & 128) != 0) {
            str8 = myPlanShareConfig.maxShareCountToast;
        }
        if ((i & 256) != 0) {
            str9 = myPlanShareConfig.noSharableItemsInHistoryToast;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return myPlanShareConfig.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNoSharableItemsToast() {
        return this.noSharableItemsToast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDialogBeforeShareTitle() {
        return this.dialogBeforeShareTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDialogBeforeShareContent() {
        return this.dialogBeforeShareContent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDialogBeforeShareConfirmTitle() {
        return this.dialogBeforeShareConfirmTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDialogBeforeShareCancelTitle() {
        return this.dialogBeforeShareCancelTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShareMenuTitle() {
        return this.shareMenuTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShareGeneralToast() {
        return this.shareGeneralToast;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaxShareCountToast() {
        return this.maxShareCountToast;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNoSharableItemsInHistoryToast() {
        return this.noSharableItemsInHistoryToast;
    }

    public final MyPlanShareConfig copy(String noSharableItemsToast, String dialogBeforeShareTitle, String dialogBeforeShareContent, String dialogBeforeShareConfirmTitle, String dialogBeforeShareCancelTitle, String shareMenuTitle, String shareGeneralToast, String maxShareCountToast, String noSharableItemsInHistoryToast) {
        return new MyPlanShareConfig(noSharableItemsToast, dialogBeforeShareTitle, dialogBeforeShareContent, dialogBeforeShareConfirmTitle, dialogBeforeShareCancelTitle, shareMenuTitle, shareGeneralToast, maxShareCountToast, noSharableItemsInHistoryToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanShareConfig)) {
            return false;
        }
        MyPlanShareConfig myPlanShareConfig = (MyPlanShareConfig) other;
        return Intrinsics.areEqual(this.noSharableItemsToast, myPlanShareConfig.noSharableItemsToast) && Intrinsics.areEqual(this.dialogBeforeShareTitle, myPlanShareConfig.dialogBeforeShareTitle) && Intrinsics.areEqual(this.dialogBeforeShareContent, myPlanShareConfig.dialogBeforeShareContent) && Intrinsics.areEqual(this.dialogBeforeShareConfirmTitle, myPlanShareConfig.dialogBeforeShareConfirmTitle) && Intrinsics.areEqual(this.dialogBeforeShareCancelTitle, myPlanShareConfig.dialogBeforeShareCancelTitle) && Intrinsics.areEqual(this.shareMenuTitle, myPlanShareConfig.shareMenuTitle) && Intrinsics.areEqual(this.shareGeneralToast, myPlanShareConfig.shareGeneralToast) && Intrinsics.areEqual(this.maxShareCountToast, myPlanShareConfig.maxShareCountToast) && Intrinsics.areEqual(this.noSharableItemsInHistoryToast, myPlanShareConfig.noSharableItemsInHistoryToast);
    }

    public final String getDialogBeforeShareCancelTitle() {
        return this.dialogBeforeShareCancelTitle;
    }

    public final String getDialogBeforeShareConfirmTitle() {
        return this.dialogBeforeShareConfirmTitle;
    }

    public final String getDialogBeforeShareContent() {
        return this.dialogBeforeShareContent;
    }

    public final String getDialogBeforeShareTitle() {
        return this.dialogBeforeShareTitle;
    }

    public final String getMaxShareCountToast() {
        return this.maxShareCountToast;
    }

    public final String getNoSharableItemsInHistoryToast() {
        return this.noSharableItemsInHistoryToast;
    }

    public final String getNoSharableItemsToast() {
        return this.noSharableItemsToast;
    }

    public final String getShareGeneralToast() {
        return this.shareGeneralToast;
    }

    public final String getShareMenuTitle() {
        return this.shareMenuTitle;
    }

    public int hashCode() {
        String str = this.noSharableItemsToast;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dialogBeforeShareTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dialogBeforeShareContent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dialogBeforeShareConfirmTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dialogBeforeShareCancelTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shareMenuTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shareGeneralToast;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.maxShareCountToast;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.noSharableItemsInHistoryToast;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "MyPlanShareConfig(noSharableItemsToast=" + this.noSharableItemsToast + ", dialogBeforeShareTitle=" + this.dialogBeforeShareTitle + ", dialogBeforeShareContent=" + this.dialogBeforeShareContent + ", dialogBeforeShareConfirmTitle=" + this.dialogBeforeShareConfirmTitle + ", dialogBeforeShareCancelTitle=" + this.dialogBeforeShareCancelTitle + ", shareMenuTitle=" + this.shareMenuTitle + ", shareGeneralToast=" + this.shareGeneralToast + ", maxShareCountToast=" + this.maxShareCountToast + ", noSharableItemsInHistoryToast=" + this.noSharableItemsInHistoryToast + ")";
    }
}
