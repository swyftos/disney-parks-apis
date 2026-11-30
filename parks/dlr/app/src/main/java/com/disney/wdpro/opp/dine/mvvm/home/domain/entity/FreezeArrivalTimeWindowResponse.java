package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.e;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\u0007\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\b\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "successfulResponseModel", "Lrp/e;", "errorScreenModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isNowTimeBrickSelected", "isMaxOrderBookingError", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;Lrp/e;ZZ)V", "component1", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "component2", "()Lrp/e;", "component3", "()Z", "component4", "copy", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;Lrp/e;ZZ)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "getSuccessfulResponseModel", "Lrp/e;", "getErrorScreenModel", "Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FreezeArrivalTimeWindowResponse {
    public static final int $stable = 8;

    @Nullable
    private final e errorScreenModel;
    private final boolean isMaxOrderBookingError;
    private final boolean isNowTimeBrickSelected;

    @Nullable
    private final FreezeArrivalWindowResponseModel successfulResponseModel;

    public FreezeArrivalTimeWindowResponse(@Nullable FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, @Nullable e eVar, boolean z, boolean z2) {
        this.successfulResponseModel = freezeArrivalWindowResponseModel;
        this.errorScreenModel = eVar;
        this.isNowTimeBrickSelected = z;
        this.isMaxOrderBookingError = z2;
    }

    public static /* synthetic */ FreezeArrivalTimeWindowResponse copy$default(FreezeArrivalTimeWindowResponse freezeArrivalTimeWindowResponse, FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, e eVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            freezeArrivalWindowResponseModel = freezeArrivalTimeWindowResponse.successfulResponseModel;
        }
        if ((i & 2) != 0) {
            eVar = freezeArrivalTimeWindowResponse.errorScreenModel;
        }
        if ((i & 4) != 0) {
            z = freezeArrivalTimeWindowResponse.isNowTimeBrickSelected;
        }
        if ((i & 8) != 0) {
            z2 = freezeArrivalTimeWindowResponse.isMaxOrderBookingError;
        }
        return freezeArrivalTimeWindowResponse.copy(freezeArrivalWindowResponseModel, eVar, z, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FreezeArrivalWindowResponseModel getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final e getErrorScreenModel() {
        return this.errorScreenModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNowTimeBrickSelected() {
        return this.isNowTimeBrickSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMaxOrderBookingError() {
        return this.isMaxOrderBookingError;
    }

    @NotNull
    public final FreezeArrivalTimeWindowResponse copy(@Nullable FreezeArrivalWindowResponseModel successfulResponseModel, @Nullable e errorScreenModel, boolean isNowTimeBrickSelected, boolean isMaxOrderBookingError) {
        return new FreezeArrivalTimeWindowResponse(successfulResponseModel, errorScreenModel, isNowTimeBrickSelected, isMaxOrderBookingError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreezeArrivalTimeWindowResponse)) {
            return false;
        }
        FreezeArrivalTimeWindowResponse freezeArrivalTimeWindowResponse = (FreezeArrivalTimeWindowResponse) other;
        return Intrinsics.areEqual(this.successfulResponseModel, freezeArrivalTimeWindowResponse.successfulResponseModel) && Intrinsics.areEqual(this.errorScreenModel, freezeArrivalTimeWindowResponse.errorScreenModel) && this.isNowTimeBrickSelected == freezeArrivalTimeWindowResponse.isNowTimeBrickSelected && this.isMaxOrderBookingError == freezeArrivalTimeWindowResponse.isMaxOrderBookingError;
    }

    @Nullable
    public final e getErrorScreenModel() {
        return this.errorScreenModel;
    }

    @Nullable
    public final FreezeArrivalWindowResponseModel getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    public int hashCode() {
        FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = this.successfulResponseModel;
        int iHashCode = (freezeArrivalWindowResponseModel == null ? 0 : freezeArrivalWindowResponseModel.hashCode()) * 31;
        e eVar = this.errorScreenModel;
        return ((((iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.isNowTimeBrickSelected)) * 31) + Boolean.hashCode(this.isMaxOrderBookingError);
    }

    public final boolean isMaxOrderBookingError() {
        return this.isMaxOrderBookingError;
    }

    public final boolean isNowTimeBrickSelected() {
        return this.isNowTimeBrickSelected;
    }

    @NotNull
    public String toString() {
        return "FreezeArrivalTimeWindowResponse(successfulResponseModel=" + this.successfulResponseModel + ", errorScreenModel=" + this.errorScreenModel + ", isNowTimeBrickSelected=" + this.isNowTimeBrickSelected + ", isMaxOrderBookingError=" + this.isMaxOrderBookingError + ")";
    }
}
