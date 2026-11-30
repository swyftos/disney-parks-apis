package rp;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import g3.u;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.g3;
import n3.z;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lrp/e;", "model", StringUtils.EMPTY, "d", "(Landroidx/compose/ui/e;Lrp/e;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorScreen.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/error/ErrorScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,163:1\n113#2:164\n113#2:204\n113#2:248\n113#2:253\n113#2:254\n113#2:255\n113#2:256\n87#3,6:165\n87#3:211\n84#3,9:212\n94#3:252\n94#3:260\n80#4,6:171\n87#4,3:186\n90#4,2:195\n80#4,6:221\n87#4,3:236\n90#4,2:245\n94#4:251\n94#4:259\n391#5,9:177\n400#5:197\n391#5,9:227\n400#5:247\n401#5,2:249\n401#5,2:257\n4360#6,6:189\n4360#6,6:239\n1282#7,6:198\n1282#7,6:205\n1282#7,6:261\n1282#7,6:267\n*S KotlinDebug\n*F\n+ 1 ErrorScreen.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/error/ErrorScreenKt\n*L\n48#1:164\n64#1:204\n77#1:248\n95#1:253\n99#1:254\n102#1:255\n107#1:256\n43#1:165,6\n65#1:211\n65#1:212,9\n65#1:252\n43#1:260\n43#1:171,6\n43#1:186,3\n43#1:195,2\n65#1:221,6\n65#1:236,3\n65#1:245,2\n65#1:251\n43#1:259\n43#1:177,9\n43#1:197\n65#1:227,9\n65#1:247\n65#1:249,2\n43#1:257,2\n43#1:189,6\n65#1:239,6\n58#1:198,6\n67#1:205,6\n141#1:261,6\n159#1:267,6\n*E\n"})
public final class d {
    public static final void d(@Nullable androidx.compose.ui.e eVar, @NotNull final ErrorScreenModel errorScreenModel, @Nullable m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        m mVar2;
        Intrinsics.checkNotNullParameter(errorScreenModel, "model");
        m mVarA = mVar.A(-1713929559);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(errorScreenModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-1713929559, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.error.ErrorScreen (ErrorScreen.kt:41)");
            }
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.f(h.d(x2.a(eVar3, "error_screen_container"), errorScreenModel.getBackgroundColor(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
            j jVar = j.a;
            j.f fVarE = jVar.e();
            b2.e.a aVar = b2.e.a;
            d0 d0VarA = c0.a(fVarE, aVar.g(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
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
            if (errorScreenModel.getCtaText() == null || !errorScreenModel.getCtaIsPrimary()) {
                mVarA.s(-137025501);
            } else {
                mVarA.s(-134868955);
                l3.a(f0.c(g0Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), mVarA, 0);
            }
            mVarA.q();
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(aVar3, "error_screen_icon");
            Object objN = mVarA.N();
            m.a aVar4 = m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: rp.a
                    public final Object invoke(Object obj) {
                        return d.e((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarC = u.c(eVarA, (Function1) objN);
            int peptasiaCode = errorScreenModel.getPeptasiaCode();
            if (peptasiaCode < 0 || peptasiaCode > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + peptasiaCode);
            }
            androidx.compose.ui.e eVar4 = eVar3;
            oa.l(String.valueOf((char) peptasiaCode), eVarC, errorScreenModel.getPeptasiaColor(), errorScreenModel.getPeptasiaSize(), (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.a(), mVarA, 0, 1572864, 65520);
            l3.a(i3.r(aVar3, x3.h.h(f)), mVarA, 6);
            b2.e.b bVarG = aVar.g();
            Object objN2 = mVarA.N();
            if (objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: rp.b
                    public final Object invoke(Object obj) {
                        return d.f((g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarE2 = u.e(aVar3, true, (Function1) objN2);
            d0 d0VarA2 = c0.a(jVar.k(), bVarG, mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarE2);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar2.f());
            String title = errorScreenModel.getTitle();
            if (title == null) {
                mVarA.s(-631201460);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(-631201459);
                mVar2 = mVarA;
                oa.l(title, p2.r(x2.a(aVar3, "error_screen_title"), 0.0f, 0.0f, 0.0f, x3.h.h(f), 7, (Object) null), errorScreenModel.getTitleColor(), 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(g3.k(), 0L, errorScreenModel.getTitleSize(), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVar2, 48, 0, 65016);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            oa.l(errorScreenModel.getCopy(), x2.a(aVar3, "error_screen_copy"), errorScreenModel.getCopyColor(), 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(g3.o(), 0L, errorScreenModel.getCopySize(), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVar2, 48, 0, 65016);
            mVarA = mVar2;
            mVarA.i();
            if (errorScreenModel.getCtaText() == null || errorScreenModel.i() == null) {
                mVarA.s(-137025501);
            } else {
                mVarA.s(-133444257);
                if (errorScreenModel.getCtaIsPrimary()) {
                    mVarA.s(-133421224);
                    l3.a(f0.c(g0Var, aVar3, 1.0f, false, 2, (Object) null), mVarA, 0);
                    r.c(i3.i(i3.h(x2.a(aVar3, "error_screen_cta_button"), 0.0f, 1, (Object) null), x3.h.h(44)), null, errorScreenModel.getCtaText(), 0L, errorScreenModel.i(), false, false, null, mVarA, 6, 234);
                    mVarA = mVarA;
                    l3.a(i3.i(aVar3, x3.h.h(20)), mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(-132950613);
                    l3.a(i3.k(aVar3, x3.h.h(24), 0.0f, 2, (Object) null), mVarA, 6);
                    kotlin.u.c(i3.i(i3.h(x2.a(aVar3, "error_screen_cta_button"), 0.0f, 1, (Object) null), x3.h.h(44)), null, errorScreenModel.getCtaText(), 0L, errorScreenModel.i(), false, false, mVarA, 6, 106);
                    mVarA.q();
                }
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rp.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(eVar2, errorScreenModel, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, ErrorScreenModel errorScreenModel, int i, int i2, m mVar, int i3) {
        d(eVar, errorScreenModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
