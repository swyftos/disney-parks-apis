package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandsWithProductsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/ComposableSingletons$HawkeyeMagicBandsWithProductsComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,382:1\n113#2:383\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/ComposableSingletons$HawkeyeMagicBandsWithProductsComposableKt\n*L\n273#1:383\n*E\n"})
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    private static Function3<i0.h, n1.m, Integer, Unit> lambda$1859493721 = v1.v.c(1859493721, false, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1859493721, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.ComposableSingletons$HawkeyeMagicBandsWithProductsComposableKt.lambda$1859493721.<anonymous> (HawkeyeMagicBandsWithProductsComposable.kt:272)");
            }
            l3.a(p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(70), 7, (Object) null), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<i0.h, n1.m, Integer, Unit> b() {
        return lambda$1859493721;
    }
}
