package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "model", "Lkotlin/Function0;", "", "onCloseClick", "Landroidx/compose/ui/e;", "modifier", "StoreListToolbar", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "StoreListToolbarPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListToolbar.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,95:1\n113#2:96\n99#3:97\n96#3,9:98\n106#3:155\n80#4,6:107\n87#4,3:122\n90#4,2:131\n94#4:154\n391#5,9:113\n400#5:133\n401#5,2:152\n4360#6,6:125\n1282#7,6:134\n1282#7,6:140\n1282#7,6:146\n1282#7,6:156\n*S KotlinDebug\n*F\n+ 1 StoreListToolbar.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarKt\n*L\n55#1:96\n52#1:97\n52#1:98,9\n52#1:155\n52#1:107,6\n52#1:122,3\n52#1:131,2\n52#1:154\n52#1:113,9\n52#1:133\n52#1:152,2\n52#1:125,6\n65#1:134,6\n74#1:140,6\n77#1:146,6\n92#1:156,6\n*E\n"})
public final class StoreListToolbarKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:82:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void StoreListToolbar(@NotNull final StoreListToolbarModel storeListToolbarModel, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i4;
        Object objN;
        n1.m.a aVar;
        final String strB;
        boolean zChanged;
        Object objN2;
        boolean z2;
        Object objN3;
        int icon;
        Intrinsics.checkNotNullParameter(storeListToolbarModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onCloseClick");
        n1.m mVarA2 = mVar.A(1807578009);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(storeListToolbarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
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
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1807578009, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListToolbar (StoreListToolbar.kt:50)");
                }
                androidx.compose.ui.e eVarA = x2.a(p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(12)), StoreListTestTags.TOOLBAR);
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.a aVar2 = z2.g.k0;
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
                z4.b(mVarA, d0VarB, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g3 g3Var = g3.a;
                i4 = i3;
                String text = storeListToolbarModel.getText();
                j3.g3 g3VarH = xp.b.h();
                int iA = u3.j.b.a();
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarA2 = x2.a(f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null), StoreListTestTags.TOOLBAR_TITLE);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.h1
                        public final Object invoke(Object obj) {
                            return StoreListToolbarKt.StoreListToolbar$lambda$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVar5 = eVar4;
                oa.l(text, g3.u.f(eVarA2, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, g3VarH, mVarA2, 0, 0, 65020);
                strB = e3.h.b(R.string.scanngo_accessibility_link, new Object[]{e3.h.a(R.string.scanngo_store_list_uplift_accessibility_close_mmc, mVarA2, 0)}, mVarA2, 0);
                androidx.compose.ui.e eVarA3 = x2.a(aVar3, StoreListTestTags.TOOLBAR_CLOSE_BUTTON);
                zChanged = mVarA2.changed(strB);
                objN2 = mVarA2.N();
                if (zChanged || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.i1
                        public final Object invoke(Object obj) {
                            return StoreListToolbarKt.StoreListToolbar$lambda$0$1$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarC = g3.u.c(eVarA3, (Function1) objN2);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN3 = mVarA2.N();
                if (z2 || objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j1
                        public final Object invoke() {
                            return StoreListToolbarKt.StoreListToolbar$lambda$0$2$0(function0);
                        }
                    };
                    mVarA2.G(objN3);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarC, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                icon = storeListToolbarModel.getIcon();
                if (icon >= 0 || icon > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + icon);
                }
                mVar2 = mVarA2;
                oa.l(String.valueOf((char) icon), eVarJ, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.a(), xp.a.c(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, 0, 0, 65532);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k1
                    public final Object invoke(Object obj, Object obj2) {
                        return StoreListToolbarKt.StoreListToolbar$lambda$1(storeListToolbarModel, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1807578009, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListToolbar (StoreListToolbar.kt:50)");
            }
            androidx.compose.ui.e eVarA4 = x2.a(p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(12)), StoreListTestTags.TOOLBAR);
            x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA4);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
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
            z4.b(mVarA, d0VarB2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            g3 g3Var2 = g3.a;
            i4 = i3;
            String text2 = storeListToolbarModel.getText();
            j3.g3 g3VarH2 = xp.b.h();
            int iA2 = u3.j.b.a();
            androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA5 = x2.a(f3.d(g3Var2, aVar5, 1.0f, false, 2, (Object) null), StoreListTestTags.TOOLBAR_TITLE);
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.h1
                    public final Object invoke(Object obj) {
                        return StoreListToolbarKt.StoreListToolbar$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVar6 = eVar4;
            oa.l(text2, g3.u.f(eVarA5, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, g3VarH2, mVarA2, 0, 0, 65020);
            strB = e3.h.b(R.string.scanngo_accessibility_link, new Object[]{e3.h.a(R.string.scanngo_store_list_uplift_accessibility_close_mmc, mVarA2, 0)}, mVarA2, 0);
            androidx.compose.ui.e eVarA6 = x2.a(aVar5, StoreListTestTags.TOOLBAR_CLOSE_BUTTON);
            zChanged = mVarA2.changed(strB);
            objN2 = mVarA2.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.i1
                    public final Object invoke(Object obj) {
                        return StoreListToolbarKt.StoreListToolbar$lambda$0$1$0(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.i1
                    public final Object invoke(Object obj) {
                        return StoreListToolbarKt.StoreListToolbar$lambda$0$1$0(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.ui.e eVarC2 = g3.u.c(eVarA6, (Function1) objN2);
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN3 = mVarA2.N();
            if (z2) {
                objN3 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j1
                    public final Object invoke() {
                        return StoreListToolbarKt.StoreListToolbar$lambda$0$2$0(function0);
                    }
                };
                mVarA2.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j1
                    public final Object invoke() {
                        return StoreListToolbarKt.StoreListToolbar$lambda$0$2$0(function0);
                    }
                };
                mVarA2.G(objN3);
            }
            androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarC2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
            icon = storeListToolbarModel.getIcon();
            if (icon >= 0) {
            }
            throw new IllegalArgumentException("Invalid Char code: " + icon);
        }
        mVar2 = mVarA2;
        mVar2.n();
        eVar3 = eVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k1
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListToolbarKt.StoreListToolbar$lambda$1(storeListToolbarModel, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListToolbar$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListToolbar$lambda$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListToolbar$lambda$0$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListToolbar$lambda$1(StoreListToolbarModel storeListToolbarModel, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        StoreListToolbar(storeListToolbarModel, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void StoreListToolbarPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1273939049);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1273939049, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListToolbarPreview (StoreListToolbar.kt:85)");
            }
            StoreListToolbarModel storeListToolbarModel = new StoreListToolbarModel("Merchandise Mobile Checkout", com.disney.wdpro.fnb.commons.util.y.n("e33e", ""));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.f1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            StoreListToolbar(storeListToolbarModel, (Function0) objN, null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.g1
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListToolbarKt.StoreListToolbarPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListToolbarPreview$lambda$1(int i, n1.m mVar, int i2) {
        StoreListToolbarPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
