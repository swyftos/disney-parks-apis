package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import android.content.Context;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.widget.SnowballHeader;
import j3.g3;
import java.util.List;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "snowballHeaderTitle", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expandMapView", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "arrivalWindowTypeOptions", "Lkotlin/Function1;", "onArrivalTimeWindowTypeSelected", "ListScreen", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ListScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,75:1\n1282#2,6:76\n1282#2,6:82\n1282#2,6:125\n1282#2,6:170\n1282#2,6:184\n87#3:88\n84#3,9:89\n94#3:234\n80#4,6:98\n87#4,3:113\n90#4,2:122\n80#4,6:143\n87#4,3:158\n90#4,2:167\n94#4:178\n80#4,6:200\n87#4,3:215\n90#4,2:224\n94#4:229\n94#4:233\n391#5,9:104\n400#5:124\n391#5,9:149\n400#5:169\n401#5,2:176\n391#5,9:206\n400#5,3:226\n401#5,2:231\n4360#6,6:116\n4360#6,6:161\n4360#6,6:218\n113#7:131\n113#7:132\n113#7:180\n113#7:181\n113#7:182\n113#7:183\n70#8:133\n67#8,9:134\n77#8:179\n70#8:190\n67#8,9:191\n77#8:230\n*S KotlinDebug\n*F\n+ 1 ListScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ListScreenKt\n*L\n33#1:76,6\n35#1:82,6\n42#1:125,6\n57#1:170,6\n70#1:184,6\n37#1:88\n37#1:89,9\n37#1:234\n37#1:98,6\n37#1:113,3\n37#1:122,2\n50#1:143,6\n50#1:158,3\n50#1:167,2\n50#1:178\n63#1:200,6\n63#1:215,3\n63#1:224,2\n63#1:229\n37#1:233\n37#1:104,9\n37#1:124\n50#1:149,9\n50#1:169\n50#1:176,2\n63#1:206,9\n63#1:226,3\n37#1:231,2\n37#1:116,6\n50#1:161,6\n63#1:218,6\n52#1:131\n53#1:132\n62#1:180\n66#1:181\n67#1:182\n68#1:183\n50#1:133\n50#1:134,9\n50#1:179\n63#1:190\n63#1:191,9\n63#1:230\n*E\n"})
public final class ListScreenKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0188  */
    /* JADX WARN: Code duplicated, block: B:102:0x018a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191  */
    /* JADX WARN: Code duplicated, block: B:107:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x020c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0218  */
    /* JADX WARN: Code duplicated, block: B:114:0x021c  */
    /* JADX WARN: Code duplicated, block: B:117:0x023b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:122:0x0268  */
    /* JADX WARN: Code duplicated, block: B:123:0x026a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0279  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0301  */
    /* JADX WARN: Code duplicated, block: B:140:0x0340  */
    /* JADX WARN: Code duplicated, block: B:143:0x034c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0350  */
    /* JADX WARN: Code duplicated, block: B:147:0x036f  */
    /* JADX WARN: Code duplicated, block: B:149:0x037d  */
    /* JADX WARN: Code duplicated, block: B:152:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:96:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    public static final void ListScreen(@Nullable androidx.compose.ui.e eVar, @Nullable String str, @Nullable Function0<Unit> function0, @Nullable List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list, @Nullable Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list2;
        int i7;
        int i8;
        Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function2;
        int i9;
        boolean z;
        final Function0<Unit> function3;
        final androidx.compose.ui.e eVar3;
        final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list3;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function4;
        final String str2;
        w3 w3VarC;
        final Function0<Unit> function5;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> listEmptyList;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        boolean z2;
        Object objN;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z3;
        Object objN2;
        boolean z4;
        Object objN3;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        Object objN4;
        Object objN5;
        n1.m mVarA4 = mVar.A(-7945208);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA4.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                i3 |= mVarA4.changed(str) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    if (mVarA4.P(function0)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        list2 = list;
                        if (mVarA4.P(list2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function2 = function1;
                            if (mVarA4.P(function2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA4.e(z, i3 & 1)) {
                            if (i10 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i11 != 0) {
                                str2 = "Order Food";
                            } else {
                                str2 = str;
                            }
                            if (i4 != 0) {
                                objN5 = mVarA4.N();
                                if (objN5 == n1.m.a.a()) {
                                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA4.G(objN5);
                                }
                                function5 = (Function0) objN5;
                            } else {
                                function5 = function0;
                            }
                            if (i6 != 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = list2;
                            }
                            if (i8 != 0) {
                                objN4 = mVarA4.N();
                                if (objN4 == n1.m.a.a()) {
                                    objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                        public final Object invoke(Object obj) {
                                            return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                        }
                                    };
                                    mVarA4.G(objN4);
                                }
                                function4 = (Function1) objN4;
                            } else {
                                function4 = function2;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                            }
                            b2.e.a aVar = b2.e.a;
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.g(), mVarA4, 48);
                            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                            n1.i0 i0VarF = mVarA4.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVar3);
                            z2.g.a aVar2 = z2.g.k0;
                            function0A = aVar2.a();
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
                            z4.b(mVarA, d0VarA, aVar2.e());
                            z4.b(mVarA, i0VarF, aVar2.g());
                            function2B = aVar2.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar2.f());
                            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                            if ((i3 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objN = mVarA4.N();
                            if (z2 || objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                    }
                                };
                                mVarA4.G(objN);
                            }
                            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                            androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar3, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                            float f = 45;
                            float fH = x3.h.h(f);
                            float fH2 = x3.h.h(f);
                            float f2 = 12;
                            androidx.compose.ui.e eVarI = i3.i(p2.r(aVar3, fH, x3.h.h(f2), fH2, 0.0f, 8, (Object) null), x3.h.h(48));
                            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                            n1.i0 i0VarF2 = mVarA4.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, eVarI);
                            function0A2 = aVar2.a();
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
                            z4.b(mVarA2, d0VarI, aVar2.e());
                            z4.b(mVarA2, i0VarF2, aVar2.g());
                            function2B2 = aVar2.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar2.f());
                            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                            if ((57344 & i3) == 16384) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objN2 = mVarA4.N();
                            if (z3 || objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA4.G(objN2);
                            }
                            ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                            List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list4 = listEmptyList;
                            mVarA4.i();
                            l3.a(i3.i(aVar3, x3.h.h(f2)), mVarA4, 6);
                            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar3, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                            if ((i3 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            objN3 = mVarA4.N();
                            if (z4 || objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                    public final Object invoke() {
                                        return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                    }
                                };
                                mVarA4.G(objN3);
                            }
                            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarD, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                            iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                            n1.i0 i0VarF3 = mVarA4.f();
                            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, eVarJ);
                            function0A3 = aVar2.a();
                            if (mVarA4.B() == null) {
                                n1.h.d();
                            }
                            mVarA4.k();
                            if (mVarA4.z()) {
                                mVarA4.T(function0A3);
                            } else {
                                mVarA4.g();
                            }
                            mVarA3 = z4.a(mVarA4);
                            z4.b(mVarA3, d0VarI2, aVar2.e());
                            z4.b(mVarA3, i0VarF3, aVar2.g());
                            function2B3 = aVar2.b();
                            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                                mVarA3.G(Integer.valueOf(iHashCode3));
                                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                            }
                            z4.b(mVarA3, eVarE3, aVar2.f());
                            oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                            mVarA4 = mVarA4;
                            mVarA4.i();
                            mVarA4.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function3 = function5;
                            list3 = list4;
                        } else {
                            mVarA4.n();
                            function3 = function0;
                            eVar3 = eVar2;
                            list3 = list2;
                            function4 = function2;
                            str2 = str;
                        }
                        w3VarC = mVarA4.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                                public final Object invoke(Object obj, Object obj2) {
                                    return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function2 = function1;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA4.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            str2 = "Order Food";
                        } else {
                            str2 = str;
                        }
                        if (i4 != 0) {
                            objN5 = mVarA4.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA4.G(objN5);
                            }
                            function5 = (Function0) objN5;
                        } else {
                            function5 = function0;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA4.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA4.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                        }
                        b2.e.a aVar4 = b2.e.a;
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar4.g(), mVarA4, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF4 = mVarA4.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVar3);
                        z2.g.a aVar5 = z2.g.k0;
                        function0A = aVar5.a();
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
                        z4.b(mVarA, d0VarA2, aVar5.e());
                        z4.b(mVarA, i0VarF4, aVar5.g());
                        function2B = aVar5.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE4, aVar5.f());
                        androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                        if ((i3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN = mVarA4.N();
                        if (z2) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        } else {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        }
                        androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                        androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar6, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                        float f3 = 45;
                        float fH3 = x3.h.h(f3);
                        float fH4 = x3.h.h(f3);
                        float f4 = 12;
                        androidx.compose.ui.e eVarI2 = i3.i(p2.r(aVar6, fH3, x3.h.h(f4), fH4, 0.0f, 8, (Object) null), x3.h.h(48));
                        x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar4.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF5 = mVarA4.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVarI2);
                        function0A2 = aVar5.a();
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
                        z4.b(mVarA2, d0VarI3, aVar5.e());
                        z4.b(mVarA2, i0VarF5, aVar5.g());
                        function2B2 = aVar5.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE5, aVar5.f());
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objN2 = mVarA4.N();
                        if (z3) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        }
                        ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list5 = listEmptyList;
                        mVarA4.i();
                        l3.a(i3.i(aVar6, x3.h.h(f4)), mVarA4, 6);
                        androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar6, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f4), 0.0f, x3.h.h(f4), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                        if ((i3 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objN3 = mVarA4.N();
                        if (z4) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarD2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                        x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar4.o(), false);
                        iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF6 = mVarA4.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA4, eVarJ2);
                        function0A3 = aVar5.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A3);
                        } else {
                            mVarA4.g();
                        }
                        mVarA3 = z4.a(mVarA4);
                        z4.b(mVarA3, d0VarI4, aVar5.e());
                        z4.b(mVarA3, i0VarF6, aVar5.g());
                        function2B3 = aVar5.b();
                        if (mVarA3.z()) {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        } else {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        }
                        z4.b(mVarA3, eVarE6, aVar5.f());
                        oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                        mVarA4 = mVarA4;
                        mVarA4.i();
                        mVarA4.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function3 = function5;
                        list3 = list5;
                    } else {
                        mVarA4.n();
                        function3 = function0;
                        eVar3 = eVar2;
                        list3 = list2;
                        function4 = function2;
                        str2 = str;
                    }
                    w3VarC = mVarA4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                            public final Object invoke(Object obj, Object obj2) {
                                return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                list2 = list;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function2 = function1;
                        if (mVarA4.P(function2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA4.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            str2 = "Order Food";
                        } else {
                            str2 = str;
                        }
                        if (i4 != 0) {
                            objN5 = mVarA4.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA4.G(objN5);
                            }
                            function5 = (Function0) objN5;
                        } else {
                            function5 = function0;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA4.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA4.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                        }
                        b2.e.a aVar7 = b2.e.a;
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar7.g(), mVarA4, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF7 = mVarA4.f();
                        androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA4, eVar3);
                        z2.g.a aVar8 = z2.g.k0;
                        function0A = aVar8.a();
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
                        z4.b(mVarA, d0VarA3, aVar8.e());
                        z4.b(mVarA, i0VarF7, aVar8.g());
                        function2B = aVar8.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE7, aVar8.f());
                        androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                        if ((i3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN = mVarA4.N();
                        if (z2) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        } else {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        }
                        androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                        androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar9, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                        float f5 = 45;
                        float fH5 = x3.h.h(f5);
                        float fH6 = x3.h.h(f5);
                        float f6 = 12;
                        androidx.compose.ui.e eVarI3 = i3.i(p2.r(aVar9, fH5, x3.h.h(f6), fH6, 0.0f, 8, (Object) null), x3.h.h(48));
                        x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(aVar7.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF8 = mVarA4.f();
                        androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA4, eVarI3);
                        function0A2 = aVar8.a();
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
                        z4.b(mVarA2, d0VarI5, aVar8.e());
                        z4.b(mVarA2, i0VarF8, aVar8.g());
                        function2B2 = aVar8.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE8, aVar8.f());
                        androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objN2 = mVarA4.N();
                        if (z3) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        }
                        ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list6 = listEmptyList;
                        mVarA4.i();
                        l3.a(i3.i(aVar9, x3.h.h(f6)), mVarA4, 6);
                        androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar9, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f6), 0.0f, x3.h.h(f6), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                        if ((i3 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objN3 = mVarA4.N();
                        if (z4) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        androidx.compose.ui.e eVarJ3 = androidx.compose.foundation.z.j(eVarD3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                        x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(aVar7.o(), false);
                        iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF9 = mVarA4.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA4, eVarJ3);
                        function0A3 = aVar8.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A3);
                        } else {
                            mVarA4.g();
                        }
                        mVarA3 = z4.a(mVarA4);
                        z4.b(mVarA3, d0VarI6, aVar8.e());
                        z4.b(mVarA3, i0VarF9, aVar8.g());
                        function2B3 = aVar8.b();
                        if (mVarA3.z()) {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        } else {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        }
                        z4.b(mVarA3, eVarE9, aVar8.f());
                        oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                        mVarA4 = mVarA4;
                        mVarA4.i();
                        mVarA4.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function3 = function5;
                        list3 = list6;
                    } else {
                        mVarA4.n();
                        function3 = function0;
                        eVar3 = eVar2;
                        list3 = list2;
                        function4 = function2;
                        str2 = str;
                    }
                    w3VarC = mVarA4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                            public final Object invoke(Object obj, Object obj2) {
                                return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function2 = function1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar10 = b2.e.a;
                    x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar10.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF10 = mVarA4.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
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
                    z4.b(mVarA, d0VarA4, aVar11.e());
                    z4.b(mVarA, i0VarF10, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE10, aVar11.f());
                    androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar12 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar12, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f7 = 45;
                    float fH7 = x3.h.h(f7);
                    float fH8 = x3.h.h(f7);
                    float f8 = 12;
                    androidx.compose.ui.e eVarI4 = i3.i(p2.r(aVar12, fH7, x3.h.h(f8), fH8, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(aVar10.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF11 = mVarA4.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA4, eVarI4);
                    function0A2 = aVar11.a();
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
                    z4.b(mVarA2, d0VarI7, aVar11.e());
                    z4.b(mVarA2, i0VarF11, aVar11.g());
                    function2B2 = aVar11.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE11, aVar11.f());
                    androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list7 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar12, x3.h.h(f8)), mVarA4, 6);
                    androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar12, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f8), 0.0f, x3.h.h(f8), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ4 = androidx.compose.foundation.z.j(eVarD4, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(aVar10.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF12 = mVarA4.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA4, eVarJ4);
                    function0A3 = aVar11.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI8, aVar11.e());
                    z4.b(mVarA3, i0VarF12, aVar11.g());
                    function2B3 = aVar11.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE12, aVar11.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list7;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    list2 = list;
                    if (mVarA4.P(list2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function2 = function1;
                        if (mVarA4.P(function2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA4.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            str2 = "Order Food";
                        } else {
                            str2 = str;
                        }
                        if (i4 != 0) {
                            objN5 = mVarA4.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA4.G(objN5);
                            }
                            function5 = (Function0) objN5;
                        } else {
                            function5 = function0;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA4.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA4.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                        }
                        b2.e.a aVar13 = b2.e.a;
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar13.g(), mVarA4, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF13 = mVarA4.f();
                        androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA4, eVar3);
                        z2.g.a aVar14 = z2.g.k0;
                        function0A = aVar14.a();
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
                        z4.b(mVarA, d0VarA5, aVar14.e());
                        z4.b(mVarA, i0VarF13, aVar14.g());
                        function2B = aVar14.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE13, aVar14.f());
                        androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                        if ((i3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN = mVarA4.N();
                        if (z2) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        } else {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        }
                        androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                        androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar15, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                        float f9 = 45;
                        float fH9 = x3.h.h(f9);
                        float fH10 = x3.h.h(f9);
                        float f10 = 12;
                        androidx.compose.ui.e eVarI5 = i3.i(p2.r(aVar15, fH9, x3.h.h(f10), fH10, 0.0f, 8, (Object) null), x3.h.h(48));
                        x2.d0 d0VarI9 = androidx.compose.foundation.layout.q.i(aVar13.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF14 = mVarA4.f();
                        androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA4, eVarI5);
                        function0A2 = aVar14.a();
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
                        z4.b(mVarA2, d0VarI9, aVar14.e());
                        z4.b(mVarA2, i0VarF14, aVar14.g());
                        function2B2 = aVar14.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE14, aVar14.f());
                        androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objN2 = mVarA4.N();
                        if (z3) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        }
                        ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list8 = listEmptyList;
                        mVarA4.i();
                        l3.a(i3.i(aVar15, x3.h.h(f10)), mVarA4, 6);
                        androidx.compose.ui.e eVarD5 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar15, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f10), 0.0f, x3.h.h(f10), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                        if ((i3 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objN3 = mVarA4.N();
                        if (z4) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        androidx.compose.ui.e eVarJ5 = androidx.compose.foundation.z.j(eVarD5, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                        x2.d0 d0VarI10 = androidx.compose.foundation.layout.q.i(aVar13.o(), false);
                        iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF15 = mVarA4.f();
                        androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA4, eVarJ5);
                        function0A3 = aVar14.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A3);
                        } else {
                            mVarA4.g();
                        }
                        mVarA3 = z4.a(mVarA4);
                        z4.b(mVarA3, d0VarI10, aVar14.e());
                        z4.b(mVarA3, i0VarF15, aVar14.g());
                        function2B3 = aVar14.b();
                        if (mVarA3.z()) {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        } else {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        }
                        z4.b(mVarA3, eVarE15, aVar14.f());
                        oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                        mVarA4 = mVarA4;
                        mVarA4.i();
                        mVarA4.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function3 = function5;
                        list3 = list8;
                    } else {
                        mVarA4.n();
                        function3 = function0;
                        eVar3 = eVar2;
                        list3 = list2;
                        function4 = function2;
                        str2 = str;
                    }
                    w3VarC = mVarA4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                            public final Object invoke(Object obj, Object obj2) {
                                return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function2 = function1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar16 = b2.e.a;
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar16.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF16 = mVarA4.f();
                    androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar17 = z2.g.k0;
                    function0A = aVar17.a();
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
                    z4.b(mVarA, d0VarA6, aVar17.e());
                    z4.b(mVarA, i0VarF16, aVar17.g());
                    function2B = aVar17.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE16, aVar17.f());
                    androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar18 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar18, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f11 = 45;
                    float fH11 = x3.h.h(f11);
                    float fH12 = x3.h.h(f11);
                    float f12 = 12;
                    androidx.compose.ui.e eVarI6 = i3.i(p2.r(aVar18, fH11, x3.h.h(f12), fH12, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI11 = androidx.compose.foundation.layout.q.i(aVar16.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF17 = mVarA4.f();
                    androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA4, eVarI6);
                    function0A2 = aVar17.a();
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
                    z4.b(mVarA2, d0VarI11, aVar17.e());
                    z4.b(mVarA2, i0VarF17, aVar17.g());
                    function2B2 = aVar17.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE17, aVar17.f());
                    androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list9 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar18, x3.h.h(f12)), mVarA4, 6);
                    androidx.compose.ui.e eVarD6 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar18, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f12), 0.0f, x3.h.h(f12), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ6 = androidx.compose.foundation.z.j(eVarD6, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI12 = androidx.compose.foundation.layout.q.i(aVar16.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF18 = mVarA4.f();
                    androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA4, eVarJ6);
                    function0A3 = aVar17.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI12, aVar17.e());
                    z4.b(mVarA3, i0VarF18, aVar17.g());
                    function2B3 = aVar17.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE18, aVar17.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list9;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            list2 = list;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (mVarA4.P(function2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar19 = b2.e.a;
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar19.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF19 = mVarA4.f();
                    androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar110 = z2.g.k0;
                    function0A = aVar110.a();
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
                    z4.b(mVarA, d0VarA7, aVar110.e());
                    z4.b(mVarA, i0VarF19, aVar110.g());
                    function2B = aVar110.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE19, aVar110.f());
                    androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar111 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar111, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f13 = 45;
                    float fH13 = x3.h.h(f13);
                    float fH14 = x3.h.h(f13);
                    float f14 = 12;
                    androidx.compose.ui.e eVarI7 = i3.i(p2.r(aVar111, fH13, x3.h.h(f14), fH14, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI13 = androidx.compose.foundation.layout.q.i(aVar19.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF110 = mVarA4.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA4, eVarI7);
                    function0A2 = aVar110.a();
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
                    z4.b(mVarA2, d0VarI13, aVar110.e());
                    z4.b(mVarA2, i0VarF110, aVar110.g());
                    function2B2 = aVar110.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE110, aVar110.f());
                    androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list10 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar111, x3.h.h(f14)), mVarA4, 6);
                    androidx.compose.ui.e eVarD7 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar111, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f14), 0.0f, x3.h.h(f14), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ7 = androidx.compose.foundation.z.j(eVarD7, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI14 = androidx.compose.foundation.layout.q.i(aVar19.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF111 = mVarA4.f();
                    androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA4, eVarJ7);
                    function0A3 = aVar110.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI14, aVar110.e());
                    z4.b(mVarA3, i0VarF111, aVar110.g());
                    function2B3 = aVar110.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE111, aVar110.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list10;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    str2 = "Order Food";
                } else {
                    str2 = str;
                }
                if (i4 != 0) {
                    objN5 = mVarA4.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN5);
                    }
                    function5 = (Function0) objN5;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i8 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                }
                b2.e.a aVar112 = b2.e.a;
                x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar112.g(), mVarA4, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF112 = mVarA4.f();
                androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA4, eVar3);
                z2.g.a aVar113 = z2.g.k0;
                function0A = aVar113.a();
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
                z4.b(mVarA, d0VarA8, aVar113.e());
                z4.b(mVarA, i0VarF112, aVar113.g());
                function2B = aVar113.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE112, aVar113.f());
                androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e.a aVar114 = androidx.compose.ui.e.a;
                androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar114, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                float f15 = 45;
                float fH15 = x3.h.h(f15);
                float fH16 = x3.h.h(f15);
                float f16 = 12;
                androidx.compose.ui.e eVarI8 = i3.i(p2.r(aVar114, fH15, x3.h.h(f16), fH16, 0.0f, 8, (Object) null), x3.h.h(48));
                x2.d0 d0VarI15 = androidx.compose.foundation.layout.q.i(aVar112.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF113 = mVarA4.f();
                androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA4, eVarI8);
                function0A2 = aVar113.a();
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
                z4.b(mVarA2, d0VarI15, aVar113.e());
                z4.b(mVarA2, i0VarF113, aVar113.g());
                function2B2 = aVar113.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE113, aVar113.f());
                androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA4.N();
                if (z3) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                }
                ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list11 = listEmptyList;
                mVarA4.i();
                l3.a(i3.i(aVar114, x3.h.h(f16)), mVarA4, 6);
                androidx.compose.ui.e eVarD8 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar114, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f16), 0.0f, x3.h.h(f16), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN3 = mVarA4.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                }
                androidx.compose.ui.e eVarJ8 = androidx.compose.foundation.z.j(eVarD8, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                x2.d0 d0VarI16 = androidx.compose.foundation.layout.q.i(aVar112.o(), false);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF114 = mVarA4.f();
                androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA4, eVarJ8);
                function0A3 = aVar113.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI16, aVar113.e());
                z4.b(mVarA3, i0VarF114, aVar113.g());
                function2B3 = aVar113.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE114, aVar113.f());
                oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                mVarA4 = mVarA4;
                mVarA4.i();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function5;
                list3 = list11;
            } else {
                mVarA4.n();
                function3 = function0;
                eVar3 = eVar2;
                list3 = list2;
                function4 = function2;
                str2 = str;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                if (mVarA4.P(function0)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    list2 = list;
                    if (mVarA4.P(list2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function2 = function1;
                        if (mVarA4.P(function2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA4.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            str2 = "Order Food";
                        } else {
                            str2 = str;
                        }
                        if (i4 != 0) {
                            objN5 = mVarA4.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA4.G(objN5);
                            }
                            function5 = (Function0) objN5;
                        } else {
                            function5 = function0;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA4.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                    public final Object invoke(Object obj) {
                                        return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA4.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                        }
                        b2.e.a aVar115 = b2.e.a;
                        x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar115.g(), mVarA4, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF115 = mVarA4.f();
                        androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA4, eVar3);
                        z2.g.a aVar116 = z2.g.k0;
                        function0A = aVar116.a();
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
                        z4.b(mVarA, d0VarA9, aVar116.e());
                        z4.b(mVarA, i0VarF115, aVar116.g());
                        function2B = aVar116.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE115, aVar116.f());
                        androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                        if ((i3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN = mVarA4.N();
                        if (z2) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        } else {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                                }
                            };
                            mVarA4.G(objN);
                        }
                        androidx.compose.ui.e.a aVar117 = androidx.compose.ui.e.a;
                        androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar117, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                        float f17 = 45;
                        float fH17 = x3.h.h(f17);
                        float fH18 = x3.h.h(f17);
                        float f18 = 12;
                        androidx.compose.ui.e eVarI9 = i3.i(p2.r(aVar117, fH17, x3.h.h(f18), fH18, 0.0f, 8, (Object) null), x3.h.h(48));
                        x2.d0 d0VarI17 = androidx.compose.foundation.layout.q.i(aVar115.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF116 = mVarA4.f();
                        androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA4, eVarI9);
                        function0A2 = aVar116.a();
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
                        z4.b(mVarA2, d0VarI17, aVar116.e());
                        z4.b(mVarA2, i0VarF116, aVar116.g());
                        function2B2 = aVar116.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE116, aVar116.f());
                        androidx.compose.foundation.layout.w wVar9 = androidx.compose.foundation.layout.w.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objN2 = mVarA4.N();
                        if (z3) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN2);
                        }
                        ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list12 = listEmptyList;
                        mVarA4.i();
                        l3.a(i3.i(aVar117, x3.h.h(f18)), mVarA4, 6);
                        androidx.compose.ui.e eVarD9 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar117, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f18), 0.0f, x3.h.h(f18), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                        if ((i3 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objN3 = mVarA4.N();
                        if (z4) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                                public final Object invoke() {
                                    return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        androidx.compose.ui.e eVarJ9 = androidx.compose.foundation.z.j(eVarD9, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                        x2.d0 d0VarI18 = androidx.compose.foundation.layout.q.i(aVar115.o(), false);
                        iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                        n1.i0 i0VarF117 = mVarA4.f();
                        androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA4, eVarJ9);
                        function0A3 = aVar116.a();
                        if (mVarA4.B() == null) {
                            n1.h.d();
                        }
                        mVarA4.k();
                        if (mVarA4.z()) {
                            mVarA4.T(function0A3);
                        } else {
                            mVarA4.g();
                        }
                        mVarA3 = z4.a(mVarA4);
                        z4.b(mVarA3, d0VarI18, aVar116.e());
                        z4.b(mVarA3, i0VarF117, aVar116.g());
                        function2B3 = aVar116.b();
                        if (mVarA3.z()) {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        } else {
                            mVarA3.G(Integer.valueOf(iHashCode3));
                            mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                        }
                        z4.b(mVarA3, eVarE117, aVar116.f());
                        oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                        mVarA4 = mVarA4;
                        mVarA4.i();
                        mVarA4.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function3 = function5;
                        list3 = list12;
                    } else {
                        mVarA4.n();
                        function3 = function0;
                        eVar3 = eVar2;
                        list3 = list2;
                        function4 = function2;
                        str2 = str;
                    }
                    w3VarC = mVarA4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                            public final Object invoke(Object obj, Object obj2) {
                                return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function2 = function1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar118 = b2.e.a;
                    x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar118.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF118 = mVarA4.f();
                    androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar119 = z2.g.k0;
                    function0A = aVar119.a();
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
                    z4.b(mVarA, d0VarA10, aVar119.e());
                    z4.b(mVarA, i0VarF118, aVar119.g());
                    function2B = aVar119.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE118, aVar119.f());
                    androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar1110 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar1110, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f19 = 45;
                    float fH19 = x3.h.h(f19);
                    float fH110 = x3.h.h(f19);
                    float f110 = 12;
                    androidx.compose.ui.e eVarI10 = i3.i(p2.r(aVar1110, fH19, x3.h.h(f110), fH110, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI19 = androidx.compose.foundation.layout.q.i(aVar118.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF119 = mVarA4.f();
                    androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA4, eVarI10);
                    function0A2 = aVar119.a();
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
                    z4.b(mVarA2, d0VarI19, aVar119.e());
                    z4.b(mVarA2, i0VarF119, aVar119.g());
                    function2B2 = aVar119.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE119, aVar119.f());
                    androidx.compose.foundation.layout.w wVar10 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list13 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar1110, x3.h.h(f110)), mVarA4, 6);
                    androidx.compose.ui.e eVarD10 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar1110, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f110), 0.0f, x3.h.h(f110), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ10 = androidx.compose.foundation.z.j(eVarD10, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI110 = androidx.compose.foundation.layout.q.i(aVar118.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1110 = mVarA4.f();
                    androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA4, eVarJ10);
                    function0A3 = aVar119.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI110, aVar119.e());
                    z4.b(mVarA3, i0VarF1110, aVar119.g());
                    function2B3 = aVar119.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE1110, aVar119.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list13;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            list2 = list;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (mVarA4.P(function2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar1111 = b2.e.a;
                    x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar1111.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1111 = mVarA4.f();
                    androidx.compose.ui.e eVarE1111 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar1112 = z2.g.k0;
                    function0A = aVar1112.a();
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
                    z4.b(mVarA, d0VarA11, aVar1112.e());
                    z4.b(mVarA, i0VarF1111, aVar1112.g());
                    function2B = aVar1112.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE1111, aVar1112.f());
                    androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar1113 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar1113, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f111 = 45;
                    float fH111 = x3.h.h(f111);
                    float fH112 = x3.h.h(f111);
                    float f112 = 12;
                    androidx.compose.ui.e eVarI11 = i3.i(p2.r(aVar1113, fH111, x3.h.h(f112), fH112, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI111 = androidx.compose.foundation.layout.q.i(aVar1111.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1112 = mVarA4.f();
                    androidx.compose.ui.e eVarE1112 = androidx.compose.ui.c.e(mVarA4, eVarI11);
                    function0A2 = aVar1112.a();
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
                    z4.b(mVarA2, d0VarI111, aVar1112.e());
                    z4.b(mVarA2, i0VarF1112, aVar1112.g());
                    function2B2 = aVar1112.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE1112, aVar1112.f());
                    androidx.compose.foundation.layout.w wVar11 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list14 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar1113, x3.h.h(f112)), mVarA4, 6);
                    androidx.compose.ui.e eVarD11 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar1113, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f112), 0.0f, x3.h.h(f112), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ11 = androidx.compose.foundation.z.j(eVarD11, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI112 = androidx.compose.foundation.layout.q.i(aVar1111.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1113 = mVarA4.f();
                    androidx.compose.ui.e eVarE1113 = androidx.compose.ui.c.e(mVarA4, eVarJ11);
                    function0A3 = aVar1112.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI112, aVar1112.e());
                    z4.b(mVarA3, i0VarF1113, aVar1112.g());
                    function2B3 = aVar1112.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE1113, aVar1112.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list14;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    str2 = "Order Food";
                } else {
                    str2 = str;
                }
                if (i4 != 0) {
                    objN5 = mVarA4.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN5);
                    }
                    function5 = (Function0) objN5;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i8 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                }
                b2.e.a aVar1114 = b2.e.a;
                x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar1114.g(), mVarA4, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF1114 = mVarA4.f();
                androidx.compose.ui.e eVarE1114 = androidx.compose.ui.c.e(mVarA4, eVar3);
                z2.g.a aVar1115 = z2.g.k0;
                function0A = aVar1115.a();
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
                z4.b(mVarA, d0VarA12, aVar1115.e());
                z4.b(mVarA, i0VarF1114, aVar1115.g());
                function2B = aVar1115.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1114, aVar1115.f());
                androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e.a aVar1116 = androidx.compose.ui.e.a;
                androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar1116, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                float f113 = 45;
                float fH113 = x3.h.h(f113);
                float fH114 = x3.h.h(f113);
                float f114 = 12;
                androidx.compose.ui.e eVarI12 = i3.i(p2.r(aVar1116, fH113, x3.h.h(f114), fH114, 0.0f, 8, (Object) null), x3.h.h(48));
                x2.d0 d0VarI113 = androidx.compose.foundation.layout.q.i(aVar1114.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF1115 = mVarA4.f();
                androidx.compose.ui.e eVarE1115 = androidx.compose.ui.c.e(mVarA4, eVarI12);
                function0A2 = aVar1115.a();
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
                z4.b(mVarA2, d0VarI113, aVar1115.e());
                z4.b(mVarA2, i0VarF1115, aVar1115.g());
                function2B2 = aVar1115.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE1115, aVar1115.f());
                androidx.compose.foundation.layout.w wVar12 = androidx.compose.foundation.layout.w.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA4.N();
                if (z3) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                }
                ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list15 = listEmptyList;
                mVarA4.i();
                l3.a(i3.i(aVar1116, x3.h.h(f114)), mVarA4, 6);
                androidx.compose.ui.e eVarD12 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar1116, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f114), 0.0f, x3.h.h(f114), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN3 = mVarA4.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                }
                androidx.compose.ui.e eVarJ12 = androidx.compose.foundation.z.j(eVarD12, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                x2.d0 d0VarI114 = androidx.compose.foundation.layout.q.i(aVar1114.o(), false);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF1116 = mVarA4.f();
                androidx.compose.ui.e eVarE1116 = androidx.compose.ui.c.e(mVarA4, eVarJ12);
                function0A3 = aVar1115.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI114, aVar1115.e());
                z4.b(mVarA3, i0VarF1116, aVar1115.g());
                function2B3 = aVar1115.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE1116, aVar1115.f());
                oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                mVarA4 = mVarA4;
                mVarA4.i();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function5;
                list3 = list15;
            } else {
                mVarA4.n();
                function3 = function0;
                eVar3 = eVar2;
                list3 = list2;
                function4 = function2;
                str2 = str;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                list2 = list;
                if (mVarA4.P(list2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (mVarA4.P(function2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        str2 = "Order Food";
                    } else {
                        str2 = str;
                    }
                    if (i4 != 0) {
                        objN5 = mVarA4.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA4.G(objN5);
                        }
                        function5 = (Function0) objN5;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA4.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                                public final Object invoke(Object obj) {
                                    return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA4.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                    }
                    b2.e.a aVar1117 = b2.e.a;
                    x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar1117.g(), mVarA4, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1117 = mVarA4.f();
                    androidx.compose.ui.e eVarE1117 = androidx.compose.ui.c.e(mVarA4, eVar3);
                    z2.g.a aVar1118 = z2.g.k0;
                    function0A = aVar1118.a();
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
                    z4.b(mVarA, d0VarA13, aVar1118.e());
                    z4.b(mVarA, i0VarF1117, aVar1118.g());
                    function2B = aVar1118.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE1117, aVar1118.f());
                    androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e.a aVar1119 = androidx.compose.ui.e.a;
                    androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar1119, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                    float f115 = 45;
                    float fH115 = x3.h.h(f115);
                    float fH116 = x3.h.h(f115);
                    float f116 = 12;
                    androidx.compose.ui.e eVarI13 = i3.i(p2.r(aVar1119, fH115, x3.h.h(f116), fH116, 0.0f, 8, (Object) null), x3.h.h(48));
                    x2.d0 d0VarI115 = androidx.compose.foundation.layout.q.i(aVar1117.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1118 = mVarA4.f();
                    androidx.compose.ui.e eVarE1118 = androidx.compose.ui.c.e(mVarA4, eVarI13);
                    function0A2 = aVar1118.a();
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
                    z4.b(mVarA2, d0VarI115, aVar1118.e());
                    z4.b(mVarA2, i0VarF1118, aVar1118.g());
                    function2B2 = aVar1118.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE1118, aVar1118.f());
                    androidx.compose.foundation.layout.w wVar13 = androidx.compose.foundation.layout.w.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA4.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                    List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list16 = listEmptyList;
                    mVarA4.i();
                    l3.a(i3.i(aVar1119, x3.h.h(f116)), mVarA4, 6);
                    androidx.compose.ui.e eVarD13 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar1119, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f116), 0.0f, x3.h.h(f116), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objN3 = mVarA4.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                            public final Object invoke() {
                                return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ13 = androidx.compose.foundation.z.j(eVarD13, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    x2.d0 d0VarI116 = androidx.compose.foundation.layout.q.i(aVar1117.o(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF1119 = mVarA4.f();
                    androidx.compose.ui.e eVarE1119 = androidx.compose.ui.c.e(mVarA4, eVarJ13);
                    function0A3 = aVar1118.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI116, aVar1118.e());
                    z4.b(mVarA3, i0VarF1119, aVar1118.g());
                    function2B3 = aVar1118.b();
                    if (mVarA3.z()) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE1119, aVar1118.f());
                    oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                    mVarA4 = mVarA4;
                    mVarA4.i();
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    list3 = list16;
                } else {
                    mVarA4.n();
                    function3 = function0;
                    eVar3 = eVar2;
                    list3 = list2;
                    function4 = function2;
                    str2 = str;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    str2 = "Order Food";
                } else {
                    str2 = str;
                }
                if (i4 != 0) {
                    objN5 = mVarA4.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN5);
                    }
                    function5 = (Function0) objN5;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i8 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                }
                b2.e.a aVar11110 = b2.e.a;
                x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar11110.g(), mVarA4, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11110 = mVarA4.f();
                androidx.compose.ui.e eVarE11110 = androidx.compose.ui.c.e(mVarA4, eVar3);
                z2.g.a aVar11111 = z2.g.k0;
                function0A = aVar11111.a();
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
                z4.b(mVarA, d0VarA14, aVar11111.e());
                z4.b(mVarA, i0VarF11110, aVar11111.g());
                function2B = aVar11111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11110, aVar11111.f());
                androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e.a aVar11112 = androidx.compose.ui.e.a;
                androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar11112, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                float f117 = 45;
                float fH117 = x3.h.h(f117);
                float fH118 = x3.h.h(f117);
                float f118 = 12;
                androidx.compose.ui.e eVarI14 = i3.i(p2.r(aVar11112, fH117, x3.h.h(f118), fH118, 0.0f, 8, (Object) null), x3.h.h(48));
                x2.d0 d0VarI117 = androidx.compose.foundation.layout.q.i(aVar11110.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11111 = mVarA4.f();
                androidx.compose.ui.e eVarE11111 = androidx.compose.ui.c.e(mVarA4, eVarI14);
                function0A2 = aVar11111.a();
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
                z4.b(mVarA2, d0VarI117, aVar11111.e());
                z4.b(mVarA2, i0VarF11111, aVar11111.g());
                function2B2 = aVar11111.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE11111, aVar11111.f());
                androidx.compose.foundation.layout.w wVar14 = androidx.compose.foundation.layout.w.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA4.N();
                if (z3) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                }
                ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list17 = listEmptyList;
                mVarA4.i();
                l3.a(i3.i(aVar11112, x3.h.h(f118)), mVarA4, 6);
                androidx.compose.ui.e eVarD14 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar11112, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f118), 0.0f, x3.h.h(f118), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN3 = mVarA4.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                }
                androidx.compose.ui.e eVarJ14 = androidx.compose.foundation.z.j(eVarD14, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                x2.d0 d0VarI118 = androidx.compose.foundation.layout.q.i(aVar11110.o(), false);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11112 = mVarA4.f();
                androidx.compose.ui.e eVarE11112 = androidx.compose.ui.c.e(mVarA4, eVarJ14);
                function0A3 = aVar11111.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI118, aVar11111.e());
                z4.b(mVarA3, i0VarF11112, aVar11111.g());
                function2B3 = aVar11111.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE11112, aVar11111.f());
                oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                mVarA4 = mVarA4;
                mVarA4.i();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function5;
                list3 = list17;
            } else {
                mVarA4.n();
                function3 = function0;
                eVar3 = eVar2;
                list3 = list2;
                function4 = function2;
                str2 = str;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        list2 = list;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function2 = function1;
                if (mVarA4.P(function2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    str2 = "Order Food";
                } else {
                    str2 = str;
                }
                if (i4 != 0) {
                    objN5 = mVarA4.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA4.G(objN5);
                    }
                    function5 = (Function0) objN5;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i8 != 0) {
                    objN4 = mVarA4.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                            public final Object invoke(Object obj) {
                                return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA4.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
                }
                b2.e.a aVar11113 = b2.e.a;
                x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar11113.g(), mVarA4, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11113 = mVarA4.f();
                androidx.compose.ui.e eVarE11113 = androidx.compose.ui.c.e(mVarA4, eVar3);
                z2.g.a aVar11114 = z2.g.k0;
                function0A = aVar11114.a();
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
                z4.b(mVarA, d0VarA15, aVar11114.e());
                z4.b(mVarA, i0VarF11113, aVar11114.g());
                function2B = aVar11114.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11113, aVar11114.f());
                androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e.a aVar11115 = androidx.compose.ui.e.a;
                androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar11115, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
                float f119 = 45;
                float fH119 = x3.h.h(f119);
                float fH1110 = x3.h.h(f119);
                float f1110 = 12;
                androidx.compose.ui.e eVarI15 = i3.i(p2.r(aVar11115, fH119, x3.h.h(f1110), fH1110, 0.0f, 8, (Object) null), x3.h.h(48));
                x2.d0 d0VarI119 = androidx.compose.foundation.layout.q.i(aVar11113.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11114 = mVarA4.f();
                androidx.compose.ui.e eVarE11114 = androidx.compose.ui.c.e(mVarA4, eVarI15);
                function0A2 = aVar11114.a();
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
                z4.b(mVarA2, d0VarI119, aVar11114.e());
                z4.b(mVarA2, i0VarF11114, aVar11114.g());
                function2B2 = aVar11114.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE11114, aVar11114.f());
                androidx.compose.foundation.layout.w wVar15 = androidx.compose.foundation.layout.w.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA4.N();
                if (z3) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN2);
                }
                ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
                List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list18 = listEmptyList;
                mVarA4.i();
                l3.a(i3.i(aVar11115, x3.h.h(f1110)), mVarA4, 6);
                androidx.compose.ui.e eVarD15 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar11115, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f1110), 0.0f, x3.h.h(f1110), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objN3 = mVarA4.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                        public final Object invoke() {
                            return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                        }
                    };
                    mVarA4.G(objN3);
                }
                androidx.compose.ui.e eVarJ15 = androidx.compose.foundation.z.j(eVarD15, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                x2.d0 d0VarI1110 = androidx.compose.foundation.layout.q.i(aVar11113.o(), false);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF11115 = mVarA4.f();
                androidx.compose.ui.e eVarE11115 = androidx.compose.ui.c.e(mVarA4, eVarJ15);
                function0A3 = aVar11114.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI1110, aVar11114.e());
                z4.b(mVarA3, i0VarF11115, aVar11114.g());
                function2B3 = aVar11114.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE11115, aVar11114.f());
                oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
                mVarA4 = mVarA4;
                mVarA4.i();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function5;
                list3 = list18;
            } else {
                mVarA4.n();
                function3 = function0;
                eVar3 = eVar2;
                list3 = list2;
                function4 = function2;
                str2 = str;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function2 = function1;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i11 != 0) {
                str2 = "Order Food";
            } else {
                str2 = str;
            }
            if (i4 != 0) {
                objN5 = mVarA4.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA4.G(objN5);
                }
                function5 = (Function0) objN5;
            } else {
                function5 = function0;
            }
            if (i6 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i8 != 0) {
                objN4 = mVarA4.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l
                        public final Object invoke(Object obj) {
                            return ListScreenKt.ListScreen$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA4.G(objN4);
                }
                function4 = (Function1) objN4;
            } else {
                function4 = function2;
            }
            if (n1.w.P()) {
                n1.w.Y(-7945208, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ListScreen (ListScreen.kt:35)");
            }
            b2.e.a aVar11116 = b2.e.a;
            x2.d0 d0VarA16 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar11116.g(), mVarA4, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF11116 = mVarA4.f();
            androidx.compose.ui.e eVarE11116 = androidx.compose.ui.c.e(mVarA4, eVar3);
            z2.g.a aVar11117 = z2.g.k0;
            function0A = aVar11117.a();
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
            z4.b(mVarA, d0VarA16, aVar11117.e());
            z4.b(mVarA, i0VarF11116, aVar11117.g());
            function2B = aVar11117.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE11116, aVar11117.f());
            androidx.compose.foundation.layout.g0 g0Var16 = androidx.compose.foundation.layout.g0.a;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA4.N();
            if (z2) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                    public final Object invoke(Object obj) {
                        return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                    }
                };
                mVarA4.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m
                    public final Object invoke(Object obj) {
                        return ListScreenKt.ListScreen$lambda$2$0$0(str2, (Context) obj);
                    }
                };
                mVarA4.G(objN);
            }
            androidx.compose.ui.e.a aVar11118 = androidx.compose.ui.e.a;
            androidx.compose.ui.viewinterop.o.b((Function1) objN, i3.h(aVar11118, 0.0f, 1, (Object) null), (Function1) null, mVarA4, 48, 4);
            float f1111 = 45;
            float fH1111 = x3.h.h(f1111);
            float fH1112 = x3.h.h(f1111);
            float f1112 = 12;
            androidx.compose.ui.e eVarI16 = i3.i(p2.r(aVar11118, fH1111, x3.h.h(f1112), fH1112, 0.0f, 8, (Object) null), x3.h.h(48));
            x2.d0 d0VarI1111 = androidx.compose.foundation.layout.q.i(aVar11116.o(), false);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF11117 = mVarA4.f();
            androidx.compose.ui.e eVarE11117 = androidx.compose.ui.c.e(mVarA4, eVarI16);
            function0A2 = aVar11117.a();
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
            z4.b(mVarA2, d0VarI1111, aVar11117.e());
            z4.b(mVarA2, i0VarF11117, aVar11117.g());
            function2B2 = aVar11117.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE11117, aVar11117.f());
            androidx.compose.foundation.layout.w wVar16 = androidx.compose.foundation.layout.w.a;
            if ((57344 & i3) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN2 = mVarA4.N();
            if (z3) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                    public final Object invoke(Object obj) {
                        return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                    }
                };
                mVarA4.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n
                    public final Object invoke(Object obj) {
                        return ListScreenKt.ListScreen$lambda$2$1$0$0(function4, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                    }
                };
                mVarA4.G(objN2);
            }
            ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, listEmptyList, 0, (Function1) objN2, mVarA4, (i3 >> 6) & 112, 5);
            List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list19 = listEmptyList;
            mVarA4.i();
            l3.a(i3.i(aVar11118, x3.h.h(f1112)), mVarA4, 6);
            androidx.compose.ui.e eVarD16 = androidx.compose.foundation.h.d(f2.e.a(p2.r(i3.i(i3.h(aVar11118, 0.0f, 1, (Object) null), x3.h.h(100)), x3.h.h(f1112), 0.0f, x3.h.h(f1112), 0.0f, 10, (Object) null), o0.h.d(x3.h.h(20))), androidx.compose.ui.graphics.i0.b.f(), (x1) null, 2, (Object) null);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objN3 = mVarA4.N();
            if (z4) {
                objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                    public final Object invoke() {
                        return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                    }
                };
                mVarA4.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o
                    public final Object invoke() {
                        return ListScreenKt.ListScreen$lambda$2$2$0(function5);
                    }
                };
                mVarA4.G(objN3);
            }
            androidx.compose.ui.e eVarJ16 = androidx.compose.foundation.z.j(eVarD16, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
            x2.d0 d0VarI1112 = androidx.compose.foundation.layout.q.i(aVar11116.o(), false);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF11118 = mVarA4.f();
            androidx.compose.ui.e eVarE11118 = androidx.compose.ui.c.e(mVarA4, eVarJ16);
            function0A3 = aVar11117.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarI1112, aVar11117.e());
            z4.b(mVarA3, i0VarF11118, aVar11117.g());
            function2B3 = aVar11117.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE11118, aVar11117.f());
            oa.l("Switch to map view", (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, 6, 0, 131070);
            mVarA4 = mVarA4;
            mVarA4.i();
            mVarA4.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function3 = function5;
            list3 = list19;
        } else {
            mVarA4.n();
            function3 = function0;
            eVar3 = eVar2;
            list3 = list2;
            function4 = function2;
            str2 = str;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p
                public final Object invoke(Object obj, Object obj2) {
                    return ListScreenKt.ListScreen$lambda$3(eVar3, str2, function3, list3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListScreen$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnowballHeader ListScreen$lambda$2$0$0(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SnowballHeader snowballHeader = new SnowballHeader(context);
        snowballHeader.setHeaderTitle(str);
        cp.a.c(snowballHeader);
        return snowballHeader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListScreen$lambda$2$1$0$0(Function1 function1, com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "id");
        function1.invoke(jVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListScreen$lambda$2$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListScreen$lambda$3(androidx.compose.ui.e eVar, String str, Function0 function0, List list, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        ListScreen(eVar, str, function0, list, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
