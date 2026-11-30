package c0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import b1.z4;
import b3.h;
import c2.a;
import d3.u;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.j;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aK\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "imageContentDescription", "detailsContentDescription", "", "isFirstStep", "isLastStep", "Lkotlin/Function0;", "", "onPreviousArrow", "onNextArrow", "f", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryAccessibilityNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryAccessibilityNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityNavigationKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,106:1\n87#2:107\n84#2,9:108\n94#2:212\n80#3,6:117\n87#3,3:132\n90#3,2:141\n80#3,6:154\n87#3,3:169\n90#3,2:178\n94#3:201\n94#3:211\n391#4,9:123\n400#4:143\n391#4,9:160\n400#4:180\n401#4,2:199\n401#4,2:209\n4360#5,6:135\n4360#5,6:172\n99#6:144\n96#6,9:145\n106#6:202\n1282#7,6:181\n1282#7,6:187\n1282#7,6:193\n1282#7,6:203\n1282#7,6:213\n1282#7,6:219\n*S KotlinDebug\n*F\n+ 1 MediaStoryAccessibilityNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityNavigationKt\n*L\n49#1:107\n49#1:108,9\n49#1:212\n49#1:117,6\n49#1:132,3\n49#1:141,2\n50#1:154,6\n50#1:169,3\n50#1:178,2\n50#1:201\n49#1:211\n49#1:123,9\n49#1:143\n50#1:160,9\n50#1:180\n50#1:199,2\n49#1:209,2\n49#1:135,6\n50#1:172,6\n50#1:144\n50#1:145,9\n50#1:202\n58#1:181,6\n69#1:187,6\n77#1:193,6\n89#1:203,6\n103#1:213,6\n104#1:219,6\n*E\n"})
public final class m {
    public static final void f(final String str, final String str2, final boolean z, final boolean z2, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "imageContentDescription");
        Intrinsics.checkNotNullParameter(str2, "detailsContentDescription");
        Intrinsics.checkNotNullParameter(function0, "onPreviousArrow");
        Intrinsics.checkNotNullParameter(function1, "onNextArrow");
        Composer composerD = composer.D(-1221170253);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.w(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if (composerD.g((74899 & i3) != 74898, i3 & 1)) {
            if (d.P()) {
                d.Y(-1221170253, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityNavigation (MediaStoryAccessibilityNavigation.kt:39)");
            }
            final String strA = h.a(j.mobile_order_media_story_previous_image, composerD, 0);
            final String strA2 = h.a(j.mobile_order_media_story_next_image, composerD, 0);
            Modifier.a aVar = Modifier.a;
            Modifier modifierE = g3.e(aVar, 1.0f);
            i iVar = i.a;
            i.m mVarK = iVar.k();
            e.a aVar2 = e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierE);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            f0 f0Var = f0.a;
            Modifier modifierC = e0.c(f0Var, aVar, 2.0f, false, 2, (Object) null);
            d0 d0VarB = b3.b(iVar.j(), aVar2.i(), composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifierC);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar3.f());
            f3 f3Var = f3.a;
            String strValueOf = String.valueOf((char) 58162);
            boolean zChanged = composerD.changed(strA);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: oz.h
                    public final Object invoke(Object obj) {
                        return m.g(strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            g.d(u.f(aVar, false, (Function1) objO, 1, (Object) null), strValueOf, function0, !z, composerD, (i3 >> 6) & 896, 0);
            Modifier modifierD = androidx.compose.foundation.h.d(a.a(e3.c(f3Var, g3.d(aVar, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), 0.001f), kotlin.Function0.e(), (x1) null, 2, (Object) null);
            boolean z3 = (i3 & 14) == 4;
            Object objO2 = composerD.O();
            if (z3 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: oz.i
                    public final Object invoke(Object obj) {
                        return m.h(str, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = u.f(modifierD, false, (Function1) objO2, 1, (Object) null);
            c cVar = c.INSTANCE;
            z4.c(modifierF, (x1) null, 0L, 0L, (t) null, 0.0f, cVar.c(), composerD, 1572864, 62);
            String strValueOf2 = String.valueOf((char) 58163);
            boolean zChanged2 = composerD.changed(strA2);
            Object objO3 = composerD.O();
            if (zChanged2 || objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: oz.j
                    public final Object invoke(Object obj) {
                        return m.i(strA2, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            composerD = composerD;
            g.d(u.f(aVar, false, (Function1) objO3, 1, (Object) null), strValueOf2, function1, !z2, composerD, (i3 >> 9) & 896, 0);
            composerD.l();
            Modifier modifierD2 = androidx.compose.foundation.h.d(a.a(g3.h(e0.c(f0Var, aVar, 0.5f, false, 2, (Object) null), 0.0f, 1, (Object) null), 0.001f), kotlin.Function0.e(), (x1) null, 2, (Object) null);
            boolean z4 = (i3 & 112) == 32;
            Object objO4 = composerD.O();
            if (z4 || objO4 == Composer.a.a()) {
                objO4 = new Function1() { // from class: oz.k
                    public final Object invoke(Object obj) {
                        return m.j(str2, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            z4.c(u.f(modifierD2, false, (Function1) objO4, 1, (Object) null), (x1) null, 0L, 0L, (t) null, 0.0f, cVar.d(), composerD, 1572864, 62);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(str, str2, z, z2, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.m0(f0Var, d3.j.b.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, String str2, boolean z, boolean z2, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        f(str, str2, z, z2, function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
