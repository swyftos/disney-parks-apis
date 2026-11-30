package com.disney.wdpro.sag.bag.components;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.z;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.h8;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import g3.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.v0;
import n1.w0;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00070\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;", "model", "Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemCopy;", "copy", "Lkotlin/Function1;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "", "onRemove", "", ServicesConstants.VALUE, "onQuantityChanged", "Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemAnalytics;", "analytics", "", "isAccessibilityEnabled", "MobileCheckoutSwipeableBagItem", "(Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemCopy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemAnalytics;ZLn1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "", "contentDescription", "Lkotlin/Function0;", "onClick", "AccessibilityRemoveButton", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCheckoutSwipeableBagItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCheckoutSwipeableBagItem.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,197:1\n607#2:198\n604#2,6:199\n1282#3,3:205\n1285#3,3:209\n1282#3,6:214\n1282#3,6:220\n1282#3,6:226\n1282#3,6:232\n1282#3,6:238\n1282#3,6:244\n1282#3,6:250\n1282#3,6:256\n1282#3,6:296\n1282#3,6:391\n1282#3,6:439\n605#4:208\n75#5:212\n123#6:213\n113#6:295\n113#6:343\n99#7,6:262\n106#7:347\n80#8,6:268\n87#8,3:283\n90#8,2:292\n80#8,6:312\n87#8,3:327\n90#8,2:336\n94#8:341\n94#8:346\n80#8,6:364\n87#8,3:379\n90#8,2:388\n94#8:399\n80#8,6:412\n87#8,3:427\n90#8,2:436\n94#8:447\n391#9,9:274\n400#9:294\n391#9,9:318\n400#9,3:338\n401#9,2:344\n391#9,9:370\n400#9:390\n401#9,2:397\n391#9,9:418\n400#9:438\n401#9,2:445\n4360#10,6:286\n4360#10,6:330\n4360#10,6:382\n4360#10,6:430\n70#11:302\n67#11,9:303\n77#11:342\n70#11:353\n66#11,10:354\n77#11:400\n70#11:401\n66#11,10:402\n77#11:448\n66#12,5:348\n*S KotlinDebug\n*F\n+ 1 MobileCheckoutSwipeableBagItem.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemKt\n*L\n70#1:198\n70#1:199,6\n70#1:205,3\n70#1:209,3\n74#1:214,6\n79#1:220,6\n80#1:226,6\n87#1:232,6\n138#1:238,6\n148#1:244,6\n154#1:250,6\n158#1:256,6\n187#1:296,6\n128#1:391,6\n117#1:439,6\n70#1:208\n73#1:212\n73#1:213\n186#1:295\n195#1:343\n179#1:262,6\n179#1:347\n179#1:268,6\n179#1:283,3\n179#1:292,2\n184#1:312,6\n184#1:327,3\n184#1:336,2\n184#1:341\n179#1:346\n95#1:364,6\n95#1:379,3\n95#1:388,2\n95#1:399\n113#1:412,6\n113#1:427,3\n113#1:436,2\n113#1:447\n179#1:274,9\n179#1:294\n184#1:318,9\n184#1:338,3\n179#1:344,2\n95#1:370,9\n95#1:390\n95#1:397,2\n113#1:418,9\n113#1:438\n113#1:445,2\n179#1:286,6\n184#1:330,6\n95#1:382,6\n113#1:430,6\n184#1:302\n184#1:303,9\n184#1:342\n95#1:353\n95#1:354,10\n95#1:400\n113#1:401\n113#1:402,10\n113#1:448\n89#1:348,5\n*E\n"})
public final class MobileCheckoutSwipeableBagItemKt {
    public static final void AccessibilityRemoveButton(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(str, "contentDescription");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(-154907299);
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
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-154907299, i3, -1, "com.disney.wdpro.sag.bag.components.AccessibilityRemoveButton (MobileCheckoutSwipeableBagItem.kt:177)");
            }
            b2.e.a aVar = b2.e.a;
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.f(), aVar.i(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar4);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = i3.r(aVar3, x3.h.h(55));
            boolean z = (i3 & 112) == 32;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.bag.components.p
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.AccessibilityRemoveButton$lambda$0$0$0(str, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarJ = z.j(g3.u.f(eVarR, false, (Function1) objN, 1, (Object) null), true, (String) null, (g3.j) null, (f0.m) null, function0, 14, (Object) null);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarJ);
            Function0 function0A2 = aVar2.a();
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
            z4.b(mVarA3, d0VarI, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            mVarA.i();
            l3.a(i3.w(aVar3, x3.h.h(22)), mVarA, 6);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.q
                public final Object invoke(Object obj, Object obj2) {
                    return MobileCheckoutSwipeableBagItemKt.AccessibilityRemoveButton$lambda$1(eVar3, str, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityRemoveButton$lambda$0$0$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityRemoveButton$lambda$1(androidx.compose.ui.e eVar, String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        AccessibilityRemoveButton(eVar, str, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0204  */
    /* JADX WARN: Code duplicated, block: B:102:0x0206  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209  */
    /* JADX WARN: Code duplicated, block: B:105:0x020b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:113:0x0235  */
    /* JADX WARN: Code duplicated, block: B:114:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:123:0x0258  */
    /* JADX WARN: Code duplicated, block: B:128:0x026a  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0297  */
    /* JADX WARN: Code duplicated, block: B:136:0x029c  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:77:0x0137  */
    /* JADX WARN: Code duplicated, block: B:80:0x0144  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:86:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x0175  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ea  */
    public static final void MobileCheckoutSwipeableBagItem(@NotNull final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, @NotNull final MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy, @NotNull final Function1<? super MobileCheckoutBagItemModel, Unit> function1, @NotNull final Function1<? super Integer, Unit> function2, @Nullable MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, final boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics2;
        boolean z2;
        boolean z3;
        final MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics3;
        w3 w3VarC;
        final MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics4;
        Object objN;
        n1.m.a aVar;
        final p0 p0Var;
        final h8 h8VarJ;
        boolean zP;
        Object objN2;
        final Function0 function0;
        Object objN3;
        final b2 b2Var;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        boolean z6;
        Object objN4;
        boolean zChanged;
        Object objN5;
        boolean z7;
        boolean zChanged2;
        Object objN6;
        final Function0 function3;
        boolean z8;
        boolean z9;
        boolean zP2;
        Object objN7;
        boolean z10;
        boolean zChanged3;
        Object objN8;
        boolean zChanged4;
        Object objN9;
        int i6;
        final MobileCheckoutBagItemModel mobileCheckoutBagItemModel2 = mobileCheckoutBagItemModel;
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel2, "model");
        Intrinsics.checkNotNullParameter(mobileCheckoutSwipeableBagItemCopy, "copy");
        Intrinsics.checkNotNullParameter(function1, "onRemove");
        Intrinsics.checkNotNullParameter(function2, "onQuantityChanged");
        n1.m mVarA = mVar.A(1293976429);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mobileCheckoutBagItemModel2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(mobileCheckoutSwipeableBagItemCopy) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                mobileCheckoutSwipeableBagItemAnalytics2 = mobileCheckoutSwipeableBagItemAnalytics;
                i3 |= mVarA.changed(mobileCheckoutSwipeableBagItemAnalytics2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                z2 = z;
                if (mVarA.t(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            } else {
                z2 = z;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i7 != 0) {
                    mobileCheckoutSwipeableBagItemAnalytics4 = null;
                } else {
                    mobileCheckoutSwipeableBagItemAnalytics4 = mobileCheckoutSwipeableBagItemAnalytics2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1293976429, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItem (MobileCheckoutSwipeableBagItem.kt:68)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                p0Var = (p0) objN;
                h8VarJ = vp.h.j((vp.j) null, (Function1) null, mVarA, 0, 3);
                final float fH = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.237f);
                zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                objN2 = mVarA.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.r
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$0$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                }
                function0 = (Function0) objN2;
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN3);
                }
                b2Var = (b2) objN3;
                boolean zChanged5 = mVarA.changed(function0);
                i4 = i3 & 896;
                if (i4 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z11 = zChanged5 | z4;
                i5 = i3 & 57344;
                if (i5 == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z11 | z5;
                objN4 = mVarA.N();
                if (z6 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.s
                        public final Object invoke(Object obj) {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$2$0(function0, function1, mobileCheckoutSwipeableBagItemAnalytics4, (MobileCheckoutBagItemModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                final Function1 function4 = (Function1) objN4;
                Unit unit = Unit.INSTANCE;
                zChanged = mVarA.changed(function0);
                objN5 = mVarA.N();
                if (zChanged || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.t
                        public final Object invoke(Object obj) {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$3$0(function0, (w0) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                z0.c(unit, (Function1) objN5, mVarA, 6);
                androidx.compose.animation.j jVarQ = androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null);
                final boolean z12 = z2;
                mobileCheckoutBagItemModel2 = mobileCheckoutBagItemModel;
                v1.b bVarE = v1.v.e(556501909, true, new Function3() { // from class: com.disney.wdpro.sag.bag.components.u
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4(fH, h8VarJ, z12, mobileCheckoutSwipeableBagItemCopy, function4, mobileCheckoutBagItemModel, function2, b2Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                mobileCheckoutSwipeableBagItemAnalytics2 = mobileCheckoutSwipeableBagItemAnalytics4;
                z7 = true;
                z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, jVarQ, (String) null, bVarE, mVarA, 199686, 22);
                mVarA = mVarA;
                if (((Boolean) b2Var.getValue()).booleanValue()) {
                    mVarA.s(1523108027);
                    zChanged2 = mVarA.changed(function0);
                    objN6 = mVarA.N();
                    if (zChanged2 || objN6 == aVar.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.v
                            public final Object invoke() {
                                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$5$0(function0, b2Var);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function3 = (Function0) objN6;
                    String dialogIconDismiss = mobileCheckoutSwipeableBagItemCopy.getDialogIconDismiss();
                    String dialogTitle = mobileCheckoutSwipeableBagItemCopy.getDialogTitle();
                    String dialogRemove = mobileCheckoutSwipeableBagItemCopy.getDialogRemove();
                    if (i5 == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i4 == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zP2 = z9 | z8 | mVarA.P(mobileCheckoutBagItemModel2) | mVarA.changed(function3);
                    objN7 = mVarA.N();
                    if (zP2 || objN7 == aVar.a()) {
                        objN7 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.w
                            public final Object invoke() {
                                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$0$0(mobileCheckoutSwipeableBagItemAnalytics2, function1, mobileCheckoutBagItemModel2, function3);
                            }
                        };
                        mVarA.G(objN7);
                    }
                    Function0 function5 = (Function0) objN7;
                    String dialogCancel = mobileCheckoutSwipeableBagItemCopy.getDialogCancel();
                    if (i5 == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChanged3 = z10 | mVarA.changed(function3);
                    objN8 = mVarA.N();
                    if (zChanged3 || objN8 == aVar.a()) {
                        objN8 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.x
                            public final Object invoke() {
                                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$1$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                            }
                        };
                        mVarA.G(objN8);
                    }
                    Function0 function6 = (Function0) objN8;
                    if (i5 != 16384) {
                        z7 = false;
                    }
                    zChanged4 = mVarA.changed(function3) | z7;
                    objN9 = mVarA.N();
                    if (zChanged4 || objN9 == aVar.a()) {
                        objN9 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.k
                            public final Object invoke() {
                                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$2$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                            }
                        };
                        mVarA.G(objN9);
                    }
                    qp.p.e(new qp.q(dialogIconDismiss, dialogTitle, dialogRemove, function5, dialogCancel, function6, (Function0) objN9, mobileCheckoutSwipeableBagItemCopy.getAccessibilityForDismissButton()), mVarA, qp.q.$stable);
                } else {
                    mVarA.s(1517724629);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
            }
            mobileCheckoutSwipeableBagItemAnalytics3 = mobileCheckoutSwipeableBagItemAnalytics2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.l
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$7(mobileCheckoutBagItemModel2, mobileCheckoutSwipeableBagItemCopy, function1, function2, mobileCheckoutSwipeableBagItemAnalytics3, z, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        mobileCheckoutSwipeableBagItemAnalytics2 = mobileCheckoutSwipeableBagItemAnalytics;
        if ((196608 & i) == 0) {
            z2 = z;
            if (mVarA.t(z2)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        } else {
            z2 = z;
        }
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i7 != 0) {
                mobileCheckoutSwipeableBagItemAnalytics4 = null;
            } else {
                mobileCheckoutSwipeableBagItemAnalytics4 = mobileCheckoutSwipeableBagItemAnalytics2;
            }
            if (n1.w.P()) {
                n1.w.Y(1293976429, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItem (MobileCheckoutSwipeableBagItem.kt:68)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            p0Var = (p0) objN;
            h8VarJ = vp.h.j((vp.j) null, (Function1) null, mVarA, 0, 3);
            final float fH2 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.237f);
            zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
            objN2 = mVarA.N();
            if (zP) {
                objN2 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.r
                    public final Object invoke() {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$0$0(p0Var, h8VarJ);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.r
                    public final Object invoke() {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$0$0(p0Var, h8VarJ);
                    }
                };
                mVarA.G(objN2);
            }
            function0 = (Function0) objN2;
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN3);
            }
            b2Var = (b2) objN3;
            boolean zChanged6 = mVarA.changed(function0);
            i4 = i3 & 896;
            if (i4 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z13 = zChanged6 | z4;
            i5 = i3 & 57344;
            if (i5 == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z13 | z5;
            objN4 = mVarA.N();
            if (z6) {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.s
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$2$0(function0, function1, mobileCheckoutSwipeableBagItemAnalytics4, (MobileCheckoutBagItemModel) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.s
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$2$0(function0, function1, mobileCheckoutSwipeableBagItemAnalytics4, (MobileCheckoutBagItemModel) obj);
                    }
                };
                mVarA.G(objN4);
            }
            final Function1 function7 = (Function1) objN4;
            Unit unit2 = Unit.INSTANCE;
            zChanged = mVarA.changed(function0);
            objN5 = mVarA.N();
            if (zChanged) {
                objN5 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.t
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$3$0(function0, (w0) obj);
                    }
                };
                mVarA.G(objN5);
            } else {
                objN5 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.t
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$3$0(function0, (w0) obj);
                    }
                };
                mVarA.G(objN5);
            }
            z0.c(unit2, (Function1) objN5, mVarA, 6);
            androidx.compose.animation.j jVarQ2 = androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null);
            final boolean z14 = z2;
            mobileCheckoutBagItemModel2 = mobileCheckoutBagItemModel;
            v1.b bVarE2 = v1.v.e(556501909, true, new Function3() { // from class: com.disney.wdpro.sag.bag.components.u
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4(fH2, h8VarJ, z14, mobileCheckoutSwipeableBagItemCopy, function7, mobileCheckoutBagItemModel, function2, b2Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            mobileCheckoutSwipeableBagItemAnalytics2 = mobileCheckoutSwipeableBagItemAnalytics4;
            z7 = true;
            z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, jVarQ2, (String) null, bVarE2, mVarA, 199686, 22);
            mVarA = mVarA;
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                mVarA.s(1523108027);
                zChanged2 = mVarA.changed(function0);
                objN6 = mVarA.N();
                if (zChanged2) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.v
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$5$0(function0, b2Var);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.v
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$5$0(function0, b2Var);
                        }
                    };
                    mVarA.G(objN6);
                }
                function3 = (Function0) objN6;
                String dialogIconDismiss2 = mobileCheckoutSwipeableBagItemCopy.getDialogIconDismiss();
                String dialogTitle2 = mobileCheckoutSwipeableBagItemCopy.getDialogTitle();
                String dialogRemove2 = mobileCheckoutSwipeableBagItemCopy.getDialogRemove();
                if (i5 == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i4 == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zP2 = z9 | z8 | mVarA.P(mobileCheckoutBagItemModel2) | mVarA.changed(function3);
                objN7 = mVarA.N();
                if (zP2) {
                    objN7 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.w
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$0$0(mobileCheckoutSwipeableBagItemAnalytics2, function1, mobileCheckoutBagItemModel2, function3);
                        }
                    };
                    mVarA.G(objN7);
                } else {
                    objN7 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.w
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$0$0(mobileCheckoutSwipeableBagItemAnalytics2, function1, mobileCheckoutBagItemModel2, function3);
                        }
                    };
                    mVarA.G(objN7);
                }
                Function0 function8 = (Function0) objN7;
                String dialogCancel2 = mobileCheckoutSwipeableBagItemCopy.getDialogCancel();
                if (i5 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChanged3 = z10 | mVarA.changed(function3);
                objN8 = mVarA.N();
                if (zChanged3) {
                    objN8 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.x
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$1$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                        }
                    };
                    mVarA.G(objN8);
                } else {
                    objN8 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.x
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$1$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                        }
                    };
                    mVarA.G(objN8);
                }
                Function0 function9 = (Function0) objN8;
                if (i5 != 16384) {
                    z7 = false;
                }
                zChanged4 = mVarA.changed(function3) | z7;
                objN9 = mVarA.N();
                if (zChanged4) {
                    objN9 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.k
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$2$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                        }
                    };
                    mVarA.G(objN9);
                } else {
                    objN9 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.k
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$6$2$0(mobileCheckoutSwipeableBagItemAnalytics2, function3);
                        }
                    };
                    mVarA.G(objN9);
                }
                qp.p.e(new qp.q(dialogIconDismiss2, dialogTitle2, dialogRemove2, function8, dialogCancel2, function9, (Function0) objN9, mobileCheckoutSwipeableBagItemCopy.getAccessibilityForDismissButton()), mVarA, qp.q.$stable);
            } else {
                mVarA.s(1517724629);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        mobileCheckoutSwipeableBagItemAnalytics3 = mobileCheckoutSwipeableBagItemAnalytics2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.l
                public final Object invoke(Object obj, Object obj2) {
                    return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$7(mobileCheckoutBagItemModel2, mobileCheckoutSwipeableBagItemCopy, function1, function2, mobileCheckoutSwipeableBagItemAnalytics3, z, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2 MobileCheckoutSwipeableBagItem$lambda$0$0(p0 p0Var, h8 h8Var) {
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new MobileCheckoutSwipeableBagItemKt$MobileCheckoutSwipeableBagItem$closeSwipeActions$1$1$1(h8Var, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$2$0(Function0 function0, Function1 function1, MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
        Function0<Unit> onClickSwipeableRemove;
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "modelBagItem");
        function0.invoke();
        function1.invoke(mobileCheckoutBagItemModel);
        if (mobileCheckoutSwipeableBagItemAnalytics != null && (onClickSwipeableRemove = mobileCheckoutSwipeableBagItemAnalytics.getOnClickSwipeableRemove()) != null) {
            onClickSwipeableRemove.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 MobileCheckoutSwipeableBagItem$lambda$3$0(Function0 function0, w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        function0.invoke();
        return new v0() { // from class: com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemKt$MobileCheckoutSwipeableBagItem$lambda$3$0$$inlined$onDispose$1
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$4(float f, final h8 h8Var, final boolean z, final MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy, final Function1 function1, final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, final Function1 function2, final b2 b2Var, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(556501909, i, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItem.<anonymous> (MobileCheckoutSwipeableBagItem.kt:94)");
        }
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        b2.e.a aVar2 = b2.e.a;
        d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
        z2.g.a aVar3 = z2.g.k0;
        Function0 function0A = aVar3.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A);
        } else {
            mVar.g();
        }
        n1.m mVarA = z4.a(mVar);
        z4.b(mVarA, d0VarI, aVar3.e());
        z4.b(mVarA, i0VarF, aVar3.g());
        Function2 function2B = aVar3.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar3.f());
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
        vp.h.f(f, SetsKt.setOf(vp.i.EndToStart), h8Var, v1.v.e(813157207, true, new Function2() { // from class: com.disney.wdpro.sag.bag.components.m
            public final Object invoke(Object obj, Object obj2) {
                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4$0$0(mobileCheckoutBagItemModel, mobileCheckoutSwipeableBagItemCopy, h8Var, function1, z, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), v1.v.e(99511414, true, new Function2() { // from class: com.disney.wdpro.sag.bag.components.n
            public final Object invoke(Object obj, Object obj2) {
                return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4$0$1(mobileCheckoutBagItemModel, function2, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), mVar, 27696, 0);
        if (z && h8Var.q() == vp.j.SwipedStart) {
            mVar.s(-1763851408);
            androidx.compose.ui.e eVarH = wVar.h(aVar, aVar2.f());
            String accessibilityForRemoveButton = mobileCheckoutSwipeableBagItemCopy.getAccessibilityForRemoveButton();
            boolean zChanged = mVar.changed(function1) | mVar.P(mobileCheckoutBagItemModel);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.bag.components.o
                    public final Object invoke() {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4$0$2$0(function1, mobileCheckoutBagItemModel);
                    }
                };
                mVar.G(objN);
            }
            AccessibilityRemoveButton(eVarH, accessibilityForRemoveButton, (Function0) objN, mVar, 0, 0);
        } else {
            mVar.s(-1768846221);
        }
        mVar.q();
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$4$0$0(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy, h8 h8Var, Function1 function1, boolean z, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(813157207, i, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItem.<anonymous>.<anonymous>.<anonymous> (MobileCheckoutSwipeableBagItem.kt:100)");
            }
            MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground(mobileCheckoutBagItemModel, new SwipeToRemoveCopy(R.drawable.mmc_trash_icon, mobileCheckoutSwipeableBagItemCopy.getItemRemove()), h8Var, function1, z, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$4$0$1(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, Function1 function1, final b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(99511414, i, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItem.<anonymous>.<anonymous>.<anonymous> (MobileCheckoutSwipeableBagItem.kt:112)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.bag.components.j
                    public final Object invoke(Object obj) {
                        return MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem$lambda$4$0$1$0$0$0(b2Var, (MobileCheckoutBagItemModel) obj);
                    }
                };
                mVar.G(objN);
            }
            MobileCheckoutBagItemKt.MobileCheckoutBagItem(mobileCheckoutBagItemModel, function1, (Function1) objN, mVar, 384, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$4$0$1$0$0$0(b2 b2Var, MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "it");
        b2Var.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$4$0$2$0(Function1 function1, MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
        function1.invoke(mobileCheckoutBagItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$5$0(Function0 function0, b2 b2Var) {
        function0.invoke();
        b2Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$6$0$0(MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, Function1 function1, MobileCheckoutBagItemModel mobileCheckoutBagItemModel, Function0 function0) {
        Function0<Unit> onRemoveDialogConfirm;
        if (mobileCheckoutSwipeableBagItemAnalytics != null && (onRemoveDialogConfirm = mobileCheckoutSwipeableBagItemAnalytics.getOnRemoveDialogConfirm()) != null) {
            onRemoveDialogConfirm.invoke();
        }
        function1.invoke(mobileCheckoutBagItemModel);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$6$1$0(MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, Function0 function0) {
        Function0<Unit> onRemoveDialogCancel;
        if (mobileCheckoutSwipeableBagItemAnalytics != null && (onRemoveDialogCancel = mobileCheckoutSwipeableBagItemAnalytics.getOnRemoveDialogCancel()) != null) {
            onRemoveDialogCancel.invoke();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$6$2$0(MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, Function0 function0) {
        Function0<Unit> onRemoveDialogDismiss;
        if (mobileCheckoutSwipeableBagItemAnalytics != null && (onRemoveDialogDismiss = mobileCheckoutSwipeableBagItemAnalytics.getOnRemoveDialogDismiss()) != null) {
            onRemoveDialogDismiss.invoke();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItem$lambda$7(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy, Function1 function1, Function1 function2, MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, boolean z, int i, int i2, n1.m mVar, int i3) {
        MobileCheckoutSwipeableBagItem(mobileCheckoutBagItemModel, mobileCheckoutSwipeableBagItemCopy, function1, function2, mobileCheckoutSwipeableBagItemAnalytics, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
