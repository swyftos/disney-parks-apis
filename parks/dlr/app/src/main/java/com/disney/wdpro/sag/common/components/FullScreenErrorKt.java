package com.disney.wdpro.sag.common.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.components.FullScreenErrorKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import g3.u;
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
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.d;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import xp.a;
import xp.b;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;", "model", "Lkotlin/Function0;", "", "onCloseClick", "Landroidx/compose/ui/e;", "modifier", "FullScreenErrorToolbar", "(Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;", "FullScreenError", "(Lcom/disney/wdpro/sag/common/components/FullScreenErrorModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "FullScreenErrorPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullScreenError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullScreenError.kt\ncom/disney/wdpro/sag/common/components/FullScreenErrorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,200:1\n113#2:201\n113#2:292\n99#3:202\n96#3,9:203\n106#3:254\n80#4,6:212\n87#4,3:227\n90#4,2:236\n94#4:253\n80#4,6:265\n87#4,3:280\n90#4,2:289\n94#4:301\n391#5,9:218\n400#5:238\n401#5,2:251\n391#5,9:271\n400#5:291\n401#5,2:299\n4360#6,6:230\n4360#6,6:283\n1282#7,6:239\n1282#7,6:245\n1282#7,6:293\n1282#7,6:303\n87#8:255\n84#8,9:256\n94#8:302\n*S KotlinDebug\n*F\n+ 1 FullScreenError.kt\ncom/disney/wdpro/sag/common/components/FullScreenErrorKt\n*L\n99#1:201\n159#1:292\n96#1:202\n96#1:203,9\n96#1:254\n96#1:212,6\n96#1:227,3\n96#1:236,2\n96#1:253\n150#1:265,6\n150#1:280,3\n150#1:289,2\n150#1:301\n96#1:218,9\n96#1:238\n96#1:251,2\n150#1:271,9\n150#1:291\n150#1:299,2\n96#1:230,6\n150#1:283,6\n106#1:239,6\n110#1:245,6\n161#1:293,6\n195#1:303,6\n150#1:255\n150#1:256,9\n150#1:302\n*E\n"})
public final class FullScreenErrorKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:55:0x0161  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void FullScreenError(@NotNull final FullScreenErrorModel fullScreenErrorModel, @NotNull final Function0<Unit> function0, @Nullable e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        e eVar2;
        boolean z;
        m mVar2;
        final e eVar3;
        w3 w3VarC;
        i0.a aVar;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        boolean zChanged;
        Object objN;
        e eVar4;
        e eVar5;
        Intrinsics.checkNotNullParameter(fullScreenErrorModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onCloseClick");
        m mVarA2 = mVar.A(665327402);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(fullScreenErrorModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar2 = e.a;
                }
                if (w.P()) {
                    w.Y(665327402, i3, -1, "com.disney.wdpro.sag.common.components.FullScreenError (FullScreenError.kt:148)");
                }
                e eVarF = i3.f(eVar2, 0.0f, 1, (Object) null);
                aVar = i0.b;
                e eVarA = x2.a(h.d(eVarF, aVar.k(), (x1) null, 2, (Object) null), FullScreenErrorTestTags.SCREEN);
                d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarA);
                g.a aVar2 = g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                FullScreenErrorToolbar(fullScreenErrorModel.getToolbar(), function0, p2.r(e.a, 0.0f, x3.h.h(16), 0.0f, 0.0f, 13, (Object) null), mVarA2, (i3 & 112) | 384, 0);
                zChanged = mVarA2.changed(fullScreenErrorModel.getTitle()) | mVarA2.changed(fullScreenErrorModel.getMessage()) | mVarA2.changed(fullScreenErrorModel.getButtonLabel());
                objN = mVarA2.N();
                if (!zChanged || objN == m.a.a()) {
                    eVar4 = eVar2;
                    mVar2 = mVarA2;
                    eVar5 = null;
                    rp.e eVar6 = new rp.e(y.n(PeptasiaIconsKt.WARNING_ICON, ""), a.o(), x3.w.i(34), aVar.k(), fullScreenErrorModel.getTitle(), 0L, 0L, fullScreenErrorModel.getMessage(), a.y(), 0L, fullScreenErrorModel.getButtonLabel(), true, function0, 608, (DefaultConstructorMarker) null);
                    mVar2.G(eVar6);
                    objN = eVar6;
                } else {
                    mVar2 = mVarA2;
                    eVar4 = eVar2;
                    eVar5 = null;
                }
                d.d(eVar5, (rp.e) objN, mVar2, rp.e.$stable << 3, 1);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j60.c
                    public final Object invoke(Object obj, Object obj2) {
                        return FullScreenErrorKt.FullScreenError$lambda$1(fullScreenErrorModel, function0, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = e.a;
            }
            if (w.P()) {
                w.Y(665327402, i3, -1, "com.disney.wdpro.sag.common.components.FullScreenError (FullScreenError.kt:148)");
            }
            e eVarF2 = i3.f(eVar2, 0.0f, 1, (Object) null);
            aVar = i0.b;
            e eVarA2 = x2.a(h.d(eVarF2, aVar.k(), (x1) null, 2, (Object) null), FullScreenErrorTestTags.SCREEN);
            d0 d0VarA2 = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, eVarA2);
            g.a aVar3 = g.k0;
            function0A = aVar3.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            g0 g0Var2 = g0.a;
            FullScreenErrorToolbar(fullScreenErrorModel.getToolbar(), function0, p2.r(e.a, 0.0f, x3.h.h(16), 0.0f, 0.0f, 13, (Object) null), mVarA2, (i3 & 112) | 384, 0);
            zChanged = mVarA2.changed(fullScreenErrorModel.getTitle()) | mVarA2.changed(fullScreenErrorModel.getMessage()) | mVarA2.changed(fullScreenErrorModel.getButtonLabel());
            objN = mVarA2.N();
            if (zChanged) {
                eVar4 = eVar2;
                mVar2 = mVarA2;
                eVar5 = null;
                rp.e eVar7 = new rp.e(y.n(PeptasiaIconsKt.WARNING_ICON, ""), a.o(), x3.w.i(34), aVar.k(), fullScreenErrorModel.getTitle(), 0L, 0L, fullScreenErrorModel.getMessage(), a.y(), 0L, fullScreenErrorModel.getButtonLabel(), true, function0, 608, (DefaultConstructorMarker) null);
                mVar2.G(eVar7);
                objN = eVar7;
            } else {
                eVar4 = eVar2;
                mVar2 = mVarA2;
                eVar5 = null;
                rp.e eVar8 = new rp.e(y.n(PeptasiaIconsKt.WARNING_ICON, ""), a.o(), x3.w.i(34), aVar.k(), fullScreenErrorModel.getTitle(), 0L, 0L, fullScreenErrorModel.getMessage(), a.y(), 0L, fullScreenErrorModel.getButtonLabel(), true, function0, 608, (DefaultConstructorMarker) null);
                mVar2.G(eVar8);
                objN = eVar8;
            }
            d.d(eVar5, (rp.e) objN, mVar2, rp.e.$stable << 3, 1);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j60.c
                public final Object invoke(Object obj, Object obj2) {
                    return FullScreenErrorKt.FullScreenError$lambda$1(fullScreenErrorModel, function0, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenError$lambda$1(FullScreenErrorModel fullScreenErrorModel, Function0 function0, e eVar, int i, int i2, m mVar, int i3) {
        FullScreenError(fullScreenErrorModel, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void FullScreenErrorPreview(m mVar, final int i) {
        m mVarA = mVar.A(-1605723497);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1605723497, i, -1, "com.disney.wdpro.sag.common.components.FullScreenErrorPreview (FullScreenError.kt:184)");
            }
            FullScreenErrorModel fullScreenErrorModel = new FullScreenErrorModel(new FullScreenErrorToolbarModel("Merchandise Mobile Checkout", null, null, 6, null), "Something Went Wrong", "Sorry, an error has occurred and the page could not be loaded. Please try again later.", MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_CLOSE);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function0() { // from class: j60.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            FullScreenError(fullScreenErrorModel, (Function0) objN, null, mVarA, 48, 4);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j60.b
                public final Object invoke(Object obj, Object obj2) {
                    return FullScreenErrorKt.FullScreenErrorPreview$lambda$1(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenErrorPreview$lambda$1(int i, m mVar, int i2) {
        FullScreenErrorPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0150  */
    /* JADX WARN: Code duplicated, block: B:80:0x0266  */
    /* JADX WARN: Code duplicated, block: B:83:0x0272  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    private static final void FullScreenErrorToolbar(final FullScreenErrorToolbarModel fullScreenErrorToolbarModel, final Function0<Unit> function0, e eVar, m mVar, final int i, final int i2) {
        int i3;
        e eVar2;
        boolean z;
        m mVar2;
        final e eVar3;
        w3 w3VarC;
        e eVar4;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        boolean z2;
        Object objN;
        boolean z3;
        Object objN2;
        int iN;
        m mVarA2 = mVar.A(-1266196576);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(fullScreenErrorToolbarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-1266196576, i3, -1, "com.disney.wdpro.sag.common.components.FullScreenErrorToolbar (FullScreenError.kt:94)");
                }
                e eVarA = x2.a(p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(12)), FullScreenErrorTestTags.TOOLBAR);
                d0 d0VarB = c3.b(j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarA);
                g.a aVar = g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                g3 g3Var = g3.a;
                e.a aVar2 = e.a;
                e eVarA2 = x2.a(aVar2, FullScreenErrorTestTags.TOOLBAR_CLOSE_BUTTON);
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA2.N();
                if (z2 || objN == m.a.a()) {
                    objN = new Function1() { // from class: j60.d
                        public final Object invoke(Object obj) {
                            return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$0$0(fullScreenErrorToolbarModel, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarC = u.c(eVarA2, (Function1) objN);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA2.N();
                if (z3 || objN2 == m.a.a()) {
                    objN2 = new Function0() { // from class: j60.e
                        public final Object invoke() {
                            return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$1$0(function0);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarJ = z.j(eVarC, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                iN = y.n(fullScreenErrorToolbarModel.getIcon(), "");
                if (iN >= 0 || iN > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + iN);
                }
                e eVar5 = eVar4;
                mVar2 = mVarA2;
                oa.l(String.valueOf((char) iN), eVarJ, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(b.a(), a.c(), x3.w.i(17), (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, 0, 0, 65532);
                oa.l(fullScreenErrorToolbarModel.getTitle(), x2.a(f3.d(g3Var, aVar2, 1.0f, false, 2, (Object) null), FullScreenErrorTestTags.TOOLBAR_TITLE), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, b.h(), mVar2, 0, 0, 65020);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j60.f
                    public final Object invoke(Object obj, Object obj2) {
                        return FullScreenErrorKt.FullScreenErrorToolbar$lambda$1(fullScreenErrorToolbarModel, function0, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(-1266196576, i3, -1, "com.disney.wdpro.sag.common.components.FullScreenErrorToolbar (FullScreenError.kt:94)");
            }
            e eVarA3 = x2.a(p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(12)), FullScreenErrorTestTags.TOOLBAR);
            d0 d0VarB2 = c3.b(j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, eVarA3);
            g.a aVar3 = g.k0;
            function0A = aVar3.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            g3 g3Var2 = g3.a;
            e.a aVar4 = e.a;
            e eVarA4 = x2.a(aVar4, FullScreenErrorTestTags.TOOLBAR_CLOSE_BUTTON);
            if ((i3 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA2.N();
            if (z2) {
                objN = new Function1() { // from class: j60.d
                    public final Object invoke(Object obj) {
                        return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$0$0(fullScreenErrorToolbarModel, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: j60.d
                    public final Object invoke(Object obj) {
                        return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$0$0(fullScreenErrorToolbarModel, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            e eVarC2 = u.c(eVarA4, (Function1) objN);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN2 = mVarA2.N();
            if (z3) {
                objN2 = new Function0() { // from class: j60.e
                    public final Object invoke() {
                        return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$1$0(function0);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: j60.e
                    public final Object invoke() {
                        return FullScreenErrorKt.FullScreenErrorToolbar$lambda$0$1$0(function0);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarJ2 = z.j(eVarC2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
            iN = y.n(fullScreenErrorToolbarModel.getIcon(), "");
            if (iN >= 0) {
            }
            throw new IllegalArgumentException("Invalid Char code: " + iN);
        }
        mVar2 = mVarA2;
        mVar2.n();
        eVar3 = eVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j60.f
                public final Object invoke(Object obj, Object obj2) {
                    return FullScreenErrorKt.FullScreenErrorToolbar$lambda$1(fullScreenErrorToolbarModel, function0, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenErrorToolbar$lambda$0$0$0(FullScreenErrorToolbarModel fullScreenErrorToolbarModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        FullScreenErrorToolbarAccessibility accessibility = fullScreenErrorToolbarModel.getAccessibility();
        String icon = accessibility != null ? accessibility.getIcon() : null;
        if (icon == null) {
            icon = "";
        }
        g3.d0.f0(g0Var, icon);
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenErrorToolbar$lambda$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenErrorToolbar$lambda$1(FullScreenErrorToolbarModel fullScreenErrorToolbarModel, Function0 function0, e eVar, int i, int i2, m mVar, int i3) {
        FullScreenErrorToolbar(fullScreenErrorToolbarModel, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
