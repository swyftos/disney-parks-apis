package zu;

import android.graphics.Color;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import b1.y5;
import com.google.android.gms.vision.barcode.Barcode;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzu/k0;", "model", "Lkotlin/Function1;", "", "onLocationImageClicked", "j", "(Landroidx/compose/ui/Modifier;Lzu/k0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationDetailCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationDetailCard.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Color.kt\nandroidx/core/graphics/ColorKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,343:1\n1282#2,6:344\n1282#2,6:390\n1282#2,6:398\n1282#2,6:480\n1282#2,6:596\n1282#2,6:616\n1282#2,6:623\n1282#2,6:671\n1282#2,6:774\n1282#2,6:780\n1282#2,6:786\n1282#2,6:792\n99#3:350\n96#3,9:351\n99#3,6:486\n99#3:559\n96#3,9:560\n106#3:606\n106#3:614\n99#3:634\n96#3,9:635\n106#3:682\n99#3:683\n96#3,9:684\n106#3:724\n99#3:725\n96#3,9:726\n106#3:765\n106#3:773\n80#4,6:360\n87#4,3:375\n90#4,2:384\n80#4,6:415\n87#4,3:430\n90#4,2:439\n80#4,6:453\n87#4,3:468\n90#4,2:477\n80#4,6:492\n87#4,3:507\n90#4,2:516\n80#4,6:531\n87#4,3:546\n90#4,2:555\n80#4,6:569\n87#4,3:584\n90#4,2:593\n94#4:605\n94#4:609\n94#4:613\n94#4:631\n80#4,6:644\n87#4,3:659\n90#4,2:668\n94#4:681\n80#4,6:693\n87#4,3:708\n90#4,2:717\n94#4:723\n80#4,6:735\n87#4,3:750\n90#4,2:759\n94#4:764\n94#4:768\n94#4:772\n391#5,9:366\n400#5:386\n391#5,9:421\n400#5:441\n391#5,9:459\n400#5:479\n391#5,9:498\n400#5:518\n391#5,9:537\n400#5:557\n391#5,9:575\n400#5:595\n401#5,2:603\n401#5,2:607\n401#5,2:611\n401#5,2:629\n391#5,9:650\n400#5:670\n401#5,2:679\n391#5,9:699\n400#5:719\n401#5,2:721\n391#5,9:741\n400#5,3:761\n401#5,2:766\n401#5,2:770\n4360#6,6:378\n4360#6,6:433\n4360#6,6:471\n4360#6,6:510\n4360#6,6:549\n4360#6,6:587\n4360#6,6:662\n4360#6,6:711\n4360#6,6:753\n113#7:387\n113#7:388\n113#7:389\n113#7:396\n113#7:397\n113#7:404\n113#7:520\n113#7:558\n113#7:615\n113#7:622\n113#7:633\n113#7:677\n113#7:678\n113#7:720\n87#8:405\n84#8,9:406\n87#8:442\n83#8,10:443\n94#8:632\n94#8:769\n404#9:519\n404#9:602\n70#10:521\n67#10,9:522\n77#10:610\n*S KotlinDebug\n*F\n+ 1 LocationDetailCard.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationDetailCardKt\n*L\n57#1:344,6\n73#1:390,6\n80#1:398,6\n98#1:480,6\n120#1:596,6\n138#1:616,6\n148#1:623,6\n165#1:671,6\n248#1:774,6\n271#1:780,6\n306#1:786,6\n341#1:792,6\n63#1:350\n63#1:351,9\n95#1:486,6\n111#1:559\n111#1:560,9\n111#1:606\n95#1:614\n160#1:634\n160#1:635,9\n160#1:682\n185#1:683\n185#1:684,9\n185#1:724\n198#1:725\n198#1:726,9\n198#1:765\n63#1:773\n63#1:360,6\n63#1:375,3\n63#1:384,2\n87#1:415,6\n87#1:430,3\n87#1:439,2\n88#1:453,6\n88#1:468,3\n88#1:477,2\n95#1:492,6\n95#1:507,3\n95#1:516,2\n104#1:531,6\n104#1:546,3\n104#1:555,2\n111#1:569,6\n111#1:584,3\n111#1:593,2\n111#1:605\n104#1:609\n95#1:613\n88#1:631\n160#1:644,6\n160#1:659,3\n160#1:668,2\n160#1:681\n185#1:693,6\n185#1:708,3\n185#1:717,2\n185#1:723\n198#1:735,6\n198#1:750,3\n198#1:759,2\n198#1:764\n87#1:768\n63#1:772\n63#1:366,9\n63#1:386\n87#1:421,9\n87#1:441\n88#1:459,9\n88#1:479\n95#1:498,9\n95#1:518\n104#1:537,9\n104#1:557\n111#1:575,9\n111#1:595\n111#1:603,2\n104#1:607,2\n95#1:611,2\n88#1:629,2\n160#1:650,9\n160#1:670\n160#1:679,2\n185#1:699,9\n185#1:719\n185#1:721,2\n198#1:741,9\n198#1:761,3\n87#1:766,2\n63#1:770,2\n63#1:378,6\n87#1:433,6\n88#1:471,6\n95#1:510,6\n104#1:549,6\n111#1:587,6\n160#1:662,6\n185#1:711,6\n198#1:753,6\n70#1:387\n71#1:388\n72#1:389\n78#1:396\n79#1:397\n86#1:404\n108#1:520\n112#1:558\n135#1:615\n146#1:622\n156#1:633\n169#1:677\n175#1:678\n190#1:720\n87#1:405\n87#1:406,9\n88#1:442\n88#1:443,10\n88#1:632\n87#1:769\n107#1:519\n123#1:602\n104#1:521\n104#1:522,9\n104#1:610\n*E\n"})
public final class j0 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(Modifier modifier, final LocationDetailCardModel locationDetailCardModel, final Function1<? super LocationDetailCardModel, Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Modifier modifierJ;
        Modifier modifier4;
        int i4;
        Intrinsics.checkNotNullParameter(locationDetailCardModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onLocationImageClicked");
        Composer composerD = composer.D(-713614910);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= composerD.R(locationDetailCardModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : Barcode.ITF;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            Modifier modifier5 = i5 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-713614910, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationDetailsCard (LocationDetailCard.kt:55)");
            }
            Modifier.a aVar = Modifier.a;
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function1() { // from class: zu.a0
                    public final Object invoke(Object obj) {
                        return j0.k((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = d3.u.e(aVar, true, (Function1) objO);
            final String strB = b3.h.b(pu.f.android_fnb_commons_location, new Object[]{locationDetailCardModel.getLocation()}, composerD, 0);
            y1.e.a aVar3 = y1.e.a;
            y1.e.c cVarI = aVar3.i();
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            u2.d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier5);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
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
            q3.b(composerA, d0VarB, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            f3 f3Var = f3.a;
            if (locationDetailCardModel.getMediaStory().d().isEmpty()) {
                composerD.v(1809591034);
                Modifier modifierN = o2.n(g3.r(aVar, u3.h.h(82)), u3.h.h(4));
                Object objO2 = composerD.O();
                if (objO2 == aVar2.a()) {
                    objO2 = new Function0() { // from class: zu.c0
                        public final Object invoke() {
                            return j0.m();
                        }
                    };
                    composerD.I(objO2);
                }
                modifierJ = androidx.compose.foundation.z.j(modifierN, true, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 14, (Object) null);
                composerD.t();
            } else {
                composerD.v(1809291512);
                Modifier modifierN2 = o2.n(androidx.compose.foundation.m.h(g3.r(aVar, u3.h.h(82)), u3.h.h(2), k3.a.c(), n0.h.g()), u3.h.h(4));
                boolean zR = ((i3 & 896) == 256) | composerD.R(locationDetailCardModel);
                Object objO3 = composerD.O();
                if (zR || objO3 == aVar2.a()) {
                    objO3 = new Function0() { // from class: zu.b0
                        public final Object invoke() {
                            return j0.l(function1, locationDetailCardModel);
                        }
                    };
                    composerD.I(objO3);
                }
                modifierJ = androidx.compose.foundation.z.j(modifierN2, true, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 14, (Object) null);
                composerD.t();
            }
            g.b(modifierJ, locationDetailCardModel.getThumbnailImageUrl(), locationDetailCardModel.getThumbnailImagePlaceHolderRes(), null, locationDetailCardModel.getThumbnailContentDescription(), composerD, 0, 8);
            float f = 8;
            j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
            Modifier modifierH = g3.h(modifier5, 0.0f, 1, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar3.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierH);
            Function0 function0A2 = aVar4.a();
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
            q3.b(composerA2, d0VarA, aVar4.e());
            q3.b(composerA2, c0VarI2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar3.k(), composerD, 0);
            int iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, aVar);
            Function0 function0A3 = aVar4.a();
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
            q3.b(composerA3, d0VarA2, aVar4.e());
            q3.b(composerA3, c0VarI3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE4, aVar4.f());
            AffiliationTagModel affiliationTag = locationDetailCardModel.getAffiliationTag();
            if (affiliationTag == null) {
                composerD.v(-387474631);
                composerD.t();
                modifier4 = modifierE;
                i4 = 6;
            } else {
                composerD.v(-387474630);
                final String strB2 = b3.h.b(pu.f.android_fnb_commons_affiliation, new Object[]{affiliationTag.getText()}, composerD, 0);
                Modifier modifierH2 = g3.h(aVar, 0.0f, 1, (Object) null);
                boolean zChanged = composerD.changed(strB2);
                Object objO4 = composerD.O();
                if (zChanged || objO4 == aVar2.a()) {
                    objO4 = new Function1() { // from class: zu.d0
                        public final Object invoke(Object obj) {
                            return j0.n(strB2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierE5 = d3.u.e(modifierH2, true, (Function1) objO4);
                u2.d0 d0VarB2 = b3.b(iVar.h(), aVar3.i(), composerD, 54);
                int iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierE5);
                Function0 function0A4 = aVar4.a();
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
                q3.b(composerA4, d0VarB2, aVar4.e());
                q3.b(composerA4, c0VarI4, aVar4.g());
                Function2 function2B4 = aVar4.b();
                if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE6, aVar4.f());
                float f2 = 4;
                Modifier modifierC = androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.k0.b(Color.parseColor(affiliationTag.getBackgroundColor())), n0.h.d(u3.h.h(f2)));
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar3.o(), false);
                int iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI5 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierC);
                Function0 function0A5 = aVar4.a();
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
                q3.b(composerA5, d0VarI, aVar4.e());
                q3.b(composerA5, c0VarI5, aVar4.g());
                Function2 function2B5 = aVar4.b();
                if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                }
                q3.b(composerA5, modifierE7, aVar4.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                Modifier modifierO = o2.o(aVar, u3.h.h(f), u3.h.h(f2));
                u2.d0 d0VarB3 = b3.b(iVar.j(), aVar3.i(), composerD, 48);
                int iHashCode6 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierO);
                Function0 function0A6 = aVar4.a();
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
                q3.b(composerA6, d0VarB3, aVar4.e());
                q3.b(composerA6, c0VarI6, aVar4.g());
                Function2 function2B6 = aVar4.b();
                if (composerA6.C() || !Intrinsics.areEqual(composerA6.O(), Integer.valueOf(iHashCode6))) {
                    composerA6.I(Integer.valueOf(iHashCode6));
                    composerA6.e(Integer.valueOf(iHashCode6), function2B6);
                }
                q3.b(composerA6, modifierE8, aVar4.f());
                c.c(affiliationTag.getLeftIcon(), 20, composerD, 48);
                Object objO5 = composerD.O();
                if (objO5 == aVar2.a()) {
                    objO5 = new Function1() { // from class: zu.e0
                        public final Object invoke(Object obj) {
                            return j0.o((d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                modifier4 = modifierE;
                y5.l(affiliationTag.getText(), d3.u.c(aVar, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 1, 0, (Function1) null, z2.c(k3.z2.b(), androidx.compose.ui.graphics.k0.b(Color.parseColor(affiliationTag.getTextColor())), 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null), composerD, 0, 3072, 56828);
                composerD = composerD;
                composerD.l();
                composerD.l();
                c.c(affiliationTag.getRightIcon(), 30, composerD, 48);
                composerD.l();
                i4 = 6;
                j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            boolean zR2 = composerD.R(locationDetailCardModel);
            Object objO6 = composerD.O();
            if (zR2 || objO6 == aVar2.a()) {
                objO6 = new Function1() { // from class: zu.f0
                    public final Object invoke(Object obj) {
                        return j0.p(locationDetailCardModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            Modifier modifierE9 = d3.u.e(aVar, true, (Function1) objO6);
            String name = locationDetailCardModel.getName();
            z2 z2VarI = k3.z2.i();
            k3.d0.a aVar5 = k3.d0.b;
            int i6 = i4;
            Composer composer2 = composerD;
            y5.l(name, modifierE9, 0L, 0L, (k3.y) null, aVar5.b(), (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 2, 0, (Function1) null, z2VarI, composer2, 196608, 1575936, 57308);
            float f3 = 4;
            j3.a(g3.r(aVar, u3.h.h(f3)), composer2, i6);
            boolean zChanged2 = composer2.changed((Object) r69);
            Object objO7 = composer2.O();
            if (zChanged2 || objO7 == aVar2.a()) {
                objO7 = new Function1() { // from class: zu.g0
                    public final Object invoke(Object obj) {
                        return j0.q(strB, (d3.f0) obj);
                    }
                };
                composer2.I(objO7);
            }
            y5.l(locationDetailCardModel.getLocation(), d3.u.e(aVar, true, (Function1) objO7), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 1, 0, (Function1) null, k3.z2.g(), composer2, 0, 1575936, 57340);
            composerD = composer2;
            composerD.l();
            j3.a(g3.r(aVar, u3.h.h(f3)), composerD, i6);
            l0 status = locationDetailCardModel.getStatus();
            if (status instanceof l0.a) {
                composerD.v(2068416300);
                if (StringsKt.isBlank(((l0.a) locationDetailCardModel.getStatus()).getText())) {
                    composerD.v(2061534362);
                } else {
                    composerD.v(2068471480);
                    u2.d0 d0VarB4 = b3.b(iVar.j(), aVar3.a(), composerD, 48);
                    int iHashCode7 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifier4);
                    Function0 function0A7 = aVar4.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A7);
                    } else {
                        composerD.j();
                    }
                    Composer composerA7 = q3.a(composerD);
                    q3.b(composerA7, d0VarB4, aVar4.e());
                    q3.b(composerA7, c0VarI7, aVar4.g());
                    Function2 function2B7 = aVar4.b();
                    if (composerA7.C() || !Intrinsics.areEqual(composerA7.O(), Integer.valueOf(iHashCode7))) {
                        composerA7.I(Integer.valueOf(iHashCode7));
                        composerA7.e(Integer.valueOf(iHashCode7), function2B7);
                    }
                    q3.b(composerA7, modifierE10, aVar4.f());
                    Object objO8 = composerD.O();
                    if (objO8 == aVar2.a()) {
                        objO8 = new Function1() { // from class: zu.h0
                            public final Object invoke(Object obj) {
                                return j0.r((d3.f0) obj);
                            }
                        };
                        composerD.I(objO8);
                    }
                    Modifier modifierC2 = d3.u.c(aVar, (Function1) objO8);
                    int iconCode = ((l0.a) locationDetailCardModel.getStatus()).getIconCode();
                    if (iconCode < 0 || iconCode > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iconCode);
                    }
                    y5.l(String.valueOf((char) iconCode), modifierC2, 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.a(), composerD, 0, 1572864, 65532);
                    float f4 = 2;
                    j3.a(g3.r(aVar, u3.h.h(f4)), composerD, i6);
                    y5.l(((l0.a) locationDetailCardModel.getStatus()).getLabel(), (Modifier) null, k3.a.u(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.h(), composerD, 384, 1572864, 65530);
                    j3.a(g3.r(aVar, u3.h.h(f4)), composerD, i6);
                    y5.l(((l0.a) locationDetailCardModel.getStatus()).getText(), (Modifier) null, k3.a.u(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.e(), composerD, 384, 1572864, 65530);
                    composerD = composerD;
                    composerD.l();
                }
                composerD.t();
                composerD.t();
            } else if (status instanceof l0.d) {
                composerD.v(2069617457);
                u2.d0 d0VarB5 = b3.b(iVar.j(), aVar3.l(), composerD, 0);
                int iHashCode8 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI8 = composerD.i();
                Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifier4);
                Function0 function0A8 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A8);
                } else {
                    composerD.j();
                }
                Composer composerA8 = q3.a(composerD);
                q3.b(composerA8, d0VarB5, aVar4.e());
                q3.b(composerA8, c0VarI8, aVar4.g());
                Function2 function2B8 = aVar4.b();
                if (composerA8.C() || !Intrinsics.areEqual(composerA8.O(), Integer.valueOf(iHashCode8))) {
                    composerA8.I(Integer.valueOf(iHashCode8));
                    composerA8.e(Integer.valueOf(iHashCode8), function2B8);
                }
                q3.b(composerA8, modifierE11, aVar4.f());
                y5.l(((l0.d) locationDetailCardModel.getStatus()).getLabel(), (Modifier) null, 0L, 0L, (k3.y) null, aVar5.b(), (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.g(), composerD, 196608, 1572864, 65502);
                j3.a(g3.r(aVar, u3.h.h(2)), composerD, i6);
                y5.l(((l0.d) locationDetailCardModel.getStatus()).getText(), (Modifier) null, 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.g(), composerD, 0, 1572864, 65534);
                composerD = composerD;
                composerD.l();
                composerD.t();
            } else if (status instanceof l0.b) {
                composerD.v(2070182215);
                u2.d0 d0VarB6 = b3.b(iVar.j(), aVar3.l(), composerD, 0);
                int iHashCode9 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI9 = composerD.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifier4);
                Function0 function0A9 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A9);
                } else {
                    composerD.j();
                }
                Composer composerA9 = q3.a(composerD);
                q3.b(composerA9, d0VarB6, aVar4.e());
                q3.b(composerA9, c0VarI9, aVar4.g());
                Function2 function2B9 = aVar4.b();
                if (composerA9.C() || !Intrinsics.areEqual(composerA9.O(), Integer.valueOf(iHashCode9))) {
                    composerA9.I(Integer.valueOf(iHashCode9));
                    composerA9.e(Integer.valueOf(iHashCode9), function2B9);
                }
                q3.b(composerA9, modifierE12, aVar4.f());
                y5.l(((l0.b) locationDetailCardModel.getStatus()).getText(), (Modifier) null, k3.a.p(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, k3.z2.g(), composerD, 384, 1572864, 65530);
                composerD = composerD;
                composerD.l();
                composerD.t();
            } else {
                if (!Intrinsics.areEqual(status, l0.c.INSTANCE)) {
                    composerD.v(-348920350);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(2070553998);
                composerD.t();
            }
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zu.i0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.s(modifier3, locationDetailCardModel, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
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
    public static final Unit n(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(LocationDetailCardModel locationDetailCardModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, locationDetailCardModel.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit s(Modifier modifier, LocationDetailCardModel locationDetailCardModel, Function1 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        j(modifier, locationDetailCardModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
