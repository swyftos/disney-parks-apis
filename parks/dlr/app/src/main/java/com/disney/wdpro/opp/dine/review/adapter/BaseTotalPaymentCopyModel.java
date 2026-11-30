package com.disney.wdpro.opp.dine.review.adapter;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentCopyModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "totalPayment", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "totalPaymentDue", "doubleCouponDisclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTotalPayment", "()Ljava/lang/String;", "getTotalPaymentDue", "getDoubleCouponDisclaimer", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BaseTotalPaymentCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String doubleCouponDisclaimer;

    @NotNull
    private final String totalPayment;

    @NotNull
    private final String totalPaymentDue;

    public BaseTotalPaymentCopyModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "totalPayment");
        Intrinsics.checkNotNullParameter(str2, "totalPaymentDue");
        Intrinsics.checkNotNullParameter(str3, "doubleCouponDisclaimer");
        this.totalPayment = str;
        this.totalPaymentDue = str2;
        this.doubleCouponDisclaimer = str3;
    }

    public static /* synthetic */ BaseTotalPaymentCopyModel copy$default(BaseTotalPaymentCopyModel baseTotalPaymentCopyModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = baseTotalPaymentCopyModel.totalPayment;
        }
        if ((i & 2) != 0) {
            str2 = baseTotalPaymentCopyModel.totalPaymentDue;
        }
        if ((i & 4) != 0) {
            str3 = baseTotalPaymentCopyModel.doubleCouponDisclaimer;
        }
        return baseTotalPaymentCopyModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalPayment() {
        return this.totalPayment;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalPaymentDue() {
        return this.totalPaymentDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDoubleCouponDisclaimer() {
        return this.doubleCouponDisclaimer;
    }

    @NotNull
    public final BaseTotalPaymentCopyModel copy(@NotNull String totalPayment, @NotNull String totalPaymentDue, @NotNull String doubleCouponDisclaimer) {
        Intrinsics.checkNotNullParameter(totalPayment, "totalPayment");
        Intrinsics.checkNotNullParameter(totalPaymentDue, "totalPaymentDue");
        Intrinsics.checkNotNullParameter(doubleCouponDisclaimer, "doubleCouponDisclaimer");
        return new BaseTotalPaymentCopyModel(totalPayment, totalPaymentDue, doubleCouponDisclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseTotalPaymentCopyModel)) {
            return false;
        }
        BaseTotalPaymentCopyModel baseTotalPaymentCopyModel = (BaseTotalPaymentCopyModel) other;
        return Intrinsics.areEqual(this.totalPayment, baseTotalPaymentCopyModel.totalPayment) && Intrinsics.areEqual(this.totalPaymentDue, baseTotalPaymentCopyModel.totalPaymentDue) && Intrinsics.areEqual(this.doubleCouponDisclaimer, baseTotalPaymentCopyModel.doubleCouponDisclaimer);
    }

    @NotNull
    public final String getDoubleCouponDisclaimer() {
        return this.doubleCouponDisclaimer;
    }

    @NotNull
    public final String getTotalPayment() {
        return this.totalPayment;
    }

    @NotNull
    public final String getTotalPaymentDue() {
        return this.totalPaymentDue;
    }

    public int hashCode() {
        return (((this.totalPayment.hashCode() * 31) + this.totalPaymentDue.hashCode()) * 31) + this.doubleCouponDisclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseTotalPaymentCopyModel(totalPayment=" + this.totalPayment + ", totalPaymentDue=" + this.totalPaymentDue + ", doubleCouponDisclaimer=" + this.doubleCouponDisclaimer + ")";
    }
}
