package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderAvailabilityResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "successfulResponseModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "error", "Ljava/io/IOException;", "<init>", "(Ljava/util/List;Ljava/io/IOException;)V", "getSuccessfulResponseModel", "()Ljava/util/List;", "getError", "()Ljava/io/IOException;", "isSuccessful", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "component1", "component2", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderAvailabilityResponse {
    public static final int $stable = 8;

    @Nullable
    private final IOException error;

    @NotNull
    private final List<MobileOrderLocation> successfulResponseModel;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailabilityResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderAvailabilityResponse copy$default(MobileOrderAvailabilityResponse mobileOrderAvailabilityResponse, List list, IOException iOException, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mobileOrderAvailabilityResponse.successfulResponseModel;
        }
        if ((i & 2) != 0) {
            iOException = mobileOrderAvailabilityResponse.error;
        }
        return mobileOrderAvailabilityResponse.copy(list, iOException);
    }

    @NotNull
    public final List<MobileOrderLocation> component1() {
        return this.successfulResponseModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IOException getError() {
        return this.error;
    }

    @NotNull
    public final MobileOrderAvailabilityResponse copy(@NotNull List<MobileOrderLocation> successfulResponseModel, @Nullable IOException error) {
        Intrinsics.checkNotNullParameter(successfulResponseModel, "successfulResponseModel");
        return new MobileOrderAvailabilityResponse(successfulResponseModel, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderAvailabilityResponse)) {
            return false;
        }
        MobileOrderAvailabilityResponse mobileOrderAvailabilityResponse = (MobileOrderAvailabilityResponse) other;
        return Intrinsics.areEqual(this.successfulResponseModel, mobileOrderAvailabilityResponse.successfulResponseModel) && Intrinsics.areEqual(this.error, mobileOrderAvailabilityResponse.error);
    }

    @Nullable
    public final IOException getError() {
        return this.error;
    }

    @NotNull
    public final List<MobileOrderLocation> getSuccessfulResponseModel() {
        return this.successfulResponseModel;
    }

    public int hashCode() {
        int iHashCode = this.successfulResponseModel.hashCode() * 31;
        IOException iOException = this.error;
        return iHashCode + (iOException == null ? 0 : iOException.hashCode());
    }

    public final boolean isSuccessful() {
        return this.error == null;
    }

    @NotNull
    public String toString() {
        return "MobileOrderAvailabilityResponse(successfulResponseModel=" + this.successfulResponseModel + ", error=" + this.error + ")";
    }

    public MobileOrderAvailabilityResponse(@NotNull List<MobileOrderLocation> list, @Nullable IOException iOException) {
        Intrinsics.checkNotNullParameter(list, "successfulResponseModel");
        this.successfulResponseModel = list;
        this.error = iOException;
    }

    public /* synthetic */ MobileOrderAvailabilityResponse(List list, IOException iOException, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : iOException);
    }
}
