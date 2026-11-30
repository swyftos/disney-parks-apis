package p003jj0;

import a0.g0;
import a0.g1;
import a0.l;
import a0.o0;
import a0.q0;
import a0.v0;
import a0.v2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.z1;
import bk0.ChatFeedBranding;
import i1.z7;
import j2.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;
import zj0.a;
import zj0.k;

/* JADX INFO: renamed from: jj0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"", "animationDuration", "", "d", "(ILn1/m;II)V", "", "outerArc", "innerArc", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedProgressIndicator.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedProgressIndicatorKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,110:1\n70#2:111\n68#2,8:112\n77#2:162\n80#3,6:120\n87#3,3:135\n90#3,2:144\n94#3:161\n391#4,9:126\n400#4:146\n401#4,2:159\n4360#5,6:138\n1282#6,6:147\n1282#6,6:153\n85#7:163\n85#7:164\n*S KotlinDebug\n*F\n+ 1 AnimatedProgressIndicator.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/AnimatedProgressIndicatorKt\n*L\n55#1:111\n55#1:112,8\n55#1:162\n55#1:120,6\n55#1:135,3\n55#1:144,2\n55#1:161\n55#1:126,9\n55#1:146\n55#1:159,2\n55#1:138,6\n64#1:147,6\n82#1:153,6\n33#1:163\n44#1:164\n*E\n"})
public final class C0117h {
    public static final void d(int i, @Nullable m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        final int i6;
        m mVarA = mVar.A(-1314355989);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i5 = i2 | 6;
            i4 = i;
        } else if ((i2 & 6) == 0) {
            i4 = i;
            i5 = (mVarA.w(i4) ? 4 : 2) | i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        if (mVarA.e((i5 & 3) != 2, i5 & 1)) {
            i6 = i7 != 0 ? 2500 : i4;
            if (w.P()) {
                w.Y(-1314355989, i5, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.AnimatedProgressIndicator (AnimatedProgressIndicator.kt:28)");
            }
            q0 q0VarG = v0.g("PROGRESS_INDICATOR_ANIMATION", mVarA, 6, 0);
            final ChatFeedBranding chatFeed = k.j(z7.a, mVarA, z7.b).getChatFeed();
            v2 v2VarL = l.l(i6, 0, g0.e(), 2, (Object) null);
            g1 g1Var = g1.Restart;
            o0 o0VarE = l.e(v2VarL, g1Var, 0L, 4, (Object) null);
            int i8 = q0.f;
            int i9 = o0.d;
            final v4 v4VarC = v0.c(q0VarG, 0.0f, 360.0f, o0VarE, "PROGRESS_INDICATOR_ANIMATION", mVarA, i8 | 25008 | (i9 << 9), 0);
            final v4 v4VarC2 = v0.c(q0VarG, 360.0f, 0.0f, l.e(l.l(i6, 0, g0.e(), 2, (Object) null), g1Var, 0L, 4, (Object) null), "PROGRESS_INDICATOR_ANIMATION", mVarA, i8 | 25008 | (i9 << 9), 0);
            e.a aVar = e.a;
            e eVarC = i3.C(aVar, (b2.e) null, false, 3, (Object) null);
            d0 d0VarI = q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarC);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            a.b bVar = a.b.a;
            e eVarR = i3.r(aVar, bVar.c());
            a.c cVar = a.c.a;
            e eVarN = p2.n(eVarR, cVar.c());
            boolean zChanged = mVarA.changed(chatFeed) | mVarA.changed(v4VarC);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new Function1() { // from class: jj0.e
                    public final Object invoke(Object obj) {
                        return C0117h.g(chatFeed, v4VarC, (f) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.foundation.w.b(eVarN, (Function1) objN, mVarA, 6);
            e eVarN2 = p2.n(i3.r(aVar, bVar.a()), cVar.c());
            boolean zChanged2 = mVarA.changed(chatFeed) | mVarA.changed(v4VarC2);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: jj0.f
                    public final Object invoke(Object obj) {
                        return C0117h.h(chatFeed, v4VarC2, (j2.f) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.foundation.w.b(eVarN2, (Function1) objN2, mVarA, 6);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            i6 = i4;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return C0117h.i(i6, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float e(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    private static final float f(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ChatFeedBranding chatFeedBranding, v4 v4Var, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.B0(fVar, chatFeedBranding.getProgressIndicatorIconOuter(), e(v4Var), 270.0f, false, 0L, 0L, 0.0f, new j2.k(8.0f, 0.0f, z1.a.c(), 0, (l1) null, 26, (DefaultConstructorMarker) null), (j0) null, 0, 880, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ChatFeedBranding chatFeedBranding, v4 v4Var, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.B0(fVar, chatFeedBranding.getProgressIndicatorIconInner(), f(v4Var), 180.0f, false, 0L, 0L, 0.0f, new j2.k(8.0f, 0.0f, z1.a.c(), 0, (l1) null, 26, (DefaultConstructorMarker) null), (j0) null, 0, 880, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(int i, int i2, int i3, m mVar, int i4) {
        d(i, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
