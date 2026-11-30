package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subTitle", "newOffer", "footerTitle", "primaryButtonText", "secondaryButtonText", "footerDelayAnimation", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getNewOffer", "getFooterTitle", "getPrimaryButtonText", "getSecondaryButtonText", "getFooterDelayAnimation", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderRecommendArrivalWindowNewOfferModel {
    public static final int $stable = 0;
    private final long footerDelayAnimation;

    @NotNull
    private final String footerTitle;

    @NotNull
    private final String newOffer;

    @NotNull
    private final String primaryButtonText;

    @NotNull
    private final String secondaryButtonText;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    public MobileOrderRecommendArrivalWindowNewOfferModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, long j) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subTitle");
        Intrinsics.checkNotNullParameter(str3, "newOffer");
        Intrinsics.checkNotNullParameter(str4, "footerTitle");
        Intrinsics.checkNotNullParameter(str5, "primaryButtonText");
        Intrinsics.checkNotNullParameter(str6, "secondaryButtonText");
        this.title = str;
        this.subTitle = str2;
        this.newOffer = str3;
        this.footerTitle = str4;
        this.primaryButtonText = str5;
        this.secondaryButtonText = str6;
        this.footerDelayAnimation = j;
    }

    public static /* synthetic */ MobileOrderRecommendArrivalWindowNewOfferModel copy$default(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, String str, String str2, String str3, String str4, String str5, String str6, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderRecommendArrivalWindowNewOfferModel.title;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderRecommendArrivalWindowNewOfferModel.subTitle;
        }
        if ((i & 4) != 0) {
            str3 = mobileOrderRecommendArrivalWindowNewOfferModel.newOffer;
        }
        if ((i & 8) != 0) {
            str4 = mobileOrderRecommendArrivalWindowNewOfferModel.footerTitle;
        }
        if ((i & 16) != 0) {
            str5 = mobileOrderRecommendArrivalWindowNewOfferModel.primaryButtonText;
        }
        if ((i & 32) != 0) {
            str6 = mobileOrderRecommendArrivalWindowNewOfferModel.secondaryButtonText;
        }
        if ((i & 64) != 0) {
            j = mobileOrderRecommendArrivalWindowNewOfferModel.footerDelayAnimation;
        }
        long j2 = j;
        String str7 = str5;
        String str8 = str6;
        return mobileOrderRecommendArrivalWindowNewOfferModel.copy(str, str2, str3, str4, str7, str8, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNewOffer() {
        return this.newOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFooterTitle() {
        return this.footerTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getFooterDelayAnimation() {
        return this.footerDelayAnimation;
    }

    @NotNull
    public final MobileOrderRecommendArrivalWindowNewOfferModel copy(@NotNull String title, @NotNull String subTitle, @NotNull String newOffer, @NotNull String footerTitle, @NotNull String primaryButtonText, @NotNull String secondaryButtonText, long footerDelayAnimation) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(newOffer, "newOffer");
        Intrinsics.checkNotNullParameter(footerTitle, "footerTitle");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        return new MobileOrderRecommendArrivalWindowNewOfferModel(title, subTitle, newOffer, footerTitle, primaryButtonText, secondaryButtonText, footerDelayAnimation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderRecommendArrivalWindowNewOfferModel)) {
            return false;
        }
        MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = (MobileOrderRecommendArrivalWindowNewOfferModel) other;
        return Intrinsics.areEqual(this.title, mobileOrderRecommendArrivalWindowNewOfferModel.title) && Intrinsics.areEqual(this.subTitle, mobileOrderRecommendArrivalWindowNewOfferModel.subTitle) && Intrinsics.areEqual(this.newOffer, mobileOrderRecommendArrivalWindowNewOfferModel.newOffer) && Intrinsics.areEqual(this.footerTitle, mobileOrderRecommendArrivalWindowNewOfferModel.footerTitle) && Intrinsics.areEqual(this.primaryButtonText, mobileOrderRecommendArrivalWindowNewOfferModel.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, mobileOrderRecommendArrivalWindowNewOfferModel.secondaryButtonText) && this.footerDelayAnimation == mobileOrderRecommendArrivalWindowNewOfferModel.footerDelayAnimation;
    }

    public final long getFooterDelayAnimation() {
        return this.footerDelayAnimation;
    }

    @NotNull
    public final String getFooterTitle() {
        return this.footerTitle;
    }

    @NotNull
    public final String getNewOffer() {
        return this.newOffer;
    }

    @NotNull
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.newOffer.hashCode()) * 31) + this.footerTitle.hashCode()) * 31) + this.primaryButtonText.hashCode()) * 31) + this.secondaryButtonText.hashCode()) * 31) + Long.hashCode(this.footerDelayAnimation);
    }

    @NotNull
    public String toString() {
        return "MobileOrderRecommendArrivalWindowNewOfferModel(title=" + this.title + ", subTitle=" + this.subTitle + ", newOffer=" + this.newOffer + ", footerTitle=" + this.footerTitle + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + ", footerDelayAnimation=" + this.footerDelayAnimation + ")";
    }
}
