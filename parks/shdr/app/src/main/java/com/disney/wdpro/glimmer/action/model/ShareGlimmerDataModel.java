package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/ShareGlimmerDataModel;", "", "shareType", "", "entranceType", "starName", "profileName", "cardName", "cardImage", "cardType", "brightStarCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getShareType", "()Ljava/lang/String;", "getEntranceType", "getStarName", "getProfileName", "getCardName", "getCardImage", "getCardType", "getBrightStarCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareGlimmerDataModel {
    private final int brightStarCount;
    private final String cardImage;
    private final String cardName;
    private final String cardType;
    private final String entranceType;
    private final String profileName;
    private final String shareType;
    private final String starName;

    public ShareGlimmerDataModel(String shareType, String entranceType, String starName, String profileName, String cardName, String cardImage, String cardType, int i) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(starName, "starName");
        Intrinsics.checkNotNullParameter(profileName, "profileName");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(cardImage, "cardImage");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.shareType = shareType;
        this.entranceType = entranceType;
        this.starName = starName;
        this.profileName = profileName;
        this.cardName = cardName;
        this.cardImage = cardImage;
        this.cardType = cardType;
        this.brightStarCount = i;
    }

    public static /* synthetic */ ShareGlimmerDataModel copy$default(ShareGlimmerDataModel shareGlimmerDataModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shareGlimmerDataModel.shareType;
        }
        if ((i2 & 2) != 0) {
            str2 = shareGlimmerDataModel.entranceType;
        }
        if ((i2 & 4) != 0) {
            str3 = shareGlimmerDataModel.starName;
        }
        if ((i2 & 8) != 0) {
            str4 = shareGlimmerDataModel.profileName;
        }
        if ((i2 & 16) != 0) {
            str5 = shareGlimmerDataModel.cardName;
        }
        if ((i2 & 32) != 0) {
            str6 = shareGlimmerDataModel.cardImage;
        }
        if ((i2 & 64) != 0) {
            str7 = shareGlimmerDataModel.cardType;
        }
        if ((i2 & 128) != 0) {
            i = shareGlimmerDataModel.brightStarCount;
        }
        String str8 = str7;
        int i3 = i;
        String str9 = str5;
        String str10 = str6;
        return shareGlimmerDataModel.copy(str, str2, str3, str4, str9, str10, str8, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShareType() {
        return this.shareType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntranceType() {
        return this.entranceType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStarName() {
        return this.starName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProfileName() {
        return this.profileName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardImage() {
        return this.cardImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBrightStarCount() {
        return this.brightStarCount;
    }

    public final ShareGlimmerDataModel copy(String shareType, String entranceType, String starName, String profileName, String cardName, String cardImage, String cardType, int brightStarCount) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(starName, "starName");
        Intrinsics.checkNotNullParameter(profileName, "profileName");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(cardImage, "cardImage");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new ShareGlimmerDataModel(shareType, entranceType, starName, profileName, cardName, cardImage, cardType, brightStarCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareGlimmerDataModel)) {
            return false;
        }
        ShareGlimmerDataModel shareGlimmerDataModel = (ShareGlimmerDataModel) other;
        return Intrinsics.areEqual(this.shareType, shareGlimmerDataModel.shareType) && Intrinsics.areEqual(this.entranceType, shareGlimmerDataModel.entranceType) && Intrinsics.areEqual(this.starName, shareGlimmerDataModel.starName) && Intrinsics.areEqual(this.profileName, shareGlimmerDataModel.profileName) && Intrinsics.areEqual(this.cardName, shareGlimmerDataModel.cardName) && Intrinsics.areEqual(this.cardImage, shareGlimmerDataModel.cardImage) && Intrinsics.areEqual(this.cardType, shareGlimmerDataModel.cardType) && this.brightStarCount == shareGlimmerDataModel.brightStarCount;
    }

    public final int getBrightStarCount() {
        return this.brightStarCount;
    }

    public final String getCardImage() {
        return this.cardImage;
    }

    public final String getCardName() {
        return this.cardName;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getEntranceType() {
        return this.entranceType;
    }

    public final String getProfileName() {
        return this.profileName;
    }

    public final String getShareType() {
        return this.shareType;
    }

    public final String getStarName() {
        return this.starName;
    }

    public int hashCode() {
        return (((((((((((((this.shareType.hashCode() * 31) + this.entranceType.hashCode()) * 31) + this.starName.hashCode()) * 31) + this.profileName.hashCode()) * 31) + this.cardName.hashCode()) * 31) + this.cardImage.hashCode()) * 31) + this.cardType.hashCode()) * 31) + Integer.hashCode(this.brightStarCount);
    }

    public String toString() {
        return "ShareGlimmerDataModel(shareType=" + this.shareType + ", entranceType=" + this.entranceType + ", starName=" + this.starName + ", profileName=" + this.profileName + ", cardName=" + this.cardName + ", cardImage=" + this.cardImage + ", cardType=" + this.cardType + ", brightStarCount=" + this.brightStarCount + ")";
    }
}
