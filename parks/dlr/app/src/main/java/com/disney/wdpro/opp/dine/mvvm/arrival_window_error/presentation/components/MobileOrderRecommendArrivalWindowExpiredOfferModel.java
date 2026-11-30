package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subTitle", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getPrimaryButtonText", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderRecommendArrivalWindowExpiredOfferModel {
    public static final int $stable = 0;

    @NotNull
    private final String primaryButtonText;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    public MobileOrderRecommendArrivalWindowExpiredOfferModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subTitle");
        Intrinsics.checkNotNullParameter(str3, "primaryButtonText");
        this.title = str;
        this.subTitle = str2;
        this.primaryButtonText = str3;
    }

    public static /* synthetic */ MobileOrderRecommendArrivalWindowExpiredOfferModel copy$default(MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderRecommendArrivalWindowExpiredOfferModel.title;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderRecommendArrivalWindowExpiredOfferModel.subTitle;
        }
        if ((i & 4) != 0) {
            str3 = mobileOrderRecommendArrivalWindowExpiredOfferModel.primaryButtonText;
        }
        return mobileOrderRecommendArrivalWindowExpiredOfferModel.copy(str, str2, str3);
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
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    public final MobileOrderRecommendArrivalWindowExpiredOfferModel copy(@NotNull String title, @NotNull String subTitle, @NotNull String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new MobileOrderRecommendArrivalWindowExpiredOfferModel(title, subTitle, primaryButtonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderRecommendArrivalWindowExpiredOfferModel)) {
            return false;
        }
        MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel = (MobileOrderRecommendArrivalWindowExpiredOfferModel) other;
        return Intrinsics.areEqual(this.title, mobileOrderRecommendArrivalWindowExpiredOfferModel.title) && Intrinsics.areEqual(this.subTitle, mobileOrderRecommendArrivalWindowExpiredOfferModel.subTitle) && Intrinsics.areEqual(this.primaryButtonText, mobileOrderRecommendArrivalWindowExpiredOfferModel.primaryButtonText);
    }

    @NotNull
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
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
        return (((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.primaryButtonText.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderRecommendArrivalWindowExpiredOfferModel(title=" + this.title + ", subTitle=" + this.subTitle + ", primaryButtonText=" + this.primaryButtonText + ")";
    }
}
