package dk0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import g1.u7;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kj0.p2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import p003zj0.y0;
import s1.v;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "isOutboundEntry", "Lu3/h;", "width", "height", "", "h", "(ZFFLandroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/runtime/Composer;I)V", "l", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/ComposedEntryPlaceholderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,108:1\n87#2:109\n83#2,10:110\n94#2:150\n80#3,6:120\n87#3,3:135\n90#3,2:144\n94#3:149\n80#3,6:158\n87#3,3:173\n90#3,2:182\n94#3:187\n391#4,9:126\n400#4,3:146\n391#4,9:164\n400#4,3:184\n4360#5,6:138\n4360#5,6:176\n49#6:151\n99#7,6:152\n106#7:188\n*S KotlinDebug\n*F\n+ 1 ComposedEntryPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/ComposedEntryPlaceholderKt\n*L\n33#1:109\n33#1:110,10\n33#1:150\n33#1:120,6\n33#1:135,3\n33#1:144,2\n33#1:149\n55#1:158,6\n55#1:173,3\n55#1:182,2\n55#1:187\n33#1:126,9\n33#1:146,3\n55#1:164,9\n55#1:184,3\n33#1:138,6\n55#1:176,6\n59#1:151\n55#1:152,6\n55#1:188\n*E\n"})
public final class m {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Composer composer, final int i) {
        Composer composerD = composer.D(1040250480);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1040250480, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.AvatarPlaceholder (ComposedEntryPlaceholder.kt:71)");
            }
            j3.a(mj0.b.c(g3.r(Modifier.a, pk0.a.b.a.c()), pk0.k.j(u7.a, composerD, u7.b).getLoading().getAvatar(), n0.h.g(), null, null, 0, 0.0f, 0, 124, null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dk0.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.g(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(int i, Composer composer, int i2) {
        f(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    public static final void h(boolean z, final float f, float f2, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        final boolean z2;
        final float f3;
        final float fG;
        final boolean z3;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Composer composerD = composer.D(-1473880235);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && composerD.w(z)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.x(f2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 1) != 0) {
                    z = Random.Default.nextBoolean();
                    i3 &= -15;
                }
                if (i4 != 0) {
                    f = pk0.a.e.a.e();
                }
                if (i5 != 0) {
                    fG = pk0.a.e.a.g();
                    z3 = z;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1473880235, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder (ComposedEntryPlaceholder.kt:31)");
                }
                androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.e());
                Modifier.a aVar = Modifier.a;
                d0 d0VarA = b0.a(fVarR, y1.e.a.k(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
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
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                f0 f0Var = f0.a;
                p2.M(null, z3, d.a.d(), v.e(-1808815005, true, new Function2() { // from class: dk0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return m.i(z3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), v.e(-1558713726, true, new Function2() { // from class: dk0.i
                    public final Object invoke(Object obj, Object obj2) {
                        return m.j(z3, f, fG, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, ((i3 << 3) & 112) | 28032, 1);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f3 = fG;
                z2 = z3;
            } else {
                composerD.r();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            z3 = z;
            fG = f2;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1473880235, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder (ComposedEntryPlaceholder.kt:31)");
            }
            androidx.compose.foundation.layout.i.f fVarR2 = androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.e());
            Modifier.a aVar3 = Modifier.a;
            d0 d0VarA2 = b0.a(fVarR2, y1.e.a.k(), composerD, 6);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar3);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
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
            q3.b(composerA, d0VarA2, aVar4.e());
            q3.b(composerA, c0VarI2, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            f0 f0Var2 = f0.a;
            p2.M(null, z3, d.a.d(), v.e(-1808815005, true, new Function2() { // from class: dk0.h
                public final Object invoke(Object obj, Object obj2) {
                    return m.i(z3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), v.e(-1558713726, true, new Function2() { // from class: dk0.i
                public final Object invoke(Object obj, Object obj2) {
                    return m.j(z3, f, fG, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i3 << 3) & 112) | 28032, 1);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            f3 = fG;
            z2 = z3;
        } else {
            composerD.r();
            z2 = z;
            f3 = f2;
        }
        final float f4 = f;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dk0.j
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(z2, f4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i(boolean z, Composer composer, int i) throws NoWhenBranchMatchedException {
        y1.e.b bVarK;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1808815005, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder.<anonymous>.<anonymous> (ComposedEntryPlaceholder.kt:48)");
            }
            if (z) {
                bVarK = y1.e.a.j();
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                bVarK = y1.e.a.k();
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            float fC = pk0.a.b.a.c();
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierR = o2.r(modifierH, u3.h.h(fC + cVar.f()), cVar.e(), 0.0f, 0.0f, 12, (Object) null);
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.s(cVar.e(), bVarK), y1.e.a.i(), composer, 48);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f3 f3Var = f3.a;
            l(composer, 0);
            l(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j(boolean z, float f, float f2, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1558713726, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposedEntryPlaceholder.<anonymous>.<anonymous> (ComposedEntryPlaceholder.kt:38)");
            }
            y0.i(z, f, f2, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(boolean z, float f, float f2, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        h(z, f, f2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void l(Composer composer, final int i) {
        Composer composerD = composer.D(1244056242);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1244056242, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.FooterPlaceholder (ComposedEntryPlaceholder.kt:81)");
            }
            Modifier.a aVar = Modifier.a;
            pk0.a.e eVar = pk0.a.e.a;
            j3.a(mj0.b.c(g3.t(aVar, eVar.g(), eVar.a()), pk0.k.j(u7.a, composerD, u7.b).getLoading().getTextPlaceholder(), n0.h.d(pk0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dk0.k
                public final Object invoke(Object obj, Object obj2) {
                    return m.m(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(int i, Composer composer, int i2) {
        l(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
