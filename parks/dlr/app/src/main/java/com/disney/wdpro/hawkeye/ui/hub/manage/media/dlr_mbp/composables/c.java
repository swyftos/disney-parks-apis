package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import androidx.compose.foundation.layout.p2;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/ComposableSingletons$HawkeyeMagicBandPlusDetailsScreenComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,204:1\n113#2:205\n113#2:206\n113#2:207\n113#2:208\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/ComposableSingletons$HawkeyeMagicBandPlusDetailsScreenComposableKt\n*L\n157#1:205\n158#1:206\n189#1:207\n190#1:208\n*E\n"})
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: lambda$-1302917417, reason: not valid java name */
    @NotNull
    private static Function3<i0.h, n1.m, Integer, Unit> f1lambda$1302917417 = v1.v.c(-1302917417, false, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.f((i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1287160342, reason: not valid java name */
    @NotNull
    private static Function3<i0.h, n1.m, Integer, Unit> f0lambda$1287160342 = v1.v.c(-1287160342, false, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.b
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1287160342, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.ComposableSingletons$HawkeyeMagicBandPlusDetailsScreenComposableKt.lambda$-1287160342.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:186)");
            }
            h1.b(p2.p(androidx.compose.ui.e.a, x3.h.h(16), 0.0f, 2, (Object) null), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar, 390, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1302917417, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.ComposableSingletons$HawkeyeMagicBandPlusDetailsScreenComposableKt.lambda$-1302917417.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:154)");
            }
            h1.b(p2.p(androidx.compose.ui.e.a, x3.h.h(16), 0.0f, 2, (Object) null), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar, 390, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<i0.h, n1.m, Integer, Unit> c() {
        return f0lambda$1287160342;
    }

    @NotNull
    public final Function3<i0.h, n1.m, Integer, Unit> d() {
        return f1lambda$1302917417;
    }
}
