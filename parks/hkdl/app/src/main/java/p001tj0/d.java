package p001tj0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.v1;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.b6;
import g2.g;
import g3.i0;
import g3.z2;
import gh0.h0;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.e;
import oo0.a;
import r3.h;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import r3.u;
import so0.b;

/* JADX INFO: renamed from: tj0.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lfh0/d;", "model", "", "c", "(Lfh0/d;Landroidx/compose/runtime/Composer;I)V", "", "content", "Loo0/a;", "node", "", "isHeader", "e", "(Ljava/lang/String;Loo0/a;ZLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMarkdownTable.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/components/InternalMarkdownTableKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,71:1\n1869#2,2:72\n1869#2,2:111\n75#3:74\n99#4:75\n97#4,8:76\n106#4:116\n80#5,6:84\n87#5,3:99\n90#5,2:108\n94#5:115\n391#6,9:90\n400#6:110\n401#6,2:113\n4360#7,6:102\n*S KotlinDebug\n*F\n+ 1 InternalMarkdownTable.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/components/InternalMarkdownTableKt\n*L\n27#1:72,2\n47#1:111,2\n42#1:74\n46#1:75\n46#1:76,8\n46#1:116\n46#1:84,6\n46#1:99,3\n46#1:108,2\n46#1:115\n46#1:90,9\n46#1:110\n46#1:113,2\n46#1:102,6\n*E\n"})
public final class d {
    public static final void c(final fh0.d dVar, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(dVar, "model");
        Composer composerD = composer.D(288025358);
        int i2 = (i & 6) == 0 ? (composerD.changed(dVar) ? 4 : 2) | i : i;
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(288025358, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.InternalMarkdownTable (InternalMarkdownTable.kt:25)");
            }
            for (a aVar : dVar.c().getChildren()) {
                no0.a type = aVar.getType();
                if (Intrinsics.areEqual(type, b.d)) {
                    composerD.v(411578143);
                    e(dVar.a(), aVar, true, composerD, 384, 0);
                    composerD.t();
                } else if (Intrinsics.areEqual(type, b.e)) {
                    composerD.v(411580441);
                    e(dVar.a(), aVar, false, composerD, 0, 4);
                    composerD.t();
                } else {
                    composerD.v(411582047);
                    composerD.t();
                }
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tj0.a
                public final Object invoke(Object obj, Object obj2) {
                    return d.d(dVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(fh0.d dVar, int i, Composer composer, int i2) {
        c(dVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x020d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0226  */
    /* JADX WARN: Code duplicated, block: B:74:0x0239  */
    /* JADX WARN: Code duplicated, block: B:77:0x0243  */
    /* JADX WARN: Code duplicated, block: B:78:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    private static final void e(final String str, a aVar, boolean z, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        a aVar2;
        boolean z2;
        boolean z3;
        boolean z4;
        d3 d3VarF;
        z2 z2VarC;
        z2 z2Var;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        e3 e3Var;
        Composer composerD = composer.D(-1960828822);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            aVar2 = aVar;
            i3 |= composerD.R(aVar2) ? 32 : 16;
        } else {
            aVar2 = aVar;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1960828822, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.TableRow (InternalMarkdownTable.kt:40)");
                }
                if (z4) {
                    composerD.v(1134149548);
                    z2VarC = z2.c((z2) composerD.p(af.i()), 0L, 0L, d0.b.b(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    composerD.v(1134151281);
                    z2VarC = (z2) composerD.p(af.i());
                }
                composerD.t();
                z2Var = z2VarC;
                if (z4) {
                    composerD.v(797168504);
                } else {
                    composerD.v(1134152189);
                    b6.c((Modifier) null, 0.0f, 0L, composerD, 0, 7);
                }
                composerD.t();
                Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
                u2.d0 d0VarB = b3.b(i.a.r(pk0.a.c.a.e()), y1.e.a.l(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierH);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                e3Var = f3.a;
                composerD.v(-1221451642);
                for (a aVar4 : aVar2.getChildren()) {
                    if (Intrinsics.areEqual(aVar4.getType(), so0.e.f)) {
                        composerD.v(780341590);
                        Composer composer2 = composerD;
                        h0.b(str2, aVar4, e3.c(e3Var, Modifier.a, 1.0f, false, 2, (Object) null), z2.c(z2Var, 0L, 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, j.b.f(), 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16744447, (Object) null), (dh0.b) null, composer2, i3 & 14, 16);
                        composerD = composer2;
                        composerD.t();
                    } else {
                        composerD.v(780349277);
                        composerD.t();
                    }
                    str2 = str;
                    e3Var = e3Var;
                }
                composerD.t();
                composerD.l();
                if (z4) {
                    composerD.v(1134170365);
                    b6.c((Modifier) null, 0.0f, 0L, composerD, 0, 7);
                } else {
                    composerD.v(797168504);
                }
                composerD.t();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                z4 = z2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final a aVar5 = aVar2;
                final boolean z5 = z4;
                d3VarF.a(new Function2() { // from class: tj0.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.f(str, aVar5, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i4 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1960828822, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.components.TableRow (InternalMarkdownTable.kt:40)");
            }
            if (z4) {
                composerD.v(1134149548);
                z2VarC = z2.c((z2) composerD.p(af.i()), 0L, 0L, d0.b.b(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777211, (Object) null);
            } else {
                composerD.v(1134151281);
                z2VarC = (z2) composerD.p(af.i());
            }
            composerD.t();
            z2Var = z2VarC;
            if (z4) {
                composerD.v(1134152189);
                b6.c((Modifier) null, 0.0f, 0L, composerD, 0, 7);
            } else {
                composerD.v(797168504);
            }
            composerD.t();
            Modifier modifierH2 = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            u2.d0 d0VarB2 = b3.b(i.a.r(pk0.a.c.a.e()), y1.e.a.l(), composerD, 6);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierH2);
            w2.g.a aVar6 = w2.g.y0;
            function0A = aVar6.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar6.e());
            q3.b(composerA, c0VarI2, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar6.f());
            e3Var = f3.a;
            composerD.v(-1221451642);
            while (r13.hasNext()) {
                if (Intrinsics.areEqual(aVar4.getType(), so0.e.f)) {
                    composerD.v(780341590);
                    Composer composer3 = composerD;
                    h0.b(str2, aVar4, e3.c(e3Var, Modifier.a, 1.0f, false, 2, (Object) null), z2.c(z2Var, 0L, 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, j.b.f(), 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16744447, (Object) null), (dh0.b) null, composer3, i3 & 14, 16);
                    composerD = composer3;
                    composerD.t();
                } else {
                    composerD.v(780349277);
                    composerD.t();
                }
                str2 = str;
                e3Var = e3Var;
            }
            composerD.t();
            composerD.l();
            if (z4) {
                composerD.v(1134170365);
                b6.c((Modifier) null, 0.0f, 0L, composerD, 0, 7);
            } else {
                composerD.v(797168504);
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            z4 = z2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final a aVar7 = aVar2;
            final boolean z6 = z4;
            d3VarF.a(new Function2() { // from class: tj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(str, aVar7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, a aVar, boolean z, int i, int i2, Composer composer, int i3) {
        e(str, aVar, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
