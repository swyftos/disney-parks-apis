package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceFaqRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceInfoRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.DinePlanBalanceUpdatedRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBalanceRecyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "dinePlanBalanceUpdatedRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceUpdatedRecyclerModel;", "dinePlanBalanceInfoRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceInfoRecyclerModel;", "dinePlanBalanceFaqRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceUpdatedRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceInfoRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;)V", "getDinePlanBalanceRecyclerModel", "()Ljava/util/List;", "getDinePlanBalanceUpdatedRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceUpdatedRecyclerModel;", "getDinePlanBalanceInfoRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceInfoRecyclerModel;", "getDinePlanBalanceFaqRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanBalanceRecyclerModelWrapper {
    public static final int $stable = 8;

    @NotNull
    private final DinePlanBalanceFaqRecyclerModel dinePlanBalanceFaqRecyclerModel;

    @NotNull
    private final DinePlanBalanceInfoRecyclerModel dinePlanBalanceInfoRecyclerModel;

    @NotNull
    private final List<DinePlanBalanceRecyclerModel> dinePlanBalanceRecyclerModel;

    @NotNull
    private final DinePlanBalanceUpdatedRecyclerModel dinePlanBalanceUpdatedRecyclerModel;

    public DinePlanBalanceRecyclerModelWrapper(@NotNull List<DinePlanBalanceRecyclerModel> list, @NotNull DinePlanBalanceUpdatedRecyclerModel dinePlanBalanceUpdatedRecyclerModel, @NotNull DinePlanBalanceInfoRecyclerModel dinePlanBalanceInfoRecyclerModel, @NotNull DinePlanBalanceFaqRecyclerModel dinePlanBalanceFaqRecyclerModel) {
        Intrinsics.checkNotNullParameter(list, "dinePlanBalanceRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceUpdatedRecyclerModel, "dinePlanBalanceUpdatedRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceInfoRecyclerModel, "dinePlanBalanceInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceFaqRecyclerModel, "dinePlanBalanceFaqRecyclerModel");
        this.dinePlanBalanceRecyclerModel = list;
        this.dinePlanBalanceUpdatedRecyclerModel = dinePlanBalanceUpdatedRecyclerModel;
        this.dinePlanBalanceInfoRecyclerModel = dinePlanBalanceInfoRecyclerModel;
        this.dinePlanBalanceFaqRecyclerModel = dinePlanBalanceFaqRecyclerModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinePlanBalanceRecyclerModelWrapper copy$default(DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper, List list, DinePlanBalanceUpdatedRecyclerModel dinePlanBalanceUpdatedRecyclerModel, DinePlanBalanceInfoRecyclerModel dinePlanBalanceInfoRecyclerModel, DinePlanBalanceFaqRecyclerModel dinePlanBalanceFaqRecyclerModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceRecyclerModel;
        }
        if ((i & 2) != 0) {
            dinePlanBalanceUpdatedRecyclerModel = dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceUpdatedRecyclerModel;
        }
        if ((i & 4) != 0) {
            dinePlanBalanceInfoRecyclerModel = dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceInfoRecyclerModel;
        }
        if ((i & 8) != 0) {
            dinePlanBalanceFaqRecyclerModel = dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceFaqRecyclerModel;
        }
        return dinePlanBalanceRecyclerModelWrapper.copy(list, dinePlanBalanceUpdatedRecyclerModel, dinePlanBalanceInfoRecyclerModel, dinePlanBalanceFaqRecyclerModel);
    }

    @NotNull
    public final List<DinePlanBalanceRecyclerModel> component1() {
        return this.dinePlanBalanceRecyclerModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DinePlanBalanceUpdatedRecyclerModel getDinePlanBalanceUpdatedRecyclerModel() {
        return this.dinePlanBalanceUpdatedRecyclerModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DinePlanBalanceInfoRecyclerModel getDinePlanBalanceInfoRecyclerModel() {
        return this.dinePlanBalanceInfoRecyclerModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DinePlanBalanceFaqRecyclerModel getDinePlanBalanceFaqRecyclerModel() {
        return this.dinePlanBalanceFaqRecyclerModel;
    }

    @NotNull
    public final DinePlanBalanceRecyclerModelWrapper copy(@NotNull List<DinePlanBalanceRecyclerModel> dinePlanBalanceRecyclerModel, @NotNull DinePlanBalanceUpdatedRecyclerModel dinePlanBalanceUpdatedRecyclerModel, @NotNull DinePlanBalanceInfoRecyclerModel dinePlanBalanceInfoRecyclerModel, @NotNull DinePlanBalanceFaqRecyclerModel dinePlanBalanceFaqRecyclerModel) {
        Intrinsics.checkNotNullParameter(dinePlanBalanceRecyclerModel, "dinePlanBalanceRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceUpdatedRecyclerModel, "dinePlanBalanceUpdatedRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceInfoRecyclerModel, "dinePlanBalanceInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(dinePlanBalanceFaqRecyclerModel, "dinePlanBalanceFaqRecyclerModel");
        return new DinePlanBalanceRecyclerModelWrapper(dinePlanBalanceRecyclerModel, dinePlanBalanceUpdatedRecyclerModel, dinePlanBalanceInfoRecyclerModel, dinePlanBalanceFaqRecyclerModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanBalanceRecyclerModelWrapper)) {
            return false;
        }
        DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper = (DinePlanBalanceRecyclerModelWrapper) other;
        return Intrinsics.areEqual(this.dinePlanBalanceRecyclerModel, dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceRecyclerModel) && Intrinsics.areEqual(this.dinePlanBalanceUpdatedRecyclerModel, dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceUpdatedRecyclerModel) && Intrinsics.areEqual(this.dinePlanBalanceInfoRecyclerModel, dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceInfoRecyclerModel) && Intrinsics.areEqual(this.dinePlanBalanceFaqRecyclerModel, dinePlanBalanceRecyclerModelWrapper.dinePlanBalanceFaqRecyclerModel);
    }

    @NotNull
    public final DinePlanBalanceFaqRecyclerModel getDinePlanBalanceFaqRecyclerModel() {
        return this.dinePlanBalanceFaqRecyclerModel;
    }

    @NotNull
    public final DinePlanBalanceInfoRecyclerModel getDinePlanBalanceInfoRecyclerModel() {
        return this.dinePlanBalanceInfoRecyclerModel;
    }

    @NotNull
    public final List<DinePlanBalanceRecyclerModel> getDinePlanBalanceRecyclerModel() {
        return this.dinePlanBalanceRecyclerModel;
    }

    @NotNull
    public final DinePlanBalanceUpdatedRecyclerModel getDinePlanBalanceUpdatedRecyclerModel() {
        return this.dinePlanBalanceUpdatedRecyclerModel;
    }

    public int hashCode() {
        return (((((this.dinePlanBalanceRecyclerModel.hashCode() * 31) + this.dinePlanBalanceUpdatedRecyclerModel.hashCode()) * 31) + this.dinePlanBalanceInfoRecyclerModel.hashCode()) * 31) + this.dinePlanBalanceFaqRecyclerModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanBalanceRecyclerModelWrapper(dinePlanBalanceRecyclerModel=" + this.dinePlanBalanceRecyclerModel + ", dinePlanBalanceUpdatedRecyclerModel=" + this.dinePlanBalanceUpdatedRecyclerModel + ", dinePlanBalanceInfoRecyclerModel=" + this.dinePlanBalanceInfoRecyclerModel + ", dinePlanBalanceFaqRecyclerModel=" + this.dinePlanBalanceFaqRecyclerModel + ")";
    }
}
