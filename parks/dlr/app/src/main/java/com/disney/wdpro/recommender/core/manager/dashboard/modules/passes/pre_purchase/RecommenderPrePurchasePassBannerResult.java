package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase;

import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerResult;", "", "success", "", "dataModel", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;", "<init>", "(ZLcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;)V", "getSuccess", "()Z", "getDataModel", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPrePurchasePassBannerResult {
    public static final int $stable;

    @Nullable
    private final RecommenderPrePurchasePassBannerDataModel dataModel;
    private final boolean success;

    static {
        int i = CTA.$stable | Text.$stable | ColorUI.$stable;
        int i2 = ImageDefinition.$stable;
        $stable = i | i2 | i2;
    }

    public RecommenderPrePurchasePassBannerResult(boolean z, @Nullable RecommenderPrePurchasePassBannerDataModel recommenderPrePurchasePassBannerDataModel) {
        this.success = z;
        this.dataModel = recommenderPrePurchasePassBannerDataModel;
    }

    public static /* synthetic */ RecommenderPrePurchasePassBannerResult copy$default(RecommenderPrePurchasePassBannerResult recommenderPrePurchasePassBannerResult, boolean z, RecommenderPrePurchasePassBannerDataModel recommenderPrePurchasePassBannerDataModel, int i, Object obj) {
        if ((i & 1) != 0) {
            z = recommenderPrePurchasePassBannerResult.success;
        }
        if ((i & 2) != 0) {
            recommenderPrePurchasePassBannerDataModel = recommenderPrePurchasePassBannerResult.dataModel;
        }
        return recommenderPrePurchasePassBannerResult.copy(z, recommenderPrePurchasePassBannerDataModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderPrePurchasePassBannerDataModel getDataModel() {
        return this.dataModel;
    }

    @NotNull
    public final RecommenderPrePurchasePassBannerResult copy(boolean success, @Nullable RecommenderPrePurchasePassBannerDataModel dataModel) {
        return new RecommenderPrePurchasePassBannerResult(success, dataModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPrePurchasePassBannerResult)) {
            return false;
        }
        RecommenderPrePurchasePassBannerResult recommenderPrePurchasePassBannerResult = (RecommenderPrePurchasePassBannerResult) other;
        return this.success == recommenderPrePurchasePassBannerResult.success && Intrinsics.areEqual(this.dataModel, recommenderPrePurchasePassBannerResult.dataModel);
    }

    @Nullable
    public final RecommenderPrePurchasePassBannerDataModel getDataModel() {
        return this.dataModel;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        RecommenderPrePurchasePassBannerDataModel recommenderPrePurchasePassBannerDataModel = this.dataModel;
        return iHashCode + (recommenderPrePurchasePassBannerDataModel == null ? 0 : recommenderPrePurchasePassBannerDataModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommenderPrePurchasePassBannerResult(success=" + this.success + ", dataModel=" + this.dataModel + ")";
    }
}
