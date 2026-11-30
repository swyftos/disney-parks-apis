package p003zj0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.z1;
import g1.u7;
import g2.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.n3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pk0.a;
import pk0.k;
import rk0.ChatFeedBranding;
import u2.d0;
import y1.e;
import z.f1;
import z.g0;
import z.l;
import z.o0;
import z.q0;
import z.u2;
import z.v0;

/* JADX INFO: renamed from: zj0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"", "animationDuration", "", "d", "(ILandroidx/compose/runtime/Composer;II)V", "", "outerArc", "innerArc", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedProgressIndicator.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedProgressIndicatorKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,110:1\n70#2:111\n68#2,8:112\n77#2:162\n80#3,6:120\n87#3,3:135\n90#3,2:144\n94#3:161\n391#4,9:126\n400#4:146\n401#4,2:159\n4360#5,6:138\n1282#6,6:147\n1282#6,6:153\n85#7:163\n85#7:164\n*S KotlinDebug\n*F\n+ 1 AnimatedProgressIndicator.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedProgressIndicatorKt\n*L\n55#1:111\n55#1:112,8\n55#1:162\n55#1:120,6\n55#1:135,3\n55#1:144,2\n55#1:161\n55#1:126,9\n55#1:146\n55#1:159,2\n55#1:138,6\n64#1:147,6\n82#1:153,6\n33#1:163\n44#1:164\n*E\n"})
public final class C0111h {
    public static final void d(int i, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        final int i6;
        Composer composerD = composer.D(-1314355989);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i5 = i2 | 6;
            i4 = i;
        } else if ((i2 & 6) == 0) {
            i4 = i;
            i5 = (composerD.z(i4) ? 4 : 2) | i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        if (composerD.g((i5 & 3) != 2, i5 & 1)) {
            i6 = i7 != 0 ? 2500 : i4;
            if (d.P()) {
                d.Y(-1314355989, i5, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedProgressIndicator (AnimatedProgressIndicator.kt:28)");
            }
            q0 q0VarG = v0.g("PROGRESS_INDICATOR_ANIMATION", composerD, 6, 0);
            final ChatFeedBranding chatFeed = k.j(u7.a, composerD, u7.b).getChatFeed();
            u2 u2VarL = l.l(i6, 0, g0.e(), 2, (Object) null);
            f1 f1Var = f1.Restart;
            o0 o0VarE = l.e(u2VarL, f1Var, 0L, 4, (Object) null);
            int i8 = q0.f;
            int i9 = o0.d;
            final n3 n3VarC = v0.c(q0VarG, 0.0f, 360.0f, o0VarE, "PROGRESS_INDICATOR_ANIMATION", composerD, i8 | 25008 | (i9 << 9), 0);
            final n3 n3VarC2 = v0.c(q0VarG, 360.0f, 0.0f, l.e(l.l(i6, 0, g0.e(), 2, (Object) null), f1Var, 0L, 4, (Object) null), "PROGRESS_INDICATOR_ANIMATION", composerD, i8 | 25008 | (i9 << 9), 0);
            Modifier.a aVar = Modifier.a;
            Modifier modifierC = g3.C(aVar, (e) null, false, 3, (Object) null);
            d0 d0VarI = p.i(e.a.e(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierC);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            a.b bVar = a.b.a;
            Modifier modifierR = g3.r(aVar, bVar.c());
            a.c cVar = a.c.a;
            Modifier modifierN = o2.n(modifierR, cVar.c());
            boolean zChanged = composerD.changed(chatFeed) | composerD.changed(n3VarC);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: zj0.e
                    public final Object invoke(Object obj) {
                        return C0111h.g(chatFeed, n3VarC, (f) obj);
                    }
                };
                composerD.I(objO);
            }
            w.b(modifierN, (Function1) objO, composerD, 6);
            Modifier modifierN2 = o2.n(g3.r(aVar, bVar.a()), cVar.c());
            boolean zChanged2 = composerD.changed(chatFeed) | composerD.changed(n3VarC2);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: zj0.f
                    public final Object invoke(Object obj) {
                        return C0111h.h(chatFeed, n3VarC2, (g2.f) obj);
                    }
                };
                composerD.I(objO2);
            }
            w.b(modifierN2, (Function1) objO2, composerD, 6);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            i6 = i4;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return C0111h.i(i6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float e(n3<Float> n3Var) {
        return ((Number) n3Var.getValue()).floatValue();
    }

    private static final float f(n3<Float> n3Var) {
        return ((Number) n3Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ChatFeedBranding chatFeedBranding, n3 n3Var, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.l0(fVar, chatFeedBranding.getProgressIndicatorIconOuter(), e(n3Var), 270.0f, false, 0L, 0L, 0.0f, new g2.k(8.0f, 0.0f, z1.a.c(), 0, (l1) null, 26, (DefaultConstructorMarker) null), (j0) null, 0, 880, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ChatFeedBranding chatFeedBranding, n3 n3Var, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.l0(fVar, chatFeedBranding.getProgressIndicatorIconInner(), f(n3Var), 180.0f, false, 0L, 0L, 0.0f, new g2.k(8.0f, 0.0f, z1.a.c(), 0, (l1) null, 26, (DefaultConstructorMarker) null), (j0) null, 0, 880, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(int i, int i2, int i3, Composer composer, int i4) {
        d(i, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
