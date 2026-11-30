package com.disney.wdpro.ma.orion.compose.ui.party.screen;

import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyDividerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMANoTicketsAndPassesScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANoTicketsAndPassesScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/ComposableSingletons$MANoTicketsAndPassesScreenComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,120:1\n113#2:121\n*S KotlinDebug\n*F\n+ 1 MANoTicketsAndPassesScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/ComposableSingletons$MANoTicketsAndPassesScreenComposableKt\n*L\n65#1:121\n*E\n"})
public final class ComposableSingletons$MANoTicketsAndPassesScreenComposableKt {

    @NotNull
    public static final ComposableSingletons$MANoTicketsAndPassesScreenComposableKt INSTANCE = new ComposableSingletons$MANoTicketsAndPassesScreenComposableKt();

    /* JADX INFO: renamed from: lambda$-67560272, reason: not valid java name */
    @NotNull
    private static Function3<i0.h, n1.m, Integer, Unit> f3lambda$67560272 = v1.v.c(-67560272, false, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MANoTicketsAndPassesScreenComposableKt.lambda__67560272$lambda$0((i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__67560272$lambda$0(i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-67560272, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.ComposableSingletons$MANoTicketsAndPassesScreenComposableKt.lambda$-67560272.<anonymous> (MANoTicketsAndPassesScreenComposable.kt:64)");
            }
            float f = 16;
            MAPartyDividerKt.MAPartyDivider(p2.r(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-67560272$orion_compose_ui_release, reason: not valid java name */
    public final Function3<i0.h, n1.m, Integer, Unit> m317getLambda$67560272$orion_compose_ui_release() {
        return f3lambda$67560272;
    }
}
