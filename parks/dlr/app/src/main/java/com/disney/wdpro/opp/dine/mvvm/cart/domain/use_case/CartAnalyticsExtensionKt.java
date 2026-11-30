package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lp.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", "Llp/c;", "toAnalyticsScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;)Llp/c;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CartAnalyticsExtensionKt {

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InventoryCheckUseCase.Screen.values().length];
            try {
                iArr[InventoryCheckUseCase.Screen.Cart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InventoryCheckUseCase.Screen.OrderSummary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InventoryCheckUseCase.Screen.PostSubmitRecovery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final c toAnalyticsScreen(@NotNull InventoryCheckUseCase.Screen screen) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screen, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        if (i == 1) {
            return c.CART;
        }
        if (i == 2 || i == 3) {
            return c.CONFIRMATION;
        }
        throw new NoWhenBranchMatchedException();
    }
}
