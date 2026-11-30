package ez;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFilterSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ComposableSingletons$MobileOrderFilterSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,90:1\n113#2:91\n*S KotlinDebug\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ComposableSingletons$MobileOrderFilterSheetKt\n*L\n59#1:91\n*E\n"})
public final class b {
    public static final b INSTANCE = new b();

    /* JADX INFO: renamed from: lambda$-1410436356, reason: not valid java name */
    private static Function3<h0.h, Composer, Integer, Unit> f0lambda$1410436356 = v.c(-1410436356, false, new Function3() { // from class: ez.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1410436356, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ComposableSingletons$MobileOrderFilterSheetKt.lambda$-1410436356.<anonymous> (MobileOrderFilterSheet.kt:58)");
            }
            j3.a(g3.i(Modifier.a, u3.h.h(8)), composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function3<h0.h, Composer, Integer, Unit> b() {
        return f0lambda$1410436356;
    }
}
