package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "locationDetailCardModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "arrivalWindowsModel", "<init>", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;)V", "component1", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "component2", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "copy", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "getLocationDetailCardModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "getArrivalWindowsModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderLocationCardModel {
    public static final int $stable = com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable;

    @NotNull
    private final com.disney.wdpro.fnb.commons.compose.ui.components.location.z arrivalWindowsModel;

    @NotNull
    private final com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 locationDetailCardModel;

    public MobileOrderLocationCardModel(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var, @NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.z zVar) {
        Intrinsics.checkNotNullParameter(k0Var, "locationDetailCardModel");
        Intrinsics.checkNotNullParameter(zVar, "arrivalWindowsModel");
        this.locationDetailCardModel = k0Var;
        this.arrivalWindowsModel = zVar;
    }

    public static /* synthetic */ MobileOrderLocationCardModel copy$default(MobileOrderLocationCardModel mobileOrderLocationCardModel, com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var, com.disney.wdpro.fnb.commons.compose.ui.components.location.z zVar, int i, Object obj) {
        if ((i & 1) != 0) {
            k0Var = mobileOrderLocationCardModel.locationDetailCardModel;
        }
        if ((i & 2) != 0) {
            zVar = mobileOrderLocationCardModel.arrivalWindowsModel;
        }
        return mobileOrderLocationCardModel.copy(k0Var, zVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 getLocationDetailCardModel() {
        return this.locationDetailCardModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final com.disney.wdpro.fnb.commons.compose.ui.components.location.z getArrivalWindowsModel() {
        return this.arrivalWindowsModel;
    }

    @NotNull
    public final MobileOrderLocationCardModel copy(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 locationDetailCardModel, @NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.z arrivalWindowsModel) {
        Intrinsics.checkNotNullParameter(locationDetailCardModel, "locationDetailCardModel");
        Intrinsics.checkNotNullParameter(arrivalWindowsModel, "arrivalWindowsModel");
        return new MobileOrderLocationCardModel(locationDetailCardModel, arrivalWindowsModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderLocationCardModel)) {
            return false;
        }
        MobileOrderLocationCardModel mobileOrderLocationCardModel = (MobileOrderLocationCardModel) other;
        return Intrinsics.areEqual(this.locationDetailCardModel, mobileOrderLocationCardModel.locationDetailCardModel) && Intrinsics.areEqual(this.arrivalWindowsModel, mobileOrderLocationCardModel.arrivalWindowsModel);
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.compose.ui.components.location.z getArrivalWindowsModel() {
        return this.arrivalWindowsModel;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 getLocationDetailCardModel() {
        return this.locationDetailCardModel;
    }

    public int hashCode() {
        return (this.locationDetailCardModel.hashCode() * 31) + this.arrivalWindowsModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderLocationCardModel(locationDetailCardModel=" + this.locationDetailCardModel + ", arrivalWindowsModel=" + this.arrivalWindowsModel + ")";
    }
}
