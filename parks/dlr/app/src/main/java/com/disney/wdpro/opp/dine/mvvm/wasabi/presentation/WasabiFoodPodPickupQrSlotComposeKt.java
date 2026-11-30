package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.platform.g1;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import g3.g0;
import g3.u;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.b3;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;", "pickupUiState", "Lx3/h;", "qrSize", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onQrSlotSizePx", "Landroidx/compose/ui/e;", "modifier", "WasabiFoodPodPickupQrSlot-DzVHIIc", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsUiState;FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "WasabiFoodPodPickupQrSlot", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodPickupQrSlotCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodPickupQrSlotCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupQrSlotComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,128:1\n1282#2,6:129\n1282#2,6:137\n1282#2,6:180\n1282#2,6:186\n1282#2,6:233\n75#3:135\n1#4:136\n70#5:143\n68#5,8:144\n70#5:192\n67#5,9:193\n77#5:232\n77#5:242\n80#6,6:152\n87#6,3:167\n90#6,2:176\n80#6,6:202\n87#6,3:217\n90#6,2:226\n94#6:231\n94#6:241\n391#7,9:158\n400#7:178\n391#7,9:208\n400#7,3:228\n401#7,2:239\n4360#8,6:170\n4360#8,6:220\n113#9:179\n54#10:243\n59#10:245\n85#11:244\n90#11:246\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodPickupQrSlotCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupQrSlotComposeKt\n*L\n47#1:129,6\n72#1:137,6\n97#1:180,6\n103#1:186,6\n120#1:233,6\n56#1:135\n63#1:143\n63#1:144,8\n103#1:192\n103#1:193,9\n103#1:232\n63#1:242\n63#1:152,6\n63#1:167,3\n63#1:176,2\n103#1:202,6\n103#1:217,3\n103#1:226,2\n103#1:231\n63#1:241\n63#1:158,9\n63#1:178\n103#1:208,9\n103#1:228,3\n63#1:239,2\n63#1:170,6\n103#1:220,6\n97#1:179\n73#1:243\n73#1:245\n73#1:244\n73#1:246\n*E\n"})
public final class WasabiFoodPodPickupQrSlotComposeKt {
    /* JADX WARN: Code duplicated, block: B:100:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:101:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x030b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0311  */
    /* JADX WARN: Code duplicated, block: B:112:0x031d  */
    /* JADX WARN: Code duplicated, block: B:113:0x031f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0332  */
    /* JADX WARN: Code duplicated, block: B:119:0x0356  */
    /* JADX WARN: Code duplicated, block: B:122:0x0366  */
    /* JADX WARN: Code duplicated, block: B:124:0x036b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0375  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b  */
    /* JADX WARN: Code duplicated, block: B:88:0x025b  */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0274  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a6  */
    /* JADX INFO: renamed from: WasabiFoodPodPickupQrSlot-DzVHIIc, reason: not valid java name */
    public static final void m354WasabiFoodPodPickupQrSlotDzVHIIc(@NotNull final VendedOrderDetailsUiState vendedOrderDetailsUiState, final float f, @NotNull final Function1<? super Integer, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Object objN;
        n1.m.a aVar;
        com.disney.wdpro.support.radial_spinner.g gVar;
        final int iR1;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN2;
        b2.e.a aVar2;
        int iHashCode;
        z2.g.a aVar3;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.ui.e.a aVar4;
        androidx.compose.ui.e eVarN;
        final String strA;
        String strA2;
        String strA3;
        androidx.compose.ui.e eVar5;
        String str;
        Object objN3;
        boolean zChanged;
        Object objN4;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN5;
        Intrinsics.checkNotNullParameter(vendedOrderDetailsUiState, "pickupUiState");
        Intrinsics.checkNotNullParameter(function1, "onQrSlotSizePx");
        n1.m mVarA3 = mVar.A(1934992160);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(vendedOrderDetailsUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.u(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA3.P(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1934992160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodPickupQrSlot (WasabiFoodPodPickupQrSlotCompose.kt:45)");
                }
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    com.disney.wdpro.support.radial_spinner.g gVar2 = new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.INLINE, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 115, (DefaultConstructorMarker) null);
                    mVarA3.G(gVar2);
                    objN = gVar2;
                }
                gVar = (com.disney.wdpro.support.radial_spinner.g) objN;
                float fA = e3.e.a(R.dimen.wasabi_food_pod_qr_border_width, mVarA3, 0);
                float fA2 = e3.e.a(R.dimen.wasabi_food_pod_qr_corner_radius, mVarA3, 0);
                float fA3 = e3.e.a(R.dimen.wasabi_food_pod_qr_matrix_inset, mVarA3, 0);
                iR1 = ((x3.d) mVarA3.l(g1.f())).r1(fA3);
                if (!vendedOrderDetailsUiState.isLoading() || Intrinsics.areEqual(vendedOrderDetailsUiState.getMaterialState(), GetPickupMaterialState.Loading.INSTANCE) || (vendedOrderDetailsUiState.getQrBitmap() == null && !vendedOrderDetailsUiState.getLoadFailed())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                androidx.compose.ui.e eVarM353wasabiFoodPodAnimatedGradientBorderghNngFA$default = WasabiFoodPodAnimatedGradientBorderKt.m353wasabiFoodPodAnimatedGradientBorderghNngFA$default(androidx.compose.foundation.h.d(f2.e.a(i3.r(eVar4, f), o0.h.d(fA2)), i0.b.k(), (x1) null, 2, (Object) null), fA2, fA, 0, 4, null);
                boolean zW = mVarA3.w(iR1);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zW;
                objN2 = mVarA3.N();
                if (z4 || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.i
                        public final Object invoke(Object obj) {
                            return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$2$0(iR1, function1, (r) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                androidx.compose.ui.e eVarA = s.a(eVarM353wasabiFoodPodAnimatedGradientBorderghNngFA$default, (Function1) objN2);
                aVar2 = b2.e.a;
                d0 d0VarI = q.i(aVar2.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarA);
                aVar3 = z2.g.k0;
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
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                aVar4 = androidx.compose.ui.e.a;
                eVarN = p2.n(i3.f(aVar4, 0.0f, 1, (Object) null), fA3);
                strA = e3.h.a(R.string.wasabi_food_pod_qr_loading_a11y, mVarA3, 0);
                strA2 = e3.h.a(R.string.wasabi_food_pod_qr_refreshed_a11y, mVarA3, 0);
                strA3 = e3.h.a(R.string.wasabi_food_pod_qr_ready_a11y, mVarA3, 0);
                if (vendedOrderDetailsUiState.getLoadFailed()) {
                    mVarA3.s(1917221529);
                    String strA4 = e3.h.a(R.string.wasabi_food_pod_qr_load_failed, mVarA3, 0);
                    long jD = k0.d(4278864801L);
                    long jI = x3.w.i(14);
                    int iA = u3.j.b.a();
                    androidx.compose.ui.e eVarN2 = p2.n(eVarN, x3.h.h(16));
                    objN5 = mVarA3.N();
                    if (objN5 == aVar.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.j
                            public final Object invoke(Object obj) {
                                return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$0$0((g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    eVar5 = eVar4;
                    oa.l(strA4, u.f(eVarN2, false, (Function1) objN5, 1, (Object) null), jD, jI, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA3, 3456, 0, 130544);
                    mVarA3 = mVarA3;
                    mVarA3.q();
                } else {
                    eVar5 = eVar4;
                    if (z2) {
                        mVarA3.s(1917690683);
                        zChanged = mVarA3.changed(strA);
                        objN4 = mVarA3.N();
                        if (zChanged || objN4 == aVar.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.k
                                public final Object invoke(Object obj) {
                                    return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$1$0(strA, (g0) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        androidx.compose.ui.e eVarF = u.f(aVar4, false, (Function1) objN4, 1, (Object) null);
                        d0 d0VarI2 = q.i(aVar2.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF2 = mVarA3.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarF);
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
                        z4.b(mVarA2, d0VarI2, aVar3.e());
                        z4.b(mVarA2, i0VarF2, aVar3.g());
                        function2B2 = aVar3.b();
                        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE2, aVar3.f());
                        b80.e.e(gVar, (com.disney.wdpro.support.radial_spinner.a) null, true, aVar4, mVarA3, com.disney.wdpro.support.radial_spinner.g.$stable | 3456, 2);
                        mVarA3.i();
                        mVarA3.q();
                    } else {
                        if (vendedOrderDetailsUiState.getQrBitmap() != null) {
                            mVarA3.s(1918164735);
                            if (vendedOrderDetailsUiState.isRefreshCycle()) {
                                str = strA2;
                            } else {
                                str = strA3;
                            }
                            z0 z0VarC = androidx.compose.ui.graphics.j.c(vendedOrderDetailsUiState.getQrBitmap());
                            objN3 = mVarA3.N();
                            if (objN3 == aVar.a()) {
                                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.l
                                    public final Object invoke(Object obj) {
                                        return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$3$0((g0) obj);
                                    }
                                };
                                mVarA3.G(objN3);
                            }
                            d1.g(z0VarC, str, u.f(eVarN, false, (Function1) objN3, 1, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, mVarA3, 0, 248);
                            mVarA3 = mVarA3;
                        } else {
                            mVarA3.s(1913485192);
                        }
                        mVarA3.q();
                    }
                }
                mVarA3.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.m
                    public final Object invoke(Object obj, Object obj2) {
                        return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$4(vendedOrderDetailsUiState, f, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1934992160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodPickupQrSlot (WasabiFoodPodPickupQrSlotCompose.kt:45)");
            }
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                com.disney.wdpro.support.radial_spinner.g gVar3 = new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.INLINE, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 115, (DefaultConstructorMarker) null);
                mVarA3.G(gVar3);
                objN = gVar3;
            }
            gVar = (com.disney.wdpro.support.radial_spinner.g) objN;
            float fA4 = e3.e.a(R.dimen.wasabi_food_pod_qr_border_width, mVarA3, 0);
            float fA5 = e3.e.a(R.dimen.wasabi_food_pod_qr_corner_radius, mVarA3, 0);
            float fA6 = e3.e.a(R.dimen.wasabi_food_pod_qr_matrix_inset, mVarA3, 0);
            iR1 = ((x3.d) mVarA3.l(g1.f())).r1(fA6);
            if (vendedOrderDetailsUiState.isLoading()) {
                z2 = true;
            } else {
                z2 = true;
            }
            androidx.compose.ui.e eVarM353wasabiFoodPodAnimatedGradientBorderghNngFA$default2 = WasabiFoodPodAnimatedGradientBorderKt.m353wasabiFoodPodAnimatedGradientBorderghNngFA$default(androidx.compose.foundation.h.d(f2.e.a(i3.r(eVar4, f), o0.h.d(fA5)), i0.b.k(), (x1) null, 2, (Object) null), fA5, fA4, 0, 4, null);
            boolean zW2 = mVarA3.w(iR1);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zW2;
            objN2 = mVarA3.N();
            if (z4) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.i
                    public final Object invoke(Object obj) {
                        return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$2$0(iR1, function1, (r) obj);
                    }
                };
                mVarA3.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.i
                    public final Object invoke(Object obj) {
                        return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$2$0(iR1, function1, (r) obj);
                    }
                };
                mVarA3.G(objN2);
            }
            androidx.compose.ui.e eVarA2 = s.a(eVarM353wasabiFoodPodAnimatedGradientBorderghNngFA$default2, (Function1) objN2);
            aVar2 = b2.e.a;
            d0 d0VarI3 = q.i(aVar2.e(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarA2);
            aVar3 = z2.g.k0;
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
            z4.b(mVarA, d0VarI3, aVar3.e());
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
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            aVar4 = androidx.compose.ui.e.a;
            eVarN = p2.n(i3.f(aVar4, 0.0f, 1, (Object) null), fA6);
            strA = e3.h.a(R.string.wasabi_food_pod_qr_loading_a11y, mVarA3, 0);
            strA2 = e3.h.a(R.string.wasabi_food_pod_qr_refreshed_a11y, mVarA3, 0);
            strA3 = e3.h.a(R.string.wasabi_food_pod_qr_ready_a11y, mVarA3, 0);
            if (vendedOrderDetailsUiState.getLoadFailed()) {
                mVarA3.s(1917221529);
                String strA5 = e3.h.a(R.string.wasabi_food_pod_qr_load_failed, mVarA3, 0);
                long jD2 = k0.d(4278864801L);
                long jI2 = x3.w.i(14);
                int iA2 = u3.j.b.a();
                androidx.compose.ui.e eVarN3 = p2.n(eVarN, x3.h.h(16));
                objN5 = mVarA3.N();
                if (objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.j
                        public final Object invoke(Object obj) {
                            return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$0$0((g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                eVar5 = eVar4;
                oa.l(strA5, u.f(eVarN3, false, (Function1) objN5, 1, (Object) null), jD2, jI2, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA3, 3456, 0, 130544);
                mVarA3 = mVarA3;
                mVarA3.q();
            } else {
                eVar5 = eVar4;
                if (z2) {
                    mVarA3.s(1917690683);
                    zChanged = mVarA3.changed(strA);
                    objN4 = mVarA3.N();
                    if (zChanged) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.k
                            public final Object invoke(Object obj) {
                                return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$1$0(strA, (g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.k
                            public final Object invoke(Object obj) {
                                return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$1$0(strA, (g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.e eVarF2 = u.f(aVar4, false, (Function1) objN4, 1, (Object) null);
                    d0 d0VarI4 = q.i(aVar2.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF4 = mVarA3.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarF2);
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
                    z4.b(mVarA2, d0VarI4, aVar3.e());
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
                    b80.e.e(gVar, (com.disney.wdpro.support.radial_spinner.a) null, true, aVar4, mVarA3, com.disney.wdpro.support.radial_spinner.g.$stable | 3456, 2);
                    mVarA3.i();
                    mVarA3.q();
                } else {
                    if (vendedOrderDetailsUiState.getQrBitmap() != null) {
                        mVarA3.s(1918164735);
                        if (vendedOrderDetailsUiState.isRefreshCycle()) {
                            str = strA2;
                        } else {
                            str = strA3;
                        }
                        z0 z0VarC2 = androidx.compose.ui.graphics.j.c(vendedOrderDetailsUiState.getQrBitmap());
                        objN3 = mVarA3.N();
                        if (objN3 == aVar.a()) {
                            objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.l
                                public final Object invoke(Object obj) {
                                    return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$3$0((g0) obj);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        d1.g(z0VarC2, str, u.f(eVarN, false, (Function1) objN3, 1, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, mVarA3, 0, 248);
                        mVarA3 = mVarA3;
                    } else {
                        mVarA3.s(1913485192);
                    }
                    mVarA3.q();
                }
            }
            mVarA3.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA3.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.m
                public final Object invoke(Object obj, Object obj2) {
                    return WasabiFoodPodPickupQrSlotComposeKt.WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$4(vendedOrderDetailsUiState, f, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$2$0(int i, Function1 function1, r rVar) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min((int) (rVar.j() >> 32), (int) (rVar.j() & 4294967295L)) - (i * 2), 0);
        if (iCoerceAtLeast > 0) {
            function1.invoke(Integer.valueOf(iCoerceAtLeast));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$1$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.b());
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$3$3$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WasabiFoodPodPickupQrSlot_DzVHIIc$lambda$4(VendedOrderDetailsUiState vendedOrderDetailsUiState, float f, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        m354WasabiFoodPodPickupQrSlotDzVHIIc(vendedOrderDetailsUiState, f, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
