package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderFreezeArrivalWindowResponseModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "successfulResponseModel", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "isMaxOrderBookingError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;ZLjava/lang/Throwable;)V", "getSuccessfulResponseModel", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "()Z", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderFreezeArrivalWindowResponseModel {
    public static final int $stable = 8;
    private final boolean isMaxOrderBookingError;

    @Nullable
    private final FreezeArrivalWindowResponseModel successfulResponseModel;

    @Nullable
    private final Throwable throwable;

    public MobileOrderFreezeArrivalWindowResponseModel(@Nullable FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, boolean z, @Nullable Throwable th) {
        this.successfulResponseModel = freezeArrivalWindowResponseModel;
        this.isMaxOrderBookingError = z;
        this.throwable = th;
    }

    public static /* synthetic */ MobileOrderFreezeArrivalWindowResponseModel copy$default(MobileOrderFreezeArrivalWindowResponseModel mobileOrderFreezeArrivalWindowResponseModel, FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, boolean z, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            freezeArrivalWindowResponseModel = mobileOrderFreezeArrivalWindowResponseModel.successfulResponseModel;
        }
        if ((i & 2) != 0) {
            z = mobileOrderFreezeArrivalWindowResponseModel.isMaxOrderBookingError;
        }
        if ((i & 4) != 0) {
            th = mobileOrderFreezeArrivalWindowResponseModel.throwable;
        }
        return mobileOrderFreezeArrivalWindowResponseModel.copy(freezeArrivalWindowResponseModel, z, th);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FreezeArrivalWindowResponseModel getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsMaxOrderBookingError() {
        return this.isMaxOrderBookingError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final MobileOrderFreezeArrivalWindowResponseModel copy(@Nullable FreezeArrivalWindowResponseModel successfulResponseModel, boolean isMaxOrderBookingError, @Nullable Throwable throwable) {
        return new MobileOrderFreezeArrivalWindowResponseModel(successfulResponseModel, isMaxOrderBookingError, throwable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderFreezeArrivalWindowResponseModel)) {
            return false;
        }
        MobileOrderFreezeArrivalWindowResponseModel mobileOrderFreezeArrivalWindowResponseModel = (MobileOrderFreezeArrivalWindowResponseModel) other;
        return Intrinsics.areEqual(this.successfulResponseModel, mobileOrderFreezeArrivalWindowResponseModel.successfulResponseModel) && this.isMaxOrderBookingError == mobileOrderFreezeArrivalWindowResponseModel.isMaxOrderBookingError && Intrinsics.areEqual(this.throwable, mobileOrderFreezeArrivalWindowResponseModel.throwable);
    }

    @Nullable
    public final FreezeArrivalWindowResponseModel getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = this.successfulResponseModel;
        int iHashCode = (((freezeArrivalWindowResponseModel == null ? 0 : freezeArrivalWindowResponseModel.hashCode()) * 31) + Boolean.hashCode(this.isMaxOrderBookingError)) * 31;
        Throwable th = this.throwable;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final boolean isMaxOrderBookingError() {
        return this.isMaxOrderBookingError;
    }

    @NotNull
    public String toString() {
        return "MobileOrderFreezeArrivalWindowResponseModel(successfulResponseModel=" + this.successfulResponseModel + ", isMaxOrderBookingError=" + this.isMaxOrderBookingError + ", throwable=" + this.throwable + ")";
    }

    public /* synthetic */ MobileOrderFreezeArrivalWindowResponseModel(FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(freezeArrivalWindowResponseModel, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : th);
    }
}
