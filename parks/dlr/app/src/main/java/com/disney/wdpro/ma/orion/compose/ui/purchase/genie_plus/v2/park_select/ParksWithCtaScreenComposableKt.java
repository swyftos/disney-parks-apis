package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000b²\u0006\u0010\u0010\b\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "state", "Landroidx/compose/ui/e;", "modifier", "", "ParksWithCtaScreenComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "selectedOption", "", "continueEnabled", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParksWithCtaScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParksWithCtaScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParksWithCtaScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,53:1\n1282#2,6:54\n1282#2,6:60\n1282#2,6:66\n87#3:72\n85#3,8:73\n94#3:153\n80#4,6:81\n87#4,3:96\n90#4,2:105\n80#4,6:118\n87#4,3:133\n90#4,2:142\n94#4:147\n94#4:152\n391#5,9:87\n400#5:107\n391#5,9:124\n400#5,3:144\n401#5,2:150\n4360#6,6:99\n4360#6,6:136\n70#7:108\n67#7,9:109\n77#7:148\n113#8:149\n85#9:154\n117#9,2:155\n85#9:157\n117#9,2:158\n*S KotlinDebug\n*F\n+ 1 ParksWithCtaScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParksWithCtaScreenComposableKt\n*L\n23#1:54,6\n24#1:60,6\n25#1:66,6\n31#1:72\n31#1:73,8\n31#1:153\n31#1:81,6\n31#1:96,3\n31#1:105,2\n35#1:118,6\n35#1:133,3\n35#1:142,2\n35#1:147\n31#1:152\n31#1:87,9\n31#1:107\n35#1:124,9\n35#1:144,3\n31#1:150,2\n31#1:99,6\n35#1:136,6\n35#1:108\n35#1:109,9\n35#1:148\n46#1:149\n23#1:154\n23#1:155,2\n24#1:157\n24#1:158,2\n*E\n"})
public final class ParksWithCtaScreenComposableKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0206  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void ParksWithCtaScreenComposable(@NotNull final UiState.ParksWithCtaState parksWithCtaState, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        Object objN2;
        final b2 b2Var2;
        Object objN3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z2;
        Intrinsics.checkNotNullParameter(parksWithCtaState, "state");
        n1.m mVarA3 = mVar.A(190130824);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(parksWithCtaState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(190130824, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParksWithCtaScreenComposable (ParksWithCtaScreenComposable.kt:21)");
                }
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(parksWithCtaState.getDefaultOption(), (i4) null, 2, (Object) null);
                    mVarA3.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    if (ParksWithCtaScreenComposable$lambda$1(b2Var) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN2 = j4.i(Boolean.valueOf(z2), (i4) null, 2, (Object) null);
                    mVarA3.G(objN2);
                }
                b2Var2 = (b2) objN2;
                objN3 = mVarA3.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.u
                        public final Object invoke(Object obj) {
                            return ParksWithCtaScreenComposableKt.ParksWithCtaScreenComposable$lambda$6$0(b2Var, b2Var2, (ParkSelectItem.AvailablePark) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                Function1 function1 = (Function1) objN3;
                androidx.compose.ui.e eVarF = i3.f(eVar3, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
                b2.e.a aVar2 = b2.e.a;
                d0 d0VarA = c0.a(fVarH, aVar2.k(), mVarA3, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarF);
                z2.g.a aVar3 = z2.g.k0;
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
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.ui.e eVarC = f0.c(g0.a, eVar3, 1.0f, false, 2, (Object) null);
                d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF2 = mVarA3.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarC);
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
                z4.b(mVarA2, d0VarI, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                ListWithItemsKt.ListWithItems(parksWithCtaState, ParksWithCtaScreenComposable$lambda$1(b2Var), function1, mVarA3, (i3 & 14) | 384);
                mVarA3.i();
                float f = 16;
                ParkSelectContinueCTAComposableKt.ParkSelectContinueCTAComposable(i3.h(p2.o(androidx.compose.ui.e.a, x3.h.h(f), x3.h.h(f)), 0.0f, 1, (Object) null), parksWithCtaState.getContinueCTAConfig(), ParksWithCtaScreenComposable$lambda$4(b2Var2), mVarA3, 6, 0);
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA3.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.v
                    public final Object invoke(Object obj, Object obj2) {
                        return ParksWithCtaScreenComposableKt.ParksWithCtaScreenComposable$lambda$8(parksWithCtaState, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(190130824, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParksWithCtaScreenComposable (ParksWithCtaScreenComposable.kt:21)");
            }
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(parksWithCtaState.getDefaultOption(), (i4) null, 2, (Object) null);
                mVarA3.G(objN);
            }
            b2Var = (b2) objN;
            objN2 = mVarA3.N();
            if (objN2 == aVar.a()) {
                if (ParksWithCtaScreenComposable$lambda$1(b2Var) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = j4.i(Boolean.valueOf(z2), (i4) null, 2, (Object) null);
                mVarA3.G(objN2);
            }
            b2Var2 = (b2) objN2;
            objN3 = mVarA3.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.u
                    public final Object invoke(Object obj) {
                        return ParksWithCtaScreenComposableKt.ParksWithCtaScreenComposable$lambda$6$0(b2Var, b2Var2, (ParkSelectItem.AvailablePark) obj);
                    }
                };
                mVarA3.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            androidx.compose.ui.e eVarF2 = i3.f(eVar3, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j.f fVarH2 = androidx.compose.foundation.layout.j.a.h();
            b2.e.a aVar4 = b2.e.a;
            d0 d0VarA2 = c0.a(fVarH2, aVar4.k(), mVarA3, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarF2);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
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
            z4.b(mVarA, d0VarA2, aVar5.e());
            z4.b(mVarA, i0VarF3, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE3, aVar5.f());
            androidx.compose.ui.e eVarC2 = f0.c(g0.a, eVar3, 1.0f, false, 2, (Object) null);
            d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar4.o(), false);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF4 = mVarA3.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarC2);
            function0A2 = aVar5.a();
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
            z4.b(mVarA2, d0VarI2, aVar5.e());
            z4.b(mVarA2, i0VarF4, aVar5.g());
            function2B2 = aVar5.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE4, aVar5.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            ListWithItemsKt.ListWithItems(parksWithCtaState, ParksWithCtaScreenComposable$lambda$1(b2Var), function2, mVarA3, (i3 & 14) | 384);
            mVarA3.i();
            float f2 = 16;
            ParkSelectContinueCTAComposableKt.ParkSelectContinueCTAComposable(i3.h(p2.o(androidx.compose.ui.e.a, x3.h.h(f2), x3.h.h(f2)), 0.0f, 1, (Object) null), parksWithCtaState.getContinueCTAConfig(), ParksWithCtaScreenComposable$lambda$4(b2Var2), mVarA3, 6, 0);
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA3.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.v
                public final Object invoke(Object obj, Object obj2) {
                    return ParksWithCtaScreenComposableKt.ParksWithCtaScreenComposable$lambda$8(parksWithCtaState, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ParkSelectItem.AvailablePark ParksWithCtaScreenComposable$lambda$1(b2<ParkSelectItem.AvailablePark> b2Var) {
        return (ParkSelectItem.AvailablePark) b2Var.getValue();
    }

    private static final boolean ParksWithCtaScreenComposable$lambda$4(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void ParksWithCtaScreenComposable$lambda$5(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParksWithCtaScreenComposable$lambda$6$0(b2 b2Var, b2 b2Var2, ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        b2Var.setValue(availablePark);
        ParksWithCtaScreenComposable$lambda$5(b2Var2, ParksWithCtaScreenComposable$lambda$1(b2Var) != null);
        availablePark.getParkSelectedListener().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParksWithCtaScreenComposable$lambda$8(UiState.ParksWithCtaState parksWithCtaState, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        ParksWithCtaScreenComposable(parksWithCtaState, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
