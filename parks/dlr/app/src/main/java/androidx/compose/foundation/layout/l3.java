package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "a", "(Landroidx/compose/ui/e;Ln1/m;I)V", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,55:1\n122#2,6:56\n129#2,4:71\n133#2:81\n135#2:84\n316#3,9:62\n325#3,2:82\n4360#4,6:75\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n39#1:56,6\n39#1:71,4\n39#1:81\n39#1:84\n39#1:62,9\n39#1:82,2\n39#1:75,6\n*E\n"})
public final class l3 {
    public static final void a(@NotNull androidx.compose.ui.e eVar, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-72882467, i6, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)");
        }
        n3 n3Var = n3.f3704a;
        int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVar);
        p008n1.i0 i0VarF = mVar.f();
        z2.g.Companion companion = z2.g.INSTANCE;
        Function0<z2.g> function0A = companion.a();
        if (mVar.B() == null) {
            p008n1.h.d();
        }
        mVar.k();
        if (mVar.getInserting()) {
            mVar.T(function0A);
        } else {
            mVar.g();
        }
        p008n1.m mVarA = z4.a(mVar);
        z4.b(mVarA, n3Var, companion.e());
        z4.b(mVarA, i0VarF, companion.g());
        z4.b(mVarA, eVarE, companion.f());
        Function2<z2.g, Integer, Unit> function2B = companion.b();
        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        mVar.i();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
    }
}
