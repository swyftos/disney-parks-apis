package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.content.Context;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.extensions.AsyncImageExtKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aK\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"DiscountCard", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "onSelectedOfferItem", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onRemoveDiscount", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiscountCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscountCard.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DiscountCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n113#2:188\n113#2:189\n113#2:190\n113#2:228\n113#2:337\n113#2:379\n113#2:418\n113#2:456\n113#2:457\n113#2:458\n113#2:459\n113#2:472\n113#2:483\n113#2:496\n87#3:191\n84#3,9:192\n87#3:229\n84#3,9:230\n87#3:380\n83#3,10:381\n94#3:467\n94#3:487\n94#3:501\n80#4,6:201\n87#4,3:216\n90#4,2:225\n80#4,6:239\n87#4,3:254\n90#4,2:263\n80#4,6:272\n87#4,3:287\n90#4,2:296\n80#4,6:309\n87#4,3:324\n90#4,2:333\n80#4,6:348\n87#4,3:363\n90#4,2:372\n94#4:377\n80#4,6:391\n87#4,3:406\n90#4,2:415\n80#4,6:429\n87#4,3:444\n90#4,2:453\n94#4:462\n94#4:466\n94#4:470\n94#4:481\n94#4:486\n94#4:500\n391#5,9:207\n400#5:227\n391#5,9:245\n400#5:265\n391#5,9:278\n400#5:298\n391#5,9:315\n400#5:335\n391#5,9:354\n400#5,3:374\n391#5,9:397\n400#5:417\n391#5,9:435\n400#5:455\n401#5,2:460\n401#5,2:464\n401#5,2:468\n401#5,2:479\n401#5,2:484\n401#5,2:498\n4360#6,6:219\n4360#6,6:257\n4360#6,6:290\n4360#6,6:327\n4360#6,6:366\n4360#6,6:409\n4360#6,6:447\n99#7,6:266\n99#7:299\n96#7,9:300\n99#7:419\n96#7,9:420\n106#7:463\n106#7:471\n106#7:482\n75#8:336\n70#9:338\n67#9,9:339\n77#9:378\n1282#10,6:473\n1282#10,6:490\n1878#11,2:488\n1880#11:497\n*S KotlinDebug\n*F\n+ 1 DiscountCard.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/DiscountCardKt\n*L\n47#1:188\n49#1:189\n51#1:190\n54#1:228\n75#1:337\n85#1:379\n103#1:418\n121#1:456\n125#1:457\n127#1:458\n129#1:459\n149#1:472\n171#1:483\n183#1:496\n43#1:191\n43#1:192,9\n53#1:229\n53#1:230,9\n87#1:380\n87#1:381,10\n87#1:467\n53#1:487\n43#1:501\n43#1:201,6\n43#1:216,3\n43#1:225,2\n53#1:239,6\n53#1:254,3\n53#1:263,2\n57#1:272,6\n57#1:287,3\n57#1:296,2\n62#1:309,6\n62#1:324,3\n62#1:333,2\n73#1:348,6\n73#1:363,3\n73#1:372,2\n73#1:377\n87#1:391,6\n87#1:406,3\n87#1:415,2\n104#1:429,6\n104#1:444,3\n104#1:453,2\n104#1:462\n87#1:466\n62#1:470\n57#1:481\n53#1:486\n43#1:500\n43#1:207,9\n43#1:227\n53#1:245,9\n53#1:265\n57#1:278,9\n57#1:298\n62#1:315,9\n62#1:335\n73#1:354,9\n73#1:374,3\n87#1:397,9\n87#1:417\n104#1:435,9\n104#1:455\n104#1:460,2\n87#1:464,2\n62#1:468,2\n57#1:479,2\n53#1:484,2\n43#1:498,2\n43#1:219,6\n53#1:257,6\n57#1:290,6\n62#1:327,6\n73#1:366,6\n87#1:409,6\n104#1:447,6\n57#1:266,6\n62#1:299\n62#1:300,9\n104#1:419\n104#1:420,9\n104#1:463\n62#1:471\n57#1:482\n67#1:336\n73#1:338\n73#1:339,9\n73#1:378\n153#1:473,6\n178#1:490,6\n175#1:488,2\n175#1:497\n*E\n"})
public final class DiscountCardKt {
    /* JADX WARN: Code duplicated, block: B:100:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:103:0x0302  */
    /* JADX WARN: Code duplicated, block: B:105:0x033e  */
    /* JADX WARN: Code duplicated, block: B:108:0x034a  */
    /* JADX WARN: Code duplicated, block: B:109:0x034e  */
    /* JADX WARN: Code duplicated, block: B:114:0x037b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0398  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0439  */
    /* JADX WARN: Code duplicated, block: B:128:0x0445  */
    /* JADX WARN: Code duplicated, block: B:129:0x0449  */
    /* JADX WARN: Code duplicated, block: B:134:0x0476  */
    /* JADX WARN: Code duplicated, block: B:137:0x0491  */
    /* JADX WARN: Code duplicated, block: B:138:0x0496  */
    /* JADX WARN: Code duplicated, block: B:141:0x0549  */
    /* JADX WARN: Code duplicated, block: B:144:0x0555  */
    /* JADX WARN: Code duplicated, block: B:145:0x0559  */
    /* JADX WARN: Code duplicated, block: B:150:0x0586  */
    /* JADX WARN: Code duplicated, block: B:153:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:154:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:157:0x062c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0637  */
    /* JADX WARN: Code duplicated, block: B:161:0x0670  */
    /* JADX WARN: Code duplicated, block: B:162:0x0675  */
    /* JADX WARN: Code duplicated, block: B:166:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x0705  */
    /* JADX WARN: Code duplicated, block: B:169:0x071f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0721  */
    /* JADX WARN: Code duplicated, block: B:177:0x0739  */
    /* JADX WARN: Code duplicated, block: B:180:0x0763  */
    /* JADX WARN: Code duplicated, block: B:181:0x0768  */
    /* JADX WARN: Code duplicated, block: B:183:0x076b  */
    /* JADX WARN: Code duplicated, block: B:188:0x080d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0815  */
    /* JADX WARN: Code duplicated, block: B:193:0x0820  */
    /* JADX WARN: Code duplicated, block: B:194:0x0823  */
    /* JADX WARN: Code duplicated, block: B:199:0x0832  */
    /* JADX WARN: Code duplicated, block: B:202:0x084c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0866  */
    /* JADX WARN: Code duplicated, block: B:208:0x087e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0886  */
    /* JADX WARN: Code duplicated, block: B:213:0x0892  */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x0213  */
    /* JADX WARN: Code duplicated, block: B:83:0x0217  */
    /* JADX WARN: Code duplicated, block: B:88:0x0244  */
    /* JADX WARN: Code duplicated, block: B:91:0x0296  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a6  */
    public static final void DiscountCard(Modifier modifier, final DiscountItemDisplayModel discountItemDisplayModel, final Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super String, Unit> function3;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Function1<? super String, Unit> function4;
        d3 d3VarF;
        Modifier modifier4;
        float f;
        int i4;
        float f2;
        float f3;
        y1.e.a aVar;
        int iHashCode;
        w2.g.a aVar2;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier modifier5;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        f3 f3Var;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        rb.f fVarCreateImageRequestByMutiSource;
        Modifier modifier6;
        float f4;
        Function1<? super String, Unit> function5;
        float f5;
        int i5;
        int i6;
        int i7;
        Composer composer3;
        int i8;
        int iHashCode5;
        Function0 function0A5;
        Composer composerA5;
        Function2 function2B5;
        DiscountItemAccessibility accessibility;
        String cardNameContentDescription;
        r3.v.a aVar3;
        r3.j.a aVar4;
        k3.d0.a aVar5;
        Composer composer4;
        float f6;
        int iHashCode6;
        Function0 function0A6;
        Composer composerA6;
        Function2 function2B6;
        DiscountItemAccessibility accessibility2;
        String cardNumberContentDescription;
        DiscountItemAccessibility accessibility3;
        String cardTagContentDescription;
        String removeLabel;
        boolean z2;
        boolean zR;
        Object objO;
        final Function1<? super String, Unit> function6;
        DiscountItemAccessibility accessibility4;
        String removeLabelContentDescription;
        boolean z3;
        int i9;
        boolean z4;
        Object objO2;
        int iHashCode7;
        Function0 function0A7;
        Composer composerA7;
        Function2 function2B7;
        DiscountItemAccessibility accessibility5;
        String imageContentDescription;
        Intrinsics.checkNotNullParameter(discountItemDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function1, "onSelectedOfferItem");
        Composer composerD = composer.D(867242798);
        int i10 = i2 & 1;
        if (i10 != 0) {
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
            i3 |= composerD.R(discountItemDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                function3 = function2;
                i3 |= composerD.R(function3) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i11 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(867242798, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.DiscountCard (DiscountCard.kt:41)");
                }
                f = 1;
                i4 = i3;
                f2 = 12;
                f3 = 16;
                Modifier modifierR = o2.r(androidx.compose.foundation.m.h(g3.h(modifier4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), b3.a.a(j70.c.hyperion_cool_gray_100, composerD, 0), n0.h.d(u3.h.h(f2))), BitmapDescriptorFactory.HUE_RED, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                aVar = y1.e.a;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                aVar2 = w2.g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                modifier5 = Modifier.a;
                Modifier modifierP = o2.p(modifier5, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar.k(), composerD, 0);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP);
                function0A2 = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA2, aVar2.e());
                q3.b(composerA2, c0VarI2, aVar2.g());
                function2B2 = aVar2.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar2.f());
                Modifier modifierH = g3.h(modifier5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                u2.d0 d0VarB = b3.b(iVar.h(), aVar.i(), composerD, 54);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierH);
                function0A3 = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarB, aVar2.e());
                q3.b(composerA3, c0VarI3, aVar2.g());
                function2B3 = aVar2.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar2.f());
                f3Var = f3.a;
                y1.e.c cVarI = aVar.i();
                Modifier modifierC = e3.c(f3Var, modifier5, 1.0f, false, 2, (Object) null);
                u2.d0 d0VarB2 = b3.b(iVar.j(), cVarI, composerD, 48);
                iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC);
                function0A4 = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                composerA4 = q3.a(composerD);
                Modifier modifier7 = modifier4;
                q3.b(composerA4, d0VarB2, aVar2.e());
                q3.b(composerA4, c0VarI4, aVar2.g());
                function2B4 = aVar2.b();
                if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE4, aVar2.f());
                fVarCreateImageRequestByMutiSource = AsyncImageExtKt.createImageRequestByMutiSource((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), discountItemDisplayModel.getIconRes(), discountItemDisplayModel.getIconPlaceholderRes());
                if (fVarCreateImageRequestByMutiSource != null) {
                    composerD.v(-388575632);
                    Modifier modifierB = f3Var.b(g3.r(modifier5, u3.h.h(50)), aVar.i());
                    u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar.o(), false);
                    iHashCode7 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierB);
                    function0A7 = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A7);
                    } else {
                        composerD.j();
                    }
                    composerA7 = q3.a(composerD);
                    q3.b(composerA7, d0VarI, aVar2.e());
                    q3.b(composerA7, c0VarI5, aVar2.g());
                    function2B7 = aVar2.b();
                    if (composerA7.C() || !Intrinsics.areEqual(composerA7.O(), Integer.valueOf(iHashCode7))) {
                        composerA7.I(Integer.valueOf(iHashCode7));
                        composerA7.e(Integer.valueOf(iHashCode7), function2B7);
                    }
                    q3.b(composerA7, modifierE5, aVar2.f());
                    androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                    accessibility5 = discountItemDisplayModel.getAccessibility();
                    if (accessibility5 != null) {
                        imageContentDescription = accessibility5.getImageContentDescription();
                    } else {
                        imageContentDescription = null;
                    }
                    i5 = i4;
                    function5 = function3;
                    f5 = f;
                    f4 = f2;
                    i8 = 6;
                    i6 = 16;
                    i7 = 12;
                    modifier6 = modifier5;
                    bb.t.a(fVarCreateImageRequestByMutiSource, imageContentDescription, g3.f(modifier5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (Function1) null, (Function1) null, (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, 0, false, composerD, 384, 0, 2040);
                    composer3 = composerD;
                    composer3.l();
                    j3.a(g3.r(modifier6, u3.h.h(8)), composer3, 6);
                } else {
                    modifier6 = modifier5;
                    f4 = f2;
                    function5 = function3;
                    f5 = f;
                    i5 = i4;
                    i6 = 16;
                    i7 = 12;
                    composer3 = composerD;
                    i8 = 6;
                    composer3.v(-391452928);
                }
                composer3.t();
                u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar.k(), composer3, 0);
                iHashCode5 = Long.hashCode(k1.g.b(composer3, 0));
                k1.c0 c0VarI6 = composer3.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composer3, modifier6);
                function0A5 = aVar2.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A5);
                } else {
                    composer3.j();
                }
                composerA5 = q3.a(composer3);
                q3.b(composerA5, d0VarA3, aVar2.e());
                q3.b(composerA5, c0VarI6, aVar2.g());
                function2B5 = aVar2.b();
                if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                }
                q3.b(composerA5, modifierE6, aVar2.f());
                accessibility = discountItemDisplayModel.getAccessibility();
                if (accessibility != null) {
                    cardNameContentDescription = accessibility.getCardNameContentDescription();
                } else {
                    cardNameContentDescription = null;
                }
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(modifier6, cardNameContentDescription);
                aVar3 = r3.v.a;
                int iB = aVar3.b();
                String title = discountItemDisplayModel.getTitle();
                aVar4 = r3.j.b;
                int iF = aVar4.f();
                long jA = b3.a.a(j70.c.hyperion_slate_900, composer3, 0);
                k3.l lVarB = k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF = u3.w.f(i6);
                aVar5 = k3.d0.b;
                composer4 = composer3;
                af.g(title, semanticsDescription, jA, (i3) null, jF, (k3.y) null, aVar5.c(), lVarB, 0L, (r3.k) null, r3.j.h(iF), u3.w.f(24), iB, false, 1, 0, (Function1) null, (z2) null, composer4, 1597440, 25008, 238376);
                f6 = 4;
                j3.a(g3.r(modifier6, u3.h.h(f6)), composer4, i8);
                Modifier modifierH2 = g3.h(modifier6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                u2.d0 d0VarB3 = b3.b(iVar.j(), aVar.l(), composer4, 0);
                iHashCode6 = Long.hashCode(k1.g.b(composer4, 0));
                k1.c0 c0VarI7 = composer4.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composer4, modifierH2);
                function0A6 = aVar2.a();
                if (composer4.E() == null) {
                    k1.g.d();
                }
                composer4.n();
                if (composer4.C()) {
                    composer4.V(function0A6);
                } else {
                    composer4.j();
                }
                composerA6 = q3.a(composer4);
                q3.b(composerA6, d0VarB3, aVar2.e());
                q3.b(composerA6, c0VarI7, aVar2.g());
                function2B6 = aVar2.b();
                if (composerA6.C() || !Intrinsics.areEqual(composerA6.O(), Integer.valueOf(iHashCode6))) {
                    composerA6.I(Integer.valueOf(iHashCode6));
                    composerA6.e(Integer.valueOf(iHashCode6), function2B6);
                }
                q3.b(composerA6, modifierE7, aVar2.f());
                accessibility2 = discountItemDisplayModel.getAccessibility();
                if (accessibility2 != null) {
                    cardNumberContentDescription = accessibility2.getCardNumberContentDescription();
                } else {
                    cardNumberContentDescription = null;
                }
                af.g(discountItemDisplayModel.getSubtitle(), ViewKt.setSemanticsDescription(modifier6, cardNumberContentDescription), b3.a.a(j70.c.hyperion_cool_gray_700, composer4, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), aVar3.b(), false, 1, 0, (Function1) null, (z2) null, composer4, 1597440, 25008, 238376);
                composer2 = composer4;
                if (discountItemDisplayModel.getTagLabel() == null) {
                    composer2.v(1068896168);
                } else {
                    composer2.v(1068896169);
                    j3.a(g3.r(modifier6, u3.h.h(f6)), composer2, i8);
                    Modifier modifierP2 = o2.p(androidx.compose.foundation.m.h(modifier6, u3.h.h(f5), b3.a.a(R.color.hyperion_blue_600, composer2, 0), n0.h.d(u3.h.h(f6))), u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    accessibility3 = discountItemDisplayModel.getAccessibility();
                    if (accessibility3 != null) {
                        cardTagContentDescription = accessibility3.getCardTagContentDescription();
                    } else {
                        cardTagContentDescription = null;
                    }
                    af.g(discountItemDisplayModel.getTagLabel(), ViewKt.setSemanticsDescription(modifierP2, cardTagContentDescription), b3.a.a(R.color.hyperion_blue_600, composer2, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), aVar3.b(), false, 1, 0, (Function1) null, (z2) null, composer2, 1597440, 25008, 238376);
                    composer2 = composer2;
                    Unit unit = Unit.INSTANCE;
                }
                composer2.t();
                composer2.l();
                composer2.l();
                composer2.l();
                removeLabel = discountItemDisplayModel.getRemoveLabel();
                if (removeLabel == null) {
                    composer2.v(241419768);
                    composer2.t();
                    z3 = true;
                } else {
                    composer2.v(241419769);
                    j3.a(g3.r(modifier6, u3.h.h(8)), composer2, i8);
                    if ((i5 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zR = composer2.R(discountItemDisplayModel) | z2;
                    objO = composer2.O();
                    if (!zR || objO == Composer.a.a()) {
                        function6 = function5;
                        objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c
                            public final Object invoke() {
                                return DiscountCardKt.DiscountCard$lambda$0$0$0$1$0$0(function6, discountItemDisplayModel);
                            }
                        };
                        composer2.I(objO);
                    } else {
                        function6 = function5;
                    }
                    Modifier modifier8 = modifier6;
                    Modifier modifierF = androidx.compose.foundation.z.f(modifier8, (e0.m) null, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null);
                    accessibility4 = discountItemDisplayModel.getAccessibility();
                    if (accessibility4 != null) {
                        removeLabelContentDescription = accessibility4.getRemoveLabelContentDescription();
                    } else {
                        removeLabelContentDescription = null;
                    }
                    if (removeLabelContentDescription == null) {
                        removeLabelContentDescription = C4Constants.LogDomain.DEFAULT;
                    }
                    z3 = true;
                    function5 = function6;
                    Composer composer5 = composer2;
                    modifier6 = modifier8;
                    af.g(removeLabel, ViewKt.setSemanticsDescription(modifierF, removeLabelContentDescription), b3.a.a(j70.c.hyperion_blue_700, composer2, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer5, 1597440, 48, 258856);
                    composer2 = composer5;
                    Unit unit2 = Unit.INSTANCE;
                    composer2.t();
                }
                composer2.l();
                j3.a(g3.i(modifier6, u3.h.h(f4)), composer2, i8);
                composer2.l();
                DashedSpacerKt.DashedSpacer(modifier6, composer2, i8);
                composer2.v(970093808);
                i9 = 0;
                for (Object obj : discountItemDisplayModel.getOfferDisplayList()) {
                    int i12 = i9 + 1;
                    if (i9 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    DiscountOfferDisplayModel discountOfferDisplayModel = (DiscountOfferDisplayModel) obj;
                    if ((i5 & 896) == 256) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    objO2 = composer2.O();
                    if (z4 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d
                            public final Object invoke(Object obj2) {
                                return DiscountCardKt.DiscountCard$lambda$0$1$0$0(function1, (String) obj2);
                            }
                        };
                        composer2.I(objO2);
                    }
                    DiscountOfferItemKt.DiscountOfferItem(discountOfferDisplayModel, (Function1) objO2, composer2, 0);
                    if (i9 < discountItemDisplayModel.getOfferDisplayList().size() - 1) {
                        composer2.v(1913473863);
                        DashedSpacerKt.DashedSpacer(o2.p(Modifier.a, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), composer2, i8);
                    } else {
                        composer2.v(1904783385);
                    }
                    composer2.t();
                    i9 = i12;
                }
                composer2.t();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier7;
                function4 = function5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                function4 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.e
                    public final Object invoke(Object obj2, Object obj3) {
                        return DiscountCardKt.DiscountCard$lambda$1(modifier3, discountItemDisplayModel, function1, function4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i10 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i11 != 0) {
                function3 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(867242798, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.DiscountCard (DiscountCard.kt:41)");
            }
            f = 1;
            i4 = i3;
            f2 = 12;
            f3 = 16;
            Modifier modifierR2 = o2.r(androidx.compose.foundation.m.h(g3.h(modifier4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), b3.a.a(j70.c.hyperion_cool_gray_100, composerD, 0), n0.h.d(u3.h.h(f2))), BitmapDescriptorFactory.HUE_RED, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
            androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
            aVar = y1.e.a;
            u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(mVarK2, aVar.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierR2);
            aVar2 = w2.g.y0;
            function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, aVar2.e());
            q3.b(composerA, c0VarI8, aVar2.g());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            modifier5 = Modifier.a;
            Modifier modifierP3 = o2.p(modifier5, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(iVar2.k(), aVar.k(), composerD, 0);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI9 = composerD.i();
            Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierP3);
            function0A2 = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA5, aVar2.e());
            q3.b(composerA2, c0VarI9, aVar2.g());
            function2B2 = aVar2.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE9, aVar2.f());
            Modifier modifierH3 = g3.h(modifier5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarB4 = b3.b(iVar2.h(), aVar.i(), composerD, 54);
            iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI10 = composerD.i();
            Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierH3);
            function0A3 = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarB4, aVar2.e());
            q3.b(composerA3, c0VarI10, aVar2.g());
            function2B3 = aVar2.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE10, aVar2.f());
            f3Var = f3.a;
            y1.e.c cVarI2 = aVar.i();
            Modifier modifierC2 = e3.c(f3Var, modifier5, 1.0f, false, 2, (Object) null);
            u2.d0 d0VarB5 = b3.b(iVar2.j(), cVarI2, composerD, 48);
            iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI11 = composerD.i();
            Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierC2);
            function0A4 = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            composerA4 = q3.a(composerD);
            Modifier modifier9 = modifier4;
            q3.b(composerA4, d0VarB5, aVar2.e());
            q3.b(composerA4, c0VarI11, aVar2.g());
            function2B4 = aVar2.b();
            if (composerA4.C()) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            } else {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE11, aVar2.f());
            fVarCreateImageRequestByMutiSource = AsyncImageExtKt.createImageRequestByMutiSource((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), discountItemDisplayModel.getIconRes(), discountItemDisplayModel.getIconPlaceholderRes());
            if (fVarCreateImageRequestByMutiSource != null) {
                composerD.v(-388575632);
                Modifier modifierB2 = f3Var.b(g3.r(modifier5, u3.h.h(50)), aVar.i());
                u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar.o(), false);
                iHashCode7 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI12 = composerD.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierB2);
                function0A7 = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A7);
                } else {
                    composerD.j();
                }
                composerA7 = q3.a(composerD);
                q3.b(composerA7, d0VarI2, aVar2.e());
                q3.b(composerA7, c0VarI12, aVar2.g());
                function2B7 = aVar2.b();
                if (composerA7.C()) {
                    composerA7.I(Integer.valueOf(iHashCode7));
                    composerA7.e(Integer.valueOf(iHashCode7), function2B7);
                } else {
                    composerA7.I(Integer.valueOf(iHashCode7));
                    composerA7.e(Integer.valueOf(iHashCode7), function2B7);
                }
                q3.b(composerA7, modifierE12, aVar2.f());
                androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
                accessibility5 = discountItemDisplayModel.getAccessibility();
                if (accessibility5 != null) {
                    imageContentDescription = accessibility5.getImageContentDescription();
                } else {
                    imageContentDescription = null;
                }
                i5 = i4;
                function5 = function3;
                f5 = f;
                f4 = f2;
                i8 = 6;
                i6 = 16;
                i7 = 12;
                modifier6 = modifier5;
                bb.t.a(fVarCreateImageRequestByMutiSource, imageContentDescription, g3.f(modifier5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (Function1) null, (Function1) null, (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, 0, false, composerD, 384, 0, 2040);
                composer3 = composerD;
                composer3.l();
                j3.a(g3.r(modifier6, u3.h.h(8)), composer3, 6);
            } else {
                modifier6 = modifier5;
                f4 = f2;
                function5 = function3;
                f5 = f;
                i5 = i4;
                i6 = 16;
                i7 = 12;
                composer3 = composerD;
                i8 = 6;
                composer3.v(-391452928);
            }
            composer3.t();
            u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(iVar2.k(), aVar.k(), composer3, 0);
            iHashCode5 = Long.hashCode(k1.g.b(composer3, 0));
            k1.c0 c0VarI13 = composer3.i();
            Modifier modifierE13 = androidx.compose.ui.c.e(composer3, modifier6);
            function0A5 = aVar2.a();
            if (composer3.E() == null) {
                k1.g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A5);
            } else {
                composer3.j();
            }
            composerA5 = q3.a(composer3);
            q3.b(composerA5, d0VarA6, aVar2.e());
            q3.b(composerA5, c0VarI13, aVar2.g());
            function2B5 = aVar2.b();
            if (composerA5.C()) {
                composerA5.I(Integer.valueOf(iHashCode5));
                composerA5.e(Integer.valueOf(iHashCode5), function2B5);
            } else {
                composerA5.I(Integer.valueOf(iHashCode5));
                composerA5.e(Integer.valueOf(iHashCode5), function2B5);
            }
            q3.b(composerA5, modifierE13, aVar2.f());
            accessibility = discountItemDisplayModel.getAccessibility();
            if (accessibility != null) {
                cardNameContentDescription = accessibility.getCardNameContentDescription();
            } else {
                cardNameContentDescription = null;
            }
            Modifier semanticsDescription2 = ViewKt.setSemanticsDescription(modifier6, cardNameContentDescription);
            aVar3 = r3.v.a;
            int iB2 = aVar3.b();
            String title2 = discountItemDisplayModel.getTitle();
            aVar4 = r3.j.b;
            int iF2 = aVar4.f();
            long jA2 = b3.a.a(j70.c.hyperion_slate_900, composer3, 0);
            k3.l lVarB2 = k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF2 = u3.w.f(i6);
            aVar5 = k3.d0.b;
            composer4 = composer3;
            af.g(title2, semanticsDescription2, jA2, (i3) null, jF2, (k3.y) null, aVar5.c(), lVarB2, 0L, (r3.k) null, r3.j.h(iF2), u3.w.f(24), iB2, false, 1, 0, (Function1) null, (z2) null, composer4, 1597440, 25008, 238376);
            f6 = 4;
            j3.a(g3.r(modifier6, u3.h.h(f6)), composer4, i8);
            Modifier modifierH4 = g3.h(modifier6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarB6 = b3.b(iVar2.j(), aVar.l(), composer4, 0);
            iHashCode6 = Long.hashCode(k1.g.b(composer4, 0));
            k1.c0 c0VarI14 = composer4.i();
            Modifier modifierE14 = androidx.compose.ui.c.e(composer4, modifierH4);
            function0A6 = aVar2.a();
            if (composer4.E() == null) {
                k1.g.d();
            }
            composer4.n();
            if (composer4.C()) {
                composer4.V(function0A6);
            } else {
                composer4.j();
            }
            composerA6 = q3.a(composer4);
            q3.b(composerA6, d0VarB6, aVar2.e());
            q3.b(composerA6, c0VarI14, aVar2.g());
            function2B6 = aVar2.b();
            if (composerA6.C()) {
                composerA6.I(Integer.valueOf(iHashCode6));
                composerA6.e(Integer.valueOf(iHashCode6), function2B6);
            } else {
                composerA6.I(Integer.valueOf(iHashCode6));
                composerA6.e(Integer.valueOf(iHashCode6), function2B6);
            }
            q3.b(composerA6, modifierE14, aVar2.f());
            accessibility2 = discountItemDisplayModel.getAccessibility();
            if (accessibility2 != null) {
                cardNumberContentDescription = accessibility2.getCardNumberContentDescription();
            } else {
                cardNumberContentDescription = null;
            }
            af.g(discountItemDisplayModel.getSubtitle(), ViewKt.setSemanticsDescription(modifier6, cardNumberContentDescription), b3.a.a(j70.c.hyperion_cool_gray_700, composer4, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), aVar3.b(), false, 1, 0, (Function1) null, (z2) null, composer4, 1597440, 25008, 238376);
            composer2 = composer4;
            if (discountItemDisplayModel.getTagLabel() == null) {
                composer2.v(1068896168);
            } else {
                composer2.v(1068896169);
                j3.a(g3.r(modifier6, u3.h.h(f6)), composer2, i8);
                Modifier modifierP4 = o2.p(androidx.compose.foundation.m.h(modifier6, u3.h.h(f5), b3.a.a(R.color.hyperion_blue_600, composer2, 0), n0.h.d(u3.h.h(f6))), u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                accessibility3 = discountItemDisplayModel.getAccessibility();
                if (accessibility3 != null) {
                    cardTagContentDescription = accessibility3.getCardTagContentDescription();
                } else {
                    cardTagContentDescription = null;
                }
                af.g(discountItemDisplayModel.getTagLabel(), ViewKt.setSemanticsDescription(modifierP4, cardTagContentDescription), b3.a.a(R.color.hyperion_blue_600, composer2, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), aVar3.b(), false, 1, 0, (Function1) null, (z2) null, composer2, 1597440, 25008, 238376);
                composer2 = composer2;
                Unit unit3 = Unit.INSTANCE;
            }
            composer2.t();
            composer2.l();
            composer2.l();
            composer2.l();
            removeLabel = discountItemDisplayModel.getRemoveLabel();
            if (removeLabel == null) {
                composer2.v(241419768);
                composer2.t();
                z3 = true;
            } else {
                composer2.v(241419769);
                j3.a(g3.r(modifier6, u3.h.h(8)), composer2, i8);
                if ((i5 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zR = composer2.R(discountItemDisplayModel) | z2;
                objO = composer2.O();
                if (zR) {
                    function6 = function5;
                    objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c
                        public final Object invoke() {
                            return DiscountCardKt.DiscountCard$lambda$0$0$0$1$0$0(function6, discountItemDisplayModel);
                        }
                    };
                    composer2.I(objO);
                } else {
                    function6 = function5;
                    objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c
                        public final Object invoke() {
                            return DiscountCardKt.DiscountCard$lambda$0$0$0$1$0$0(function6, discountItemDisplayModel);
                        }
                    };
                    composer2.I(objO);
                }
                Modifier modifier10 = modifier6;
                Modifier modifierF2 = androidx.compose.foundation.z.f(modifier10, (e0.m) null, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null);
                accessibility4 = discountItemDisplayModel.getAccessibility();
                if (accessibility4 != null) {
                    removeLabelContentDescription = accessibility4.getRemoveLabelContentDescription();
                } else {
                    removeLabelContentDescription = null;
                }
                if (removeLabelContentDescription == null) {
                    removeLabelContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                z3 = true;
                function5 = function6;
                Composer composer6 = composer2;
                modifier6 = modifier10;
                af.g(removeLabel, ViewKt.setSemanticsDescription(modifierF2, removeLabelContentDescription), b3.a.a(j70.c.hyperion_blue_700, composer2, 0), (i3) null, u3.w.f(i7), (k3.y) null, aVar5.b(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(aVar4.f()), u3.w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer6, 1597440, 48, 258856);
                composer2 = composer6;
                Unit unit4 = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            j3.a(g3.i(modifier6, u3.h.h(f4)), composer2, i8);
            composer2.l();
            DashedSpacerKt.DashedSpacer(modifier6, composer2, i8);
            composer2.v(970093808);
            i9 = 0;
            while (r0.hasNext()) {
                int i13 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DiscountOfferDisplayModel discountOfferDisplayModel2 = (DiscountOfferDisplayModel) obj;
                if ((i5 & 896) == 256) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                objO2 = composer2.O();
                if (z4) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d
                        public final Object invoke(Object obj2) {
                            return DiscountCardKt.DiscountCard$lambda$0$1$0$0(function1, (String) obj2);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d
                        public final Object invoke(Object obj2) {
                            return DiscountCardKt.DiscountCard$lambda$0$1$0$0(function1, (String) obj2);
                        }
                    };
                    composer2.I(objO2);
                }
                DiscountOfferItemKt.DiscountOfferItem(discountOfferDisplayModel2, (Function1) objO2, composer2, 0);
                if (i9 < discountItemDisplayModel.getOfferDisplayList().size() - 1) {
                    composer2.v(1913473863);
                    DashedSpacerKt.DashedSpacer(o2.p(Modifier.a, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), composer2, i8);
                } else {
                    composer2.v(1904783385);
                }
                composer2.t();
                i9 = i13;
            }
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier9;
            function4 = function5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            function4 = function3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.e
                public final Object invoke(Object obj2, Object obj3) {
                    return DiscountCardKt.DiscountCard$lambda$1(modifier3, discountItemDisplayModel, function1, function4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountCard$lambda$0$0$0$1$0$0(Function1 function1, DiscountItemDisplayModel discountItemDisplayModel) {
        if (function1 != null) {
            function1.invoke(discountItemDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountCard$lambda$0$1$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountCard$lambda$1(Modifier modifier, DiscountItemDisplayModel discountItemDisplayModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        DiscountCard(modifier, discountItemDisplayModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
