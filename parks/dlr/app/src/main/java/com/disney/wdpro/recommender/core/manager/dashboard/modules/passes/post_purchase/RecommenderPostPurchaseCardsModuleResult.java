package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleResult;", "", "success", "", "dataModel", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "<init>", "(ZLcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;)V", "getSuccess", "()Z", "getDataModel", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPostPurchaseCardsModuleResult {
    public static final int $stable = 8;

    @Nullable
    private final RecommenderPostPurchasePassesContainerModule dataModel;
    private final boolean success;

    public RecommenderPostPurchaseCardsModuleResult(boolean z, @Nullable RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule) {
        this.success = z;
        this.dataModel = recommenderPostPurchasePassesContainerModule;
    }

    public static /* synthetic */ RecommenderPostPurchaseCardsModuleResult copy$default(RecommenderPostPurchaseCardsModuleResult recommenderPostPurchaseCardsModuleResult, boolean z, RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule, int i, Object obj) {
        if ((i & 1) != 0) {
            z = recommenderPostPurchaseCardsModuleResult.success;
        }
        if ((i & 2) != 0) {
            recommenderPostPurchasePassesContainerModule = recommenderPostPurchaseCardsModuleResult.dataModel;
        }
        return recommenderPostPurchaseCardsModuleResult.copy(z, recommenderPostPurchasePassesContainerModule);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderPostPurchasePassesContainerModule getDataModel() {
        return this.dataModel;
    }

    @NotNull
    public final RecommenderPostPurchaseCardsModuleResult copy(boolean success, @Nullable RecommenderPostPurchasePassesContainerModule dataModel) {
        return new RecommenderPostPurchaseCardsModuleResult(success, dataModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPostPurchaseCardsModuleResult)) {
            return false;
        }
        RecommenderPostPurchaseCardsModuleResult recommenderPostPurchaseCardsModuleResult = (RecommenderPostPurchaseCardsModuleResult) other;
        return this.success == recommenderPostPurchaseCardsModuleResult.success && Intrinsics.areEqual(this.dataModel, recommenderPostPurchaseCardsModuleResult.dataModel);
    }

    @Nullable
    public final RecommenderPostPurchasePassesContainerModule getDataModel() {
        return this.dataModel;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule = this.dataModel;
        return iHashCode + (recommenderPostPurchasePassesContainerModule == null ? 0 : recommenderPostPurchasePassesContainerModule.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommenderPostPurchaseCardsModuleResult(success=" + this.success + ", dataModel=" + this.dataModel + ")";
    }
}
