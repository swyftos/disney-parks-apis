package com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.components;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.w2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.components.SipAndSavorLearnMoreScreenKt;
import d0.w0;
import e3.a;
import i1.jg;
import j3.g3;
import j3.o0;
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
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "SipAndSavorLearnMoreScreen", "(Ljava/lang/String;Ln1/m;I)V", "SipAndSavorLearnMoreScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSipAndSavorLearnMoreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SipAndSavorLearnMoreScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/components/SipAndSavorLearnMoreScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,61:1\n87#2:62\n84#2,9:63\n94#2:102\n80#3,6:72\n87#3,3:87\n90#3,2:96\n94#3:101\n391#4,9:78\n400#4,3:98\n4360#5,6:90\n*S KotlinDebug\n*F\n+ 1 SipAndSavorLearnMoreScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/components/SipAndSavorLearnMoreScreenKt\n*L\n28#1:62\n28#1:63,9\n28#1:102\n28#1:72,6\n28#1:87,3\n28#1:96,2\n28#1:101\n28#1:78,9\n28#1:98,3\n28#1:90,6\n*E\n"})
public final class SipAndSavorLearnMoreScreenKt {
    public static final void SipAndSavorLearnMoreScreen(@NotNull final String str, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(str, "contentText");
        m mVarA = mVar.A(-1935370573);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1935370573, i2, -1, "com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.components.SipAndSavorLearnMoreScreen (SipAndSavorLearnMoreScreen.kt:25)");
            }
            w2 w2VarD = l2.d(0, mVarA, 0, 1);
            e.a aVar = e.a;
            e eVarI = l2.i(aVar, w2VarD, false, (w0) null, false, 14, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarI);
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            float fA = e3.e.a(R.dimen.margin_normal, mVarA, 0);
            mVar2 = mVarA;
            jg.j(str, p2.r(i3.h(aVar, 0.0f, 1, (Object) null), fA, fA, fA, 0.0f, 8, (Object) null), 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(a.a(R.color.text_dark_blue, mVarA, 0), x3.w.h(e3.e.a(R.dimen.font_size_B2, mVarA, 0)), (e0) null, (z) null, (a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null), mVar2, i2 & 14, 0, 131068);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: v30.b
                public final Object invoke(Object obj, Object obj2) {
                    return SipAndSavorLearnMoreScreenKt.SipAndSavorLearnMoreScreen$lambda$1(str, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SipAndSavorLearnMoreScreen$lambda$1(String str, int i, m mVar, int i2) {
        SipAndSavorLearnMoreScreen(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SipAndSavorLearnMoreScreenPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1763508732);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1763508732, i, -1, "com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.components.SipAndSavorLearnMoreScreenPreview (SipAndSavorLearnMoreScreen.kt:58)");
            }
            SipAndSavorLearnMoreScreen("some text", mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: v30.a
                public final Object invoke(Object obj, Object obj2) {
                    return SipAndSavorLearnMoreScreenKt.SipAndSavorLearnMoreScreenPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SipAndSavorLearnMoreScreenPreview$lambda$0(int i, m mVar, int i2) {
        SipAndSavorLearnMoreScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
