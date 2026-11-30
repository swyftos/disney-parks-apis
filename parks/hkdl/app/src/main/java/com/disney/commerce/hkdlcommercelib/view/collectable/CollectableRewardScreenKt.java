package com.disney.commerce.hkdlcommercelib.view.collectable;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.v2;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardDetailState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardInfoItemState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardInfoState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardState;
import com.disney.commerce.hkdlcommercelib.view.utils.DropShadowModifierKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g1.c7;
import g1.g7;
import g1.k7;
import g3.z2;
import java.util.Iterator;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;
import u2.d0;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"CollectableRewardScreen", C4Constants.LogDomain.DEFAULT, "state", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardState;", "onCloseClick", "Lkotlin/Function0;", "(Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CollectableRewardDetailView", "modifier", "Landroidx/compose/ui/Modifier;", "detailState", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;Landroidx/compose/runtime/Composer;I)V", "CollectableRewardInfoView", "infoState", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoState;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoState;Landroidx/compose/runtime/Composer;I)V", "CollectableRewardScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableRewardScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableRewardScreen.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,274:1\n70#2:275\n67#2,9:276\n77#2:364\n70#2:402\n67#2,9:403\n77#2:442\n70#2:453\n67#2,9:454\n77#2:672\n80#3,6:285\n87#3,3:300\n90#3,2:309\n80#3,6:322\n87#3,3:337\n90#3,2:346\n94#3:352\n94#3:363\n80#3,6:371\n87#3,3:386\n90#3,2:395\n80#3,6:412\n87#3,3:427\n90#3,2:436\n94#3:441\n94#3:449\n80#3,6:463\n87#3,3:478\n90#3,2:487\n80#3,6:501\n87#3,3:516\n90#3,2:525\n80#3,6:543\n87#3,3:558\n90#3,2:567\n80#3,6:581\n87#3,3:596\n90#3,2:605\n80#3,6:623\n87#3,3:638\n90#3,2:647\n94#3:654\n94#3:658\n94#3:662\n94#3:667\n94#3:671\n391#4,9:291\n400#4:311\n391#4,9:328\n400#4:348\n401#4,2:350\n401#4,2:361\n391#4,9:377\n400#4:397\n391#4,9:418\n400#4,3:438\n401#4,2:447\n391#4,9:469\n400#4:489\n391#4,9:507\n400#4:527\n391#4,9:549\n400#4:569\n391#4,9:587\n400#4:607\n391#4,9:629\n400#4:649\n401#4,2:652\n401#4,2:656\n401#4,2:660\n401#4,2:665\n401#4,2:669\n4360#5,6:303\n4360#5,6:340\n4360#5,6:389\n4360#5,6:430\n4360#5,6:481\n4360#5,6:519\n4360#5,6:561\n4360#5,6:599\n4360#5,6:641\n87#6:312\n84#6,9:313\n94#6:353\n87#6,6:365\n94#6:450\n87#6:490\n83#6,10:491\n87#6:533\n84#6,9:534\n87#6:612\n83#6,10:613\n94#6:655\n94#6:663\n94#6:668\n113#7:349\n113#7:354\n113#7:398\n113#7:399\n113#7:400\n113#7:401\n113#7:443\n113#7:444\n113#7:445\n113#7:446\n113#7:451\n113#7:452\n113#7:529\n113#7:530\n113#7:531\n113#7:532\n113#7:608\n113#7:609\n113#7:610\n113#7:611\n113#7:650\n113#7:651\n1282#8,6:355\n1282#8,6:673\n1869#9:528\n1870#9:664\n99#10:570\n95#10,10:571\n106#10:659\n*S KotlinDebug\n*F\n+ 1 CollectableRewardScreen.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/CollectableRewardScreenKt\n*L\n52#1:275\n52#1:276,9\n52#1:364\n106#1:402\n106#1:403,9\n106#1:442\n178#1:453\n178#1:454,9\n178#1:672\n52#1:285,6\n52#1:300,3\n52#1:309,2\n58#1:322,6\n58#1:337,3\n58#1:346,2\n58#1:352\n52#1:363\n100#1:371,6\n100#1:386,3\n100#1:395,2\n106#1:412,6\n106#1:427,3\n106#1:436,2\n106#1:441\n100#1:449\n178#1:463,6\n178#1:478,3\n178#1:487,2\n184#1:501,6\n184#1:516,3\n184#1:525,2\n188#1:543,6\n188#1:558,3\n188#1:567,2\n196#1:581,6\n196#1:596,3\n196#1:605,2\n215#1:623,6\n215#1:638,3\n215#1:647,2\n215#1:654\n196#1:658\n188#1:662\n184#1:667\n178#1:671\n52#1:291,9\n52#1:311\n58#1:328,9\n58#1:348\n58#1:350,2\n52#1:361,2\n100#1:377,9\n100#1:397\n106#1:418,9\n106#1:438,3\n100#1:447,2\n178#1:469,9\n178#1:489\n184#1:507,9\n184#1:527\n188#1:549,9\n188#1:569\n196#1:587,9\n196#1:607\n215#1:629,9\n215#1:649\n215#1:652,2\n196#1:656,2\n188#1:660,2\n184#1:665,2\n178#1:669,2\n52#1:303,6\n58#1:340,6\n100#1:389,6\n106#1:430,6\n178#1:481,6\n184#1:519,6\n188#1:561,6\n196#1:599,6\n215#1:641,6\n58#1:312\n58#1:313,9\n58#1:353\n100#1:365,6\n100#1:450\n184#1:490\n184#1:491,10\n188#1:533\n188#1:534,9\n215#1:612\n215#1:613,10\n215#1:655\n188#1:663\n184#1:668\n72#1:349\n80#1:354\n108#1:398\n117#1:399\n118#1:400\n119#1:401\n142#1:443\n145#1:444\n157#1:445\n160#1:446\n180#1:451\n182#1:452\n190#1:529\n191#1:530\n192#1:531\n193#1:532\n201#1:608\n202#1:609\n203#1:610\n204#1:611\n219#1:650\n232#1:651\n83#1:355,6\n273#1:673,6\n187#1:528\n187#1:664\n196#1:570\n196#1:571,10\n196#1:659\n*E\n"})
public final class CollectableRewardScreenKt {
    public static final void CollectableRewardDetailView(final Modifier modifier, final CollectableRewardDetailState collectableRewardDetailState, Composer composer, final int i) {
        int i2;
        Object obj;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(collectableRewardDetailState, "detailState");
        Composer composerD = composer.D(215908194);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(collectableRewardDetailState) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(215908194, i2, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardDetailView (CollectableRewardScreen.kt:98)");
            }
            Modifier modifierF = g3.f(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            androidx.compose.foundation.layout.i.f fVarE = androidx.compose.foundation.layout.i.a.e();
            y1.e.a aVar = y1.e.a;
            d0 d0VarA = b0.a(fVarE, aVar.g(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            if (StringsKt.isBlank(collectableRewardDetailState.getImageUrl())) {
                obj = null;
                i3 = 0;
                i4 = 1;
                composerD.v(-578249270);
            } else {
                composerD.v(-574113281);
                Modifier.a aVar3 = Modifier.a;
                Modifier modifierM249dropShadowymrBvOg$default = DropShadowModifierKt.m249dropShadowymrBvOg$default(g3.r(aVar3, u3.h.h(240)), n0.h.g(), k0.e(0.17254902f, 0.57254905f, 0.79607844f, 0.3f, (f2.c) null, 16, (Object) null), u3.h.h(16), u3.h.h(4), u3.h.h(0), BitmapDescriptorFactory.HUE_RED, 32, null);
                d0 d0VarI = p.i(aVar.o(), false);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierM249dropShadowymrBvOg$default);
                Function0 function0A2 = aVar2.a();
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
                q3.b(composerA2, d0VarI, aVar2.e());
                q3.b(composerA2, c0VarI2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar2.f());
                v vVar = v.a;
                obj = null;
                i4 = 1;
                com.bumptech.glide.integration.compose.b.a(collectableRewardDetailState.getImageUrl(), (String) null, g3.f(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, com.bumptech.glide.integration.compose.b.i(R.drawable.placeholder), (com.bumptech.glide.integration.compose.e) null, (com.bumptech.glide.integration.compose.h.a) null, (Function1) null, composerD, (com.bumptech.glide.integration.compose.e.a << 21) | 432, 0, 1912);
                if (collectableRewardDetailState.isAchieved()) {
                    i3 = 0;
                    composerD.v(356204329);
                } else {
                    composerD.v(361210643);
                    i3 = 0;
                    d1.c(b3.d.c(R.drawable.badge_lock_100_3x, composerD, 0), (String) null, v2.a(g3.f(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), "Badge lock image"), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 432, 120);
                }
                composerD.t();
                composerD.l();
            }
            composerD.t();
            CharSequence title = collectableRewardDetailState.getTitle();
            if (title == null || ((StringsKt.isBlank(title) ? 1 : 0) ^ i4) != i4) {
                i5 = 40;
                composerD.v(-578249270);
            } else {
                composerD.v(-572831648);
                Modifier.a aVar4 = Modifier.a;
                j3.a(g3.i(aVar4, u3.h.h(24)), composerD, 6);
                Modifier modifierP = o2.p(aVar4, u3.h.h(40), BitmapDescriptorFactory.HUE_RED, 2, obj);
                String string = collectableRewardDetailState.getTitle().toString();
                int iA = r3.j.b.a();
                long jA = b3.a.a(j70.c.hyperion_slate_700, composerD, i3);
                k3.k[] kVarArr = new k3.k[i4];
                kVarArr[i3] = s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                i5 = 40;
                af.g(string, modifierP, jA, (i3) null, w.f(24), (y) null, k3.d0.b.b(), m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iA), w.f(36), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597488, 48, 258856);
                composerD = composerD;
            }
            composerD.t();
            CharSequence createdDatetime = collectableRewardDetailState.getCreatedDatetime();
            if (createdDatetime == null || ((StringsKt.isBlank(createdDatetime) ? 1 : 0) ^ i4) != i4) {
                composerD.v(-578249270);
            } else {
                composerD.v(-572217135);
                Modifier.a aVar5 = Modifier.a;
                j3.a(g3.i(aVar5, u3.h.h(8)), composerD, 6);
                Modifier modifierP2 = o2.p(aVar5, u3.h.h(i5), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                String string2 = collectableRewardDetailState.getCreatedDatetime().toString();
                int iA2 = r3.j.b.a();
                long jA2 = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                k3.k[] kVarArr2 = new k3.k[i4];
                kVarArr2[0] = s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                Composer composer2 = composerD;
                af.g(string2, modifierP2, jA2, (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(kVarArr2), 0L, (r3.k) null, r3.j.h(iA2), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597488, 48, 258856);
                composerD = composer2;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.e
                public final Object invoke(Object obj2, Object obj3) {
                    return CollectableRewardScreenKt.CollectableRewardDetailView$lambda$1(modifier, collectableRewardDetailState, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectableRewardDetailView$lambda$1(Modifier modifier, CollectableRewardDetailState collectableRewardDetailState, int i, Composer composer, int i2) {
        CollectableRewardDetailView(modifier, collectableRewardDetailState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r23v2 */
    public static final void CollectableRewardInfoView(final Modifier modifier, final CollectableRewardInfoState collectableRewardInfoState, Composer composer, final int i) {
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        boolean z;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(collectableRewardInfoState, "infoState");
        Composer composerD = composer.D(1683732226);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i7 = 16;
        if ((i & 48) == 0) {
            i2 |= composerD.R(collectableRewardInfoState) ? 32 : 16;
        }
        int i8 = 1;
        ?? r15 = 0;
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1683732226, i2, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardInfoView (CollectableRewardScreen.kt:176)");
            }
            float f3 = 40;
            float f4 = 0;
            float f5 = 24;
            Modifier modifierQ = o2.q(androidx.compose.foundation.h.d(c2.e.a(modifier, n0.h.f(u3.h.h(f3), u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 12, (Object) null)), i0.b.j(), (x1) null, 2, (Object) null), u3.h.h(f4), u3.h.h(f3), u3.h.h(f4), u3.h.h(f5));
            y1.e.a aVar = y1.e.a;
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierQ);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            y1.e.b bVarG = aVar.g();
            Modifier.a aVar3 = Modifier.a;
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), bVarG, composerD, 48);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar3);
            Function0 function0A2 = aVar2.a();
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
            q3.b(composerA2, d0VarA, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            f0 f0Var = f0.a;
            composerD.v(130308749);
            Iterator it = collectableRewardInfoState.getItemStates().iterator();
            while (it.hasNext()) {
                CollectableRewardInfoItemState collectableRewardInfoItemState = (CollectableRewardInfoItemState) it.next();
                Modifier modifier3 = Modifier.a;
                float f6 = i7;
                Modifier modifierQ2 = o2.q(modifier3, u3.h.h(f5), u3.h.h(f6), u3.h.h(f5), u3.h.h(f6));
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                y1.e.a aVar4 = y1.e.a;
                d0 d0VarA2 = b0.a(mVarK, aVar4.k(), composerD, (int) r15);
                int iHashCode3 = Long.hashCode(k1.g.b(composerD, (int) r15));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierQ2);
                w2.g.a aVar5 = w2.g.y0;
                Function0 function0A3 = aVar5.a();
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
                q3.b(composerA3, d0VarA2, aVar5.e());
                q3.b(composerA3, c0VarI3, aVar5.g());
                Function2 function2B3 = aVar5.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar5.f());
                f0 f0Var2 = f0.a;
                d0 d0VarB = b3.b(iVar.j(), aVar4.l(), composerD, (int) r15);
                int iHashCode4 = Long.hashCode(k1.g.b(composerD, (int) r15));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifier3);
                Function0 function0A4 = aVar5.a();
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
                q3.b(composerA4, d0VarB, aVar5.e());
                q3.b(composerA4, c0VarI4, aVar5.g());
                Function2 function2B4 = aVar5.b();
                if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE4, aVar5.f());
                f3 f3Var = f3.a;
                Integer iconDrawable = collectableRewardInfoItemState.getIconDrawable();
                if (iconDrawable == null) {
                    composerD.v(-1166541618);
                    composerD.t();
                    f2 = f4;
                    f = f5;
                    i3 = 24;
                } else {
                    composerD.v(-1166541617);
                    f = f5;
                    f2 = f4;
                    i3 = 24;
                    k7.d(b3.d.c(iconDrawable.intValue(), composerD, (int) r15), (String) null, v2.a(o2.q(modifier3, u3.h.h(f4), u3.h.h(f4), u3.h.h(11), u3.h.h(f4)), "Info icon"), b3.a.a(R.color.hyperion_blue_600, composerD, (int) r15), composerD, 432, 0);
                    Unit unit = Unit.INSTANCE;
                    composerD.t();
                }
                d0 d0VarA3 = b0.a(iVar.k(), aVar4.k(), composerD, (int) r15);
                int iHashCode5 = Long.hashCode(k1.g.b(composerD, (int) r15));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier3);
                Function0 function0A5 = aVar5.a();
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
                q3.b(composerA5, d0VarA3, aVar5.e());
                q3.b(composerA5, c0VarI5, aVar5.g());
                Function2 function2B5 = aVar5.b();
                if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                }
                q3.b(composerA5, modifierE5, aVar5.f());
                CharSequence title = collectableRewardInfoItemState.getTitle();
                if (title == null || ((StringsKt.isBlank(title) ? 1 : 0) ^ i8) != i8) {
                    i4 = -1547696296;
                    modifier2 = modifier3;
                    i5 = 16;
                    composerD.v(-1547696296);
                } else {
                    composerD.v(-1539334914);
                    Modifier modifierA = v2.a(g3.A(g3.b(modifier3, BitmapDescriptorFactory.HUE_RED, u3.h.h(f), i8, (Object) null), aVar4.i(), (boolean) r15, 2, (Object) null), "Info title");
                    String string = collectableRewardInfoItemState.getTitle().toString();
                    long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, (int) r15);
                    k3.k[] kVarArr = new k3.k[i8];
                    kVarArr[r15] = s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                    Composer composer2 = composerD;
                    i5 = 16;
                    i4 = -1547696296;
                    modifier2 = modifier3;
                    af.g(string, modifierA, jA, (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(kVarArr), 0L, (r3.k) null, (r3.j) null, w.f(i3), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597488, 48, 259880);
                    composerD = composer2;
                }
                composerD.t();
                CharSequence desc = collectableRewardInfoItemState.getDesc();
                if (desc != null) {
                    if (!StringsKt.isBlank(desc)) {
                        composerD.v(-1538448283);
                        j3.a(g3.i(modifier2, u3.h.h(8)), composerD, 6);
                        z = false;
                        Composer composer3 = composerD;
                        i6 = 1;
                        af.g(collectableRewardInfoItemState.getDesc().toString(), v2.a(modifier2, "Info desc"), b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(new k3.k[]{s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597488, 48, 259880);
                        composerD = composer3;
                    } else {
                        i6 = 1;
                    }
                    composerD.t();
                    composerD.l();
                    composerD.l();
                    composerD.l();
                    it = it;
                    f4 = f2;
                    f5 = f;
                    i8 = i6;
                    r15 = z;
                    i7 = i5;
                } else {
                    i6 = 1;
                }
                z = false;
                composerD.v(i4);
                composerD.t();
                composerD.l();
                composerD.l();
                composerD.l();
                it = it;
                f4 = f2;
                f5 = f;
                i8 = i6;
                r15 = z;
                i7 = i5;
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.j
                public final Object invoke(Object obj, Object obj2) {
                    return CollectableRewardScreenKt.CollectableRewardInfoView$lambda$1(modifier, collectableRewardInfoState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectableRewardInfoView$lambda$1(Modifier modifier, CollectableRewardInfoState collectableRewardInfoState, int i, Composer composer, int i2) {
        CollectableRewardInfoView(modifier, collectableRewardInfoState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CollectableRewardScreen(final CollectableRewardState collectableRewardState, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(function0, "onCloseClick");
        Composer composerD = composer.D(-684201714);
        if ((i & 6) == 0) {
            i2 = (composerD.R(collectableRewardState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-684201714, i2, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardScreen (CollectableRewardScreen.kt:50)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierD = androidx.compose.foundation.h.d(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.hyperion_blue_000, composerD, 0), (x1) null, 2, (Object) null);
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarI = p.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            v vVar = v.a;
            if (collectableRewardState == null) {
                composerD.v(833863561);
                composerD.t();
                i3 = 0;
            } else {
                composerD.v(833863562);
                Modifier modifierF = g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), aVar2.k(), composerD, 0);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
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
                q3.b(composerA2, d0VarA, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f0 f0Var = f0.a;
                i3 = 0;
                CollectableRewardDetailView(f0Var.a(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 2.0f, true), collectableRewardState.getDetailState(), composerD, 0);
                CollectableRewardInfoView(g3.b(f0Var.a(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.0f, true), BitmapDescriptorFactory.HUE_RED, u3.h.h(320), 1, (Object) null), collectableRewardState.getInfoState(), composerD, 0);
                composerD.l();
                composerD.t();
            }
            float f = i3;
            Modifier modifierA = v2.a(vVar.k(o2.q(aVar, u3.h.h(f), u3.h.h(52), u3.h.h(24), u3.h.h(f)), aVar2.n()), "Close button");
            int i4 = (i2 & 112) == 32 ? 1 : i3;
            Object objO = composerD.O();
            if (i4 != 0 || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.f
                    public final Object invoke() {
                        return CollectableRewardScreenKt.CollectableRewardScreen$lambda$0$1$0(function0);
                    }
                };
                composerD.I(objO);
            }
            g7.c((Function0) objO, modifierA, false, (c7) null, (e0.m) null, (x1) null, ComposableSingletons$CollectableRewardScreenKt.INSTANCE.getLambda$1763996906$hkdl_commerce_lib_release(), composerD, 1572864, 60);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.g
                public final Object invoke(Object obj, Object obj2) {
                    return CollectableRewardScreenKt.CollectableRewardScreen$lambda$1(collectableRewardState, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectableRewardScreen$lambda$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectableRewardScreen$lambda$1(CollectableRewardState collectableRewardState, Function0 function0, int i, Composer composer, int i2) {
        CollectableRewardScreen(collectableRewardState, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CollectableRewardScreenPreview(Composer composer, final int i) {
        Composer composerD = composer.D(619276542);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(619276542, i, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardScreenPreview (CollectableRewardScreen.kt:253)");
            }
            CollectableRewardState collectableRewardState = new CollectableRewardState(new CollectableRewardDetailState("https://secure.cdn1.wdpromedia.com/media/hkdl/ar/badge-olumel.png", "title", "2024-04-17T10:26:10.328Z", true), new CollectableRewardInfoState(CollectionsKt.listOf(new CollectableRewardInfoItemState("How to collect?", "Meet Sven in World of Frozen AR Storybook", Integer.valueOf(R.drawable.learn_more)))));
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            CollectableRewardScreen(collectableRewardState, (Function0) objO, composerD, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.i
                public final Object invoke(Object obj, Object obj2) {
                    return CollectableRewardScreenKt.CollectableRewardScreenPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectableRewardScreenPreview$lambda$1(int i, Composer composer, int i2) {
        CollectableRewardScreenPreview(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
