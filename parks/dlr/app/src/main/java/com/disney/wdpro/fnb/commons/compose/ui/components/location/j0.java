package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.graphics.Color;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import j3.o0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "model", "Lkotlin/Function1;", StringUtils.EMPTY, "onLocationImageClicked", "j", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationDetailCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationDetailCard.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Color.kt\nandroidx/core/graphics/ColorKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,343:1\n1282#2,6:344\n1282#2,6:390\n1282#2,6:398\n1282#2,6:480\n1282#2,6:596\n1282#2,6:616\n1282#2,6:623\n1282#2,6:671\n1282#2,6:774\n1282#2,6:780\n1282#2,6:786\n1282#2,6:792\n99#3:350\n96#3,9:351\n99#3,6:486\n99#3:559\n96#3,9:560\n106#3:606\n106#3:614\n99#3:634\n96#3,9:635\n106#3:682\n99#3:683\n96#3,9:684\n106#3:724\n99#3:725\n96#3,9:726\n106#3:765\n106#3:773\n80#4,6:360\n87#4,3:375\n90#4,2:384\n80#4,6:415\n87#4,3:430\n90#4,2:439\n80#4,6:453\n87#4,3:468\n90#4,2:477\n80#4,6:492\n87#4,3:507\n90#4,2:516\n80#4,6:531\n87#4,3:546\n90#4,2:555\n80#4,6:569\n87#4,3:584\n90#4,2:593\n94#4:605\n94#4:609\n94#4:613\n94#4:631\n80#4,6:644\n87#4,3:659\n90#4,2:668\n94#4:681\n80#4,6:693\n87#4,3:708\n90#4,2:717\n94#4:723\n80#4,6:735\n87#4,3:750\n90#4,2:759\n94#4:764\n94#4:768\n94#4:772\n391#5,9:366\n400#5:386\n391#5,9:421\n400#5:441\n391#5,9:459\n400#5:479\n391#5,9:498\n400#5:518\n391#5,9:537\n400#5:557\n391#5,9:575\n400#5:595\n401#5,2:603\n401#5,2:607\n401#5,2:611\n401#5,2:629\n391#5,9:650\n400#5:670\n401#5,2:679\n391#5,9:699\n400#5:719\n401#5,2:721\n391#5,9:741\n400#5,3:761\n401#5,2:766\n401#5,2:770\n4360#6,6:378\n4360#6,6:433\n4360#6,6:471\n4360#6,6:510\n4360#6,6:549\n4360#6,6:587\n4360#6,6:662\n4360#6,6:711\n4360#6,6:753\n113#7:387\n113#7:388\n113#7:389\n113#7:396\n113#7:397\n113#7:404\n113#7:520\n113#7:558\n113#7:615\n113#7:622\n113#7:633\n113#7:677\n113#7:678\n113#7:720\n87#8:405\n84#8,9:406\n87#8:442\n83#8,10:443\n94#8:632\n94#8:769\n404#9:519\n404#9:602\n70#10:521\n67#10,9:522\n77#10:610\n*S KotlinDebug\n*F\n+ 1 LocationDetailCard.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardKt\n*L\n57#1:344,6\n73#1:390,6\n80#1:398,6\n98#1:480,6\n120#1:596,6\n138#1:616,6\n148#1:623,6\n165#1:671,6\n248#1:774,6\n271#1:780,6\n306#1:786,6\n341#1:792,6\n63#1:350\n63#1:351,9\n95#1:486,6\n111#1:559\n111#1:560,9\n111#1:606\n95#1:614\n160#1:634\n160#1:635,9\n160#1:682\n185#1:683\n185#1:684,9\n185#1:724\n198#1:725\n198#1:726,9\n198#1:765\n63#1:773\n63#1:360,6\n63#1:375,3\n63#1:384,2\n87#1:415,6\n87#1:430,3\n87#1:439,2\n88#1:453,6\n88#1:468,3\n88#1:477,2\n95#1:492,6\n95#1:507,3\n95#1:516,2\n104#1:531,6\n104#1:546,3\n104#1:555,2\n111#1:569,6\n111#1:584,3\n111#1:593,2\n111#1:605\n104#1:609\n95#1:613\n88#1:631\n160#1:644,6\n160#1:659,3\n160#1:668,2\n160#1:681\n185#1:693,6\n185#1:708,3\n185#1:717,2\n185#1:723\n198#1:735,6\n198#1:750,3\n198#1:759,2\n198#1:764\n87#1:768\n63#1:772\n63#1:366,9\n63#1:386\n87#1:421,9\n87#1:441\n88#1:459,9\n88#1:479\n95#1:498,9\n95#1:518\n104#1:537,9\n104#1:557\n111#1:575,9\n111#1:595\n111#1:603,2\n104#1:607,2\n95#1:611,2\n88#1:629,2\n160#1:650,9\n160#1:670\n160#1:679,2\n185#1:699,9\n185#1:719\n185#1:721,2\n198#1:741,9\n198#1:761,3\n87#1:766,2\n63#1:770,2\n63#1:378,6\n87#1:433,6\n88#1:471,6\n95#1:510,6\n104#1:549,6\n111#1:587,6\n160#1:662,6\n185#1:711,6\n198#1:753,6\n70#1:387\n71#1:388\n72#1:389\n78#1:396\n79#1:397\n86#1:404\n108#1:520\n112#1:558\n135#1:615\n146#1:622\n156#1:633\n169#1:677\n175#1:678\n190#1:720\n87#1:405\n87#1:406,9\n88#1:442\n88#1:443,10\n88#1:632\n87#1:769\n107#1:519\n123#1:602\n104#1:521\n104#1:522,9\n104#1:610\n*E\n"})
public final class j0 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(@Nullable androidx.compose.ui.e eVar, @NotNull final LocationDetailCardModel locationDetailCardModel, @NotNull final Function1<? super LocationDetailCardModel, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVarJ;
        androidx.compose.ui.e eVar4;
        int i4;
        Intrinsics.checkNotNullParameter(locationDetailCardModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onLocationImageClicked");
        n1.m mVarA = mVar.A(-713614910);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= mVarA.P(locationDetailCardModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar5 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-713614910, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationDetailsCard (LocationDetailCard.kt:55)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVarA.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.a0
                    public final Object invoke(Object obj) {
                        return j0.k((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(aVar, true, (Function1) objN);
            final String strB = e3.h.b(com.disney.wdpro.fnb.commons.h.android_fnb_commons_location, new Object[]{locationDetailCardModel.getLocation()}, mVarA, 0);
            b2.e.a aVar3 = b2.e.a;
            b2.e.c cVarI = aVar3.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVar5);
            z2.g.a aVar4 = z2.g.k0;
            Function0 function0A = aVar4.a();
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
            z4.b(mVarA2, d0VarB, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar4.f());
            g3 g3Var = g3.a;
            if (locationDetailCardModel.getMediaStory().d().isEmpty()) {
                mVarA.s(1809591034);
                androidx.compose.ui.e eVarN = p2.n(i3.r(aVar, x3.h.h(82)), x3.h.h(4));
                Object objN2 = mVarA.N();
                if (objN2 == aVar2.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.c0
                        public final Object invoke() {
                            return j0.m();
                        }
                    };
                    mVarA.G(objN2);
                }
                eVarJ = androidx.compose.foundation.z.j(eVarN, true, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 14, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(1809291512);
                androidx.compose.ui.e eVarN2 = p2.n(androidx.compose.foundation.m.h(i3.r(aVar, x3.h.h(82)), x3.h.h(2), n3.a.d(), o0.h.g()), x3.h.h(4));
                boolean zP = ((i3 & 896) == 256) | mVarA.P(locationDetailCardModel);
                Object objN3 = mVarA.N();
                if (zP || objN3 == aVar2.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.b0
                        public final Object invoke() {
                            return j0.l(function1, locationDetailCardModel);
                        }
                    };
                    mVarA.G(objN3);
                }
                eVarJ = androidx.compose.foundation.z.j(eVarN2, true, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 14, (Object) null);
                mVarA.q();
            }
            g.b(eVarJ, locationDetailCardModel.getThumbnailImageUrl(), locationDetailCardModel.getThumbnailImagePlaceHolderRes(), null, locationDetailCardModel.getThumbnailContentDescription(), mVarA, 0, 8);
            float f = 8;
            l3.a(i3.r(aVar, x3.h.h(f)), mVarA, 6);
            androidx.compose.ui.e eVarH = i3.h(eVar5, 0.0f, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar3.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarH);
            Function0 function0A2 = aVar4.a();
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
            z4.b(mVarA3, d0VarA, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar3.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, aVar);
            Function0 function0A3 = aVar4.a();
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
            z4.b(mVarA4, d0VarA2, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE4, aVar4.f());
            AffiliationTagModel affiliationTag = locationDetailCardModel.getAffiliationTag();
            if (affiliationTag == null) {
                mVarA.s(-387474631);
                mVarA.q();
                eVar4 = eVarE;
                i4 = 6;
            } else {
                mVarA.s(-387474630);
                final String strB2 = e3.h.b(com.disney.wdpro.fnb.commons.h.android_fnb_commons_affiliation, new Object[]{affiliationTag.getText()}, mVarA, 0);
                androidx.compose.ui.e eVarH2 = i3.h(aVar, 0.0f, 1, (Object) null);
                boolean zChanged = mVarA.changed(strB2);
                Object objN4 = mVarA.N();
                if (zChanged || objN4 == aVar2.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.d0
                        public final Object invoke(Object obj) {
                            return j0.n(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                androidx.compose.ui.e eVarE5 = g3.u.e(eVarH2, true, (Function1) objN4);
                x2.d0 d0VarB2 = c3.b(jVar.h(), aVar3.i(), mVarA, 54);
                int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF4 = mVarA.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA, eVarE5);
                Function0 function0A4 = aVar4.a();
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
                z4.b(mVarA5, d0VarB2, aVar4.e());
                z4.b(mVarA5, i0VarF4, aVar4.g());
                Function2 function2B4 = aVar4.b();
                if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                    mVarA5.G(Integer.valueOf(iHashCode4));
                    mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA5, eVarE6, aVar4.f());
                float f2 = 4;
                androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.k0.b(Color.parseColor(affiliationTag.getBackgroundColor())), o0.h.d(x3.h.h(f2)));
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar3.o(), false);
                int iHashCode5 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF5 = mVarA.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA, eVarC);
                Function0 function0A5 = aVar4.a();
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
                z4.b(mVarA6, d0VarI, aVar4.e());
                z4.b(mVarA6, i0VarF5, aVar4.g());
                Function2 function2B5 = aVar4.b();
                if (mVarA6.z() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iHashCode5))) {
                    mVarA6.G(Integer.valueOf(iHashCode5));
                    mVarA6.c(Integer.valueOf(iHashCode5), function2B5);
                }
                z4.b(mVarA6, eVarE7, aVar4.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                androidx.compose.ui.e eVarO = p2.o(aVar, x3.h.h(f), x3.h.h(f2));
                x2.d0 d0VarB3 = c3.b(jVar.j(), aVar3.i(), mVarA, 48);
                int iHashCode6 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF6 = mVarA.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA, eVarO);
                Function0 function0A6 = aVar4.a();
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
                z4.b(mVarA7, d0VarB3, aVar4.e());
                z4.b(mVarA7, i0VarF6, aVar4.g());
                Function2 function2B6 = aVar4.b();
                if (mVarA7.z() || !Intrinsics.areEqual(mVarA7.N(), Integer.valueOf(iHashCode6))) {
                    mVarA7.G(Integer.valueOf(iHashCode6));
                    mVarA7.c(Integer.valueOf(iHashCode6), function2B6);
                }
                z4.b(mVarA7, eVarE8, aVar4.f());
                c.c(affiliationTag.getLeftIcon(), 20, mVarA, 48);
                Object objN5 = mVarA.N();
                if (objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.e0
                        public final Object invoke(Object obj) {
                            return j0.o((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                eVar4 = eVarE;
                oa.l(affiliationTag.getText(), g3.u.c(aVar, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 1, 0, (Function1) null, j3.g3.c(n3.g3.b(), androidx.compose.ui.graphics.k0.b(Color.parseColor(affiliationTag.getTextColor())), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA, 0, 3072, 56828);
                mVarA = mVarA;
                mVarA.i();
                mVarA.i();
                c.c(affiliationTag.getRightIcon(), 30, mVarA, 48);
                mVarA.i();
                i4 = 6;
                l3.a(i3.r(aVar, x3.h.h(f)), mVarA, 6);
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            boolean zP2 = mVarA.P(locationDetailCardModel);
            Object objN6 = mVarA.N();
            if (zP2 || objN6 == aVar2.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.f0
                    public final Object invoke(Object obj) {
                        return j0.p(locationDetailCardModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.ui.e eVarE9 = g3.u.e(aVar, true, (Function1) objN6);
            String name = locationDetailCardModel.getName();
            j3.g3 g3VarR = n3.g3.r();
            n3.e0.a aVar5 = n3.e0.b;
            int i6 = i4;
            n1.m mVar2 = mVarA;
            oa.l(name, eVarE9, 0L, 0L, (n3.z) null, aVar5.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 2, 0, (Function1) null, g3VarR, mVar2, 196608, 1575936, 57308);
            float f3 = 4;
            l3.a(i3.r(aVar, x3.h.h(f3)), mVar2, i6);
            boolean zChanged2 = mVar2.changed((Object) r69);
            Object objN7 = mVar2.N();
            if (zChanged2 || objN7 == aVar2.a()) {
                objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.g0
                    public final Object invoke(Object obj) {
                        return j0.q(strB, (g3.g0) obj);
                    }
                };
                mVar2.G(objN7);
            }
            oa.l(locationDetailCardModel.getLocation(), g3.u.e(aVar, true, (Function1) objN7), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 1, 0, (Function1) null, n3.g3.p(), mVar2, 0, 1575936, 57340);
            mVarA = mVar2;
            mVarA.i();
            l3.a(i3.r(aVar, x3.h.h(f3)), mVarA, i6);
            l0 status = locationDetailCardModel.getStatus();
            if (status instanceof l0.a) {
                mVarA.s(2068416300);
                if (StringsKt.isBlank(((l0.a) locationDetailCardModel.getStatus()).getText())) {
                    mVarA.s(2061534362);
                } else {
                    mVarA.s(2068471480);
                    x2.d0 d0VarB4 = c3.b(jVar.j(), aVar3.a(), mVarA, 48);
                    int iHashCode7 = Long.hashCode(n1.h.b(mVarA, 0));
                    n1.i0 i0VarF7 = mVarA.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA, eVar4);
                    Function0 function0A7 = aVar4.a();
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A7);
                    } else {
                        mVarA.g();
                    }
                    n1.m mVarA8 = z4.a(mVarA);
                    z4.b(mVarA8, d0VarB4, aVar4.e());
                    z4.b(mVarA8, i0VarF7, aVar4.g());
                    Function2 function2B7 = aVar4.b();
                    if (mVarA8.z() || !Intrinsics.areEqual(mVarA8.N(), Integer.valueOf(iHashCode7))) {
                        mVarA8.G(Integer.valueOf(iHashCode7));
                        mVarA8.c(Integer.valueOf(iHashCode7), function2B7);
                    }
                    z4.b(mVarA8, eVarE10, aVar4.f());
                    Object objN8 = mVarA.N();
                    if (objN8 == aVar2.a()) {
                        objN8 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.h0
                            public final Object invoke(Object obj) {
                                return j0.r((g3.g0) obj);
                            }
                        };
                        mVarA.G(objN8);
                    }
                    androidx.compose.ui.e eVarC2 = g3.u.c(aVar, (Function1) objN8);
                    int iconCode = ((l0.a) locationDetailCardModel.getStatus()).getIconCode();
                    if (iconCode < 0 || iconCode > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iconCode);
                    }
                    oa.l(String.valueOf((char) iconCode), eVarC2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.a(), mVarA, 0, 1572864, 65532);
                    float f4 = 2;
                    l3.a(i3.r(aVar, x3.h.h(f4)), mVarA, i6);
                    oa.l(((l0.a) locationDetailCardModel.getStatus()).getLabel(), (androidx.compose.ui.e) null, n3.a.E(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.q(), mVarA, 384, 1572864, 65530);
                    l3.a(i3.r(aVar, x3.h.h(f4)), mVarA, i6);
                    oa.l(((l0.a) locationDetailCardModel.getStatus()).getText(), (androidx.compose.ui.e) null, n3.a.E(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.m(), mVarA, 384, 1572864, 65530);
                    mVarA = mVarA;
                    mVarA.i();
                }
                mVarA.q();
                mVarA.q();
            } else if (status instanceof l0.d) {
                mVarA.s(2069617457);
                x2.d0 d0VarB5 = c3.b(jVar.j(), aVar3.l(), mVarA, 0);
                int iHashCode8 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF8 = mVarA.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA, eVar4);
                Function0 function0A8 = aVar4.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A8);
                } else {
                    mVarA.g();
                }
                n1.m mVarA9 = z4.a(mVarA);
                z4.b(mVarA9, d0VarB5, aVar4.e());
                z4.b(mVarA9, i0VarF8, aVar4.g());
                Function2 function2B8 = aVar4.b();
                if (mVarA9.z() || !Intrinsics.areEqual(mVarA9.N(), Integer.valueOf(iHashCode8))) {
                    mVarA9.G(Integer.valueOf(iHashCode8));
                    mVarA9.c(Integer.valueOf(iHashCode8), function2B8);
                }
                z4.b(mVarA9, eVarE11, aVar4.f());
                oa.l(((l0.d) locationDetailCardModel.getStatus()).getLabel(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, aVar5.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.p(), mVarA, 196608, 1572864, 65502);
                l3.a(i3.r(aVar, x3.h.h(2)), mVarA, i6);
                oa.l(((l0.d) locationDetailCardModel.getStatus()).getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.p(), mVarA, 0, 1572864, 65534);
                mVarA = mVarA;
                mVarA.i();
                mVarA.q();
            } else if (status instanceof l0.b) {
                mVarA.s(2070182215);
                x2.d0 d0VarB6 = c3.b(jVar.j(), aVar3.l(), mVarA, 0);
                int iHashCode9 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF9 = mVarA.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA, eVar4);
                Function0 function0A9 = aVar4.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A9);
                } else {
                    mVarA.g();
                }
                n1.m mVarA10 = z4.a(mVarA);
                z4.b(mVarA10, d0VarB6, aVar4.e());
                z4.b(mVarA10, i0VarF9, aVar4.g());
                Function2 function2B9 = aVar4.b();
                if (mVarA10.z() || !Intrinsics.areEqual(mVarA10.N(), Integer.valueOf(iHashCode9))) {
                    mVarA10.G(Integer.valueOf(iHashCode9));
                    mVarA10.c(Integer.valueOf(iHashCode9), function2B9);
                }
                z4.b(mVarA10, eVarE12, aVar4.f());
                oa.l(((l0.b) locationDetailCardModel.getStatus()).getText(), (androidx.compose.ui.e) null, n3.a.v(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, n3.g3.p(), mVarA, 384, 1572864, 65530);
                mVarA = mVarA;
                mVarA.i();
                mVarA.q();
            } else {
                if (!Intrinsics.areEqual(status, l0.c.INSTANCE)) {
                    mVarA.s(-348920350);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(2070553998);
                mVarA.q();
            }
            mVarA.i();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.i0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.s(eVar3, locationDetailCardModel, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1, LocationDetailCardModel locationDetailCardModel) {
        function1.invoke(locationDetailCardModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(LocationDetailCardModel locationDetailCardModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, locationDetailCardModel.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s(androidx.compose.ui.e eVar, LocationDetailCardModel locationDetailCardModel, Function1 function1, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        j(eVar, locationDetailCardModel, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
