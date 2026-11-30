package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.l;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.m;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarModel;
import d0.w0;
import fq.r;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0083\u0001\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t28\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;", "appBarModel", "Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "filterGroups", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "primaryButtonText", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onApplyFilters", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "filterToggleGroup", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filterToggle", "onToggleFilter", "MobileOrderFilterSheet", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;Landroidx/compose/ui/e;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFilterSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,90:1\n1282#2,6:91\n1282#2,6:97\n1282#2,6:180\n1282#2,6:224\n87#3:103\n83#3,10:104\n87#3:142\n84#3,9:143\n87#3:186\n84#3,9:187\n94#3:233\n94#3:237\n94#3:241\n80#4,6:114\n87#4,3:129\n90#4,2:138\n80#4,6:152\n87#4,3:167\n90#4,2:176\n80#4,6:196\n87#4,3:211\n90#4,2:220\n94#4:232\n94#4:236\n94#4:240\n391#5,9:120\n400#5:140\n391#5,9:158\n400#5:178\n391#5,9:202\n400#5:222\n401#5,2:230\n401#5,2:234\n401#5,2:238\n4360#6,6:132\n4360#6,6:170\n4360#6,6:214\n113#7:141\n113#7:179\n113#7:223\n168#8,13:242\n*S KotlinDebug\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n*L\n39#1:91,6\n40#1:97,6\n57#1:180,6\n82#1:224,6\n42#1:103\n42#1:104,10\n44#1:142\n44#1:143,9\n71#1:186\n71#1:187,9\n71#1:233\n44#1:237\n42#1:241\n42#1:114,6\n42#1:129,3\n42#1:138,2\n44#1:152,6\n44#1:167,3\n44#1:176,2\n71#1:196,6\n71#1:211,3\n71#1:220,2\n71#1:232\n44#1:236\n42#1:240\n42#1:120,9\n42#1:140\n44#1:158,9\n44#1:178\n71#1:202,9\n71#1:222\n71#1:230,2\n44#1:234,2\n42#1:238,2\n42#1:132,6\n44#1:170,6\n71#1:214,6\n46#1:141\n55#1:179\n80#1:223\n61#1:242,13\n*E\n"})
public final class MobileOrderFilterSheetKt {
    /* JADX WARN: Code duplicated, block: B:101:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0204  */
    /* JADX WARN: Code duplicated, block: B:110:0x0212  */
    /* JADX WARN: Code duplicated, block: B:113:0x0250  */
    /* JADX WARN: Code duplicated, block: B:114:0x0252  */
    /* JADX WARN: Code duplicated, block: B:117:0x025a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0262  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02db  */
    /* JADX WARN: Code duplicated, block: B:129:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x0308  */
    /* JADX WARN: Code duplicated, block: B:134:0x0332  */
    /* JADX WARN: Code duplicated, block: B:135:0x0334  */
    /* JADX WARN: Code duplicated, block: B:138:0x033b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0343  */
    /* JADX WARN: Code duplicated, block: B:143:0x0373  */
    /* JADX WARN: Code duplicated, block: B:146:0x037e  */
    /* JADX WARN: Code duplicated, block: B:149:0x038d  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x017a  */
    public static final void MobileOrderFilterSheet(@NotNull final MobileOrderListAppBarModel mobileOrderListAppBarModel, @Nullable androidx.compose.ui.e eVar, @Nullable List<m> list, @NotNull final String str, @Nullable Function0<Unit> function0, @Nullable Function2<? super m, ? super n, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        int i4;
        List<m> list2;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        Function2<? super m, ? super n, Unit> function3;
        int i9;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        final List<m> list3;
        final Function2<? super m, ? super n, Unit> function4;
        final Function0<Unit> function5;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        final List<m> listEmptyList;
        Function0<Unit> function6;
        final Function2<? super m, ? super n, Unit> function7;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final Function0<Unit> function8;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z2;
        boolean z3;
        Object objN;
        int i10;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        boolean z4;
        Object objN2;
        Object objN3;
        Object objN4;
        int i11;
        Intrinsics.checkNotNullParameter(mobileOrderListAppBarModel, "appBarModel");
        Intrinsics.checkNotNullParameter(str, "primaryButtonText");
        n1.m mVarA4 = mVar.A(478703389);
        if ((i & 6) == 0) {
            i3 = (mVarA4.changed(mobileOrderListAppBarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                i3 |= mVarA4.changed(eVar) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    list2 = list;
                    if (mVarA4.P(list2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (mVarA4.changed(str)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i3 |= i11;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function1 = function0;
                        if (mVarA4.P(function1)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                        function3 = function2;
                    } else {
                        function3 = function2;
                        if ((i & 196608) == 0) {
                            if (mVarA4.P(function3)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA4.e(z, i3 & 1)) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i4 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i6 != 0) {
                            objN4 = mVarA4.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA4.G(objN4);
                            }
                            function6 = (Function0) objN4;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            objN3 = mVarA4.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                                    }
                                };
                                mVarA4.G(objN3);
                            }
                            function7 = (Function2) objN3;
                        } else {
                            function7 = function3;
                        }
                        if (w.P()) {
                            w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                        }
                        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                        androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                        androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                        b2.e.a aVar2 = b2.e.a;
                        d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA4, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                        i0 i0VarF = mVarA4.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, aVar);
                        z2.g.a aVar3 = z2.g.k0;
                        function0A = aVar3.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A);
                        } else {
                            mVarA4.g();
                        }
                        mVarA = z4.a(mVarA4);
                        z4.b(mVarA, d0VarA, aVar3.e());
                        z4.b(mVarA, i0VarF, aVar3.g());
                        function2B = aVar3.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar3.f());
                        g0 g0Var = g0.a;
                        MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                        androidx.compose.ui.e eVarD = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                        function8 = function6;
                        d0 d0VarA2 = c0.a(jVar.k(), aVar2.g(), mVarA4, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                        i0 i0VarF2 = mVarA4.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, eVarD);
                        function0A2 = aVar3.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A2);
                        } else {
                            mVarA4.g();
                        }
                        mVarA2 = z4.a(mVarA4);
                        z4.b(mVarA2, d0VarA2, aVar3.e());
                        z4.b(mVarA2, i0VarF2, aVar3.g());
                        function2B2 = aVar3.b();
                        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE2, aVar3.f());
                        float f = 16;
                        androidx.compose.ui.e eVarA = g0Var.a(p2.p(i3.d(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, 2, (Object) null), 1.0f, false);
                        boolean zP = mVarA4.P(listEmptyList);
                        if ((458752 & i3) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | zP;
                        objN = mVarA4.N();
                        if (z3 || objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                                public final Object invoke(Object obj) {
                                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                                }
                            };
                            mVarA4.G(objN);
                        }
                        Function1 function9 = (Function1) objN;
                        androidx.compose.ui.e eVar4 = eVar3;
                        List<m> list4 = listEmptyList;
                        Function2<? super m, ? super n, Unit> function10 = function7;
                        mVar2 = mVarA4;
                        i10 = i3;
                        LazyDslKt.LazyColumn(eVarA, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function9, mVar2, 0, 510);
                        androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(i3.h(aVar, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                        d0 d0VarA3 = c0.a(jVar.k(), aVar2.g(), mVar2, 48);
                        iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                        i0 i0VarF3 = mVar2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, eVarD2);
                        function0A3 = aVar3.a();
                        if (mVar2.B() == null) {
                            n1.h.d();
                        }
                        mVar2.k();
                        if (mVar2.z()) {
                            mVar2.T(function0A3);
                        } else {
                            mVar2.g();
                        }
                        mVarA3 = z4.a(mVar2);
                        z4.b(mVarA3, d0VarA3, aVar3.e());
                        z4.b(mVarA3, i0VarF3, aVar3.g());
                        function2B3 = aVar3.b();
                        if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        }
                        z4.b(mVarA3, eVarE3, aVar3.f());
                        androidx.compose.ui.e eVarN = p2.n(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(f));
                        if ((i10 & 57344) == 16384) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objN2 = mVar2.N();
                        if (z4 || objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                                public final Object invoke() {
                                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                                }
                            };
                            mVar2.G(objN2);
                        }
                        function1 = function8;
                        r.c(eVarN, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                        mVar2.i();
                        mVar2.i();
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar4;
                        function4 = function10;
                        list3 = list4;
                    } else {
                        mVar2 = mVarA4;
                        mVar2.n();
                        eVar2 = eVar;
                        list3 = list2;
                        function4 = function3;
                    }
                    function5 = function1;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function1 = function0;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (mVarA4.P(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function6 = (Function0) objN4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA4.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        function7 = (Function2) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (w.P()) {
                        w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                    androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                    b2.e.a aVar5 = b2.e.a;
                    d0 d0VarA4 = c0.a(mVarK2, aVar5.k(), mVarA4, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF4 = mVarA4.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, aVar4);
                    z2.g.a aVar6 = z2.g.k0;
                    function0A = aVar6.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A);
                    } else {
                        mVarA4.g();
                    }
                    mVarA = z4.a(mVarA4);
                    z4.b(mVarA, d0VarA4, aVar6.e());
                    z4.b(mVarA, i0VarF4, aVar6.g());
                    function2B = aVar6.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar6.f());
                    g0 g0Var2 = g0.a;
                    MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                    androidx.compose.ui.e eVarD3 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA5 = c0.a(jVar2.k(), aVar5.g(), mVarA4, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF5 = mVarA4.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVarD3);
                    function0A2 = aVar6.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A2);
                    } else {
                        mVarA4.g();
                    }
                    mVarA2 = z4.a(mVarA4);
                    z4.b(mVarA2, d0VarA5, aVar6.e());
                    z4.b(mVarA2, i0VarF5, aVar6.g());
                    function2B2 = aVar6.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE5, aVar6.f());
                    float f2 = 16;
                    androidx.compose.ui.e eVarA2 = g0Var2.a(p2.p(i3.d(i3.h(aVar4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f2), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zP2 = mVarA4.P(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zP2;
                    objN = mVarA4.N();
                    if (z3) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    Function1 function11 = (Function1) objN;
                    androidx.compose.ui.e eVar5 = eVar3;
                    List<m> list5 = listEmptyList;
                    Function2<? super m, ? super n, Unit> function12 = function7;
                    mVar2 = mVarA4;
                    i10 = i3;
                    LazyDslKt.LazyColumn(eVarA2, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function11, mVar2, 0, 510);
                    androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(i3.h(aVar4, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                    d0 d0VarA6 = c0.a(jVar2.k(), aVar5.g(), mVar2, 48);
                    iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                    i0 i0VarF6 = mVar2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVar2, eVarD4);
                    function0A3 = aVar6.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A3);
                    } else {
                        mVar2.g();
                    }
                    mVarA3 = z4.a(mVar2);
                    z4.b(mVarA3, d0VarA6, aVar6.e());
                    z4.b(mVarA3, i0VarF6, aVar6.g());
                    function2B3 = aVar6.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE6, aVar6.f());
                    androidx.compose.ui.e eVarN2 = p2.n(i3.h(aVar4, 0.0f, 1, (Object) null), x3.h.h(f2));
                    if ((i10 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN2 = mVar2.N();
                    if (z4) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    }
                    function1 = function8;
                    r.c(eVarN2, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                    mVar2.i();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar5;
                    function4 = function12;
                    list3 = list5;
                } else {
                    mVar2 = mVarA4;
                    mVar2.n();
                    eVar2 = eVar;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            list2 = list;
            if ((i & 3072) == 0) {
                if (mVarA4.changed(str)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i3 |= i11;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (mVarA4.P(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (mVarA4.P(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function6 = (Function0) objN4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA4.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        function7 = (Function2) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (w.P()) {
                        w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                    androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
                    b2.e.a aVar8 = b2.e.a;
                    d0 d0VarA7 = c0.a(mVarK3, aVar8.k(), mVarA4, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF7 = mVarA4.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA4, aVar7);
                    z2.g.a aVar9 = z2.g.k0;
                    function0A = aVar9.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A);
                    } else {
                        mVarA4.g();
                    }
                    mVarA = z4.a(mVarA4);
                    z4.b(mVarA, d0VarA7, aVar9.e());
                    z4.b(mVarA, i0VarF7, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar9.f());
                    g0 g0Var3 = g0.a;
                    MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                    androidx.compose.ui.e eVarD5 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA8 = c0.a(jVar3.k(), aVar8.g(), mVarA4, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF8 = mVarA4.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA4, eVarD5);
                    function0A2 = aVar9.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A2);
                    } else {
                        mVarA4.g();
                    }
                    mVarA2 = z4.a(mVarA4);
                    z4.b(mVarA2, d0VarA8, aVar9.e());
                    z4.b(mVarA2, i0VarF8, aVar9.g());
                    function2B2 = aVar9.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE8, aVar9.f());
                    float f3 = 16;
                    androidx.compose.ui.e eVarA3 = g0Var3.a(p2.p(i3.d(i3.h(aVar7, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f3), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zP3 = mVarA4.P(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zP3;
                    objN = mVarA4.N();
                    if (z3) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    Function1 function13 = (Function1) objN;
                    androidx.compose.ui.e eVar6 = eVar3;
                    List<m> list6 = listEmptyList;
                    Function2<? super m, ? super n, Unit> function14 = function7;
                    mVar2 = mVarA4;
                    i10 = i3;
                    LazyDslKt.LazyColumn(eVarA3, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function13, mVar2, 0, 510);
                    androidx.compose.ui.e eVarD6 = androidx.compose.foundation.h.d(i3.h(aVar7, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                    d0 d0VarA9 = c0.a(jVar3.k(), aVar8.g(), mVar2, 48);
                    iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                    i0 i0VarF9 = mVar2.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVar2, eVarD6);
                    function0A3 = aVar9.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A3);
                    } else {
                        mVar2.g();
                    }
                    mVarA3 = z4.a(mVar2);
                    z4.b(mVarA3, d0VarA9, aVar9.e());
                    z4.b(mVarA3, i0VarF9, aVar9.g());
                    function2B3 = aVar9.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE9, aVar9.f());
                    androidx.compose.ui.e eVarN3 = p2.n(i3.h(aVar7, 0.0f, 1, (Object) null), x3.h.h(f3));
                    if ((i10 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN2 = mVar2.N();
                    if (z4) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    }
                    function1 = function8;
                    r.c(eVarN3, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                    mVar2.i();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar6;
                    function4 = function14;
                    list3 = list6;
                } else {
                    mVar2 = mVarA4;
                    mVar2.n();
                    eVar2 = eVar;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (mVarA4.P(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function6 = (Function0) objN4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objN3 = mVarA4.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    function7 = (Function2) objN3;
                } else {
                    function7 = function3;
                }
                if (w.P()) {
                    w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK4 = jVar4.k();
                b2.e.a aVar11 = b2.e.a;
                d0 d0VarA10 = c0.a(mVarK4, aVar11.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF10 = mVarA4.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA4, aVar10);
                z2.g.a aVar12 = z2.g.k0;
                function0A = aVar12.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA10, aVar12.e());
                z4.b(mVarA, i0VarF10, aVar12.g());
                function2B = aVar12.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE10, aVar12.f());
                g0 g0Var4 = g0.a;
                MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                androidx.compose.ui.e eVarD7 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA11 = c0.a(jVar4.k(), aVar11.g(), mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF11 = mVarA4.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA4, eVarD7);
                function0A2 = aVar12.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarA11, aVar12.e());
                z4.b(mVarA2, i0VarF11, aVar12.g());
                function2B2 = aVar12.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE11, aVar12.f());
                float f4 = 16;
                androidx.compose.ui.e eVarA4 = g0Var4.a(p2.p(i3.d(i3.h(aVar10, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f4), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zP4 = mVarA4.P(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zP4;
                objN = mVarA4.N();
                if (z3) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                Function1 function15 = (Function1) objN;
                androidx.compose.ui.e eVar7 = eVar3;
                List<m> list7 = listEmptyList;
                Function2<? super m, ? super n, Unit> function16 = function7;
                mVar2 = mVarA4;
                i10 = i3;
                LazyDslKt.LazyColumn(eVarA4, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function15, mVar2, 0, 510);
                androidx.compose.ui.e eVarD8 = androidx.compose.foundation.h.d(i3.h(aVar10, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                d0 d0VarA12 = c0.a(jVar4.k(), aVar11.g(), mVar2, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF12 = mVar2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVar2, eVarD8);
                function0A3 = aVar12.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A3);
                } else {
                    mVar2.g();
                }
                mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarA12, aVar12.e());
                z4.b(mVarA3, i0VarF12, aVar12.g());
                function2B3 = aVar12.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE12, aVar12.f());
                androidx.compose.ui.e eVarN4 = p2.n(i3.h(aVar10, 0.0f, 1, (Object) null), x3.h.h(f4));
                if ((i10 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN2 = mVar2.N();
                if (z4) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                }
                function1 = function8;
                r.c(eVarN4, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                mVar2.i();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar7;
                function4 = function16;
                list3 = list7;
            } else {
                mVar2 = mVarA4;
                mVar2.n();
                eVar2 = eVar;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                list2 = list;
                if (mVarA4.P(list2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (mVarA4.changed(str)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i3 |= i11;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (mVarA4.P(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (mVarA4.P(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function6 = (Function0) objN4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA4.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        function7 = (Function2) objN3;
                    } else {
                        function7 = function3;
                    }
                    if (w.P()) {
                        w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    androidx.compose.ui.e.a aVar13 = androidx.compose.ui.e.a;
                    androidx.compose.foundation.layout.j jVar5 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK5 = jVar5.k();
                    b2.e.a aVar14 = b2.e.a;
                    d0 d0VarA13 = c0.a(mVarK5, aVar14.k(), mVarA4, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF13 = mVarA4.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA4, aVar13);
                    z2.g.a aVar15 = z2.g.k0;
                    function0A = aVar15.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A);
                    } else {
                        mVarA4.g();
                    }
                    mVarA = z4.a(mVarA4);
                    z4.b(mVarA, d0VarA13, aVar15.e());
                    z4.b(mVarA, i0VarF13, aVar15.g());
                    function2B = aVar15.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar15.f());
                    g0 g0Var5 = g0.a;
                    MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                    androidx.compose.ui.e eVarD9 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA14 = c0.a(jVar5.k(), aVar14.g(), mVarA4, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF14 = mVarA4.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA4, eVarD9);
                    function0A2 = aVar15.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A2);
                    } else {
                        mVarA4.g();
                    }
                    mVarA2 = z4.a(mVarA4);
                    z4.b(mVarA2, d0VarA14, aVar15.e());
                    z4.b(mVarA2, i0VarF14, aVar15.g());
                    function2B2 = aVar15.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar15.f());
                    float f5 = 16;
                    androidx.compose.ui.e eVarA5 = g0Var5.a(p2.p(i3.d(i3.h(aVar13, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f5), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zP5 = mVarA4.P(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zP5;
                    objN = mVarA4.N();
                    if (z3) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    Function1 function17 = (Function1) objN;
                    androidx.compose.ui.e eVar8 = eVar3;
                    List<m> list8 = listEmptyList;
                    Function2<? super m, ? super n, Unit> function18 = function7;
                    mVar2 = mVarA4;
                    i10 = i3;
                    LazyDslKt.LazyColumn(eVarA5, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function17, mVar2, 0, 510);
                    androidx.compose.ui.e eVarD10 = androidx.compose.foundation.h.d(i3.h(aVar13, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                    d0 d0VarA15 = c0.a(jVar5.k(), aVar14.g(), mVar2, 48);
                    iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                    i0 i0VarF15 = mVar2.f();
                    androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVar2, eVarD10);
                    function0A3 = aVar15.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A3);
                    } else {
                        mVar2.g();
                    }
                    mVarA3 = z4.a(mVar2);
                    z4.b(mVarA3, d0VarA15, aVar15.e());
                    z4.b(mVarA3, i0VarF15, aVar15.g());
                    function2B3 = aVar15.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE15, aVar15.f());
                    androidx.compose.ui.e eVarN5 = p2.n(i3.h(aVar13, 0.0f, 1, (Object) null), x3.h.h(f5));
                    if ((i10 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN2 = mVar2.N();
                    if (z4) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                            public final Object invoke() {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                            }
                        };
                        mVar2.G(objN2);
                    }
                    function1 = function8;
                    r.c(eVarN5, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                    mVar2.i();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar8;
                    function4 = function18;
                    list3 = list8;
                } else {
                    mVar2 = mVarA4;
                    mVar2.n();
                    eVar2 = eVar;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (mVarA4.P(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function6 = (Function0) objN4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objN3 = mVarA4.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    function7 = (Function2) objN3;
                } else {
                    function7 = function3;
                }
                if (w.P()) {
                    w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                androidx.compose.ui.e.a aVar16 = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.j jVar6 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK6 = jVar6.k();
                b2.e.a aVar17 = b2.e.a;
                d0 d0VarA16 = c0.a(mVarK6, aVar17.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF16 = mVarA4.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA4, aVar16);
                z2.g.a aVar18 = z2.g.k0;
                function0A = aVar18.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA16, aVar18.e());
                z4.b(mVarA, i0VarF16, aVar18.g());
                function2B = aVar18.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE16, aVar18.f());
                g0 g0Var6 = g0.a;
                MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                androidx.compose.ui.e eVarD11 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA17 = c0.a(jVar6.k(), aVar17.g(), mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF17 = mVarA4.f();
                androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA4, eVarD11);
                function0A2 = aVar18.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarA17, aVar18.e());
                z4.b(mVarA2, i0VarF17, aVar18.g());
                function2B2 = aVar18.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE17, aVar18.f());
                float f6 = 16;
                androidx.compose.ui.e eVarA6 = g0Var6.a(p2.p(i3.d(i3.h(aVar16, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f6), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zP6 = mVarA4.P(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zP6;
                objN = mVarA4.N();
                if (z3) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                Function1 function19 = (Function1) objN;
                androidx.compose.ui.e eVar9 = eVar3;
                List<m> list9 = listEmptyList;
                Function2<? super m, ? super n, Unit> function110 = function7;
                mVar2 = mVarA4;
                i10 = i3;
                LazyDslKt.LazyColumn(eVarA6, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function19, mVar2, 0, 510);
                androidx.compose.ui.e eVarD12 = androidx.compose.foundation.h.d(i3.h(aVar16, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                d0 d0VarA18 = c0.a(jVar6.k(), aVar17.g(), mVar2, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF18 = mVar2.f();
                androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVar2, eVarD12);
                function0A3 = aVar18.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A3);
                } else {
                    mVar2.g();
                }
                mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarA18, aVar18.e());
                z4.b(mVarA3, i0VarF18, aVar18.g());
                function2B3 = aVar18.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE18, aVar18.f());
                androidx.compose.ui.e eVarN6 = p2.n(i3.h(aVar16, 0.0f, 1, (Object) null), x3.h.h(f6));
                if ((i10 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN2 = mVar2.N();
                if (z4) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                }
                function1 = function8;
                r.c(eVarN6, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                mVar2.i();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar9;
                function4 = function110;
                list3 = list9;
            } else {
                mVar2 = mVarA4;
                mVar2.n();
                eVar2 = eVar;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        if ((i & 3072) == 0) {
            if (mVarA4.changed(str)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i3 |= i11;
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (mVarA4.P(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (mVarA4.P(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function6 = (Function0) objN4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objN3 = mVarA4.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    function7 = (Function2) objN3;
                } else {
                    function7 = function3;
                }
                if (w.P()) {
                    w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                androidx.compose.ui.e.a aVar19 = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.j jVar7 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK7 = jVar7.k();
                b2.e.a aVar110 = b2.e.a;
                d0 d0VarA19 = c0.a(mVarK7, aVar110.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF19 = mVarA4.f();
                androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA4, aVar19);
                z2.g.a aVar111 = z2.g.k0;
                function0A = aVar111.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA19, aVar111.e());
                z4.b(mVarA, i0VarF19, aVar111.g());
                function2B = aVar111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE19, aVar111.f());
                g0 g0Var7 = g0.a;
                MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
                androidx.compose.ui.e eVarD13 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA110 = c0.a(jVar7.k(), aVar110.g(), mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF110 = mVarA4.f();
                androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA4, eVarD13);
                function0A2 = aVar111.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarA110, aVar111.e());
                z4.b(mVarA2, i0VarF110, aVar111.g());
                function2B2 = aVar111.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE110, aVar111.f());
                float f7 = 16;
                androidx.compose.ui.e eVarA7 = g0Var7.a(p2.p(i3.d(i3.h(aVar19, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f7), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zP7 = mVarA4.P(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zP7;
                objN = mVarA4.N();
                if (z3) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                Function1 function111 = (Function1) objN;
                androidx.compose.ui.e eVar10 = eVar3;
                List<m> list10 = listEmptyList;
                Function2<? super m, ? super n, Unit> function112 = function7;
                mVar2 = mVarA4;
                i10 = i3;
                LazyDslKt.LazyColumn(eVarA7, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function111, mVar2, 0, 510);
                androidx.compose.ui.e eVarD14 = androidx.compose.foundation.h.d(i3.h(aVar19, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
                d0 d0VarA111 = c0.a(jVar7.k(), aVar110.g(), mVar2, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF111 = mVar2.f();
                androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVar2, eVarD14);
                function0A3 = aVar111.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A3);
                } else {
                    mVar2.g();
                }
                mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarA111, aVar111.e());
                z4.b(mVarA3, i0VarF111, aVar111.g());
                function2B3 = aVar111.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE111, aVar111.f());
                androidx.compose.ui.e eVarN7 = p2.n(i3.h(aVar19, 0.0f, 1, (Object) null), x3.h.h(f7));
                if ((i10 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN2 = mVar2.N();
                if (z4) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                        public final Object invoke() {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                        }
                    };
                    mVar2.G(objN2);
                }
                function1 = function8;
                r.c(eVarN7, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
                mVar2.i();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar10;
                function4 = function112;
                list3 = list10;
            } else {
                mVar2 = mVarA4;
                mVar2.n();
                eVar2 = eVar;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            function3 = function2;
        } else {
            function3 = function2;
            if ((i & 196608) == 0) {
                if (mVarA4.P(function3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i12 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar;
            }
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i6 != 0) {
                objN4 = mVarA4.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.b
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA4.G(objN4);
                }
                function6 = (Function0) objN4;
            } else {
                function6 = function1;
            }
            if (i8 != 0) {
                objN3 = mVarA4.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.c
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$1$0((m) obj, (n) obj2);
                        }
                    };
                    mVarA4.G(objN3);
                }
                function7 = (Function2) objN3;
            } else {
                function7 = function3;
            }
            if (w.P()) {
                w.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
            }
            androidx.compose.ui.e.a aVar112 = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar8 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK8 = jVar8.k();
            b2.e.a aVar113 = b2.e.a;
            d0 d0VarA112 = c0.a(mVarK8, aVar113.k(), mVarA4, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF112 = mVarA4.f();
            androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA4, aVar112);
            z2.g.a aVar114 = z2.g.k0;
            function0A = aVar114.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarA112, aVar114.e());
            z4.b(mVarA, i0VarF112, aVar114.g());
            function2B = aVar114.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE112, aVar114.f());
            g0 g0Var8 = g0.a;
            MobileOrderListAppBarKt.MobileOrderListAppBar(mobileOrderListAppBarModel, mVarA4, i3 & 14);
            androidx.compose.ui.e eVarD15 = i3.d(i3.h(p2.n(eVar3, x3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            function8 = function6;
            d0 d0VarA113 = c0.a(jVar8.k(), aVar113.g(), mVarA4, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF113 = mVarA4.f();
            androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA4, eVarD15);
            function0A2 = aVar114.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarA113, aVar114.e());
            z4.b(mVarA2, i0VarF113, aVar114.g());
            function2B2 = aVar114.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE113, aVar114.f());
            float f8 = 16;
            androidx.compose.ui.e eVarA8 = g0Var8.a(p2.p(i3.d(i3.h(aVar112, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(f8), 0.0f, 2, (Object) null), 1.0f, false);
            boolean zP8 = mVarA4.P(listEmptyList);
            if ((458752 & i3) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zP8;
            objN = mVarA4.N();
            if (z3) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                    public final Object invoke(Object obj) {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                    }
                };
                mVarA4.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.d
                    public final Object invoke(Object obj) {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$0$0(listEmptyList, function7, (LazyListScope) obj);
                    }
                };
                mVarA4.G(objN);
            }
            Function1 function113 = (Function1) objN;
            androidx.compose.ui.e eVar11 = eVar3;
            List<m> list11 = listEmptyList;
            Function2<? super m, ? super n, Unit> function114 = function7;
            mVar2 = mVarA4;
            i10 = i3;
            LazyDslKt.LazyColumn(eVarA8, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, function113, mVar2, 0, 510);
            androidx.compose.ui.e eVarD16 = androidx.compose.foundation.h.d(i3.h(aVar112, 0.0f, 1, (Object) null), nq.a.n(), (x1) null, 2, (Object) null);
            d0 d0VarA114 = c0.a(jVar8.k(), aVar113.g(), mVar2, 48);
            iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
            i0 i0VarF114 = mVar2.f();
            androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVar2, eVarD16);
            function0A3 = aVar114.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A3);
            } else {
                mVar2.g();
            }
            mVarA3 = z4.a(mVar2);
            z4.b(mVarA3, d0VarA114, aVar114.e());
            z4.b(mVarA3, i0VarF114, aVar114.g());
            function2B3 = aVar114.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE114, aVar114.f());
            androidx.compose.ui.e eVarN8 = p2.n(i3.h(aVar112, 0.0f, 1, (Object) null), x3.h.h(f8));
            if ((i10 & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            objN2 = mVar2.N();
            if (z4) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                    public final Object invoke() {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                    }
                };
                mVar2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.e
                    public final Object invoke() {
                        return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$2$0$1$0$0(function8);
                    }
                };
                mVar2.G(objN2);
            }
            function1 = function8;
            r.c(eVarN8, (s2) null, str, 0L, (Function0) objN2, false, false, (g3) null, mVar2, ((i10 >> 3) & 896) | 6, 234);
            mVar2.i();
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar11;
            function4 = function114;
            list3 = list11;
        } else {
            mVar2 = mVarA4;
            mVar2.n();
            eVar2 = eVar;
            list3 = list2;
            function4 = function3;
        }
        function5 = function1;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.f
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderFilterSheetKt.MobileOrderFilterSheet$lambda$3(mobileOrderListAppBarModel, eVar2, list3, str, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderFilterSheet$lambda$1$0(m mVar, n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "<unused var>");
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderFilterSheet$lambda$2$0$0$0(final List list, final Function2 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$MobileOrderFilterSheetKt.INSTANCE.m168getLambda$1410436356$opp_dine_ui_release(), 3, (Object) null);
        final MobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$1 mobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m169invoke(m mVar) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m169invoke((m) obj);
            }
        };
        lazyListScope.items(list.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return mobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheetKt$MobileOrderFilterSheet$lambda$2$0$0$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                m mVar2 = (m) list.get(i);
                mVar.s(949929874);
                l.h(i3.y(androidx.compose.ui.e.a, 0.0f, Intrinsics.areEqual(mVar2.d(), MobileOrderFilterId.POPULAR.getId()) ? x3.h.h(250) : x3.h.b.c(), 1, (Object) null), mVar2, function2, mVar, m.$stable << 3, 0);
                mVar.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderFilterSheet$lambda$2$0$1$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderFilterSheet$lambda$3(MobileOrderListAppBarModel mobileOrderListAppBarModel, androidx.compose.ui.e eVar, List list, String str, Function0 function0, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        MobileOrderFilterSheet(mobileOrderListAppBarModel, eVar, list, str, function0, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
