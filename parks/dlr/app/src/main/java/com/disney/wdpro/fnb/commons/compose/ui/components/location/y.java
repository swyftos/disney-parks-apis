package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import c1.oa;
import d0.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "model", "Lkotlin/Function1;", StringUtils.EMPTY, "onArrivalWindowClicked", "j", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationDetailCardArrivalWindows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,257:1\n113#2:258\n113#2:296\n113#2:297\n113#2:308\n113#2:346\n113#2:396\n113#2:401\n113#2:402\n113#2:403\n113#2:414\n113#2:458\n113#2:459\n113#2:470\n113#2:514\n113#2:515\n113#2:516\n113#2:554\n113#2:565\n113#2:570\n99#3:259\n96#3,9:260\n106#3:307\n99#3:309\n96#3,9:310\n99#3:353\n96#3,9:354\n106#3:400\n106#3:413\n99#3:415\n96#3,9:416\n106#3:469\n99#3:477\n96#3,9:478\n106#3:569\n80#4,6:269\n87#4,3:284\n90#4,2:293\n94#4:306\n80#4,6:319\n87#4,3:334\n90#4,2:343\n80#4,6:363\n87#4,3:378\n90#4,2:387\n94#4:399\n94#4:412\n80#4,6:425\n87#4,3:440\n90#4,2:449\n94#4:468\n80#4,6:487\n87#4,3:502\n90#4,2:511\n80#4,6:527\n87#4,3:542\n90#4,2:551\n94#4:563\n94#4:568\n391#5,9:275\n400#5:295\n401#5,2:304\n391#5,9:325\n400#5:345\n391#5,9:369\n400#5:389\n401#5,2:397\n401#5,2:410\n391#5,9:431\n400#5:451\n401#5,2:466\n391#5,9:493\n400#5:513\n391#5,9:533\n400#5:553\n401#5,2:561\n401#5,2:566\n4360#6,6:287\n4360#6,6:337\n4360#6,6:381\n4360#6,6:443\n4360#6,6:505\n4360#6,6:545\n1282#7,6:298\n1282#7,6:347\n1282#7,6:390\n1282#7,6:404\n1282#7,6:452\n1282#7,6:460\n1282#7,6:471\n1282#7,6:555\n1282#7,6:571\n1282#7,6:577\n1282#7,6:583\n1282#7,6:589\n1282#7,6:595\n1282#7,6:601\n87#8:517\n84#8,9:518\n94#8:564\n1#9:607\n1563#10:608\n1634#10,3:609\n204#11,13:612\n*S KotlinDebug\n*F\n+ 1 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n*L\n57#1:258\n62#1:296\n65#1:297\n72#1:308\n75#1:346\n88#1:396\n95#1:401\n98#1:402\n101#1:403\n109#1:414\n117#1:458\n118#1:459\n149#1:470\n155#1:514\n156#1:515\n159#1:516\n162#1:554\n172#1:565\n183#1:570\n56#1:259\n56#1:260,9\n56#1:307\n71#1:309\n71#1:310,9\n76#1:353\n76#1:354,9\n76#1:400\n71#1:413\n107#1:415\n107#1:416,9\n107#1:469\n147#1:477\n147#1:478,9\n147#1:569\n56#1:269,6\n56#1:284,3\n56#1:293,2\n56#1:306\n71#1:319,6\n71#1:334,3\n71#1:343,2\n76#1:363,6\n76#1:378,3\n76#1:387,2\n76#1:399\n71#1:412\n107#1:425,6\n107#1:440,3\n107#1:449,2\n107#1:468\n147#1:487,6\n147#1:502,3\n147#1:511,2\n152#1:527,6\n152#1:542,3\n152#1:551,2\n152#1:563\n147#1:568\n56#1:275,9\n56#1:295\n56#1:304,2\n71#1:325,9\n71#1:345\n76#1:369,9\n76#1:389\n76#1:397,2\n71#1:410,2\n107#1:431,9\n107#1:451\n107#1:466,2\n147#1:493,9\n147#1:513\n152#1:533,9\n152#1:553\n152#1:561,2\n147#1:566,2\n56#1:287,6\n71#1:337,6\n76#1:381,6\n107#1:443,6\n147#1:505,6\n152#1:545,6\n66#1:298,6\n77#1:347,6\n83#1:390,6\n102#1:404,6\n113#1:452,6\n119#1:460,6\n149#1:471,6\n166#1:555,6\n198#1:571,6\n210#1:577,6\n215#1:583,6\n232#1:589,6\n244#1:595,6\n253#1:601,6\n152#1:517\n152#1:518,9\n152#1:564\n120#1:608\n120#1:609,3\n120#1:612,13\n*E\n"})
public final class y {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function1<g3.g0, Unit> {
        final /* synthetic */ int $index;

