package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFilterSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ComposableSingletons$MobileOrderFilterSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,90:1\n113#2:91\n*S KotlinDebug\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ComposableSingletons$MobileOrderFilterSheetKt\n*L\n59#1:91\n*E\n"})
public final class ComposableSingletons$MobileOrderFilterSheetKt {

    @NotNull
    public static final ComposableSingletons$MobileOrderFilterSheetKt INSTANCE = new ComposableSingletons$MobileOrderFilterSheetKt();

    /* JADX INFO: renamed from: lambda$-1410436356, reason: not valid java name */
    @NotNull
    private static Function3<i0.h, m, Integer, Unit> f1lambda$1410436356 = v.c(-1410436356, false, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MobileOrderFilterSheetKt.lambda__1410436356$lambda$0((i0.h) obj, (m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1410436356$lambda$0(i0.h hVar, m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1410436356, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ComposableSingletons$MobileOrderFilterSheetKt.lambda$-1410436356.<anonymous> (MobileOrderFilterSheet.kt:58)");
            }
            l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(8)), mVar, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1410436356$opp_dine_ui_release, reason: not valid java name */
    public final Function3<i0.h, m, Integer, Unit> m168getLambda$1410436356$opp_dine_ui_release() {
        return f1lambda$1410436356;
    }
}
