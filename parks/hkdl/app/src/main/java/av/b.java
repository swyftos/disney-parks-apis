package av;

import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import b1.g5;
import java.util.List;
import k1.c0;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomTabs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/ComposableSingletons$CustomTabsKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,115:1\n70#2:116\n66#2,10:117\n77#2:157\n80#3,6:127\n87#3,3:142\n90#3,2:151\n94#3:156\n391#4,9:133\n400#4,3:153\n4360#5,6:145\n*S KotlinDebug\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/ComposableSingletons$CustomTabsKt\n*L\n57#1:116\n57#1:117,10\n57#1:157\n57#1:127,6\n57#1:142,3\n57#1:151,2\n57#1:156\n57#1:133,9\n57#1:153,3\n57#1:145,6\n*E\n"})
public final class b {
    public static final b INSTANCE = new b();
    private static Function3<List<g5>, Composer, Integer, Unit> lambda$899650462 = v.c(899650462, false, new Function3() { // from class: av.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((List) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(List list, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(list, "it");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(899650462, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.ComposableSingletons$CustomTabsKt.lambda$899650462.<anonymous> (CustomTabs.kt:56)");
        }
        Modifier.a aVar = Modifier.a;
        d0 d0VarI = p.i(y1.e.a.o(), false);
        int iHashCode = Long.hashCode(k1.g.b(composer, 0));
        c0 c0VarI = composer.i();
        Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
        w2.g.a aVar2 = w2.g.y0;
        Function0 function0A = aVar2.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = q3.a(composer);
        q3.b(composerA, d0VarI, aVar2.e());
        q3.b(composerA, c0VarI, aVar2.g());
        Function2 function2B = aVar2.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        q3.b(composerA, modifierE, aVar2.f());
        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
        composer.l();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    public final Function3<List<g5>, Composer, Integer, Unit> b() {
        return lambda$899650462;
    }
}
