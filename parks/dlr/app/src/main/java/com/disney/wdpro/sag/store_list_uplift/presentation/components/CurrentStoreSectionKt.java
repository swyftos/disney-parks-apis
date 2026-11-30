package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "model", "Lkotlin/Function1;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;", "", "onStoreClick", "Landroidx/compose/ui/e;", "modifier", "CurrentStoreSection", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "CurrentStoreSectionPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurrentStoreSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurrentStoreSection.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,86:1\n87#2:87\n84#2,9:88\n94#2:134\n80#3,6:97\n87#3,3:112\n90#3,2:121\n94#3:133\n391#4,9:103\n400#4:123\n401#4,2:131\n4360#5,6:115\n1282#6,6:124\n1282#6,6:135\n113#7:130\n*S KotlinDebug\n*F\n+ 1 CurrentStoreSection.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionKt\n*L\n44#1:87\n44#1:88,9\n44#1:134\n44#1:97,6\n44#1:112,3\n44#1:121,2\n44#1:133\n44#1:103,9\n44#1:123\n44#1:131,2\n44#1:115,6\n53#1:124,6\n83#1:135,6\n59#1:130\n*E\n"})
public final class CurrentStoreSectionKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void CurrentStoreSection(@NotNull final CurrentStoreSectionModel currentStoreSectionModel, @NotNull final Function1<? super StoreClickEvent, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        Intrinsics.checkNotNullParameter(currentStoreSectionModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onStoreClick");
        n1.m mVarA2 = mVar.A(1271451205);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(currentStoreSectionModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function1) ? 32 : 16;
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
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1271451205, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSection (CurrentStoreSection.kt:42)");
                }
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.h(eVar4, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.CURRENT_STORE_SECTION);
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
                androidx.compose.ui.e eVarA2 = x2.a(aVar2, StoreListTestTags.CURRENT_STORE_TITLE);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.d
                        public final Object invoke(Object obj) {
                            return CurrentStoreSectionKt.CurrentStoreSection$lambda$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarA2, false, (Function1) objN, 1, (Object) null);
                androidx.compose.ui.e eVar5 = eVar4;
                oa.l(currentStoreSectionModel.getTitle(), eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.i(), mVarA2, 0, 0, 65532);
                mVarA2 = mVarA2;
                l3.a(i3.i(aVar2, x3.h.h(12)), mVarA2, 6);
                StoreCardKt.StoreCard(currentStoreSectionModel.getStore(), null, StoreListTestTags.CURRENT_STORE_CARD, function1, mVarA2, ((i3 << 6) & 7168) | 384, 2);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.e
                    public final Object invoke(Object obj, Object obj2) {
                        return CurrentStoreSectionKt.CurrentStoreSection$lambda$1(currentStoreSectionModel, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1271451205, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSection (CurrentStoreSection.kt:42)");
            }
            androidx.compose.ui.e eVarA3 = x2.a(androidx.compose.foundation.h.d(i3.h(eVar4, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.CURRENT_STORE_SECTION);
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
            androidx.compose.ui.e eVarA4 = x2.a(aVar4, StoreListTestTags.CURRENT_STORE_TITLE);
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.d
                    public final Object invoke(Object obj) {
                        return CurrentStoreSectionKt.CurrentStoreSection$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarA4, false, (Function1) objN, 1, (Object) null);
            androidx.compose.ui.e eVar6 = eVar4;
            oa.l(currentStoreSectionModel.getTitle(), eVarF2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.i(), mVarA2, 0, 0, 65532);
            mVarA2 = mVarA2;
            l3.a(i3.i(aVar4, x3.h.h(12)), mVarA2, 6);
            StoreCardKt.StoreCard(currentStoreSectionModel.getStore(), null, StoreListTestTags.CURRENT_STORE_CARD, function1, mVarA2, ((i3 << 6) & 7168) | 384, 2);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.e
                public final Object invoke(Object obj, Object obj2) {
                    return CurrentStoreSectionKt.CurrentStoreSection$lambda$1(currentStoreSectionModel, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentStoreSection$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentStoreSection$lambda$1(CurrentStoreSectionModel currentStoreSectionModel, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        CurrentStoreSection(currentStoreSectionModel, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CurrentStoreSectionPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1185509923);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1185509923, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSectionPreview (CurrentStoreSection.kt:69)");
            }
            CurrentStoreSectionModel currentStoreSectionModel = new CurrentStoreSectionModel("You're Here", new StoreCardModel("", "Tomorrowland Launch Depot", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", "Start Scanning Items"));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.b
                    public final Object invoke(Object obj) {
                        return CurrentStoreSectionKt.CurrentStoreSectionPreview$lambda$0$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN);
            }
            CurrentStoreSection(currentStoreSectionModel, (Function1) objN, null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.c
                public final Object invoke(Object obj, Object obj2) {
                    return CurrentStoreSectionKt.CurrentStoreSectionPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentStoreSectionPreview$lambda$0$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentStoreSectionPreview$lambda$1(int i, n1.m mVar, int i2) {
        CurrentStoreSectionPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
