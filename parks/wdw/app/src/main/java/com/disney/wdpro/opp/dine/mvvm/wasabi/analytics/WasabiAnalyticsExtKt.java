package com.disney.wdpro.opp.dine.mvvm.wasabi.analytics;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.geolocation.o;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FoodPodPickupMaterialException;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sq.b;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u000eH\u0000¢\u0006\u0004\b\f\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000eH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0017\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0018\"\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lsq/b;", "Lcom/disney/wdpro/fnb/commons/geolocation/o;", "locationPage", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;", "toAvGeofenceResult", "(Lsq/b;Lcom/disney/wdpro/fnb/commons/geolocation/o;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toGeofenceErrorTier", "(I)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", "toPodReadinessResult", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Throwable;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "toBarcodeRefreshResult", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "toErrorScreenType", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "GEOFENCE_ERROR_TIER_1", "Ljava/lang/String;", "GEOFENCE_ERROR_TIER_2", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WasabiAnalyticsExtKt {

    @NotNull
    private static final String GEOFENCE_ERROR_TIER_1 = "tier1";

    @NotNull
    private static final String GEOFENCE_ERROR_TIER_2 = "tier2";

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PickupMaterialError.values().length];
            try {
                iArr[PickupMaterialError.INVENTORY_INSUFFICIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupMaterialError.POD_MAINTENANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupMaterialError.POD_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickupMaterialError.UPSTREAM_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PickupMaterialError.DEPENDENCY_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PickupMaterialError.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.values().length];
            try {
                iArr2[WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.LOW_INVENTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_MAINTENANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvGeofenceResult toAvGeofenceResult(@NotNull b bVar, @Nullable o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (bVar == b.InRange) {
            return WasabiFoodPodAnalyticsUseCase.AvGeofenceResult.PASS;
        }
        return oVar == o.TOO_FAR_AWAY ? WasabiFoodPodAnalyticsUseCase.AvGeofenceResult.DENIED_OUTSIDE : WasabiFoodPodAnalyticsUseCase.AvGeofenceResult.DENIED_LOCATION_OFF;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult toBarcodeRefreshResult(@NotNull PickupMaterialError pickupMaterialError) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pickupMaterialError, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[pickupMaterialError.ordinal()]) {
            case 1:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.DENIED_INVENTORY;
            case 2:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.DENIED_MAINTENANCE;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.DENIED_OFFLINE;
            case 4:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.DENIED_OFFLINE;
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.DENIED_OFFLINE;
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.NETWORK_ERROR;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvErrorScreenType toErrorScreenType(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return toErrorScreenType(toPodReadinessResult(th));
    }

    @NotNull
    public static final String toGeofenceErrorTier(int i) {
        return i >= 2 ? GEOFENCE_ERROR_TIER_2 : GEOFENCE_ERROR_TIER_1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult toPodReadinessResult(@NotNull PickupMaterialError pickupMaterialError) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pickupMaterialError, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[pickupMaterialError.ordinal()]) {
            case 1:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.LOW_INVENTORY;
            case 2:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_MAINTENANCE;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_OFFLINE;
            case 4:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_OFFLINE;
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_OFFLINE;
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_OFFLINE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final WasabiFoodPodAnalyticsUseCase.AvErrorScreenType toErrorScreenType(WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult avPodReadinessResult) {
        int i = WhenMappings.$EnumSwitchMapping$1[avPodReadinessResult.ordinal()];
        if (i != 1) {
            return i != 2 ? WasabiFoodPodAnalyticsUseCase.AvErrorScreenType.POD_OFFLINE : WasabiFoodPodAnalyticsUseCase.AvErrorScreenType.POD_MAINTENANCE;
        }
        return WasabiFoodPodAnalyticsUseCase.AvErrorScreenType.LOW_INVENTORY;
    }

    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvErrorScreenType toErrorScreenType(@NotNull PickupMaterialError pickupMaterialError) {
        Intrinsics.checkNotNullParameter(pickupMaterialError, "<this>");
        return toErrorScreenType(toPodReadinessResult(pickupMaterialError));
    }

    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult toBarcodeRefreshResult(@NotNull Throwable th) {
        PickupMaterialError issueError;
        Intrinsics.checkNotNullParameter(th, "<this>");
        FoodPodPickupMaterialException foodPodPickupMaterialException = th instanceof FoodPodPickupMaterialException ? (FoodPodPickupMaterialException) th : null;
        if (foodPodPickupMaterialException != null && (issueError = foodPodPickupMaterialException.getIssueError()) != null) {
            return toBarcodeRefreshResult(issueError);
        }
        return WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult.NETWORK_ERROR;
    }

    @NotNull
    public static final WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult toPodReadinessResult(@NotNull Throwable th) {
        PickupMaterialError issueError;
        Intrinsics.checkNotNullParameter(th, "<this>");
        FoodPodPickupMaterialException foodPodPickupMaterialException = th instanceof FoodPodPickupMaterialException ? (FoodPodPickupMaterialException) th : null;
        if (foodPodPickupMaterialException != null && (issueError = foodPodPickupMaterialException.getIssueError()) != null) {
            return toPodReadinessResult(issueError);
        }
        return WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.POD_OFFLINE;
    }
}
