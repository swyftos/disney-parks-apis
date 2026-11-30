package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import a0.o1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import c1.oa;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.OppCountDownTimer;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aG\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "model", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPrimaryButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSecondaryButton", "MobileOrderRecommendArrivalWindowFooter", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderRecommendArrivalWindowFooterPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRecommendArrivalWindowFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRecommendArrivalWindowFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,167:1\n1282#2,6:168\n1282#2,6:174\n1282#2,6:180\n1282#2,6:187\n1282#2,6:193\n1282#2,6:199\n1282#2,6:281\n1282#2,6:289\n1282#2,6:298\n1282#2,6:307\n75#3:186\n1#4:205\n113#5:206\n113#5:207\n113#5:245\n113#5:279\n113#5:280\n113#5:287\n113#5:288\n113#5:295\n113#5:296\n113#5:297\n113#5:304\n113#5:305\n113#5:306\n113#5:313\n70#6:208\n67#6,9:209\n77#6:321\n80#7,6:218\n87#7,3:233\n90#7,2:242\n80#7,6:252\n87#7,3:267\n90#7,2:276\n94#7:316\n94#7:320\n391#8,9:224\n400#8:244\n391#8,9:258\n400#8:278\n401#8,2:314\n401#8,2:318\n4360#9,6:236\n4360#9,6:270\n87#10,6:246\n94#10:317\n*S KotlinDebug\n*F\n+ 1 MobileOrderRecommendArrivalWindowFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowFooterKt\n*L\n49#1:168,6\n50#1:174,6\n53#1:180,6\n66#1:187,6\n164#1:193,6\n165#1:199,6\n109#1:281,6\n118#1:289,6\n130#1:298,6\n141#1:307,6\n61#1:186\n66#1:206\n93#1:207\n100#1:245\n105#1:279\n108#1:280\n114#1:287\n117#1:288\n123#1:295\n127#1:296\n128#1:297\n134#1:304\n138#1:305\n139#1:306\n145#1:313\n88#1:208\n88#1:209,9\n88#1:321\n88#1:218,6\n88#1:233,3\n88#1:242,2\n95#1:252,6\n95#1:267,3\n95#1:276,2\n95#1:316\n88#1:320\n88#1:224,9\n88#1:244\n95#1:258,9\n95#1:278\n95#1:314,2\n88#1:318,2\n88#1:236,6\n95#1:270,6\n95#1:246,6\n95#1:317\n*E\n"})
public final class MobileOrderRecommendArrivalWindowFooterKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0103  */
    /* JADX WARN: Code duplicated, block: B:63:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderRecommendArrivalWindowFooter(@NotNull final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, @Nullable Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, @Nullable Function1<? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        boolean z;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function5;
        final Function1<? super String, Unit> function6;
        w3 w3VarC;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function7;
        final Function1<? super String, Unit> function8;
        Object objN;
        n1.m.a aVar;
        final x3.d dVar;
        boolean zChanged;
        Object objN2;
        Object objN3;
        Object objN4;
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNewOfferModel, "model");
        n1.m mVarA = mVar.A(1476920963);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= mVarA.P(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.z
                                public final Object invoke(Object obj) {
                                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function7 = (Function1) objN4;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.a0
                                public final Object invoke(Object obj) {
                                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$1$0((String) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function8 = (Function1) objN3;
                    } else {
                        function8 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                        mVarA.G(objN);
                    }
                    final b2 b2Var = (b2) objN;
                    new OppCountDownTimer(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter.3
                        public void onTimerOver() {
                            b2Var.setValue(Boolean.TRUE);
                        }
                    }).start();
                    dVar = (x3.d) mVarA.l(g1.f());
                    boolean zBooleanValue = ((Boolean) b2Var.getValue()).booleanValue();
                    o1 o1VarJ = a0.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                    zChanged = mVarA.changed(dVar);
                    objN2 = mVarA.N();
                    if (zChanged || objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                            }
                        };
                        mVarA.G(objN2);
                    }
                    z.d.g(zBooleanValue, (androidx.compose.ui.e) null, androidx.compose.animation.f.C(o1VarJ, (Function1) objN2).c(androidx.compose.animation.f.m((a0.h0) null, b2.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((a0.h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, v1.v.e(1232242011, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 196608, 26);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function5 = function7;
                    function6 = function8;
                } else {
                    mVarA.n();
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$5(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function4 = function2;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.z
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function7 = (Function1) objN4;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.a0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$1$0((String) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function8 = (Function1) objN3;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                final b2<Boolean> b2Var2 = (b2) objN;
                new OppCountDownTimer(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter.3
                    public void onTimerOver() {
                        b2Var2.setValue(Boolean.TRUE);
                    }
                }).start();
                dVar = (x3.d) mVarA.l(g1.f());
                boolean zBooleanValue2 = ((Boolean) b2Var2.getValue()).booleanValue();
                o1 o1VarJ2 = a0.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                zChanged = mVarA.changed(dVar);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    mVarA.G(objN2);
                }
                z.d.g(zBooleanValue2, (androidx.compose.ui.e) null, androidx.compose.animation.f.C(o1VarJ2, (Function1) objN2).c(androidx.compose.animation.f.m((a0.h0) null, b2.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((a0.h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, v1.v.e(1232242011, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 196608, 26);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function5 = function7;
                function6 = function8;
            } else {
                mVarA.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$5(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function3 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function4 = function2;
                if (mVarA.P(function4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.z
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function7 = (Function1) objN4;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.a0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$1$0((String) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function8 = (Function1) objN3;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                final b2<Boolean> b2Var3 = (b2) objN;
                new OppCountDownTimer(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter.3
                    public void onTimerOver() {
                        b2Var3.setValue(Boolean.TRUE);
                    }
                }).start();
                dVar = (x3.d) mVarA.l(g1.f());
                boolean zBooleanValue3 = ((Boolean) b2Var3.getValue()).booleanValue();
                o1 o1VarJ3 = a0.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                zChanged = mVarA.changed(dVar);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    mVarA.G(objN2);
                }
                z.d.g(zBooleanValue3, (androidx.compose.ui.e) null, androidx.compose.animation.f.C(o1VarJ3, (Function1) objN2).c(androidx.compose.animation.f.m((a0.h0) null, b2.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((a0.h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, v1.v.e(1232242011, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 196608, 26);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function5 = function7;
                function6 = function8;
            } else {
                mVarA.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$5(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i6 != 0) {
                objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.z
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                function7 = (Function1) objN4;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                objN3 = mVarA.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.a0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$1$0((String) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                function8 = (Function1) objN3;
            } else {
                function8 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2<Boolean> b2Var4 = (b2) objN;
            new OppCountDownTimer(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter.3
                public void onTimerOver() {
                    b2Var4.setValue(Boolean.TRUE);
                }
            }).start();
            dVar = (x3.d) mVarA.l(g1.f());
            boolean zBooleanValue4 = ((Boolean) b2Var4.getValue()).booleanValue();
            o1 o1VarJ4 = a0.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
            zChanged = mVarA.changed(dVar);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b0
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$3$0(dVar, ((Integer) obj).intValue()));
                    }
                };
                mVarA.G(objN2);
            }
            z.d.g(zBooleanValue4, (androidx.compose.ui.e) null, androidx.compose.animation.f.C(o1VarJ4, (Function1) objN2).c(androidx.compose.animation.f.m((a0.h0) null, b2.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((a0.h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, v1.v.e(1232242011, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 196608, 26);
            if (n1.w.P()) {
                n1.w.X();
            }
            function5 = function7;
            function6 = function8;
        } else {
            mVarA.n();
            function5 = function3;
            function6 = function4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$5(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MobileOrderRecommendArrivalWindowFooter$lambda$3$0(x3.d dVar, int i) {
        return dVar.r1(x3.h.h(40));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$4(final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, final Function1 function1, final Function1 function2, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(1232242011, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter.<anonymous> (MobileOrderRecommendArrivalWindowFooter.kt:77)");
        }
        androidx.compose.ui.graphics.a0 a0VarI = androidx.compose.ui.graphics.a0.a.i(androidx.compose.ui.graphics.a0.b, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.b(1055714540)), androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.d(3386760669L)), androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.d(2295583699L)), androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.b(1706012591))}), 0.0f, 100.0f, 0, 8, (Object) null);
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        androidx.compose.ui.e eVarR = p2.r(androidx.compose.foundation.h.b(aVar, a0VarI, (x1) null, 0.0f, 6, (Object) null), 0.0f, x3.h.h(10), 0.0f, 0.0f, 13, (Object) null);
        b2.e.a aVar2 = b2.e.a;
        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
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
        float f = 30;
        androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(i3.h(aVar, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), o0.h.f(x3.h.h(f), x3.h.h(f), 0.0f, 0.0f, 12, (Object) null));
        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.e(), aVar2.g(), mVar, 54);
        int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF2 = mVar.f();
        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarC);
        Function0 function0A2 = aVar3.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A2);
        } else {
            mVar.g();
        }
        n1.m mVarA2 = z4.a(mVar);
        z4.b(mVarA2, d0VarA, aVar3.e());
        z4.b(mVarA2, i0VarF2, aVar3.g());
        Function2 function2B2 = aVar3.b();
        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
            mVarA2.G(Integer.valueOf(iHashCode2));
            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
        }
        z4.b(mVarA2, eVarE2, aVar3.f());
        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
        l3.a(i3.k(aVar, x3.h.h(32), 0.0f, 2, (Object) null), mVar, 6);
        androidx.compose.ui.e eVarP = p2.p(aVar, x3.h.h(24), 0.0f, 2, (Object) null);
        boolean zChanged = mVar.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objN = mVar.N();
        if (zChanged || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.t
                public final Object invoke(Object obj) {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                }
            };
            mVar.G(objN);
        }
        androidx.compose.ui.e eVarC2 = g3.u.c(eVarP, (Function1) objN);
        String footerTitle = mobileOrderRecommendArrivalWindowNewOfferModel.getFooterTitle();
        g3 g3VarC = g3.c(xp.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null);
        long jC = xp.a.C();
        u3.j.a aVar4 = u3.j.b;
        oa.l(footerTitle, eVarC2, jC, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVar, 0, 0, 65016);
        float f2 = 16;
        l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVar, 6);
        androidx.compose.ui.e eVarR2 = p2.r(aVar, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
        boolean zChanged2 = mVar.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objN2 = mVar.N();
        if (zChanged2 || objN2 == n1.m.a.a()) {
            objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.w
                public final Object invoke(Object obj) {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                }
            };
            mVar.G(objN2);
        }
        oa.l(mobileOrderRecommendArrivalWindowNewOfferModel.getNewOffer(), g3.u.c(eVarR2, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(xp.b.k(), xp.a.C(), x3.w.i(24), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar, 0, 0, 65020);
        l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVar, 6);
        float f3 = 44;
        androidx.compose.ui.e eVarR3 = p2.r(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(f3)), x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
        String primaryButtonText = mobileOrderRecommendArrivalWindowNewOfferModel.getPrimaryButtonText();
        boolean zChanged3 = mVar.changed(function1) | mVar.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objN3 = mVar.N();
        if (zChanged3 || objN3 == n1.m.a.a()) {
            objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.x
                public final Object invoke() {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$2$0(function1, mobileOrderRecommendArrivalWindowNewOfferModel);
                }
            };
            mVar.G(objN3);
        }
        pp.r.c(eVarR3, (s2) null, primaryButtonText, 0L, (Function0) objN3, false, false, (g3) null, mVar, 6, 234);
        l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVar, 6);
        androidx.compose.ui.e eVarR4 = p2.r(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(f3)), x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
        String secondaryButtonText = mobileOrderRecommendArrivalWindowNewOfferModel.getSecondaryButtonText();
        boolean zChanged4 = mVar.changed(function2);
        Object objN4 = mVar.N();
        if (zChanged4 || objN4 == n1.m.a.a()) {
            objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.y
                public final Object invoke() {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$3$0(function2);
                }
            };
            mVar.G(objN4);
        }
        pp.u.c(eVarR4, (s2) null, secondaryButtonText, 0L, (Function0) objN4, false, false, mVar, 6, 106);
        l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVar, 6);
        mVar.i();
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getFooterTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$1$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getNewOffer());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$2$0(Function1 function1, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        function1.invoke(mobileOrderRecommendArrivalWindowNewOfferModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$4$0$0$3$0(Function1 function1) {
        function1.invoke(FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooter$lambda$5(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowFooterPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(786646253);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(786646253, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooterPreview (MobileOrderRecommendArrivalWindowFooter.kt:152)");
            }
            MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = new MobileOrderRecommendArrivalWindowNewOfferModel("Oops!", "2:15 PM - 2:45 PM is no longer available", "2:40 PM - 3:10 PM", "We've held the next available time for you. Would you like to continue?", "Select this Time", "Choose a Different Time", 1000L);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.e0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooterPreview$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.u
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooterPreview$lambda$1$0((String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function1, (Function1) objN2, mVarA, 432, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.v
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooterPreview$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooterPreview$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooterPreview$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowFooterPreview$lambda$2(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowFooterPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
