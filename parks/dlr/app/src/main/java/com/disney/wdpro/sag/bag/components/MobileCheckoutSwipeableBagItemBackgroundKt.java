package com.disney.wdpro.sag.bag.components;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c1.h1;
import c1.h8;
import c1.oa;
import c1.t3;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a^\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;", "model", "Lcom/disney/wdpro/sag/bag/components/SwipeToRemoveCopy;", "swipeToRemove", "Lc1/h8;", "Lvp/j;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/swipe/SwipeState;", "swipeState", "Lkotlin/Function1;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "", "onRemove", "", "isAccessibilityEnabled", "MobileCheckoutSwipeableBagItemBackground", "(Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;Lcom/disney/wdpro/sag/bag/components/SwipeToRemoveCopy;Lc1/h8;Lkotlin/jvm/functions/Function1;ZLn1/m;II)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCheckoutSwipeableBagItemBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCheckoutSwipeableBagItemBackground.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemBackgroundKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n+ 12 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,156:1\n1282#2,6:157\n1282#2,3:174\n1285#2,3:178\n1282#2,6:181\n1282#2,6:187\n1282#2,6:229\n1282#2,6:273\n113#3:163\n113#3:166\n113#3:272\n113#3:283\n75#4:164\n1#5:165\n607#6:167\n604#6,6:168\n605#7:177\n70#8:193\n68#8,8:194\n77#8:287\n80#9,6:202\n87#9,3:217\n90#9,2:226\n80#9,6:245\n87#9,3:260\n90#9,2:269\n94#9:281\n94#9:286\n391#10,9:208\n400#10:228\n391#10,9:251\n400#10:271\n401#10,2:279\n401#10,2:284\n4360#11,6:220\n4360#11,6:263\n87#12:235\n84#12,9:236\n94#12:282\n*S KotlinDebug\n*F\n+ 1 MobileCheckoutSwipeableBagItemBackground.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemBackgroundKt\n*L\n55#1:157,6\n83#1:174,3\n83#1:178,3\n85#1:181,6\n105#1:187,6\n119#1:229,6\n140#1:273,6\n61#1:163\n68#1:166\n137#1:272\n150#1:283\n68#1:164\n83#1:167\n83#1:168,6\n83#1:177\n111#1:193\n111#1:194,8\n111#1:287\n111#1:202,6\n111#1:217,3\n111#1:226,2\n124#1:245,6\n124#1:260,3\n124#1:269,2\n124#1:281\n111#1:286\n111#1:208,9\n111#1:228\n124#1:251,9\n124#1:271\n124#1:279,2\n111#1:284,2\n111#1:220,6\n124#1:263,6\n124#1:235\n124#1:236,9\n124#1:282\n*E\n"})
public final class MobileCheckoutSwipeableBagItemBackgroundKt {

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vp.j.values().length];
            try {
                iArr[vp.j.SwipedStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vp.j.Default.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:116:0x0341  */
    /* JADX WARN: Code duplicated, block: B:117:0x0343  */
    /* JADX WARN: Code duplicated, block: B:122:0x0350  */
    /* JADX WARN: Code duplicated, block: B:125:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:127:0x0401  */
    /* JADX WARN: Code duplicated, block: B:130:0x040b  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x020b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0217  */
    /* JADX WARN: Code duplicated, block: B:93:0x0219  */
    /* JADX WARN: Code duplicated, block: B:98:0x022b  */
    @SuppressLint({"CoroutineCreationDuringComposition"})
    public static final void MobileCheckoutSwipeableBagItemBackground(@NotNull final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, @NotNull final SwipeToRemoveCopy swipeToRemoveCopy, @NotNull final h8<vp.j> h8Var, @Nullable Function1<? super MobileCheckoutBagItemModel, Unit> function1, final boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super MobileCheckoutBagItemModel, Unit> function2;
        boolean z2;
        final Function1<? super MobileCheckoutBagItemModel, Unit> function3;
        w3 w3VarC;
        final Function1<? super MobileCheckoutBagItemModel, Unit> function4;
        float fFloatValue;
        float f;
        Object objN;
        n1.m.a aVar;
        Object objN2;
        int i4;
        a0.b bVar;
        int i5;
        boolean zP;
        Object objN3;
        Object obj;
        androidx.compose.ui.e eVarJ;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.ui.e eVar;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z3;
        Object objN4;
        boolean z4;
        boolean zP2;
        Object objN5;
        Object objN6;
        int i6;
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "model");
        Intrinsics.checkNotNullParameter(swipeToRemoveCopy, "swipeToRemove");
        Intrinsics.checkNotNullParameter(h8Var, "swipeState");
        n1.m mVarA3 = mVar.A(-346209492);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(mobileCheckoutBagItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(swipeToRemoveCopy) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA3.changed(h8Var) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function2 = function1;
                i3 |= mVarA3.P(function2) ? 2048 : ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
            }
            if ((i & 24576) == 0) {
                if (mVarA3.t(z)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA3.e(z2, i3 & 1)) {
                if (i7 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.f
                            public final Object invoke(Object obj2) {
                                return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$0$0((MobileCheckoutBagItemModel) obj2);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function4 = (Function1) objN6;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-346209492, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemBackground (MobileCheckoutSwipeableBagItemBackground.kt:56)");
                }
                long jA = e3.a.a(R.color.scanngo_bag_item_red_remove_background, mVarA3, 0);
                long jD = k0.d(4294441980L);
                float fH = x3.h.h(29);
                mVarA3.s(-1994824003);
                float fT1 = ((x3.d) mVarA3.l(g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
                mVarA3.q();
                fFloatValue = fT1 / 20;
                f = fT1 / 15;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                    mVarA3.G(objN);
                }
                p0 p0Var = (p0) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    i4 = 2;
                    objN2 = a0.c.b(fFloatValue, 0.0f, 2, (Object) null);
                    mVarA3.G(objN2);
                } else {
                    i4 = 2;
                }
                bVar = (a0.b) objN2;
                i5 = WhenMappings.$EnumSwitchMapping$0[((vp.j) h8Var.u()).ordinal()];
                if (i5 != 1) {
                    fFloatValue = -f;
                } else if (i5 != i4) {
                    fFloatValue = ((Number) bVar.n()).floatValue();
                }
                zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue);
                objN3 = mVarA3.N();
                if (!zP || objN3 == aVar.a()) {
                    obj = null;
                    objN3 = new MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1(bVar, fFloatValue, null);
                    mVarA3.G(objN3);
                } else {
                    obj = null;
                }
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, (Function2) objN3, 3, (Object) null);
                eVarJ = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.f(eVarJ, 0.0f, 1, obj), jA, (x1) null, 2, (Object) null);
                b2.e.a aVar2 = b2.e.a;
                d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.f(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarD);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                if (z) {
                    eVar = eVarJ;
                    mVarA3.s(1011112988);
                } else {
                    mVarA3.s(1015158736);
                    if ((i3 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zP2 = z4 | mVarA3.P(mobileCheckoutBagItemModel);
                    objN5 = mVarA3.N();
                    if (zP2 || objN5 == aVar.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.g
                            public final Object invoke() {
                                return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$0$0(function4, mobileCheckoutBagItemModel);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    eVar = eVarJ;
                    eVarJ = z.j(eVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
                }
                mVarA3.q();
                androidx.compose.ui.e eVar2 = eVar;
                androidx.compose.ui.e eVarThen = w0.e(eVar2, 0.0f, 0.0f, 0.0f, ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524279, (Object) null).then(eVarJ);
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), aVar2.g(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF2 = mVarA3.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarThen);
                function0A2 = aVar3.a();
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
                z4.b(mVarA2, d0VarA, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                g0 g0Var = g0.a;
                androidx.compose.ui.e eVarR = i3.r(eVar2, fH);
                Function1<? super MobileCheckoutBagItemModel, Unit> function5 = function4;
                t3.c(e3.d.c(swipeToRemoveCopy.getRemoveIcon(), mVarA3, 0), (String) null, eVarR, jD, mVarA3, 3504, 0);
                l3.a(i3.i(eVar2, x3.h.h(12)), mVarA3, 6);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN4 = mVarA3.N();
                if (z3 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.h
                        public final Object invoke(Object obj2) {
                            return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$1$0$0(swipeToRemoveCopy, (g3.g0) obj2);
                        }
                    };
                    mVarA3.G(objN4);
                }
                oa.l(swipeToRemoveCopy.getRemoveText(), g3.u.f(eVar2, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(xp.b.k(), jD, 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA3, 0, 0, 65532);
                mVarA3 = mVarA3;
                mVarA3.i();
                h1.b(wVar.h(i3.h(i3.i(eVar2, x3.h.h(8)), 0.0f, 1, (Object) null), aVar2.b()), e3.a.a(R.color.scanngo_bag_item_divider, mVarA3, 0), 0.0f, 0.0f, mVarA3, 0, 12);
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function5;
            } else {
                mVarA3.n();
                function3 = function2;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.i
                    public final Object invoke(Object obj2, Object obj3) {
                        return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$5(mobileCheckoutBagItemModel, swipeToRemoveCopy, h8Var, function3, z, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function1;
        if ((i & 24576) == 0) {
            if (mVarA3.t(z)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA3.e(z2, i3 & 1)) {
            if (i7 != 0) {
                objN6 = mVarA3.N();
                if (objN6 == n1.m.a.a()) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.f
                        public final Object invoke(Object obj2) {
                            return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$0$0((MobileCheckoutBagItemModel) obj2);
                        }
                    };
                    mVarA3.G(objN6);
                }
                function4 = (Function1) objN6;
            } else {
                function4 = function2;
            }
            if (n1.w.P()) {
                n1.w.Y(-346209492, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemBackground (MobileCheckoutSwipeableBagItemBackground.kt:56)");
            }
            long jA2 = e3.a.a(R.color.scanngo_bag_item_red_remove_background, mVarA3, 0);
            long jD2 = k0.d(4294441980L);
            float fH2 = x3.h.h(29);
            mVarA3.s(-1994824003);
            float fT2 = ((x3.d) mVarA3.l(g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
            mVarA3.q();
            fFloatValue = fT2 / 20;
            f = fT2 / 15;
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                mVarA3.G(objN);
            }
            p0 p0Var2 = (p0) objN;
            objN2 = mVarA3.N();
            if (objN2 == aVar.a()) {
                i4 = 2;
                objN2 = a0.c.b(fFloatValue, 0.0f, 2, (Object) null);
                mVarA3.G(objN2);
            } else {
                i4 = 2;
            }
            bVar = (a0.b) objN2;
            i5 = WhenMappings.$EnumSwitchMapping$0[((vp.j) h8Var.u()).ordinal()];
            if (i5 != 1) {
                fFloatValue = -f;
            } else if (i5 != i4) {
                fFloatValue = ((Number) bVar.n()).floatValue();
            }
            zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue);
            objN3 = mVarA3.N();
            if (zP) {
                obj = null;
                objN3 = new MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1(bVar, fFloatValue, null);
                mVarA3.G(objN3);
            } else {
                obj = null;
                objN3 = new MobileCheckoutSwipeableBagItemBackgroundKt$MobileCheckoutSwipeableBagItemBackground$2$1(bVar, fFloatValue, null);
                mVarA3.G(objN3);
            }
            kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (r0) null, (Function2) objN3, 3, (Object) null);
            eVarJ = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(i3.f(eVarJ, 0.0f, 1, obj), jA2, (x1) null, 2, (Object) null);
            b2.e.a aVar4 = b2.e.a;
            d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar4.f(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarD2);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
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
            z4.b(mVarA, d0VarI2, aVar5.e());
            z4.b(mVarA, i0VarF3, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE3, aVar5.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            if (z) {
                mVarA3.s(1015158736);
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zP2 = z4 | mVarA3.P(mobileCheckoutBagItemModel);
                objN5 = mVarA3.N();
                if (zP2) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.g
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$0$0(function4, mobileCheckoutBagItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: com.disney.wdpro.sag.bag.components.g
                        public final Object invoke() {
                            return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$0$0(function4, mobileCheckoutBagItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                }
                eVar = eVarJ;
                eVarJ = z.j(eVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
            } else {
                eVar = eVarJ;
                mVarA3.s(1011112988);
            }
            mVarA3.q();
            androidx.compose.ui.e eVar3 = eVar;
            androidx.compose.ui.e eVarThen2 = w0.e(eVar3, 0.0f, 0.0f, 0.0f, ((Number) bVar.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524279, (Object) null).then(eVarJ);
            d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), aVar4.g(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF4 = mVarA3.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarThen2);
            function0A2 = aVar5.a();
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
            z4.b(mVarA2, d0VarA2, aVar5.e());
            z4.b(mVarA2, i0VarF4, aVar5.g());
            function2B2 = aVar5.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE4, aVar5.f());
            g0 g0Var2 = g0.a;
            androidx.compose.ui.e eVarR2 = i3.r(eVar3, fH2);
            Function1<? super MobileCheckoutBagItemModel, Unit> function6 = function4;
            t3.c(e3.d.c(swipeToRemoveCopy.getRemoveIcon(), mVarA3, 0), (String) null, eVarR2, jD2, mVarA3, 3504, 0);
            l3.a(i3.i(eVar3, x3.h.h(12)), mVarA3, 6);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN4 = mVarA3.N();
            if (z3) {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.h
                    public final Object invoke(Object obj2) {
                        return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$1$0$0(swipeToRemoveCopy, (g3.g0) obj2);
                    }
                };
                mVarA3.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.h
                    public final Object invoke(Object obj2) {
                        return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$4$1$0$0(swipeToRemoveCopy, (g3.g0) obj2);
                    }
                };
                mVarA3.G(objN4);
            }
            oa.l(swipeToRemoveCopy.getRemoveText(), g3.u.f(eVar3, false, (Function1) objN4, 1, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(xp.b.k(), jD2, 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVarA3, 0, 0, 65532);
            mVarA3 = mVarA3;
            mVarA3.i();
            h1.b(wVar2.h(i3.h(i3.i(eVar3, x3.h.h(8)), 0.0f, 1, (Object) null), aVar4.b()), e3.a.a(R.color.scanngo_bag_item_divider, mVarA3, 0), 0.0f, 0.0f, mVarA3, 0, 12);
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function3 = function6;
        } else {
            mVarA3.n();
            function3 = function2;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.i
                public final Object invoke(Object obj2, Object obj3) {
                    return MobileCheckoutSwipeableBagItemBackgroundKt.MobileCheckoutSwipeableBagItemBackground$lambda$5(mobileCheckoutBagItemModel, swipeToRemoveCopy, h8Var, function3, z, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItemBackground$lambda$0$0(MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItemBackground$lambda$4$0$0(Function1 function1, MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
        function1.invoke(mobileCheckoutBagItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItemBackground$lambda$4$1$0$0(SwipeToRemoveCopy swipeToRemoveCopy, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, swipeToRemoveCopy.getRemoveText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutSwipeableBagItemBackground$lambda$5(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, SwipeToRemoveCopy swipeToRemoveCopy, h8 h8Var, Function1 function1, boolean z, int i, int i2, n1.m mVar, int i3) {
        MobileCheckoutSwipeableBagItemBackground(mobileCheckoutBagItemModel, swipeToRemoveCopy, h8Var, function1, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
