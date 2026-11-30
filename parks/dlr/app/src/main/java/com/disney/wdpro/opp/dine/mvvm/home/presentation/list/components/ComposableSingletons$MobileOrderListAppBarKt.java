package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFiltersButtonKt;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$MobileOrderListAppBarKt {

    @NotNull
    public static final ComposableSingletons$MobileOrderListAppBarKt INSTANCE = new ComposableSingletons$MobileOrderListAppBarKt();

    /* JADX INFO: renamed from: lambda$-518309665, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f3lambda$518309665 = v1.v.c(-518309665, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.h
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MobileOrderListAppBarKt.lambda__518309665$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$192220832 = v1.v.c(192220832, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.i
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MobileOrderListAppBarKt.lambda_192220832$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2107121069, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f2lambda$2107121069 = v1.v.c(-2107121069, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.j
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MobileOrderListAppBarKt.lambda__2107121069$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_192220832$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(192220832, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$192220832.<anonymous> (MobileOrderListAppBar.kt:121)");
            }
            ResetFiltersButtonKt.ResetFilterButton(null, "Reset", null, mVar, 48, 5);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2107121069$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2107121069, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$-2107121069.<anonymous> (MobileOrderListAppBar.kt:134)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__518309665$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-518309665, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$-518309665.<anonymous> (MobileOrderListAppBar.kt:44)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-2107121069$opp_dine_ui_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m173getLambda$2107121069$opp_dine_ui_release() {
        return f2lambda$2107121069;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-518309665$opp_dine_ui_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m174getLambda$518309665$opp_dine_ui_release() {
        return f3lambda$518309665;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$192220832$opp_dine_ui_release() {
        return lambda$192220832;
    }
}
