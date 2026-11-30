package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListScreen.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/ComposableSingletons$StoreListScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,489:1\n113#2:490\n*S KotlinDebug\n*F\n+ 1 StoreListScreen.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/ComposableSingletons$StoreListScreenKt\n*L\n234#1:490\n*E\n"})
public final class ComposableSingletons$StoreListScreenKt {

    @NotNull
    public static final ComposableSingletons$StoreListScreenKt INSTANCE = new ComposableSingletons$StoreListScreenKt();

    /* JADX INFO: renamed from: lambda$-17297647, reason: not valid java name */
    @NotNull
    private static Function3<i0.h, n1.m, Integer, Unit> f0lambda$17297647 = v1.v.c(-17297647, false, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$StoreListScreenKt.lambda__17297647$lambda$0((i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__17297647$lambda$0(i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-17297647, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.ComposableSingletons$StoreListScreenKt.lambda$-17297647.<anonymous> (StoreListScreen.kt:233)");
            }
            l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(16)), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-17297647$scan_and_go_lib_release, reason: not valid java name */
    public final Function3<i0.h, n1.m, Integer, Unit> m312getLambda$17297647$scan_and_go_lib_release() {
        return f0lambda$17297647;
    }
}
