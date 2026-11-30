package com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.q0;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreenKt;
import com.disney.wdpro.opp.dine.util.StringExtKt;
import e3.a;
import fq.r;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import nq.b;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.s;
import u3.u;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a)\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;", "model", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPrimaryButton", "MobileOrderTimeUpScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "MobileOrderTimeUpScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderTimeUpScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderTimeUpScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,112:1\n1282#2,6:113\n1282#2,6:191\n1282#2,6:203\n113#3:119\n113#3:190\n113#3:197\n113#3:202\n70#4:120\n67#4,9:121\n77#4:212\n80#5,6:130\n87#5,3:145\n90#5,2:154\n80#5,6:163\n87#5,3:178\n90#5,2:187\n94#5:200\n94#5:211\n391#6,9:136\n400#6:156\n391#6,9:169\n400#6:189\n401#6,2:198\n401#6,2:209\n4360#7,6:148\n4360#7,6:181\n87#8,6:157\n94#8:201\n*S KotlinDebug\n*F\n+ 1 MobileOrderTimeUpScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenKt\n*L\n47#1:113,6\n80#1:191,6\n95#1:203,6\n53#1:119\n71#1:190\n84#1:197\n91#1:202\n49#1:120\n49#1:121,9\n49#1:212\n49#1:130,6\n49#1:145,3\n49#1:154,2\n56#1:163,6\n56#1:178,3\n56#1:187,2\n56#1:200\n49#1:211\n49#1:136,9\n49#1:156\n56#1:169,9\n56#1:189\n56#1:198,2\n49#1:209,2\n49#1:148,6\n56#1:181,6\n56#1:157,6\n56#1:201\n*E\n"})
public final class MobileOrderTimeUpScreenKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0169  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:76:0x033e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0340  */
    /* JADX WARN: Code duplicated, block: B:84:0x0354  */
    /* JADX WARN: Code duplicated, block: B:88:0x037c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0380  */
    /* JADX WARN: Code duplicated, block: B:92:0x038c  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderTimeUpScreen(@Nullable final MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, @Nullable Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        m mVar2;
        final Function0<Unit> function2;
        w3 w3VarC;
        Function0<Unit> function3;
        e.a aVar;
        b2.e.a aVar2;
        int iHashCode;
        g.a aVar3;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        w wVar;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        int i4;
        Function0<Unit> function4;
        boolean z2;
        Object objN;
        boolean z3;
        Object objN2;
        Object objN3;
        m mVarA3 = mVar.A(-1367069979);
        if ((i & 6) == 0) {
            i3 = i | (mVarA3.changed(mobileOrderTimeUpScreenModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= mVarA3.P(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i5 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == m.a.a()) {
                        objN3 = new Function0() { // from class: x30.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function3 = (Function0) objN3;
                } else {
                    function3 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1367069979, i3, -1, "com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreen (MobileOrderTimeUpScreen.kt:47)");
                }
                aVar = e.a;
                float f = 16;
                e eVarR = p2.r(i3.f(h.d(aVar, i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(f), 2, (Object) null);
                aVar2 = b2.e.a;
                d0 d0VarI = q.i(aVar2.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF = mVarA3.f();
                e eVarE = c.e(mVarA3, eVarR);
                aVar3 = g.k0;
                function0A = aVar3.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                wVar = w.a;
                if (mobileOrderTimeUpScreenModel == null) {
                    mVarA3.s(-1670425334);
                    mVarA3.q();
                    function2 = function3;
                    mVar2 = mVarA3;
                } else {
                    mVarA3.s(-1670425333);
                    b2.e.b bVarG = aVar2.g();
                    j.f fVarE = j.a.e();
                    e eVarH = wVar.h(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.e());
                    d0 d0VarA = c0.a(fVarE, bVarG, mVarA3, 54);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    e eVarE2 = c.e(mVarA3, eVarH);
                    function0A2 = aVar3.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA, aVar3.e());
                    z4.b(mVarA2, i0VarF2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar3.f());
                    g0 g0Var = g0.a;
                    String strA = e3.h.a(R.string.icon_alert, mVarA3, 0);
                    long jA = a.a(R.color.hr_gray, mVarA3, 0);
                    u3.j.a aVar4 = u3.j.b;
                    i4 = i3;
                    function4 = function3;
                    oa.l(strA, i3.h(aVar, 0.0f, 1, (Object) null), jA, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(b.a(), 0L, x3.w.i(36), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null), mVarA3, 48, 0, 65016);
                    l3.a(i3.k(aVar, x3.h.h(24), 0.0f, 2, (Object) null), mVarA3, 6);
                    String bodyMessage = mobileOrderTimeUpScreenModel.getBodyMessage();
                    n3.m mVarD = nq.c.d();
                    long jA2 = a.a(R.color.sb_NB, mVarA3, 0);
                    long jI = x3.w.i(16);
                    int iA = aVar4.a();
                    e eVarB = q0.b(aVar, true, (f0.m) null, 2, (Object) null);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA3.N();
                    if (z2 || objN == m.a.a()) {
                        objN = new Function1() { // from class: x30.c
                            public final Object invoke(Object obj) {
                                return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$0$0$0(mobileOrderTimeUpScreenModel, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    oa.l(bodyMessage, g3.u.c(eVarB, (Function1) objN), jA2, jI, (z) null, (e0) null, mVarD, 0L, (k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA3, 3072, 0, 130480);
                    l3.a(i3.k(aVar, x3.h.h(52), 0.0f, 2, (Object) null), mVarA3, 6);
                    mVarA3.i();
                    e eVarH2 = wVar.h(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(58)), aVar2.b());
                    String primaryButtonText = mobileOrderTimeUpScreenModel.getPrimaryButtonText();
                    long jI2 = x3.w.i(16);
                    if ((i4 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA3.N();
                    if (!z3 || objN2 == m.a.a()) {
                        function2 = function4;
                        objN2 = new Function0() { // from class: x30.d
                            public final Object invoke() {
                                return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$1$0(function2);
                            }
                        };
                        mVarA3.G(objN2);
                    } else {
                        function2 = function4;
                    }
                    r.c(eVarH2, (s2) null, primaryButtonText, jI2, (Function0) objN2, false, false, (g3) null, mVarA3, 3072, 226);
                    mVar2 = mVarA3;
                    Unit unit = Unit.INSTANCE;
                    mVar2.q();
                }
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                function2 = function1;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: x30.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$2(mobileOrderTimeUpScreenModel, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i5 != 0) {
                objN3 = mVarA3.N();
                if (objN3 == m.a.a()) {
                    objN3 = new Function0() { // from class: x30.b
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN3);
                }
                function3 = (Function0) objN3;
            } else {
                function3 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-1367069979, i3, -1, "com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreen (MobileOrderTimeUpScreen.kt:47)");
            }
            aVar = e.a;
            float f2 = 16;
            e eVarR2 = p2.r(i3.f(h.d(aVar, i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f2), 0.0f, x3.h.h(f2), x3.h.h(f2), 2, (Object) null);
            aVar2 = b2.e.a;
            d0 d0VarI2 = q.i(aVar2.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF3 = mVarA3.f();
            e eVarE3 = c.e(mVarA3, eVarR2);
            aVar3 = g.k0;
            function0A = aVar3.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarI2, aVar3.e());
            z4.b(mVarA, i0VarF3, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE3, aVar3.f());
            wVar = w.a;
            if (mobileOrderTimeUpScreenModel == null) {
                mVarA3.s(-1670425334);
                mVarA3.q();
                function2 = function3;
                mVar2 = mVarA3;
            } else {
                mVarA3.s(-1670425333);
                b2.e.b bVarG2 = aVar2.g();
                j.f fVarE2 = j.a.e();
                e eVarH3 = wVar.h(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.e());
                d0 d0VarA2 = c0.a(fVarE2, bVarG2, mVarA3, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                e eVarE4 = c.e(mVarA3, eVarH3);
                function0A2 = aVar3.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA2, aVar3.e());
                z4.b(mVarA2, i0VarF4, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE4, aVar3.f());
                g0 g0Var2 = g0.a;
                String strA2 = e3.h.a(R.string.icon_alert, mVarA3, 0);
                long jA3 = a.a(R.color.hr_gray, mVarA3, 0);
                u3.j.a aVar5 = u3.j.b;
                i4 = i3;
                function4 = function3;
                oa.l(strA2, i3.h(aVar, 0.0f, 1, (Object) null), jA3, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(b.a(), 0L, x3.w.i(36), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null), mVarA3, 48, 0, 65016);
                l3.a(i3.k(aVar, x3.h.h(24), 0.0f, 2, (Object) null), mVarA3, 6);
                String bodyMessage2 = mobileOrderTimeUpScreenModel.getBodyMessage();
                n3.m mVarD2 = nq.c.d();
                long jA4 = a.a(R.color.sb_NB, mVarA3, 0);
                long jI3 = x3.w.i(16);
                int iA2 = aVar5.a();
                e eVarB2 = q0.b(aVar, true, (f0.m) null, 2, (Object) null);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    objN = new Function1() { // from class: x30.c
                        public final Object invoke(Object obj) {
                            return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$0$0$0(mobileOrderTimeUpScreenModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                } else {
                    objN = new Function1() { // from class: x30.c
                        public final Object invoke(Object obj) {
                            return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$0$0$0(mobileOrderTimeUpScreenModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                oa.l(bodyMessage2, g3.u.c(eVarB2, (Function1) objN), jA4, jI3, (z) null, (e0) null, mVarD2, 0L, (k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA3, 3072, 0, 130480);
                l3.a(i3.k(aVar, x3.h.h(52), 0.0f, 2, (Object) null), mVarA3, 6);
                mVarA3.i();
                e eVarH4 = wVar.h(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(58)), aVar2.b());
                String primaryButtonText2 = mobileOrderTimeUpScreenModel.getPrimaryButtonText();
                long jI4 = x3.w.i(16);
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA3.N();
                if (z3) {
                    function2 = function4;
                    objN2 = new Function0() { // from class: x30.d
                        public final Object invoke() {
                            return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$1$0(function2);
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    function2 = function4;
                    objN2 = new Function0() { // from class: x30.d
                        public final Object invoke() {
                            return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$1$0$1$0(function2);
                        }
                    };
                    mVarA3.G(objN2);
                }
                r.c(eVarH4, (s2) null, primaryButtonText2, jI4, (Function0) objN2, false, false, (g3) null, mVarA3, 3072, 226);
                mVar2 = mVarA3;
                Unit unit2 = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            function2 = function1;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: x30.e
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen$lambda$2(mobileOrderTimeUpScreenModel, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderTimeUpScreen$lambda$1$0$0$0$0(MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, StringExtKt.removeSpecialCharacters(mobileOrderTimeUpScreenModel.getBodyMessage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderTimeUpScreen$lambda$1$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderTimeUpScreen$lambda$2(MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, Function0 function0, int i, int i2, m mVar, int i3) {
        MobileOrderTimeUpScreen(mobileOrderTimeUpScreenModel, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderTimeUpScreenPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(1610418302);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1610418302, i, -1, "com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreenPreview (MobileOrderTimeUpScreen.kt:104)");
            }
            MobileOrderTimeUpScreen(new MobileOrderTimeUpScreenModel("We're sorry, but your session has expired and we weren't able to hold your selections", "Start a new order"), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: x30.a
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreenPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderTimeUpScreenPreview$lambda$0(int i, m mVar, int i2) {
        MobileOrderTimeUpScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
