package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,55:1\n122#2,6:56\n129#2,4:71\n133#2:81\n135#2:84\n316#3,9:62\n325#3,2:82\n4360#4,6:75\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n39#1:56,6\n39#1:71,4\n39#1:81\n39#1:84\n39#1:62,9\n39#1:82,2\n39#1:75,6\n*E\n"})
public final class j3 {
    public static final void a(Modifier modifier, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-72882467, i6, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)");
        }
        l3 l3Var = l3.f3499a;
        int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
        Modifier modifierE = androidx.compose.ui.c.e(composer, modifier);
        p008k1.c0 c0VarI = composer.i();
        w2.g.Companion companion = w2.g.INSTANCE;
        Function0<w2.g> function0A = companion.a();
        if (composer.E() == null) {
            p008k1.g.d();
        }
        composer.n();
        if (composer.getInserting()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = p008k1.q3.a(composer);
        p008k1.q3.b(composerA, l3Var, companion.e());
        p008k1.q3.b(composerA, c0VarI, companion.g());
        p008k1.q3.b(composerA, modifierE, companion.f());
        Function2<w2.g, Integer, Unit> function2B = companion.b();
        if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        composer.l();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
    }
}
