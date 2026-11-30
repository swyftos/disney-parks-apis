package f00;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.g1;
import b1.y5;
import d3.f0;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lf00/k;", "pickupUiState", "Lu3/h;", "qrSize", "Lkotlin/Function1;", "", "", "onQrSlotSizePx", "Landroidx/compose/ui/Modifier;", "modifier", "f", "(Lf00/k;FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodPickupQrSlotCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodPickupQrSlotCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupQrSlotComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,128:1\n1282#2,6:129\n1282#2,6:137\n1282#2,6:180\n1282#2,6:186\n1282#2,6:233\n75#3:135\n1#4:136\n70#5:143\n68#5,8:144\n70#5:192\n67#5,9:193\n77#5:232\n77#5:242\n80#6,6:152\n87#6,3:167\n90#6,2:176\n80#6,6:202\n87#6,3:217\n90#6,2:226\n94#6:231\n94#6:241\n391#7,9:158\n400#7:178\n391#7,9:208\n400#7,3:228\n401#7,2:239\n4360#8,6:170\n4360#8,6:220\n113#9:179\n54#10:243\n59#10:245\n85#11:244\n90#11:246\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodPickupQrSlotCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodPickupQrSlotComposeKt\n*L\n47#1:129,6\n72#1:137,6\n97#1:180,6\n103#1:186,6\n120#1:233,6\n56#1:135\n63#1:143\n63#1:144,8\n103#1:192\n103#1:193,9\n103#1:232\n63#1:242\n63#1:152,6\n63#1:167,3\n63#1:176,2\n103#1:202,6\n103#1:217,3\n103#1:226,2\n103#1:231\n63#1:241\n63#1:158,9\n63#1:178\n103#1:208,9\n103#1:228,3\n63#1:239,2\n63#1:170,6\n103#1:220,6\n97#1:179\n73#1:243\n73#1:245\n73#1:244\n73#1:246\n*E\n"})
public final class a0 {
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
    public static final void f(final VendedOrderDetailsUiState vendedOrderDetailsUiState, final float f, final Function1<? super Integer, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Object objO;
        Composer.a aVar;
        r80.g gVar;
        final int iO1;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO2;
        y1.e.a aVar2;
        int iHashCode;
        w2.g.a aVar3;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier.a aVar4;
        Modifier modifierN;
        final String strA;
        String strA2;
        String strA3;
        Modifier modifier5;
        String str;
        Object objO3;
        boolean zChanged;
        Object objO4;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Object objO5;
        Intrinsics.checkNotNullParameter(vendedOrderDetailsUiState, "pickupUiState");
        Intrinsics.checkNotNullParameter(function1, "onQrSlotSizePx");
        Composer composerD = composer.D(1934992160);
        if ((i & 6) == 0) {
            i3 = (composerD.R(vendedOrderDetailsUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.x(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1934992160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodPickupQrSlot (WasabiFoodPodPickupQrSlotCompose.kt:45)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    r80.g gVar2 = new r80.g((String) null, (r80.i) null, r80.h.LARGE, r80.f.INLINE, (r80.d) null, (Function0) null, (Function0) null, 115, (DefaultConstructorMarker) null);
                    composerD.I(gVar2);
                    objO = gVar2;
                }
                gVar = (r80.g) objO;
                float fA = b3.e.a(rx.c.wasabi_food_pod_qr_border_width, composerD, 0);
                float fA2 = b3.e.a(rx.c.wasabi_food_pod_qr_corner_radius, composerD, 0);
                float fA3 = b3.e.a(rx.c.wasabi_food_pod_qr_matrix_inset, composerD, 0);
                iO1 = ((u3.d) composerD.p(g1.f())).o1(fA3);
                if (!vendedOrderDetailsUiState.getIsLoading() || Intrinsics.areEqual(vendedOrderDetailsUiState.getMaterialState(), h.b.INSTANCE) || (vendedOrderDetailsUiState.getQrBitmap() == null && !vendedOrderDetailsUiState.getLoadFailed())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifierD = o.d(androidx.compose.foundation.h.d(c2.e.a(g3.r(modifier4, f), n0.h.d(fA2)), i0.b.j(), (x1) null, 2, (Object) null), fA2, fA, 0, 4, null);
                boolean z5 = composerD.z(iO1);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z5;
                objO2 = composerD.O();
                if (z4 || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: f00.v
                        public final Object invoke(Object obj) {
                            return a0.g(iO1, function1, (u3.r) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierA = androidx.compose.ui.layout.s.a(modifierD, (Function1) objO2);
                aVar2 = y1.e.a;
                d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                aVar3 = w2.g.y0;
                function0A = aVar3.a();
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
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                aVar4 = Modifier.a;
                modifierN = o2.n(g3.f(aVar4, 0.0f, 1, (Object) null), fA3);
                strA = b3.h.a(rx.j.wasabi_food_pod_qr_loading_a11y, composerD, 0);
                strA2 = b3.h.a(rx.j.wasabi_food_pod_qr_refreshed_a11y, composerD, 0);
                strA3 = b3.h.a(rx.j.wasabi_food_pod_qr_ready_a11y, composerD, 0);
                if (vendedOrderDetailsUiState.getLoadFailed()) {
                    composerD.v(1917221529);
                    String strA4 = b3.h.a(rx.j.wasabi_food_pod_qr_load_failed, composerD, 0);
                    long jD = k0.d(4278864801L);
                    long jF = u3.w.f(14);
                    int iA = r3.j.b.a();
                    Modifier modifierN2 = o2.n(modifierN, u3.h.h(16));
                    objO5 = composerD.O();
                    if (objO5 == aVar.a()) {
                        objO5 = new Function1() { // from class: f00.w
                            public final Object invoke(Object obj) {
                                return a0.h((f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    modifier5 = modifier4;
                    y5.l(strA4, d3.u.f(modifierN2, false, (Function1) objO5, 1, (Object) null), jD, jF, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3456, 0, 130544);
                    composerD = composerD;
                    composerD.t();
                } else {
                    modifier5 = modifier4;
                    if (z2) {
                        composerD.v(1917690683);
                        zChanged = composerD.changed(strA);
                        objO4 = composerD.O();
                        if (zChanged || objO4 == aVar.a()) {
                            objO4 = new Function1() { // from class: f00.x
                                public final Object invoke(Object obj) {
                                    return a0.i(strA, (f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Modifier modifierF = d3.u.f(aVar4, false, (Function1) objO4, 1, (Object) null);
                        d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
                        function0A2 = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarI2, aVar3.e());
                        q3.b(composerA2, c0VarI2, aVar3.g());
                        function2B2 = aVar3.b();
                        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, aVar3.f());
                        s80.e.e(gVar, (r80.a) null, true, aVar4, composerD, r80.g.$stable | 3456, 2);
                        composerD.l();
                        composerD.t();
                    } else {
                        if (vendedOrderDetailsUiState.getQrBitmap() != null) {
                            composerD.v(1918164735);
                            if (vendedOrderDetailsUiState.getIsRefreshCycle()) {
                                str = strA2;
                            } else {
                                str = strA3;
                            }
                            z0 z0VarC = androidx.compose.ui.graphics.j.c(vendedOrderDetailsUiState.getQrBitmap());
                            objO3 = composerD.O();
                            if (objO3 == aVar.a()) {
                                objO3 = new Function1() { // from class: f00.y
                                    public final Object invoke(Object obj) {
                                        return a0.j((f0) obj);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            d1.f(z0VarC, str, d3.u.f(modifierN, false, (Function1) objO3, 1, (Object) null), (y1.e) null, (u2.h) null, 0.0f, (j0) null, 0, composerD, 0, 248);
                            composerD = composerD;
                        } else {
                            composerD.v(1913485192);
                        }
                        composerD.t();
                    }
                }
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: f00.z
                    public final Object invoke(Object obj, Object obj2) {
                        return a0.k(vendedOrderDetailsUiState, f, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1934992160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodPickupQrSlot (WasabiFoodPodPickupQrSlotCompose.kt:45)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                r80.g gVar3 = new r80.g((String) null, (r80.i) null, r80.h.LARGE, r80.f.INLINE, (r80.d) null, (Function0) null, (Function0) null, 115, (DefaultConstructorMarker) null);
                composerD.I(gVar3);
                objO = gVar3;
            }
            gVar = (r80.g) objO;
            float fA4 = b3.e.a(rx.c.wasabi_food_pod_qr_border_width, composerD, 0);
            float fA5 = b3.e.a(rx.c.wasabi_food_pod_qr_corner_radius, composerD, 0);
            float fA6 = b3.e.a(rx.c.wasabi_food_pod_qr_matrix_inset, composerD, 0);
            iO1 = ((u3.d) composerD.p(g1.f())).o1(fA6);
            if (vendedOrderDetailsUiState.getIsLoading()) {
                z2 = true;
            } else {
                z2 = true;
            }
            Modifier modifierD2 = o.d(androidx.compose.foundation.h.d(c2.e.a(g3.r(modifier4, f), n0.h.d(fA5)), i0.b.j(), (x1) null, 2, (Object) null), fA5, fA4, 0, 4, null);
            boolean z6 = composerD.z(iO1);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z6;
            objO2 = composerD.O();
            if (z4) {
                objO2 = new Function1() { // from class: f00.v
                    public final Object invoke(Object obj) {
                        return a0.g(iO1, function1, (u3.r) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: f00.v
                    public final Object invoke(Object obj) {
                        return a0.g(iO1, function1, (u3.r) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierA2 = androidx.compose.ui.layout.s.a(modifierD2, (Function1) objO2);
            aVar2 = y1.e.a;
            d0 d0VarI3 = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA2);
            aVar3 = w2.g.y0;
            function0A = aVar3.a();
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
            q3.b(composerA, d0VarI3, aVar3.e());
            q3.b(composerA, c0VarI3, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE3, aVar3.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            aVar4 = Modifier.a;
            modifierN = o2.n(g3.f(aVar4, 0.0f, 1, (Object) null), fA6);
            strA = b3.h.a(rx.j.wasabi_food_pod_qr_loading_a11y, composerD, 0);
            strA2 = b3.h.a(rx.j.wasabi_food_pod_qr_refreshed_a11y, composerD, 0);
            strA3 = b3.h.a(rx.j.wasabi_food_pod_qr_ready_a11y, composerD, 0);
            if (vendedOrderDetailsUiState.getLoadFailed()) {
                composerD.v(1917221529);
                String strA5 = b3.h.a(rx.j.wasabi_food_pod_qr_load_failed, composerD, 0);
                long jD2 = k0.d(4278864801L);
                long jF2 = u3.w.f(14);
                int iA2 = r3.j.b.a();
                Modifier modifierN3 = o2.n(modifierN, u3.h.h(16));
                objO5 = composerD.O();
                if (objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: f00.w
                        public final Object invoke(Object obj) {
                            return a0.h((f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                modifier5 = modifier4;
                y5.l(strA5, d3.u.f(modifierN3, false, (Function1) objO5, 1, (Object) null), jD2, jF2, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3456, 0, 130544);
                composerD = composerD;
                composerD.t();
            } else {
                modifier5 = modifier4;
                if (z2) {
                    composerD.v(1917690683);
                    zChanged = composerD.changed(strA);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new Function1() { // from class: f00.x
                            public final Object invoke(Object obj) {
                                return a0.i(strA, (f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: f00.x
                            public final Object invoke(Object obj) {
                                return a0.i(strA, (f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierF2 = d3.u.f(aVar4, false, (Function1) objO4, 1, (Object) null);
                    d0 d0VarI4 = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF2);
                    function0A2 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarI4, aVar3.e());
                    q3.b(composerA2, c0VarI4, aVar3.g());
                    function2B2 = aVar3.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE4, aVar3.f());
                    s80.e.e(gVar, (r80.a) null, true, aVar4, composerD, r80.g.$stable | 3456, 2);
                    composerD.l();
                    composerD.t();
                } else {
                    if (vendedOrderDetailsUiState.getQrBitmap() != null) {
                        composerD.v(1918164735);
                        if (vendedOrderDetailsUiState.getIsRefreshCycle()) {
                            str = strA2;
                        } else {
                            str = strA3;
                        }
                        z0 z0VarC2 = androidx.compose.ui.graphics.j.c(vendedOrderDetailsUiState.getQrBitmap());
                        objO3 = composerD.O();
                        if (objO3 == aVar.a()) {
                            objO3 = new Function1() { // from class: f00.y
                                public final Object invoke(Object obj) {
                                    return a0.j((f0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        d1.f(z0VarC2, str, d3.u.f(modifierN, false, (Function1) objO3, 1, (Object) null), (y1.e) null, (u2.h) null, 0.0f, (j0) null, 0, composerD, 0, 248);
                        composerD = composerD;
                    } else {
                        composerD.v(1913485192);
                    }
                    composerD.t();
                }
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: f00.z
                public final Object invoke(Object obj, Object obj2) {
                    return a0.k(vendedOrderDetailsUiState, f, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(int i, Function1 function1, u3.r rVar) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min((int) (rVar.j() >> 32), (int) (rVar.j() & 4294967295L)) - (i * 2), 0);
        if (iCoerceAtLeast > 0) {
            function1.invoke(Integer.valueOf(iCoerceAtLeast));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.b());
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(VendedOrderDetailsUiState vendedOrderDetailsUiState, float f, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        f(vendedOrderDetailsUiState, f, function1, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
