package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicies;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "forError", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", "error", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "forInitialFetch", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PickupMaterialBackoffPolicies {
    public static final int $stable = 0;

    @NotNull
    public static final PickupMaterialBackoffPolicies INSTANCE = new PickupMaterialBackoffPolicies();

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    private PickupMaterialBackoffPolicies() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final PickupMaterialBackoffPolicy forError(@NotNull PickupMaterialError error) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(error, "error");
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
            case 2:
                return PickupMaterialBackoffPolicy.LINEAR;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
            case 4:
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                return PickupMaterialBackoffPolicy.EXPONENTIAL;
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return PickupMaterialBackoffPolicy.NONE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final PickupMaterialBackoffPolicy forInitialFetch(@NotNull PickupMaterialError error) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(error, "error");
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
            case 2:
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
            case 4:
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return PickupMaterialBackoffPolicy.NONE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
