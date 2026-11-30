package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "model", "Landroidx/compose/ui/e;", "modifier", "", "StoreListHeader", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;Landroidx/compose/ui/e;Ln1/m;II)V", "StoreListHeaderPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListHeader.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,75:1\n87#2:76\n84#2,9:77\n94#2:123\n80#3,6:86\n87#3,3:101\n90#3,2:110\n94#3:122\n391#4,9:92\n400#4:112\n401#4,2:120\n4360#5,6:104\n1282#6,6:113\n113#7:119\n*S KotlinDebug\n*F\n+ 1 StoreListHeader.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderKt\n*L\n43#1:76\n43#1:77,9\n43#1:123\n43#1:86,6\n43#1:101,3\n43#1:110,2\n43#1:122\n43#1:92,9\n43#1:112\n43#1:120,2\n43#1:104,6\n52#1:113,6\n56#1:119\n*E\n"})
public final class StoreListHeaderKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x0192  */
    /* JADX WARN: Code duplicated, block: B:52:0x0198  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void StoreListHeader(@NotNull final StoreListHeaderModel storeListHeaderModel, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        Intrinsics.checkNotNullParameter(storeListHeaderModel, "model");
        n1.m mVarA2 = mVar.A(410586305);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(storeListHeaderModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(410586305, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListHeader (StoreListHeader.kt:41)");
                }
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.h(eVar3, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.HEADER);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.a aVar = z2.g.k0;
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
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarA2 = x2.a(aVar2, StoreListTestTags.HEADER_TITLE);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.d0
                        public final Object invoke(Object obj) {
                            return StoreListHeaderKt.StoreListHeader$lambda$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarA2, false, (Function1) objN, 1, (Object) null);
                mVar2 = mVarA2;
                androidx.compose.ui.e eVar4 = eVar3;
                oa.l(storeListHeaderModel.getTitle(), eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.i(), mVar2, 0, 0, 65532);
                l3.a(i3.i(aVar2, x3.h.h(8)), mVar2, 6);
                oa.l(storeListHeaderModel.getSubtitle(), x2.a(aVar2, StoreListTestTags.HEADER_SUBTITLE), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.d(), mVar2, 48, 0, 65532);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar4;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return StoreListHeaderKt.StoreListHeader$lambda$1(storeListHeaderModel, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(410586305, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListHeader (StoreListHeader.kt:41)");
            }
            androidx.compose.ui.e eVarA3 = x2.a(androidx.compose.foundation.h.d(i3.h(eVar3, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.HEADER);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA3);
            z2.g.a aVar3 = z2.g.k0;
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
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA4 = x2.a(aVar4, StoreListTestTags.HEADER_TITLE);
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.d0
                    public final Object invoke(Object obj) {
                        return StoreListHeaderKt.StoreListHeader$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarA4, false, (Function1) objN, 1, (Object) null);
            mVar2 = mVarA2;
            androidx.compose.ui.e eVar5 = eVar3;
            oa.l(storeListHeaderModel.getTitle(), eVarF2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.i(), mVar2, 0, 0, 65532);
            l3.a(i3.i(aVar4, x3.h.h(8)), mVar2, 6);
            oa.l(storeListHeaderModel.getSubtitle(), x2.a(aVar4, StoreListTestTags.HEADER_SUBTITLE), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.d(), mVar2, 48, 0, 65532);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar5;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.e0
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListHeaderKt.StoreListHeader$lambda$1(storeListHeaderModel, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListHeader$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListHeader$lambda$1(StoreListHeaderModel storeListHeaderModel, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        StoreListHeader(storeListHeaderModel, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void StoreListHeaderPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1873030589);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1873030589, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListHeaderPreview (StoreListHeader.kt:66)");
            }
            StoreListHeader(new StoreListHeaderModel("Other Participating Stores", "Save time at select shops when you scan and pay for merchandise items right on your phone!"), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.f0
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListHeaderKt.StoreListHeaderPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListHeaderPreview$lambda$0(int i, n1.m mVar, int i2) {
        StoreListHeaderPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