        a(int i) {
            this.$index = i;
        }

        public final void a(g3.g0 g0Var) {
            Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
            g3.d0.c0(g0Var, new g3.c(0, 0, this.$index, 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g3.g0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements Function0<Unit> {
        final /* synthetic */ String $item;
        final /* synthetic */ z $model;
        final /* synthetic */ Function1<z, Unit> $onArrivalWindowClicked;

        /* JADX WARN: Multi-variable type inference failed */
        b(z zVar, String str, Function1<? super z, Unit> function1) {
            this.$model = zVar;
            this.$item = str;
            this.$onArrivalWindowClicked = function1;
        }

        public final void a() {
            ((z.c) this.$model).d(this.$item);
            this.$onArrivalWindowClicked.invoke(this.$model);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,213:1\n207#2:214\n*E\n"})
    public static final class c implements Function1<Integer, Object> {
        final /* synthetic */ List $items;

        public c(List list) {
            this.$items = list;
        }

        public final Object a(int i) {
            this.$items.get(i);
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,216:1\n121#2,4:217\n125#2:222\n127#2:224\n135#2:231\n136#2,2:233\n142#2:241\n113#3:221\n113#3:223\n113#3:232\n1282#4,6:225\n1282#4,6:235\n*S KotlinDebug\n*F\n+ 1 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n*L\n124#1:221\n125#1:223\n135#1:232\n127#1:225,6\n137#1:235,6\n*E\n"})
    public static final class d implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ List $items;
        final /* synthetic */ z $model$inlined;
        final /* synthetic */ Function1 $onArrivalWindowClicked$inlined;

        public d(List list, z zVar, Function1 function1) {
            this.$items = list;
            this.$model$inlined = zVar;
            this.$onArrivalWindowClicked$inlined = function1;
        }

        public final void a(i0.h hVar, int i, n1.m mVar, int i2) {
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
            if (n1.w.P()) {
                n1.w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            String str = (String) this.$items.get(i);
            mVar.s(-1723648059);
            androidx.compose.ui.e eVarT = i3.t(androidx.compose.ui.e.a, x3.h.h(182), x3.h.h(32));
            boolean z = (((i3 & 112) ^ 48) > 32 && mVar.w(i)) || (i3 & 48) == 32;
            Object objN = mVar.N();
            if (z || objN == n1.m.a.a()) {
                objN = new a(i);
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarT, false, (Function1) objN, 1, (Object) null);
            s2 s2VarE = p2.e(x3.h.h(0));
            Pair<String, String> pair = ((z.c) this.$model$inlined).a().get(str);
            String str2 = pair != null ? (String) pair.getFirst() : null;
            if (str2 == null) {
                str2 = StringUtils.EMPTY;
            }
            boolean zChanged = mVar.changed(this.$model$inlined) | mVar.changed(str) | mVar.changed(this.$onArrivalWindowClicked$inlined);
            Object objN2 = mVar.N();
            if (zChanged || objN2 == n1.m.a.a()) {
                objN2 = new b(this.$model$inlined, str, this.$onArrivalWindowClicked$inlined);
                mVar.G(objN2);
            }
            kotlin.u.c(eVarF, s2VarE, str2, 0L, (Function0) objN2, false, false, mVar, 48, 104);
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(@Nullable androidx.compose.ui.e eVar, @NotNull final z zVar, @NotNull final Function1<? super z, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        final z zVar2;
        final androidx.compose.ui.e eVar3;
        boolean z;
        Intrinsics.checkNotNullParameter(zVar, "model");
        Intrinsics.checkNotNullParameter(function1, "onArrivalWindowClicked");
        n1.m mVarA = mVar.A(-1941013713);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(zVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1941013713, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationDetailCardArrivalWindows (LocationDetailCardArrivalWindows.kt:52)");
            }
            if (zVar instanceof z.d) {
                mVarA.s(-1594514536);
                float f = 16;
                androidx.compose.ui.e eVarO = p2.o(eVar3, x3.h.h(f), x3.h.h(f));
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA, 48);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
                z2.g.a aVar = z2.g.k0;
                Function0 function0A = aVar.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarB, aVar.e());
                z4.b(mVarA2, i0VarF, aVar.g());
                Function2 function2B = aVar.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar.f());
                g3 g3Var = g3.a;
                androidx.compose.ui.e eVarH = i3.h(i3.i(androidx.compose.ui.e.a, x3.h.h(32)), 0.0f, 1, (Object) null);
                String ctaText = ((z.d) zVar).getCtaText();
                s2 s2VarE = p2.e(x3.h.h(0));
                boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
                Object objN = mVarA.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.p
                        public final Object invoke() {
                            return y.k(function1, zVar);
                        }
                    };
                    mVarA.G(objN);
                }
                kotlin.u.c(eVarH, s2VarE, ctaText, 0L, (Function0) objN, false, false, mVarA, 54, 104);
                mVarA.i();
                mVarA.q();
                zVar2 = zVar;
            } else if (zVar instanceof z.b) {
                mVarA.s(-1593890258);
                float f2 = 16;
                androidx.compose.ui.e eVarO2 = p2.o(eVar3, x3.h.h(f2), x3.h.h(f2));
                b2.e.a aVar2 = b2.e.a;
                b2.e.c cVarI = aVar2.i();
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarB2 = c3.b(jVar.j(), cVarI, mVarA, 48);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarO2);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A2 = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarB2, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                g3 g3Var2 = g3.a;
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                l3.a(i3.r(aVar4, x3.h.h(10)), mVarA, 6);
                int i5 = i3 & 112;
                boolean z3 = i5 == 32;
                Object objN2 = mVarA.N();
                if (z3 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.q
                        public final Object invoke() {
                            return y.l(zVar);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(aVar4, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                x2.d0 d0VarB3 = c3.b(jVar.j(), aVar2.i(), mVarA, 48);
                int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF3 = mVarA.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarJ);
                Function0 function0A3 = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A3);
                } else {
                    mVarA.g();
                }
                n1.m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarB3, aVar3.e());
                z4.b(mVarA4, i0VarF3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                    mVarA4.G(Integer.valueOf(iHashCode3));
                    mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA4, eVarE3, aVar3.f());
                Object objN3 = mVarA.N();
                n1.m.a aVar5 = n1.m.a;
                if (objN3 == aVar5.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.r
                        public final Object invoke(Object obj) {
                            return y.m((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.ui.e eVarC = g3.u.c(aVar4, (Function1) objN3);
                z.b bVar = (z.b) zVar;
                int distanceIconCode = bVar.getDistanceIconCode();
                if (distanceIconCode < 0 || distanceIconCode > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + distanceIconCode);
                }
                androidx.compose.ui.e eVar4 = eVar3;
                oa.l(String.valueOf((char) distanceIconCode), eVarC, n3.a.d(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.a(), mVarA, 384, 1572864, 65528);
                l3.a(i3.r(aVar4, x3.h.h(6)), mVarA, 6);
                oa.l(bVar.getDistanceText(), (androidx.compose.ui.e) null, 0L, x3.w.i(14), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.j(), mVarA, 3072, 1572864, 65526);
                mVarA.i();
                l3.a(i3.r(aVar4, x3.h.h(20)), mVarA, 6);
                androidx.compose.ui.e eVarH2 = i3.h(i3.i(aVar4, x3.h.h(32)), 0.0f, 1, (Object) null);
                String ctaText2 = bVar.getCtaText();
                s2 s2VarE2 = p2.e(x3.h.h(0));
                boolean z4 = (i3 & 896) == 256;
                if (i5 == 32) {
                    mVarA = mVarA;
                    mVarA = mVarA;
                    z = true;
                } else {
                    mVarA = mVarA;
                    mVarA = mVarA;
                    z = false;
                }
                boolean z5 = z4 | z;
                Object objN4 = mVarA.N();
                if (z5 || objN4 == aVar5.a()) {
                    zVar2 = zVar;
                    objN4 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.s
                        public final Object invoke() {
                            return y.n(function1, zVar2);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    zVar2 = zVar;
                }
                kotlin.u.c(eVarH2, s2VarE2, ctaText2, 0L, (Function0) objN4, false, false, mVarA, 54, 104);
                mVarA.i();
                mVarA.q();
                eVar3 = eVar4;
            } else {
                androidx.compose.ui.e eVar5 = eVar3;
                zVar2 = zVar;
                int i6 = i3;
                if (zVar2 instanceof z.c) {
                    mVarA.s(-1592376714);
                    float f3 = 16;
                    androidx.compose.ui.e eVarP = p2.p(eVar5, 0.0f, x3.h.h(f3), 1, (Object) null);
                    b2.e.c cVarI2 = b2.e.a.i();
                    androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                    x2.d0 d0VarB4 = c3.b(jVar2.j(), cVarI2, mVarA, 48);
                    int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
                    n1.i0 i0VarF4 = mVarA.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarP);
                    z2.g.a aVar6 = z2.g.k0;
                    Function0 function0A4 = aVar6.a();
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A4);
                    } else {
                        mVarA.g();
                    }
                    n1.m mVarA5 = z4.a(mVarA);
                    z4.b(mVarA5, d0VarB4, aVar6.e());
                    z4.b(mVarA5, i0VarF4, aVar6.g());
                    Function2 function2B4 = aVar6.b();
                    if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                        mVarA5.G(Integer.valueOf(iHashCode4));
                        mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
                    }
                    z4.b(mVarA5, eVarE4, aVar6.f());
                    g3 g3Var3 = g3.a;
                    androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                    int i7 = i6 & 112;
                    boolean z6 = i7 == 32;
                    Object objN5 = mVarA.N();
                    if (z6 || objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.t
                            public final Object invoke(Object obj) {
                                return y.o(zVar2, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    androidx.compose.ui.e eVarF = g3.u.f(aVar7, false, (Function1) objN5, 1, (Object) null);
                    s2 s2VarI = p2.i(x3.h.h(f3), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    androidx.compose.foundation.layout.j.f fVarR = jVar2.r(x3.h.h(12));
                    boolean z7 = (i7 == 32) | ((i6 & 896) == 256);
                    Object objN6 = mVarA.N();
                    if (z7 || objN6 == n1.m.a.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.u
                            public final Object invoke(Object obj) {
                                return y.p(zVar2, function1, (LazyListScope) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    eVar3 = eVar5;
                    LazyDslKt.LazyRow(eVarF, (LazyListState) null, s2VarI, false, fVarR, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN6, mVarA, 24960, 490);
                    mVarA = mVarA;
                    mVarA.i();
                    mVarA.q();
                } else {
                    eVar3 = eVar5;
                    if (zVar2 instanceof z.e) {
                        mVarA.s(-1590551682);
                        float f4 = 16;
                        androidx.compose.ui.e eVarO3 = p2.o(eVar3, x3.h.h(f4), x3.h.h(f4));
                        Object objN7 = mVarA.N();
                        n1.m.a aVar8 = n1.m.a;
                        if (objN7 == aVar8.a()) {
                            objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.v
                                public final Object invoke(Object obj) {
                                    return y.q((g3.g0) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        androidx.compose.ui.e eVarE5 = g3.u.e(eVarO3, true, (Function1) objN7);
                        b2.e.a aVar9 = b2.e.a;
                        b2.e.c cVarI3 = aVar9.i();
                        androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                        x2.d0 d0VarB5 = c3.b(jVar3.j(), cVarI3, mVarA, 48);
                        int iHashCode5 = Long.hashCode(n1.h.b(mVarA, 0));
                        n1.i0 i0VarF5 = mVarA.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA, eVarE5);
                        z2.g.a aVar10 = z2.g.k0;
                        Function0 function0A5 = aVar10.a();
                        if (mVarA.B() == null) {
                            n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.z()) {
                            mVarA.T(function0A5);
                        } else {
                            mVarA.g();
                        }
                        n1.m mVarA6 = z4.a(mVarA);
                        z4.b(mVarA6, d0VarB5, aVar10.e());
                        z4.b(mVarA6, i0VarF5, aVar10.g());
                        Function2 function2B5 = aVar10.b();
                        if (mVarA6.z() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iHashCode5))) {
                            mVarA6.G(Integer.valueOf(iHashCode5));
                            mVarA6.c(Integer.valueOf(iHashCode5), function2B5);
                        }
                        z4.b(mVarA6, eVarE6, aVar10.f());
                        g3 g3Var4 = g3.a;
                        androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarC2 = androidx.compose.foundation.h.c(i3.i(i3.w(g3Var4.b(aVar11, aVar9.i()), x3.h.h(35)), x3.h.h(24)), n3.a.H(), o0.h.d(x3.h.h(100)));
                        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar3.k(), aVar9.k(), mVarA, 0);
                        int iHashCode6 = Long.hashCode(n1.h.b(mVarA, 0));
                        n1.i0 i0VarF6 = mVarA.f();
                        androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA, eVarC2);
                        Function0 function0A6 = aVar10.a();
                        if (mVarA.B() == null) {
                            n1.h.d();
                        }
                        mVarA.k();
                        if (mVarA.z()) {
                            mVarA.T(function0A6);
                        } else {
                            mVarA.g();
                        }
                        n1.m mVarA7 = z4.a(mVarA);
                        z4.b(mVarA7, d0VarA, aVar10.e());
                        z4.b(mVarA7, i0VarF6, aVar10.g());
                        Function2 function2B6 = aVar10.b();
                        if (mVarA7.z() || !Intrinsics.areEqual(mVarA7.N(), Integer.valueOf(iHashCode6))) {
                            mVarA7.G(Integer.valueOf(iHashCode6));
                            mVarA7.c(Integer.valueOf(iHashCode6), function2B6);
                        }
                        z4.b(mVarA7, eVarE7, aVar10.f());
                        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                        l3.a(i3.r(aVar11, x3.h.h(8)), mVarA, 6);
                        androidx.compose.ui.e eVarB = g0Var.b(aVar11, aVar9.g());
                        Object objN8 = mVarA.N();
                        if (objN8 == aVar8.a()) {
                            objN8 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.w
                                public final Object invoke(Object obj) {
                                    return y.r((g3.g0) obj);
                                }
                            };
                            mVarA.G(objN8);
                        }
                        androidx.compose.ui.e eVarC3 = g3.u.c(eVarB, (Function1) objN8);
                        z.e eVar6 = (z.e) zVar2;
                        int iconCode = eVar6.getIconCode();
                        if (iconCode < 0 || iconCode > 65535) {
                            throw new IllegalArgumentException("Invalid Char code: " + iconCode);
                        }
                        oa.l(String.valueOf((char) iconCode), eVarC3, n3.a.I(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.a(), mVarA, 384, 1572864, 65528);
                        mVarA.i();
                        l3.a(i3.r(aVar11, x3.h.h(12)), mVarA, 6);
                        oa.l(eVar6.getErrorText(), i3.h(aVar11, 0.0f, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.o(), mVarA, 48, 1572864, 65532);
                        mVarA = mVarA;
                        mVarA.i();
                        mVarA.q();
                    } else {
                        if (!Intrinsics.areEqual(zVar2, z.a.INSTANCE)) {
                            mVarA.s(-1298359592);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(-1589212110);
                        l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(16)), mVarA, 6);
                        mVarA.q();
                    }
                }
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            zVar2 = zVar;
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final z zVar3 = zVar2;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.s(eVar3, zVar3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function1 function1, z zVar) {
        function1.invoke(zVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(z zVar) {
        z.b bVar = (z.b) zVar;
        Function1<String, Unit> function1C = bVar.c();
        if (function1C != null) {
            function1C.invoke(bVar.getFacilityId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, z zVar) {
        function1.invoke(zVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(z zVar, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.b0(g0Var, new g3.b(1, ((z.c) zVar).a().size()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(z zVar, Function1 function1, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        List list = MapsKt.toList(((z.c) zVar).a());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        lazyListScope.items(arrayList.size(), (Function1) null, new c(arrayList), v1.v.c(2039820996, true, new d(arrayList, zVar, function1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s(androidx.compose.ui.e eVar, z zVar, Function1 function1, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        j(eVar, zVar, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
