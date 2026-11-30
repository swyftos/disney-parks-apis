package zu;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import b1.y5;
import c0.w0;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.z2;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzu/z;", "model", "Lkotlin/Function1;", "", "onArrivalWindowClicked", "j", "(Landroidx/compose/ui/Modifier;Lzu/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationDetailCardArrivalWindows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,257:1\n113#2:258\n113#2:296\n113#2:297\n113#2:308\n113#2:346\n113#2:396\n113#2:401\n113#2:402\n113#2:403\n113#2:414\n113#2:458\n113#2:459\n113#2:470\n113#2:514\n113#2:515\n113#2:516\n113#2:554\n113#2:565\n113#2:570\n99#3:259\n96#3,9:260\n106#3:307\n99#3:309\n96#3,9:310\n99#3:353\n96#3,9:354\n106#3:400\n106#3:413\n99#3:415\n96#3,9:416\n106#3:469\n99#3:477\n96#3,9:478\n106#3:569\n80#4,6:269\n87#4,3:284\n90#4,2:293\n94#4:306\n80#4,6:319\n87#4,3:334\n90#4,2:343\n80#4,6:363\n87#4,3:378\n90#4,2:387\n94#4:399\n94#4:412\n80#4,6:425\n87#4,3:440\n90#4,2:449\n94#4:468\n80#4,6:487\n87#4,3:502\n90#4,2:511\n80#4,6:527\n87#4,3:542\n90#4,2:551\n94#4:563\n94#4:568\n391#5,9:275\n400#5:295\n401#5,2:304\n391#5,9:325\n400#5:345\n391#5,9:369\n400#5:389\n401#5,2:397\n401#5,2:410\n391#5,9:431\n400#5:451\n401#5,2:466\n391#5,9:493\n400#5:513\n391#5,9:533\n400#5:553\n401#5,2:561\n401#5,2:566\n4360#6,6:287\n4360#6,6:337\n4360#6,6:381\n4360#6,6:443\n4360#6,6:505\n4360#6,6:545\n1282#7,6:298\n1282#7,6:347\n1282#7,6:390\n1282#7,6:404\n1282#7,6:452\n1282#7,6:460\n1282#7,6:471\n1282#7,6:555\n1282#7,6:571\n1282#7,6:577\n1282#7,6:583\n1282#7,6:589\n1282#7,6:595\n1282#7,6:601\n87#8:517\n84#8,9:518\n94#8:564\n1#9:607\n1563#10:608\n1634#10,3:609\n204#11,13:612\n*S KotlinDebug\n*F\n+ 1 LocationDetailCardArrivalWindows.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardArrivalWindowsKt\n*L\n57#1:258\n62#1:296\n65#1:297\n72#1:308\n75#1:346\n88#1:396\n95#1:401\n98#1:402\n101#1:403\n109#1:414\n117#1:458\n118#1:459\n149#1:470\n155#1:514\n156#1:515\n159#1:516\n162#1:554\n172#1:565\n183#1:570\n56#1:259\n56#1:260,9\n56#1:307\n71#1:309\n71#1:310,9\n76#1:353\n76#1:354,9\n76#1:400\n71#1:413\n107#1:415\n107#1:416,9\n107#1:469\n147#1:477\n147#1:478,9\n147#1:569\n56#1:269,6\n56#1:284,3\n56#1:293,2\n56#1:306\n71#1:319,6\n71#1:334,3\n71#1:343,2\n76#1:363,6\n76#1:378,3\n76#1:387,2\n76#1:399\n71#1:412\n107#1:425,6\n107#1:440,3\n107#1:449,2\n107#1:468\n147#1:487,6\n147#1:502,3\n147#1:511,2\n152#1:527,6\n152#1:542,3\n152#1:551,2\n152#1:563\n147#1:568\n56#1:275,9\n56#1:295\n56#1:304,2\n71#1:325,9\n71#1:345\n76#1:369,9\n76#1:389\n76#1:397,2\n71#1:410,2\n107#1:431,9\n107#1:451\n107#1:466,2\n147#1:493,9\n147#1:513\n152#1:533,9\n152#1:553\n152#1:561,2\n147#1:566,2\n56#1:287,6\n71#1:337,6\n76#1:381,6\n107#1:443,6\n147#1:505,6\n152#1:545,6\n66#1:298,6\n77#1:347,6\n83#1:390,6\n102#1:404,6\n113#1:452,6\n119#1:460,6\n149#1:471,6\n166#1:555,6\n198#1:571,6\n210#1:577,6\n215#1:583,6\n232#1:589,6\n244#1:595,6\n253#1:601,6\n152#1:517\n152#1:518,9\n152#1:564\n120#1:608\n120#1:609,3\n120#1:612,13\n*E\n"})
public final class y {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function1<d3.f0, Unit> {
        final /* synthetic */ int $index;

        a(int i) {
            this.$index = i;
        }

        public final void a(d3.f0 f0Var) {
            Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
            d3.d0.a0(f0Var, new d3.c(0, 0, this.$index, 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((d3.f0) obj);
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
    public static final class d implements Function4<h0.h, Integer, Composer, Integer, Unit> {
        final /* synthetic */ List $items;
        final /* synthetic */ z $model$inlined;
        final /* synthetic */ Function1 $onArrivalWindowClicked$inlined;

        public d(List list, z zVar, Function1 function1) {
            this.$items = list;
            this.$model$inlined = zVar;
            this.$onArrivalWindowClicked$inlined = function1;
        }

        public final void a(h0.h hVar, int i, Composer composer, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (composer.changed(hVar) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= composer.z(i) ? 32 : 16;
            }
            if (!composer.g((i3 & 147) != 146, i3 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            String str = (String) this.$items.get(i);
            composer.v(-1723648059);
            Modifier modifierT = g3.t(Modifier.a, u3.h.h(182), u3.h.h(32));
            boolean z = (((i3 & 112) ^ 48) > 32 && composer.z(i)) || (i3 & 48) == 32;
            Object objO = composer.O();
            if (z || objO == Composer.a.a()) {
                objO = new a(i);
                composer.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierT, false, (Function1) objO, 1, (Object) null);
            r2 r2VarE = o2.e(u3.h.h(0));
            Pair<String, String> pair = ((z.c) this.$model$inlined).a().get(str);
            String str2 = pair != null ? (String) pair.getFirst() : null;
            if (str2 == null) {
                str2 = "";
            }
            boolean zChanged = composer.changed(this.$model$inlined) | composer.changed(str) | composer.changed(this.$onArrivalWindowClicked$inlined);
            Object objO2 = composer.O();
            if (zChanged || objO2 == Composer.a.a()) {
                objO2 = new b(this.$model$inlined, str, this.$onArrivalWindowClicked$inlined);
                composer.I(objO2);
            }
            uu.k.c(modifierF, r2VarE, str2, 0L, (Function0) objO2, false, false, composer, 48, 104);
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((h0.h) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(Modifier modifier, final z zVar, final Function1<? super z, Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        final z zVar2;
        final Modifier modifier3;
        boolean z;
        Intrinsics.checkNotNullParameter(zVar, "model");
        Intrinsics.checkNotNullParameter(function1, "onArrivalWindowClicked");
        Composer composerD = composer.D(-1941013713);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(zVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : Barcode.ITF;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1941013713, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationDetailCardArrivalWindows (LocationDetailCardArrivalWindows.kt:52)");
            }
            if (zVar instanceof z.d) {
                composerD.v(-1594514536);
                float f = 16;
                Modifier modifierO = o2.o(modifier3, u3.h.h(f), u3.h.h(f));
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.i(), composerD, 48);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierO);
                w2.g.a aVar = w2.g.y0;
                Function0 function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2 function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                f3 f3Var = f3.a;
                Modifier modifierH = g3.h(g3.i(Modifier.a, u3.h.h(32)), 0.0f, 1, (Object) null);
                String strA = ((z.d) zVar).a();
                r2 r2VarE = o2.e(u3.h.h(0));
                boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
                Object objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: zu.p
                        public final Object invoke() {
                            return y.k(function1, zVar);
                        }
                    };
                    composerD.I(objO);
                }
                uu.k.c(modifierH, r2VarE, strA, 0L, (Function0) objO, false, false, composerD, 54, 104);
                composerD.l();
                composerD.t();
                zVar2 = zVar;
            } else if (zVar instanceof z.b) {
                composerD.v(-1593890258);
                float f2 = 16;
                Modifier modifierO2 = o2.o(modifier3, u3.h.h(f2), u3.h.h(f2));
                y1.e.a aVar2 = y1.e.a;
                y1.e.c cVarI = aVar2.i();
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                u2.d0 d0VarB2 = b3.b(iVar.j(), cVarI, composerD, 48);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO2);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB2, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f3 f3Var2 = f3.a;
                Modifier.a aVar4 = Modifier.a;
                j3.a(g3.r(aVar4, u3.h.h(10)), composerD, 6);
                int i5 = i3 & 112;
                boolean z3 = i5 == 32;
                Object objO2 = composerD.O();
                if (z3 || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: zu.q
                        public final Object invoke() {
                            return y.l(zVar);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierJ = androidx.compose.foundation.z.j(aVar4, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 15, (Object) null);
                u2.d0 d0VarB3 = b3.b(iVar.j(), aVar2.i(), composerD, 48);
                int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierJ);
                Function0 function0A3 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                Composer composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarB3, aVar3.e());
                q3.b(composerA3, c0VarI3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar3.f());
                Object objO3 = composerD.O();
                Composer.a aVar5 = Composer.a;
                if (objO3 == aVar5.a()) {
                    objO3 = new Function1() { // from class: zu.r
                        public final Object invoke(Object obj) {
                            return y.m((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierC = d3.u.c(aVar4, (Function1) objO3);
                z.b bVar = (z.b) zVar;
                int distanceIconCode = bVar.getDistanceIconCode();
                if (distanceIconCode < 0 || distanceIconCode > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + distanceIconCode);
                }
                Modifier modifier4 = modifier3;
                y5.l(String.valueOf((char) distanceIconCode), modifierC, k3.a.c(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.a(), composerD, 384, 1572864, 65528);
                j3.a(g3.r(aVar4, u3.h.h(6)), composerD, 6);
                y5.l(bVar.getDistanceText(), (Modifier) null, 0L, u3.w.f(14), (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.c(), composerD, 3072, 1572864, 65526);
                composerD.l();
                j3.a(g3.r(aVar4, u3.h.h(20)), composerD, 6);
                Modifier modifierH2 = g3.h(g3.i(aVar4, u3.h.h(32)), 0.0f, 1, (Object) null);
                String ctaText = bVar.getCtaText();
                r2 r2VarE2 = o2.e(u3.h.h(0));
                boolean z4 = (i3 & 896) == 256;
                if (i5 == 32) {
                    composerD = composerD;
                    composerD = composerD;
                    z = true;
                } else {
                    composerD = composerD;
                    composerD = composerD;
                    z = false;
                }
                boolean z5 = z4 | z;
                Object objO4 = composerD.O();
                if (z5 || objO4 == aVar5.a()) {
                    zVar2 = zVar;
                    objO4 = new Function0() { // from class: zu.s
                        public final Object invoke() {
                            return y.n(function1, zVar2);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    zVar2 = zVar;
                }
                uu.k.c(modifierH2, r2VarE2, ctaText, 0L, (Function0) objO4, false, false, composerD, 54, 104);
                composerD.l();
                composerD.t();
                modifier3 = modifier4;
            } else {
                Modifier modifier5 = modifier3;
                zVar2 = zVar;
                int i6 = i3;
                if (zVar2 instanceof z.c) {
                    composerD.v(-1592376714);
                    float f3 = 16;
                    Modifier modifierP = o2.p(modifier5, 0.0f, u3.h.h(f3), 1, (Object) null);
                    y1.e.c cVarI2 = y1.e.a.i();
                    androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                    u2.d0 d0VarB4 = b3.b(iVar2.j(), cVarI2, composerD, 48);
                    int iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierP);
                    w2.g.a aVar6 = w2.g.y0;
                    Function0 function0A4 = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A4);
                    } else {
                        composerD.j();
                    }
                    Composer composerA4 = q3.a(composerD);
                    q3.b(composerA4, d0VarB4, aVar6.e());
                    q3.b(composerA4, c0VarI4, aVar6.g());
                    Function2 function2B4 = aVar6.b();
                    if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    }
                    q3.b(composerA4, modifierE4, aVar6.f());
                    f3 f3Var3 = f3.a;
                    Modifier.a aVar7 = Modifier.a;
                    int i7 = i6 & 112;
                    boolean z6 = i7 == 32;
                    Object objO5 = composerD.O();
                    if (z6 || objO5 == Composer.a.a()) {
                        objO5 = new Function1() { // from class: zu.t
                            public final Object invoke(Object obj) {
                                return y.o(zVar2, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF = d3.u.f(aVar7, false, (Function1) objO5, 1, (Object) null);
                    r2 r2VarI = o2.i(u3.h.h(f3), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    androidx.compose.foundation.layout.i.f fVarR = iVar2.r(u3.h.h(12));
                    boolean z7 = (i7 == 32) | ((i6 & 896) == 256);
                    Object objO6 = composerD.O();
                    if (z7 || objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: zu.u
                            public final Object invoke(Object obj) {
                                return y.p(zVar2, function1, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    modifier3 = modifier5;
                    LazyDslKt.LazyRow(modifierF, (LazyListState) null, r2VarI, false, fVarR, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO6, composerD, 24960, 490);
                    composerD = composerD;
                    composerD.l();
                    composerD.t();
                } else {
                    modifier3 = modifier5;
                    if (zVar2 instanceof z.e) {
                        composerD.v(-1590551682);
                        float f4 = 16;
                        Modifier modifierO3 = o2.o(modifier3, u3.h.h(f4), u3.h.h(f4));
                        Object objO7 = composerD.O();
                        Composer.a aVar8 = Composer.a;
                        if (objO7 == aVar8.a()) {
                            objO7 = new Function1() { // from class: zu.v
                                public final Object invoke(Object obj) {
                                    return y.q((d3.f0) obj);
                                }
                            };
                            composerD.I(objO7);
                        }
                        Modifier modifierE5 = d3.u.e(modifierO3, true, (Function1) objO7);
                        y1.e.a aVar9 = y1.e.a;
                        y1.e.c cVarI3 = aVar9.i();
                        androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                        u2.d0 d0VarB5 = b3.b(iVar3.j(), cVarI3, composerD, 48);
                        int iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI5 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierE5);
                        w2.g.a aVar10 = w2.g.y0;
                        Function0 function0A5 = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A5);
                        } else {
                            composerD.j();
                        }
                        Composer composerA5 = q3.a(composerD);
                        q3.b(composerA5, d0VarB5, aVar10.e());
                        q3.b(composerA5, c0VarI5, aVar10.g());
                        Function2 function2B5 = aVar10.b();
                        if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                            composerA5.I(Integer.valueOf(iHashCode5));
                            composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                        }
                        q3.b(composerA5, modifierE6, aVar10.f());
                        f3 f3Var4 = f3.a;
                        Modifier.a aVar11 = Modifier.a;
                        Modifier modifierC2 = androidx.compose.foundation.h.c(g3.i(g3.w(f3Var4.b(aVar11, aVar9.i()), u3.h.h(35)), u3.h.h(24)), k3.a.x(), n0.h.d(u3.h.h(100)));
                        u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar3.k(), aVar9.k(), composerD, 0);
                        int iHashCode6 = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI6 = composerD.i();
                        Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierC2);
                        Function0 function0A6 = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A6);
                        } else {
                            composerD.j();
                        }
                        Composer composerA6 = q3.a(composerD);
                        q3.b(composerA6, d0VarA, aVar10.e());
                        q3.b(composerA6, c0VarI6, aVar10.g());
                        Function2 function2B6 = aVar10.b();
                        if (composerA6.C() || !Intrinsics.areEqual(composerA6.O(), Integer.valueOf(iHashCode6))) {
                            composerA6.I(Integer.valueOf(iHashCode6));
                            composerA6.e(Integer.valueOf(iHashCode6), function2B6);
                        }
                        q3.b(composerA6, modifierE7, aVar10.f());
                        androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                        j3.a(g3.r(aVar11, u3.h.h(8)), composerD, 6);
                        Modifier modifierB = f0Var.b(aVar11, aVar9.g());
                        Object objO8 = composerD.O();
                        if (objO8 == aVar8.a()) {
                            objO8 = new Function1() { // from class: zu.w
                                public final Object invoke(Object obj) {
                                    return y.r((d3.f0) obj);
                                }
                            };
                            composerD.I(objO8);
                        }
                        Modifier modifierC3 = d3.u.c(modifierB, (Function1) objO8);
                        z.e eVar = (z.e) zVar2;
                        int iB = eVar.b();
                        if (iB < 0 || iB > 65535) {
                            throw new IllegalArgumentException("Invalid Char code: " + iB);
                        }
                        y5.l(String.valueOf((char) iB), modifierC3, k3.a.y(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.a(), composerD, 384, 1572864, 65528);
                        composerD.l();
                        j3.a(g3.r(aVar11, u3.h.h(12)), composerD, 6);
                        y5.l(eVar.a(), g3.h(aVar11, 0.0f, 1, (Object) null), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.f(), composerD, 48, 1572864, 65532);
                        composerD = composerD;
                        composerD.l();
                        composerD.t();
                    } else {
                        if (!Intrinsics.areEqual(zVar2, z.a.INSTANCE)) {
                            composerD.v(-1298359592);
                            composerD.t();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerD.v(-1589212110);
                        j3.a(g3.i(Modifier.a, u3.h.h(16)), composerD, 6);
                        composerD.t();
                    }
                }
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            zVar2 = zVar;
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final z zVar3 = zVar2;
            d3VarF.a(new Function2() { // from class: zu.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.s(modifier3, zVar3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit m(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, z zVar) {
        function1.invoke(zVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(z zVar, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.Z(f0Var, new d3.b(1, ((z.c) zVar).a().size()));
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
        lazyListScope.items(arrayList.size(), (Function1) null, new c(arrayList), s1.v.c(2039820996, true, new d(arrayList, zVar, function1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s(Modifier modifier, z zVar, Function1 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        j(modifier, zVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
