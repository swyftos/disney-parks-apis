package com.disney.wdpro.sag.product_price.components;

import android.view.View;
import android.widget.Button;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import c1.h1;
import c1.oa;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.databinding.ToastProductDetailsCloseButtonViewBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import g3.u;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.q;
import u3.s;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a`\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022'\b\u0002\u0010\u000b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;", "model", "Lkotlin/Function0;", "", "onDismiss", "onAddToBag", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "view", "getCloseButtonView", "ProductPriceBottomDialog", "(Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "", "mmcCta", "mmcCtaIcon", "mmcDescription", "mmcIcon", "Lpp/h;", "ctaButtonType", "PriceCheckerAddToCartSection", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lpp/h;Ln1/m;II)V", "ProductPriceBottomDialogPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductPriceBottomDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductPriceBottomDialog.kt\ncom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,263:1\n113#2:264\n113#2:265\n113#2:266\n113#2:267\n113#2:268\n113#2:380\n113#2:381\n113#2:382\n113#2:469\n113#2:480\n113#2:487\n113#2:496\n113#2:501\n113#2:556\n113#2:557\n113#2:596\n113#2:603\n113#2:608\n113#2:609\n70#3:269\n67#3,9:270\n77#3:517\n80#4,6:279\n87#4,3:294\n90#4,2:303\n80#4,6:316\n87#4,3:331\n90#4,2:340\n80#4,6:353\n87#4,3:368\n90#4,2:377\n80#4,6:393\n87#4,3:408\n90#4,2:417\n80#4,6:436\n87#4,3:451\n90#4,2:460\n94#4:478\n94#4:490\n94#4:494\n94#4:499\n94#4:516\n80#4,6:529\n87#4,3:544\n90#4,2:553\n80#4,6:569\n87#4,3:584\n90#4,2:593\n94#4:606\n94#4:612\n391#5,9:285\n400#5:305\n391#5,9:322\n400#5:342\n391#5,9:359\n400#5:379\n391#5,9:399\n400#5:419\n391#5,9:442\n400#5:462\n401#5,2:476\n401#5,2:488\n401#5,2:492\n401#5,2:497\n401#5,2:514\n391#5,9:535\n400#5:555\n391#5,9:575\n400#5:595\n401#5,2:604\n401#5,2:610\n4360#6,6:297\n4360#6,6:334\n4360#6,6:371\n4360#6,6:411\n4360#6,6:454\n4360#6,6:547\n4360#6,6:587\n87#7:306\n84#7,9:307\n87#7:383\n84#7,9:384\n87#7:426\n84#7,9:427\n94#7:479\n94#7:491\n94#7:500\n87#7:518\n83#7,10:519\n94#7:613\n99#8:343\n96#8,9:344\n106#8:495\n99#8:558\n95#8,10:559\n106#8:607\n1282#9,6:420\n1282#9,6:463\n1282#9,6:470\n1282#9,6:481\n1282#9,6:502\n1282#9,6:508\n1282#9,6:597\n1282#9,6:614\n1282#9,6:620\n*S KotlinDebug\n*F\n+ 1 ProductPriceBottomDialog.kt\ncom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogKt\n*L\n67#1:264\n68#1:265\n69#1:266\n70#1:267\n73#1:268\n88#1:380\n89#1:381\n94#1:382\n115#1:469\n132#1:480\n144#1:487\n170#1:496\n174#1:501\n200#1:556\n202#1:557\n209#1:596\n219#1:603\n231#1:608\n233#1:609\n62#1:269\n62#1:270,9\n62#1:517\n62#1:279,6\n62#1:294,3\n62#1:303,2\n75#1:316,6\n75#1:331,3\n75#1:340,2\n80#1:353,6\n80#1:368,3\n80#1:377,2\n91#1:393,6\n91#1:408,3\n91#1:417,2\n101#1:436,6\n101#1:451,3\n101#1:460,2\n101#1:478\n91#1:490\n80#1:494\n75#1:499\n62#1:516\n197#1:529,6\n197#1:544,3\n197#1:553,2\n205#1:569,6\n205#1:584,3\n205#1:593,2\n205#1:606\n197#1:612\n62#1:285,9\n62#1:305\n75#1:322,9\n75#1:342\n80#1:359,9\n80#1:379\n91#1:399,9\n91#1:419\n101#1:442,9\n101#1:462\n101#1:476,2\n91#1:488,2\n80#1:492,2\n75#1:497,2\n62#1:514,2\n197#1:535,9\n197#1:555\n205#1:575,9\n205#1:595\n205#1:604,2\n197#1:610,2\n62#1:297,6\n75#1:334,6\n80#1:371,6\n91#1:411,6\n101#1:454,6\n197#1:547,6\n205#1:587,6\n75#1:306\n75#1:307,9\n91#1:383\n91#1:384,9\n101#1:426\n101#1:427,9\n101#1:479\n91#1:491\n75#1:500\n197#1:518\n197#1:519,10\n197#1:613\n80#1:343\n80#1:344,9\n80#1:495\n205#1:558\n205#1:559,10\n205#1:607\n102#1:420,6\n111#1:463,6\n116#1:470,6\n133#1:481,6\n175#1:502,6\n176#1:508,6\n210#1:597,6\n246#1:614,6\n258#1:620,6\n*E\n"})
public final class ProductPriceBottomDialogKt {
    /* JADX WARN: Code duplicated, block: B:104:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0406  */
    /* JADX WARN: Code duplicated, block: B:112:0x0422  */
    /* JADX WARN: Code duplicated, block: B:115:0x042e  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x0226  */
    /* JADX WARN: Code duplicated, block: B:96:0x0250  */
    public static final void PriceCheckerAddToCartSection(@NotNull final String str, @Nullable String str2, @Nullable final String str3, @Nullable final String str4, @NotNull final Function0<Unit> function0, @NotNull final pp.h hVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String str5;
        boolean z;
        m mVar2;
        final String str6;
        w3 w3VarC;
        String str7;
        androidx.compose.ui.e eVar;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        int i4;
        int i5;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        androidx.compose.ui.e eVar2;
        Object objN;
        int iN;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(str, "mmcCta");
        Intrinsics.checkNotNullParameter(function0, "onAddToBag");
        Intrinsics.checkNotNullParameter(hVar, "ctaButtonType");
        m mVarA3 = mVar.A(-671900352);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                str5 = str2;
                i3 |= mVarA3.changed(str5) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (mVarA3.changed(str3)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i3 |= i11;
            }
            if ((i & 3072) == 0) {
                if (mVarA3.changed(str4)) {
                    i10 = 2048;
                } else {
                    i10 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
                }
                i3 |= i10;
            }
            if ((i & 24576) == 0) {
                if (mVarA3.P(function0)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if (mVarA3.w(hVar.ordinal())) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i12 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (w.P()) {
                    w.Y(-671900352, i3, -1, "com.disney.wdpro.sag.product_price.components.PriceCheckerAddToCartSection (ProductPriceBottomDialog.kt:195)");
                }
                eVar = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                b2.e.a aVar = b2.e.a;
                d0 d0VarA = c0.a(mVarK, aVar.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVar);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                if (str4 == null || str3 != null) {
                    mVarA3.s(-241519330);
                    i4 = 14;
                    i5 = 0;
                    eVar = eVar;
                    h1.b(p2.r(eVar, 0.0f, x3.h.h(10), 0.0f, x3.h.h(14), 5, (Object) null), xp.a.o(), x3.h.h(1), 0.0f, mVarA3, 390, 8);
                    mVarA3 = mVarA3;
                    mVarA3.q();
                } else {
                    mVarA3.s(-249648584);
                    mVarA3.q();
                    i4 = 14;
                    i5 = 0;
                }
                d0 d0VarB = c3.b(jVar.j(), aVar.l(), mVarA3, i5);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, i5));
                i0 i0VarF2 = mVarA3.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVar);
                function0A2 = aVar2.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB, aVar2.e());
                z4.b(mVarA2, i0VarF2, aVar2.g());
                function2B2 = aVar2.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar2.f());
                g3 g3Var = g3.a;
                if (str4 != null) {
                    mVarA3.s(1412841411);
                    mVarA3.q();
                    eVar2 = eVar;
                    i6 = 10;
                } else {
                    mVarA3.s(1412841412);
                    androidx.compose.ui.e eVar3 = eVar;
                    androidx.compose.ui.e eVarR = p2.r(eVar3, 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null);
                    eVar2 = eVar3;
                    objN = mVarA3.N();
                    if (objN == m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.i
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.PriceCheckerAddToCartSection$lambda$0$0$0$0$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    androidx.compose.ui.e eVarC = u.c(eVarR, (Function1) objN);
                    iN = y.n(str4, PeptasiaIconsKt.DEFAULT_ICON);
                    if (iN >= 0 || iN > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iN);
                    }
                    m mVar3 = mVarA3;
                    i6 = 10;
                    oa.l(String.valueOf((char) iN), eVarC, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.a(), 0L, x3.w.i(20), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVar3, 0, 0, 65532);
                    mVarA3 = mVar3;
                    Unit unit = Unit.INSTANCE;
                    mVarA3.q();
                }
                if (str3 == null) {
                    mVarA3.s(1413242210);
                    mVarA3.q();
                    i7 = 48;
                    mVar2 = mVarA3;
                } else {
                    mVarA3.s(1413242211);
                    mVar2 = mVarA3;
                    i7 = 48;
                    oa.l(str3, p2.r(eVar2, x3.h.h(i6), x3.h.h(0), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.j(), xp.a.E(), x3.w.i(i4), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, ((i3 >> 6) & 14) | 48, 0, 65532);
                    Unit unit2 = Unit.INSTANCE;
                    mVar2.q();
                }
                mVar2.i();
                int i13 = i3 << 6;
                int i14 = (i13 & 896) | ((i3 << 3) & 458752) | ((i3 << 15) & 3670016) | (i13 & 29360128);
                String str8 = str7;
                pp.g.h(i3.v(i3.h(p2.r(eVar2, 0.0f, x3.h.h(16), 0.0f, 0.0f, 13, (Object) null), 0.0f, 1, (Object) null), 0.0f, x3.h.h(i7), x3.h.h(335), 0.0f, 9, (Object) null), (s2) null, str, 0L, false, function0, str8, hVar, (tp.a) null, (tp.a) null, mVar2, i14, 794);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                str6 = str8;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                str6 = str5;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.j
                    public final Object invoke(Object obj, Object obj2) {
                        return ProductPriceBottomDialogKt.PriceCheckerAddToCartSection$lambda$1(str, str6, str3, str4, function0, hVar, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str5 = str2;
        if ((i & 384) == 0) {
            if (mVarA3.changed(str3)) {
                i11 = 256;
            } else {
                i11 = 128;
            }
            i3 |= i11;
        }
        if ((i & 3072) == 0) {
            if (mVarA3.changed(str4)) {
                i10 = 2048;
            } else {
                i10 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
            }
            i3 |= i10;
        }
        if ((i & 24576) == 0) {
            if (mVarA3.P(function0)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        }
        if ((196608 & i) == 0) {
            if (mVarA3.w(hVar.ordinal())) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i3 |= i8;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i12 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (w.P()) {
                w.Y(-671900352, i3, -1, "com.disney.wdpro.sag.product_price.components.PriceCheckerAddToCartSection (ProductPriceBottomDialog.kt:195)");
            }
            eVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarA2 = c0.a(mVarK2, aVar3.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVar);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarA2, aVar4.e());
            z4.b(mVarA, i0VarF3, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE3, aVar4.f());
            g0 g0Var2 = g0.a;
            if (str4 == null) {
                mVarA3.s(-241519330);
                i4 = 14;
                i5 = 0;
                eVar = eVar;
                h1.b(p2.r(eVar, 0.0f, x3.h.h(10), 0.0f, x3.h.h(14), 5, (Object) null), xp.a.o(), x3.h.h(1), 0.0f, mVarA3, 390, 8);
                mVarA3 = mVarA3;
                mVarA3.q();
            } else {
                mVarA3.s(-241519330);
                i4 = 14;
                i5 = 0;
                eVar = eVar;
                h1.b(p2.r(eVar, 0.0f, x3.h.h(10), 0.0f, x3.h.h(14), 5, (Object) null), xp.a.o(), x3.h.h(1), 0.0f, mVarA3, 390, 8);
                mVarA3 = mVarA3;
                mVarA3.q();
            }
            d0 d0VarB2 = c3.b(jVar2.j(), aVar3.l(), mVarA3, i5);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, i5));
            i0 i0VarF4 = mVarA3.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVar);
            function0A2 = aVar4.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarB2, aVar4.e());
            z4.b(mVarA2, i0VarF4, aVar4.g());
            function2B2 = aVar4.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE4, aVar4.f());
            g3 g3Var2 = g3.a;
            if (str4 != null) {
                mVarA3.s(1412841412);
                androidx.compose.ui.e eVar4 = eVar;
                androidx.compose.ui.e eVarR2 = p2.r(eVar4, 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null);
                eVar2 = eVar4;
                objN = mVarA3.N();
                if (objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.i
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.PriceCheckerAddToCartSection$lambda$0$0$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarC2 = u.c(eVarR2, (Function1) objN);
                iN = y.n(str4, PeptasiaIconsKt.DEFAULT_ICON);
                if (iN >= 0) {
                }
                throw new IllegalArgumentException("Invalid Char code: " + iN);
            }
            mVarA3.s(1412841411);
            mVarA3.q();
            eVar2 = eVar;
            i6 = 10;
            if (str3 == null) {
                mVarA3.s(1413242210);
                mVarA3.q();
                i7 = 48;
                mVar2 = mVarA3;
            } else {
                mVarA3.s(1413242211);
                mVar2 = mVarA3;
                i7 = 48;
                oa.l(str3, p2.r(eVar2, x3.h.h(i6), x3.h.h(0), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.j(), xp.a.E(), x3.w.i(i4), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, ((i3 >> 6) & 14) | 48, 0, 65532);
                Unit unit3 = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            int i15 = i3 << 6;
            int i16 = (i15 & 896) | ((i3 << 3) & 458752) | ((i3 << 15) & 3670016) | (i15 & 29360128);
            String str9 = str7;
            pp.g.h(i3.v(i3.h(p2.r(eVar2, 0.0f, x3.h.h(16), 0.0f, 0.0f, 13, (Object) null), 0.0f, 1, (Object) null), 0.0f, x3.h.h(i7), x3.h.h(335), 0.0f, 9, (Object) null), (s2) null, str, 0L, false, function0, str9, hVar, (tp.a) null, (tp.a) null, mVar2, i16, 794);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            str6 = str9;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            str6 = str5;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.j
                public final Object invoke(Object obj, Object obj2) {
                    return ProductPriceBottomDialogKt.PriceCheckerAddToCartSection$lambda$1(str, str6, str3, str4, function0, hVar, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceCheckerAddToCartSection$lambda$0$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceCheckerAddToCartSection$lambda$1(String str, String str2, String str3, String str4, Function0 function0, pp.h hVar, int i, int i2, m mVar, int i3) {
        PriceCheckerAddToCartSection(str, str2, str3, str4, function0, hVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0327  */
    /* JADX WARN: Code duplicated, block: B:104:0x035c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0364  */
    /* JADX WARN: Code duplicated, block: B:109:0x0399  */
    /* JADX WARN: Code duplicated, block: B:112:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:118:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:121:0x043a  */
    /* JADX WARN: Code duplicated, block: B:124:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x0565  */
    /* JADX WARN: Code duplicated, block: B:129:0x056b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0609  */
    /* JADX WARN: Code duplicated, block: B:133:0x0616  */
    /* JADX WARN: Code duplicated, block: B:136:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:138:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:139:0x06be  */
    /* JADX WARN: Code duplicated, block: B:141:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x0717  */
    /* JADX WARN: Code duplicated, block: B:147:0x0726  */
    /* JADX WARN: Code duplicated, block: B:148:0x0729  */
    /* JADX WARN: Code duplicated, block: B:151:0x0730  */
    /* JADX WARN: Code duplicated, block: B:152:0x0733  */
    /* JADX WARN: Code duplicated, block: B:155:0x073b  */
    /* JADX WARN: Code duplicated, block: B:156:0x073e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0746  */
    /* JADX WARN: Code duplicated, block: B:163:0x0750  */
    /* JADX WARN: Code duplicated, block: B:166:0x076d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0774  */
    /* JADX WARN: Code duplicated, block: B:171:0x0781  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0103  */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:68:0x0177  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0205  */
    /* JADX WARN: Code duplicated, block: B:84:0x0209  */
    /* JADX WARN: Code duplicated, block: B:87:0x0228  */
    /* JADX WARN: Code duplicated, block: B:89:0x0236  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:99:0x0319  */
    public static final void ProductPriceBottomDialog(@NotNull final ProductPriceBottomDialogModel productPriceBottomDialogModel, @NotNull final Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable Function1<? super View, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function3;
        int i4;
        Function1<? super View, Unit> function4;
        int i5;
        boolean z;
        m mVar2;
        final Function0<Unit> function5;
        final Function1<? super View, Unit> function6;
        w3 w3VarC;
        Function0<Unit> function7;
        androidx.compose.ui.e.a aVar;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        m mVarA3;
        Function2 function2B3;
        Function1<? super View, Unit> function8;
        float f;
        int iHashCode4;
        Function0 function0A4;
        m mVarA4;
        Function2 function2B4;
        final String strB;
        boolean zChanged;
        Object objN;
        int iHashCode5;
        Function0 function0A5;
        m mVarA5;
        Function2 function2B5;
        Object objN2;
        m.a aVar2;
        Object objN3;
        final String strB2;
        float f2;
        boolean zChanged2;
        Object objN4;
        m mVar3;
        Object objN5;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objN6;
        final Function1<? super View, Unit> function9;
        Function0<Unit> function10;
        Intrinsics.checkNotNullParameter(productPriceBottomDialogModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        m mVarA6 = mVar.A(299395748);
        if ((i & 6) == 0) {
            i3 = (mVarA6.changed(productPriceBottomDialogModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA6.P(function0) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i3 |= mVarA6.P(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function2;
                    if (mVarA6.P(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA6.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (w.P()) {
                        w.Y(299395748, i3, -1, "com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialog (ProductPriceBottomDialog.kt:60)");
                    }
                    aVar = androidx.compose.ui.e.a;
                    float f3 = 8;
                    float f4 = 0;
                    androidx.compose.ui.e eVarO = p2.o(androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.i0.b.k(), o0.h.e(x3.h.h(f3), x3.h.h(f3), x3.h.h(f4), x3.h.h(f4))), x3.h.h(16), x3.h.h(20));
                    b2.e.a aVar3 = b2.e.a;
                    d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar3.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                    i0 i0VarF = mVarA6.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA6, eVarO);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A);
                    } else {
                        mVarA6.g();
                    }
                    mVarA = z4.a(mVarA6);
                    z4.b(mVarA, d0VarI, aVar4.e());
                    z4.b(mVarA, i0VarF, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar4.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    b2.e.b bVarG = aVar3.g();
                    androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    d0 d0VarA = c0.a(jVar.k(), bVarG, mVarA6, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                    i0 i0VarF2 = mVarA6.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA6, eVarH);
                    function0A2 = aVar4.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A2);
                    } else {
                        mVarA6.g();
                    }
                    mVarA2 = z4.a(mVarA6);
                    z4.b(mVarA2, d0VarA, aVar4.e());
                    z4.b(mVarA2, i0VarF2, aVar4.g());
                    function2B2 = aVar4.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar4.f());
                    g0 g0Var = g0.a;
                    androidx.compose.ui.e eVarH2 = i3.h(aVar, 0.0f, 1, (Object) null);
                    d0 d0VarB = c3.b(jVar.j(), aVar3.l(), mVarA6, 48);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                    i0 i0VarF3 = mVarA6.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA6, eVarH2);
                    function0A3 = aVar4.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A3);
                    } else {
                        mVarA6.g();
                    }
                    mVarA3 = z4.a(mVarA6);
                    z4.b(mVarA3, d0VarB, aVar4.e());
                    z4.b(mVarA3, i0VarF3, aVar4.g());
                    function2B3 = aVar4.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE3, aVar4.f());
                    g3 g3Var = g3.a;
                    function8 = function4;
                    d1.c(ib.u.a(productPriceBottomDialogModel.getProductImage(), (Function1) null, (Function1) null, (x2.h) null, 0, mVarA6, 0, 30), (String) null, p2.r(i3.r(aVar, x3.h.h(80)), 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA6, 432, 120);
                    f = 10;
                    float f5 = 4;
                    androidx.compose.ui.e eVarO2 = p2.o(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), x3.h.h(f), x3.h.h(f5));
                    d0 d0VarA2 = c0.a(jVar.k(), aVar3.k(), mVarA6, 0);
                    iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                    i0 i0VarF4 = mVarA6.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA6, eVarO2);
                    function0A4 = aVar4.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A4);
                    } else {
                        mVarA6.g();
                    }
                    mVarA4 = z4.a(mVarA6);
                    z4.b(mVarA4, d0VarA2, aVar4.e());
                    z4.b(mVarA4, i0VarF4, aVar4.g());
                    function2B4 = aVar4.b();
                    if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    }
                    z4.b(mVarA4, eVarE4, aVar4.f());
                    strB = e3.h.b(R.string.scanngo_price_checker_accessibility_item_name_sku, new Object[]{productPriceBottomDialogModel.getProductName(), ScanAndGoExtensionsKt.separateCharsBySpace(productPriceBottomDialogModel.getProductSku())}, mVarA6, 0);
                    zChanged = mVarA6.changed(strB);
                    objN = mVarA6.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN);
                    }
                    androidx.compose.ui.e eVarE5 = u.e(aVar, true, (Function1) objN);
                    d0 d0VarA3 = c0.a(jVar.k(), aVar3.k(), mVarA6, 0);
                    iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                    i0 i0VarF5 = mVarA6.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA6, eVarE5);
                    function0A5 = aVar4.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A5);
                    } else {
                        mVarA6.g();
                    }
                    mVarA5 = z4.a(mVarA6);
                    z4.b(mVarA5, d0VarA3, aVar4.e());
                    z4.b(mVarA5, i0VarF5, aVar4.g());
                    function2B5 = aVar4.b();
                    if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode5))) {
                        mVarA5.G(Integer.valueOf(iHashCode5));
                        mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                    }
                    z4.b(mVarA5, eVarE6, aVar4.f());
                    String productName = productPriceBottomDialogModel.getProductName();
                    j3.g3 g3VarC = j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                    objN2 = mVarA6.N();
                    aVar2 = m.a;
                    if (objN2 == aVar2.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.d
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$0$0((g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN2);
                    }
                    oa.l(productName, u.c(aVar, (Function1) objN2), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA6, 0, 0, 65532);
                    androidx.compose.ui.e eVarR = p2.r(aVar, 0.0f, x3.h.h(f5), 0.0f, 0.0f, 13, (Object) null);
                    objN3 = mVarA6.N();
                    if (objN3 == aVar2.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.e
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$1$0((g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN3);
                    }
                    oa.l(productPriceBottomDialogModel.getProductSku(), u.c(eVarR, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.o(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                    mVarA6.i();
                    String strB3 = e3.h.b(R.string.scanngo_price_format, new Object[]{Float.valueOf(productPriceBottomDialogModel.getProductPrice())}, mVarA6, 0);
                    strB2 = e3.h.b(R.string.scanngo_price_checker_accessibility_item_total, new Object[]{strB3}, mVarA6, 0);
                    f2 = 6;
                    androidx.compose.ui.e eVarR2 = p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
                    zChanged2 = mVarA6.changed(strB2);
                    objN4 = mVarA6.N();
                    if (zChanged2 || objN4 == aVar2.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN4);
                    }
                    oa.l(strB3, u.f(eVarR2, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                    mVar3 = mVarA6;
                    if (productPriceBottomDialogModel.getMmcDisclaimer() == null) {
                        mVar3.s(-1451596752);
                        mVar3.q();
                    } else {
                        mVar3.s(-1451596751);
                        oa.l(productPriceBottomDialogModel.getMmcDisclaimer(), p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(xp.a.q(), x3.w.i(12), (e0) null, (z) null, (a0) null, xp.c.e(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 48, 0, 65532);
                        mVar3 = mVar3;
                        Unit unit = Unit.INSTANCE;
                        mVar3.q();
                    }
                    mVar3.i();
                    mVar3.i();
                    if (function7 != null) {
                        mVar3.s(791302305);
                        if (productPriceBottomDialogModel.getCtaButtonType() == pp.h.Transactional) {
                            function10 = function0;
                        } else {
                            function10 = function7;
                        }
                        m mVar4 = mVar3;
                        PriceCheckerAddToCartSection(productPriceBottomDialogModel.getMmcCta(), productPriceBottomDialogModel.getMmcCtaIcon(), productPriceBottomDialogModel.getMmcDescription(), productPriceBottomDialogModel.getMmcIcon(), function10, productPriceBottomDialogModel.getCtaButtonType(), mVar4, 0, 0);
                        mVar3 = mVar4;
                        mVar3.q();
                    } else {
                        mVar3.s(302639409);
                        l3.a(i3.i((androidx.compose.ui.e) r37, x3.h.h(f)), mVar3, 6);
                        mVar3.q();
                    }
                    mVar3.i();
                    androidx.compose.ui.e eVarH3 = wVar.h(i3.r(aVar, x3.h.h(24)), aVar3.n());
                    objN5 = mVar3.N();
                    if (objN5 == aVar2.a()) {
                        objN5 = ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1.INSTANCE;
                        mVar3.G(objN5);
                    }
                    Function3 function11 = (KFunction) objN5;
                    if ((i3 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z6 = z3 | z2;
                    if ((i3 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z6 | z4;
                    objN6 = mVar3.N();
                    if (!z5 || objN6 == aVar2.a()) {
                        function9 = function8;
                        objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                            public final Object invoke(Object obj) {
                                return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                            }
                        };
                        mVar3.G(objN6);
                    } else {
                        function9 = function8;
                    }
                    androidx.compose.ui.viewinterop.k.l(function11, eVarH3, (Function1) objN6, mVar3, 6, 0);
                    mVar2 = mVar3;
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    function6 = function9;
                    function5 = function7;
                } else {
                    mVar2 = mVarA6;
                    mVar2.n();
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.h
                        public final Object invoke(Object obj, Object obj2) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$1(productPriceBottomDialogModel, function0, function5, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA6.e(z, i3 & 1)) {
                if (i6 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (w.P()) {
                    w.Y(299395748, i3, -1, "com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialog (ProductPriceBottomDialog.kt:60)");
                }
                aVar = androidx.compose.ui.e.a;
                float f6 = 8;
                float f7 = 0;
                androidx.compose.ui.e eVarO3 = p2.o(androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.i0.b.k(), o0.h.e(x3.h.h(f6), x3.h.h(f6), x3.h.h(f7), x3.h.h(f7))), x3.h.h(16), x3.h.h(20));
                b2.e.a aVar5 = b2.e.a;
                d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar5.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF6 = mVarA6.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA6, eVarO3);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A);
                } else {
                    mVarA6.g();
                }
                mVarA = z4.a(mVarA6);
                z4.b(mVarA, d0VarI2, aVar6.e());
                z4.b(mVarA, i0VarF6, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar6.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                b2.e.b bVarG2 = aVar5.g();
                androidx.compose.ui.e eVarH4 = i3.h(aVar, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                d0 d0VarA4 = c0.a(jVar2.k(), bVarG2, mVarA6, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF7 = mVarA6.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA6, eVarH4);
                function0A2 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A2);
                } else {
                    mVarA6.g();
                }
                mVarA2 = z4.a(mVarA6);
                z4.b(mVarA2, d0VarA4, aVar6.e());
                z4.b(mVarA2, i0VarF7, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE8, aVar6.f());
                g0 g0Var2 = g0.a;
                androidx.compose.ui.e eVarH5 = i3.h(aVar, 0.0f, 1, (Object) null);
                d0 d0VarB2 = c3.b(jVar2.j(), aVar5.l(), mVarA6, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF8 = mVarA6.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA6, eVarH5);
                function0A3 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A3);
                } else {
                    mVarA6.g();
                }
                mVarA3 = z4.a(mVarA6);
                z4.b(mVarA3, d0VarB2, aVar6.e());
                z4.b(mVarA3, i0VarF8, aVar6.g());
                function2B3 = aVar6.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE9, aVar6.f());
                g3 g3Var2 = g3.a;
                function8 = function4;
                d1.c(ib.u.a(productPriceBottomDialogModel.getProductImage(), (Function1) null, (Function1) null, (x2.h) null, 0, mVarA6, 0, 30), (String) null, p2.r(i3.r(aVar, x3.h.h(80)), 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA6, 432, 120);
                f = 10;
                float f8 = 4;
                androidx.compose.ui.e eVarO4 = p2.o(f3.d(g3Var2, aVar, 1.0f, false, 2, (Object) null), x3.h.h(f), x3.h.h(f8));
                d0 d0VarA5 = c0.a(jVar2.k(), aVar5.k(), mVarA6, 0);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF9 = mVarA6.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA6, eVarO4);
                function0A4 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A4);
                } else {
                    mVarA6.g();
                }
                mVarA4 = z4.a(mVarA6);
                z4.b(mVarA4, d0VarA5, aVar6.e());
                z4.b(mVarA4, i0VarF9, aVar6.g());
                function2B4 = aVar6.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE10, aVar6.f());
                strB = e3.h.b(R.string.scanngo_price_checker_accessibility_item_name_sku, new Object[]{productPriceBottomDialogModel.getProductName(), ScanAndGoExtensionsKt.separateCharsBySpace(productPriceBottomDialogModel.getProductSku())}, mVarA6, 0);
                zChanged = mVarA6.changed(strB);
                objN = mVarA6.N();
                if (zChanged) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                }
                androidx.compose.ui.e eVarE11 = u.e(aVar, true, (Function1) objN);
                d0 d0VarA6 = c0.a(jVar2.k(), aVar5.k(), mVarA6, 0);
                iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF10 = mVarA6.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA6, eVarE11);
                function0A5 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A5);
                } else {
                    mVarA6.g();
                }
                mVarA5 = z4.a(mVarA6);
                z4.b(mVarA5, d0VarA6, aVar6.e());
                z4.b(mVarA5, i0VarF10, aVar6.g());
                function2B5 = aVar6.b();
                if (mVarA5.z()) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                } else {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                z4.b(mVarA5, eVarE12, aVar6.f());
                String productName2 = productPriceBottomDialogModel.getProductName();
                j3.g3 g3VarC2 = j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                objN2 = mVarA6.N();
                aVar2 = m.a;
                if (objN2 == aVar2.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.d
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$0$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN2);
                }
                oa.l(productName2, u.c(aVar, (Function1) objN2), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC2, mVarA6, 0, 0, 65532);
                androidx.compose.ui.e eVarR3 = p2.r(aVar, 0.0f, x3.h.h(f8), 0.0f, 0.0f, 13, (Object) null);
                objN3 = mVarA6.N();
                if (objN3 == aVar2.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.e
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$1$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN3);
                }
                oa.l(productPriceBottomDialogModel.getProductSku(), u.c(eVarR3, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.o(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                mVarA6.i();
                String strB4 = e3.h.b(R.string.scanngo_price_format, new Object[]{Float.valueOf(productPriceBottomDialogModel.getProductPrice())}, mVarA6, 0);
                strB2 = e3.h.b(R.string.scanngo_price_checker_accessibility_item_total, new Object[]{strB4}, mVarA6, 0);
                f2 = 6;
                androidx.compose.ui.e eVarR4 = p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
                zChanged2 = mVarA6.changed(strB2);
                objN4 = mVarA6.N();
                if (zChanged2) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN4);
                }
                oa.l(strB4, u.f(eVarR4, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                mVar3 = mVarA6;
                if (productPriceBottomDialogModel.getMmcDisclaimer() == null) {
                    mVar3.s(-1451596752);
                    mVar3.q();
                } else {
                    mVar3.s(-1451596751);
                    oa.l(productPriceBottomDialogModel.getMmcDisclaimer(), p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(xp.a.q(), x3.w.i(12), (e0) null, (z) null, (a0) null, xp.c.e(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 48, 0, 65532);
                    mVar3 = mVar3;
                    Unit unit2 = Unit.INSTANCE;
                    mVar3.q();
                }
                mVar3.i();
                mVar3.i();
                if (function7 != null) {
                    mVar3.s(791302305);
                    if (productPriceBottomDialogModel.getCtaButtonType() == pp.h.Transactional) {
                        function10 = function0;
                    } else {
                        function10 = function7;
                    }
                    m mVar5 = mVar3;
                    PriceCheckerAddToCartSection(productPriceBottomDialogModel.getMmcCta(), productPriceBottomDialogModel.getMmcCtaIcon(), productPriceBottomDialogModel.getMmcDescription(), productPriceBottomDialogModel.getMmcIcon(), function10, productPriceBottomDialogModel.getCtaButtonType(), mVar5, 0, 0);
                    mVar3 = mVar5;
                    mVar3.q();
                } else {
                    mVar3.s(302639409);
                    l3.a(i3.i((androidx.compose.ui.e) r37, x3.h.h(f)), mVar3, 6);
                    mVar3.q();
                }
                mVar3.i();
                androidx.compose.ui.e eVarH6 = wVar2.h(i3.r(aVar, x3.h.h(24)), aVar5.n());
                objN5 = mVar3.N();
                if (objN5 == aVar2.a()) {
                    objN5 = ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1.INSTANCE;
                    mVar3.G(objN5);
                }
                Function3 function12 = (KFunction) objN5;
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = z3 | z2;
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z7 | z4;
                objN6 = mVar3.N();
                if (z5) {
                    function9 = function8;
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                        }
                    };
                    mVar3.G(objN6);
                } else {
                    function9 = function8;
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                        }
                    };
                    mVar3.G(objN6);
                }
                androidx.compose.ui.viewinterop.k.l(function12, eVarH6, (Function1) objN6, mVar3, 6, 0);
                mVar2 = mVar3;
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                function6 = function9;
                function5 = function7;
            } else {
                mVar2 = mVarA6;
                mVar2.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.h
                    public final Object invoke(Object obj, Object obj2) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$1(productPriceBottomDialogModel, function0, function5, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function2;
                if (mVarA6.P(function4)) {
                    i5 = 2048;
                } else {
                    i5 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA6.e(z, i3 & 1)) {
                if (i6 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (w.P()) {
                    w.Y(299395748, i3, -1, "com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialog (ProductPriceBottomDialog.kt:60)");
                }
                aVar = androidx.compose.ui.e.a;
                float f9 = 8;
                float f10 = 0;
                androidx.compose.ui.e eVarO5 = p2.o(androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.i0.b.k(), o0.h.e(x3.h.h(f9), x3.h.h(f9), x3.h.h(f10), x3.h.h(f10))), x3.h.h(16), x3.h.h(20));
                b2.e.a aVar7 = b2.e.a;
                d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar7.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF11 = mVarA6.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA6, eVarO5);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A);
                } else {
                    mVarA6.g();
                }
                mVarA = z4.a(mVarA6);
                z4.b(mVarA, d0VarI3, aVar8.e());
                z4.b(mVarA, i0VarF11, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE13, aVar8.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                b2.e.b bVarG3 = aVar7.g();
                androidx.compose.ui.e eVarH7 = i3.h(aVar, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                d0 d0VarA7 = c0.a(jVar3.k(), bVarG3, mVarA6, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF12 = mVarA6.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA6, eVarH7);
                function0A2 = aVar8.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A2);
                } else {
                    mVarA6.g();
                }
                mVarA2 = z4.a(mVarA6);
                z4.b(mVarA2, d0VarA7, aVar8.e());
                z4.b(mVarA2, i0VarF12, aVar8.g());
                function2B2 = aVar8.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE14, aVar8.f());
                g0 g0Var3 = g0.a;
                androidx.compose.ui.e eVarH8 = i3.h(aVar, 0.0f, 1, (Object) null);
                d0 d0VarB3 = c3.b(jVar3.j(), aVar7.l(), mVarA6, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF13 = mVarA6.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA6, eVarH8);
                function0A3 = aVar8.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A3);
                } else {
                    mVarA6.g();
                }
                mVarA3 = z4.a(mVarA6);
                z4.b(mVarA3, d0VarB3, aVar8.e());
                z4.b(mVarA3, i0VarF13, aVar8.g());
                function2B3 = aVar8.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE15, aVar8.f());
                g3 g3Var3 = g3.a;
                function8 = function4;
                d1.c(ib.u.a(productPriceBottomDialogModel.getProductImage(), (Function1) null, (Function1) null, (x2.h) null, 0, mVarA6, 0, 30), (String) null, p2.r(i3.r(aVar, x3.h.h(80)), 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA6, 432, 120);
                f = 10;
                float f11 = 4;
                androidx.compose.ui.e eVarO6 = p2.o(f3.d(g3Var3, aVar, 1.0f, false, 2, (Object) null), x3.h.h(f), x3.h.h(f11));
                d0 d0VarA8 = c0.a(jVar3.k(), aVar7.k(), mVarA6, 0);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF14 = mVarA6.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA6, eVarO6);
                function0A4 = aVar8.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A4);
                } else {
                    mVarA6.g();
                }
                mVarA4 = z4.a(mVarA6);
                z4.b(mVarA4, d0VarA8, aVar8.e());
                z4.b(mVarA4, i0VarF14, aVar8.g());
                function2B4 = aVar8.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE16, aVar8.f());
                strB = e3.h.b(R.string.scanngo_price_checker_accessibility_item_name_sku, new Object[]{productPriceBottomDialogModel.getProductName(), ScanAndGoExtensionsKt.separateCharsBySpace(productPriceBottomDialogModel.getProductSku())}, mVarA6, 0);
                zChanged = mVarA6.changed(strB);
                objN = mVarA6.N();
                if (zChanged) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                }
                androidx.compose.ui.e eVarE17 = u.e(aVar, true, (Function1) objN);
                d0 d0VarA9 = c0.a(jVar3.k(), aVar7.k(), mVarA6, 0);
                iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                i0 i0VarF15 = mVarA6.f();
                androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA6, eVarE17);
                function0A5 = aVar8.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A5);
                } else {
                    mVarA6.g();
                }
                mVarA5 = z4.a(mVarA6);
                z4.b(mVarA5, d0VarA9, aVar8.e());
                z4.b(mVarA5, i0VarF15, aVar8.g());
                function2B5 = aVar8.b();
                if (mVarA5.z()) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                } else {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                z4.b(mVarA5, eVarE18, aVar8.f());
                String productName3 = productPriceBottomDialogModel.getProductName();
                j3.g3 g3VarC3 = j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
                objN2 = mVarA6.N();
                aVar2 = m.a;
                if (objN2 == aVar2.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.d
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$0$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN2);
                }
                oa.l(productName3, u.c(aVar, (Function1) objN2), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC3, mVarA6, 0, 0, 65532);
                androidx.compose.ui.e eVarR5 = p2.r(aVar, 0.0f, x3.h.h(f11), 0.0f, 0.0f, 13, (Object) null);
                objN3 = mVarA6.N();
                if (objN3 == aVar2.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.e
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$1$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN3);
                }
                oa.l(productPriceBottomDialogModel.getProductSku(), u.c(eVarR5, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.o(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                mVarA6.i();
                String strB5 = e3.h.b(R.string.scanngo_price_format, new Object[]{Float.valueOf(productPriceBottomDialogModel.getProductPrice())}, mVarA6, 0);
                strB2 = e3.h.b(R.string.scanngo_price_checker_accessibility_item_total, new Object[]{strB5}, mVarA6, 0);
                f2 = 6;
                androidx.compose.ui.e eVarR6 = p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
                zChanged2 = mVarA6.changed(strB2);
                objN4 = mVarA6.N();
                if (zChanged2) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN4);
                }
                oa.l(strB5, u.f(eVarR6, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
                mVar3 = mVarA6;
                if (productPriceBottomDialogModel.getMmcDisclaimer() == null) {
                    mVar3.s(-1451596752);
                    mVar3.q();
                } else {
                    mVar3.s(-1451596751);
                    oa.l(productPriceBottomDialogModel.getMmcDisclaimer(), p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(xp.a.q(), x3.w.i(12), (e0) null, (z) null, (a0) null, xp.c.e(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 48, 0, 65532);
                    mVar3 = mVar3;
                    Unit unit3 = Unit.INSTANCE;
                    mVar3.q();
                }
                mVar3.i();
                mVar3.i();
                if (function7 != null) {
                    mVar3.s(791302305);
                    if (productPriceBottomDialogModel.getCtaButtonType() == pp.h.Transactional) {
                        function10 = function0;
                    } else {
                        function10 = function7;
                    }
                    m mVar6 = mVar3;
                    PriceCheckerAddToCartSection(productPriceBottomDialogModel.getMmcCta(), productPriceBottomDialogModel.getMmcCtaIcon(), productPriceBottomDialogModel.getMmcDescription(), productPriceBottomDialogModel.getMmcIcon(), function10, productPriceBottomDialogModel.getCtaButtonType(), mVar6, 0, 0);
                    mVar3 = mVar6;
                    mVar3.q();
                } else {
                    mVar3.s(302639409);
                    l3.a(i3.i((androidx.compose.ui.e) r37, x3.h.h(f)), mVar3, 6);
                    mVar3.q();
                }
                mVar3.i();
                androidx.compose.ui.e eVarH9 = wVar3.h(i3.r(aVar, x3.h.h(24)), aVar7.n());
                objN5 = mVar3.N();
                if (objN5 == aVar2.a()) {
                    objN5 = ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1.INSTANCE;
                    mVar3.G(objN5);
                }
                Function3 function13 = (KFunction) objN5;
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = z3 | z2;
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z8 | z4;
                objN6 = mVar3.N();
                if (z5) {
                    function9 = function8;
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                        }
                    };
                    mVar3.G(objN6);
                } else {
                    function9 = function8;
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                        public final Object invoke(Object obj) {
                            return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                        }
                    };
                    mVar3.G(objN6);
                }
                androidx.compose.ui.viewinterop.k.l(function13, eVarH9, (Function1) objN6, mVar3, 6, 0);
                mVar2 = mVar3;
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                function6 = function9;
                function5 = function7;
            } else {
                mVar2 = mVarA6;
                mVar2.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.h
                    public final Object invoke(Object obj, Object obj2) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$1(productPriceBottomDialogModel, function0, function5, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA6.e(z, i3 & 1)) {
            if (i6 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (w.P()) {
                w.Y(299395748, i3, -1, "com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialog (ProductPriceBottomDialog.kt:60)");
            }
            aVar = androidx.compose.ui.e.a;
            float f12 = 8;
            float f13 = 0;
            androidx.compose.ui.e eVarO7 = p2.o(androidx.compose.foundation.h.c(aVar, androidx.compose.ui.graphics.i0.b.k(), o0.h.e(x3.h.h(f12), x3.h.h(f12), x3.h.h(f13), x3.h.h(f13))), x3.h.h(16), x3.h.h(20));
            b2.e.a aVar9 = b2.e.a;
            d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar9.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF16 = mVarA6.f();
            androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA6, eVarO7);
            z2.g.a aVar10 = z2.g.k0;
            function0A = aVar10.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A);
            } else {
                mVarA6.g();
            }
            mVarA = z4.a(mVarA6);
            z4.b(mVarA, d0VarI4, aVar10.e());
            z4.b(mVarA, i0VarF16, aVar10.g());
            function2B = aVar10.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE19, aVar10.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
            b2.e.b bVarG4 = aVar9.g();
            androidx.compose.ui.e eVarH10 = i3.h(aVar, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            d0 d0VarA10 = c0.a(jVar4.k(), bVarG4, mVarA6, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF17 = mVarA6.f();
            androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA6, eVarH10);
            function0A2 = aVar10.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A2);
            } else {
                mVarA6.g();
            }
            mVarA2 = z4.a(mVarA6);
            z4.b(mVarA2, d0VarA10, aVar10.e());
            z4.b(mVarA2, i0VarF17, aVar10.g());
            function2B2 = aVar10.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE110, aVar10.f());
            g0 g0Var4 = g0.a;
            androidx.compose.ui.e eVarH11 = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB4 = c3.b(jVar4.j(), aVar9.l(), mVarA6, 48);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF18 = mVarA6.f();
            androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA6, eVarH11);
            function0A3 = aVar10.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A3);
            } else {
                mVarA6.g();
            }
            mVarA3 = z4.a(mVarA6);
            z4.b(mVarA3, d0VarB4, aVar10.e());
            z4.b(mVarA3, i0VarF18, aVar10.g());
            function2B3 = aVar10.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE111, aVar10.f());
            g3 g3Var4 = g3.a;
            function8 = function4;
            d1.c(ib.u.a(productPriceBottomDialogModel.getProductImage(), (Function1) null, (Function1) null, (x2.h) null, 0, mVarA6, 0, 30), (String) null, p2.r(i3.r(aVar, x3.h.h(80)), 0.0f, x3.h.h(5), 0.0f, 0.0f, 13, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA6, 432, 120);
            f = 10;
            float f14 = 4;
            androidx.compose.ui.e eVarO8 = p2.o(f3.d(g3Var4, aVar, 1.0f, false, 2, (Object) null), x3.h.h(f), x3.h.h(f14));
            d0 d0VarA11 = c0.a(jVar4.k(), aVar9.k(), mVarA6, 0);
            iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF19 = mVarA6.f();
            androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA6, eVarO8);
            function0A4 = aVar10.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A4);
            } else {
                mVarA6.g();
            }
            mVarA4 = z4.a(mVarA6);
            z4.b(mVarA4, d0VarA11, aVar10.e());
            z4.b(mVarA4, i0VarF19, aVar10.g());
            function2B4 = aVar10.b();
            if (mVarA4.z()) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            } else {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE112, aVar10.f());
            strB = e3.h.b(R.string.scanngo_price_checker_accessibility_item_name_sku, new Object[]{productPriceBottomDialogModel.getProductName(), ScanAndGoExtensionsKt.separateCharsBySpace(productPriceBottomDialogModel.getProductSku())}, mVarA6, 0);
            zChanged = mVarA6.changed(strB);
            objN = mVarA6.N();
            if (zChanged) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                    }
                };
                mVarA6.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.a
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$0$0(strB, (g3.g0) obj);
                    }
                };
                mVarA6.G(objN);
            }
            androidx.compose.ui.e eVarE113 = u.e(aVar, true, (Function1) objN);
            d0 d0VarA12 = c0.a(jVar4.k(), aVar9.k(), mVarA6, 0);
            iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
            i0 i0VarF110 = mVarA6.f();
            androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA6, eVarE113);
            function0A5 = aVar10.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A5);
            } else {
                mVarA6.g();
            }
            mVarA5 = z4.a(mVarA6);
            z4.b(mVarA5, d0VarA12, aVar10.e());
            z4.b(mVarA5, i0VarF110, aVar10.g());
            function2B5 = aVar10.b();
            if (mVarA5.z()) {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            } else {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            }
            z4.b(mVarA5, eVarE114, aVar10.f());
            String productName4 = productPriceBottomDialogModel.getProductName();
            j3.g3 g3VarC4 = j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null);
            objN2 = mVarA6.N();
            aVar2 = m.a;
            if (objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.d
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$0$0((g3.g0) obj);
                    }
                };
                mVarA6.G(objN2);
            }
            oa.l(productName4, u.c(aVar, (Function1) objN2), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC4, mVarA6, 0, 0, 65532);
            androidx.compose.ui.e eVarR7 = p2.r(aVar, 0.0f, x3.h.h(f14), 0.0f, 0.0f, 13, (Object) null);
            objN3 = mVarA6.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.e
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$1$1$0((g3.g0) obj);
                    }
                };
                mVarA6.G(objN3);
            }
            oa.l(productPriceBottomDialogModel.getProductSku(), u.c(eVarR7, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.o(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
            mVarA6.i();
            String strB6 = e3.h.b(R.string.scanngo_price_format, new Object[]{Float.valueOf(productPriceBottomDialogModel.getProductPrice())}, mVarA6, 0);
            strB2 = e3.h.b(R.string.scanngo_price_checker_accessibility_item_total, new Object[]{strB6}, mVarA6, 0);
            f2 = 6;
            androidx.compose.ui.e eVarR8 = p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            zChanged2 = mVarA6.changed(strB2);
            objN4 = mVarA6.N();
            if (zChanged2) {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                    }
                };
                mVarA6.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.f
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$0$0$0$2$0(strB2, (g3.g0) obj);
                    }
                };
                mVarA6.G(objN4);
            }
            oa.l(strB6, u.f(eVarR8, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.m(), xp.a.E(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA6, 0, 0, 65532);
            mVar3 = mVarA6;
            if (productPriceBottomDialogModel.getMmcDisclaimer() == null) {
                mVar3.s(-1451596752);
                mVar3.q();
            } else {
                mVar3.s(-1451596751);
                oa.l(productPriceBottomDialogModel.getMmcDisclaimer(), p2.r(aVar, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(xp.a.q(), x3.w.i(12), (e0) null, (z) null, (a0) null, xp.c.e(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 48, 0, 65532);
                mVar3 = mVar3;
                Unit unit4 = Unit.INSTANCE;
                mVar3.q();
            }
            mVar3.i();
            mVar3.i();
            if (function7 != null) {
                mVar3.s(791302305);
                if (productPriceBottomDialogModel.getCtaButtonType() == pp.h.Transactional) {
                    function10 = function0;
                } else {
                    function10 = function7;
                }
                m mVar7 = mVar3;
                PriceCheckerAddToCartSection(productPriceBottomDialogModel.getMmcCta(), productPriceBottomDialogModel.getMmcCtaIcon(), productPriceBottomDialogModel.getMmcDescription(), productPriceBottomDialogModel.getMmcIcon(), function10, productPriceBottomDialogModel.getCtaButtonType(), mVar7, 0, 0);
                mVar3 = mVar7;
                mVar3.q();
            } else {
                mVar3.s(302639409);
                l3.a(i3.i((androidx.compose.ui.e) r37, x3.h.h(f)), mVar3, 6);
                mVar3.q();
            }
            mVar3.i();
            androidx.compose.ui.e eVarH12 = wVar4.h(i3.r(aVar, x3.h.h(24)), aVar9.n());
            objN5 = mVar3.N();
            if (objN5 == aVar2.a()) {
                objN5 = ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1.INSTANCE;
                mVar3.G(objN5);
            }
            Function3 function14 = (KFunction) objN5;
            if ((i3 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z9 = z3 | z2;
            if ((i3 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z9 | z4;
            objN6 = mVar3.N();
            if (z5) {
                function9 = function8;
                objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                    }
                };
                mVar3.G(objN6);
            } else {
                function9 = function8;
                objN6 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.g
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$0$2$0(productPriceBottomDialogModel, function9, function0, (ToastProductDetailsCloseButtonViewBinding) obj);
                    }
                };
                mVar3.G(objN6);
            }
            androidx.compose.ui.viewinterop.k.l(function14, eVarH12, (Function1) objN6, mVar3, 6, 0);
            mVar2 = mVar3;
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            function6 = function9;
            function5 = function7;
        } else {
            mVar2 = mVarA6;
            mVar2.n();
            function5 = function3;
            function6 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.h
                public final Object invoke(Object obj, Object obj2) {
                    return ProductPriceBottomDialogKt.ProductPriceBottomDialog$lambda$1(productPriceBottomDialogModel, function0, function5, function6, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$0$0$0$0$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$0$0$0$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$0$0$0$0$1$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$0$0$0$0$2$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$0$2$0(ProductPriceBottomDialogModel productPriceBottomDialogModel, Function1 function1, final Function0 function0, ToastProductDetailsCloseButtonViewBinding toastProductDetailsCloseButtonViewBinding) {
        Intrinsics.checkNotNullParameter(toastProductDetailsCloseButtonViewBinding, "$this$AndroidViewBinding");
        Button button = toastProductDetailsCloseButtonViewBinding.buttonClose;
        int iN = y.n(productPriceBottomDialogModel.getMmcCloseIcon(), PeptasiaIconsKt.CLOSE_ICON);
        if (iN < 0 || iN > 65535) {
            throw new IllegalArgumentException("Invalid Char code: " + iN);
        }
        button.setText(String.valueOf((char) iN));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.product_price.components.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        if (function1 != null) {
            function1.invoke(button);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialog$lambda$1(ProductPriceBottomDialogModel productPriceBottomDialogModel, Function0 function0, Function0 function1, Function1 function2, int i, int i2, m mVar, int i3) {
        ProductPriceBottomDialog(productPriceBottomDialogModel, function0, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ProductPriceBottomDialogPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1384999125);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1384999125, i, -1, "com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialogPreview (ProductPriceBottomDialog.kt:243)");
            }
            ProductPriceBottomDialogModel productPriceBottomDialogModel = new ProductPriceBottomDialogModel("Product ABC", "https://picsum.photos/300", 19.9f, "4000003123123", "Want to check out on your phone? Mobile Checkout is available for this location!", "Add Item to Bag", null, PeptasiaIconsKt.MOBILE_CHECKOUT, null, PeptasiaIconsKt.CLOSE_ICON, pp.h.Primary, 320, null);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.product_price.components.l
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.product_price.components.b
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogKt.ProductPriceBottomDialogPreview$lambda$1$0((View) obj);
                    }
                };
                mVarA.G(objN2);
            }
            ProductPriceBottomDialog(productPriceBottomDialogModel, function0, null, (Function1) objN2, mVarA, 3120, 4);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.product_price.components.c
                public final Object invoke(Object obj, Object obj2) {
                    return ProductPriceBottomDialogKt.ProductPriceBottomDialogPreview$lambda$2(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialogPreview$lambda$1$0(View view) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductPriceBottomDialogPreview$lambda$2(int i, m mVar, int i2) {
        ProductPriceBottomDialogPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
