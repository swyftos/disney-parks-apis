package sy;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import b1.y5;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import z.h0;
import z.n1;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aG\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lsy/z;", "model", "Lkotlin/Function1;", "", "onPrimaryButton", "", "onSecondaryButton", "j", "(Lsy/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRecommendArrivalWindowFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRecommendArrivalWindowFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,167:1\n1282#2,6:168\n1282#2,6:174\n1282#2,6:180\n1282#2,6:187\n1282#2,6:193\n1282#2,6:199\n1282#2,6:281\n1282#2,6:289\n1282#2,6:298\n1282#2,6:307\n75#3:186\n1#4:205\n113#5:206\n113#5:207\n113#5:245\n113#5:279\n113#5:280\n113#5:287\n113#5:288\n113#5:295\n113#5:296\n113#5:297\n113#5:304\n113#5:305\n113#5:306\n113#5:313\n70#6:208\n67#6,9:209\n77#6:321\n80#7,6:218\n87#7,3:233\n90#7,2:242\n80#7,6:252\n87#7,3:267\n90#7,2:276\n94#7:316\n94#7:320\n391#8,9:224\n400#8:244\n391#8,9:258\n400#8:278\n401#8,2:314\n401#8,2:318\n4360#9,6:236\n4360#9,6:270\n87#10,6:246\n94#10:317\n*S KotlinDebug\n*F\n+ 1 MobileOrderRecommendArrivalWindowFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowFooterKt\n*L\n49#1:168,6\n50#1:174,6\n53#1:180,6\n66#1:187,6\n164#1:193,6\n165#1:199,6\n109#1:281,6\n118#1:289,6\n130#1:298,6\n141#1:307,6\n61#1:186\n66#1:206\n93#1:207\n100#1:245\n105#1:279\n108#1:280\n114#1:287\n117#1:288\n123#1:295\n127#1:296\n128#1:297\n134#1:304\n138#1:305\n139#1:306\n145#1:313\n88#1:208\n88#1:209,9\n88#1:321\n88#1:218,6\n88#1:233,3\n88#1:242,2\n95#1:252,6\n95#1:267,3\n95#1:276,2\n95#1:316\n88#1:320\n88#1:224,9\n88#1:244\n95#1:258,9\n95#1:278\n95#1:314,2\n88#1:318,2\n88#1:236,6\n95#1:270,6\n95#1:246,6\n95#1:317\n*E\n"})
public final class r {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"sy/r$a", "Lv00/f$b;", "", "s0", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a implements v00.f.b {
        final /* synthetic */ o1<Boolean> $visible;

        a(o1<Boolean> o1Var) {
            this.$visible = o1Var;
        }

        @Override // v00.f.b
        public void s0() {
            this.$visible.setValue(Boolean.TRUE);
        }
    }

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
    public static final void j(final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        boolean z;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function5;
        final Function1<? super String, Unit> function6;
        d3 d3VarF;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function7;
        final Function1<? super String, Unit> function8;
        Object objO;
        Composer.a aVar;
        final u3.d dVar;
        boolean zChanged;
        Object objO2;
        Object objO3;
        Object objO4;
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNewOfferModel, "model");
        Composer composerD = composer.D(1476920963);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= composerD.R(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i6 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: sy.i
                                public final Object invoke(Object obj) {
                                    return r.k((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function7 = (Function1) objO4;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: sy.j
                                public final Object invoke(Object obj) {
                                    return r.l((String) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function8 = (Function1) objO3;
                    } else {
                        function8 = function4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                    }
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1 o1Var = (o1) objO;
                    new v00.f(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new a(o1Var)).start();
                    dVar = (u3.d) composerD.p(g1.f());
                    boolean zBooleanValue = ((Boolean) o1Var.getValue()).booleanValue();
                    n1 n1VarJ = z.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                    zChanged = composerD.changed(dVar);
                    objO2 = composerD.O();
                    if (zChanged || objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: sy.k
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                            }
                        };
                        composerD.I(objO2);
                    }
                    y.d.g(zBooleanValue, (Modifier) null, androidx.compose.animation.f.C(n1VarJ, (Function1) objO2).c(androidx.compose.animation.f.m((h0) null, y1.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, s1.v.e(1232242011, true, new Function3() { // from class: sy.l
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return r.n(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, 196608, 26);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function5 = function7;
                    function6 = function8;
                } else {
                    composerD.r();
                    function5 = function3;
                    function6 = function4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: sy.m
                        public final Object invoke(Object obj, Object obj2) {
                            return r.s(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: sy.i
                            public final Object invoke(Object obj) {
                                return r.k((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: sy.j
                            public final Object invoke(Object obj) {
                                return r.l((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function8 = (Function1) objO3;
                } else {
                    function8 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1 o1Var2 = (o1) objO;
                new v00.f(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new a(o1Var2)).start();
                dVar = (u3.d) composerD.p(g1.f());
                boolean zBooleanValue2 = ((Boolean) o1Var2.getValue()).booleanValue();
                n1 n1VarJ2 = z.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                zChanged = composerD.changed(dVar);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: sy.k
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: sy.k
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO2);
                }
                y.d.g(zBooleanValue2, (Modifier) null, androidx.compose.animation.f.C(n1VarJ2, (Function1) objO2).c(androidx.compose.animation.f.m((h0) null, y1.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, s1.v.e(1232242011, true, new Function3() { // from class: sy.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return r.n(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 196608, 26);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function7;
                function6 = function8;
            } else {
                composerD.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: sy.m
                    public final Object invoke(Object obj, Object obj2) {
                        return r.s(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.R(function4)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: sy.i
                            public final Object invoke(Object obj) {
                                return r.k((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: sy.j
                            public final Object invoke(Object obj) {
                                return r.l((String) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function8 = (Function1) objO3;
                } else {
                    function8 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1 o1Var3 = (o1) objO;
                new v00.f(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new a(o1Var3)).start();
                dVar = (u3.d) composerD.p(g1.f());
                boolean zBooleanValue3 = ((Boolean) o1Var3.getValue()).booleanValue();
                n1 n1VarJ3 = z.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
                zChanged = composerD.changed(dVar);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: sy.k
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: sy.k
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO2);
                }
                y.d.g(zBooleanValue3, (Modifier) null, androidx.compose.animation.f.C(n1VarJ3, (Function1) objO2).c(androidx.compose.animation.f.m((h0) null, y1.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, s1.v.e(1232242011, true, new Function3() { // from class: sy.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return r.n(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 196608, 26);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function7;
                function6 = function8;
            } else {
                composerD.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: sy.m
                    public final Object invoke(Object obj, Object obj2) {
                        return r.s(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z, i3 & 1)) {
            if (i6 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: sy.i
                        public final Object invoke(Object obj) {
                            return r.k((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                function7 = (Function1) objO4;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: sy.j
                        public final Object invoke(Object obj) {
                            return r.l((String) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                function8 = (Function1) objO3;
            } else {
                function8 = function4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1476920963, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter (MobileOrderRecommendArrivalWindowFooter.kt:50)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1 o1Var4 = (o1) objO;
            new v00.f(mobileOrderRecommendArrivalWindowNewOfferModel.getFooterDelayAnimation(), new a(o1Var4)).start();
            dVar = (u3.d) composerD.p(g1.f());
            boolean zBooleanValue4 = ((Boolean) o1Var4.getValue()).booleanValue();
            n1 n1VarJ4 = z.l.j(0.5f, 50.0f, (Object) null, 4, (Object) null);
            zChanged = composerD.changed(dVar);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function1() { // from class: sy.k
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: sy.k
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(r.m(dVar, ((Integer) obj).intValue()));
                    }
                };
                composerD.I(objO2);
            }
            y.d.g(zBooleanValue4, (Modifier) null, androidx.compose.animation.f.C(n1VarJ4, (Function1) objO2).c(androidx.compose.animation.f.m((h0) null, y1.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((h0) null, 0.3f, 1, (Object) null)), (androidx.compose.animation.j) null, (String) null, s1.v.e(1232242011, true, new Function3() { // from class: sy.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return r.n(mobileOrderRecommendArrivalWindowNewOfferModel, function7, function8, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 196608, 26);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function5 = function7;
            function6 = function8;
        } else {
            composerD.r();
            function5 = function3;
            function6 = function4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: sy.m
                public final Object invoke(Object obj, Object obj2) {
                    return r.s(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(u3.d dVar, int i) {
        return dVar.o1(u3.h.h(40));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, final Function1 function1, final Function1 function2, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1232242011, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowFooter.<anonymous> (MobileOrderRecommendArrivalWindowFooter.kt:77)");
        }
        a0 a0VarI = a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.l(k0.b(1055714540)), i0.l(k0.d(3386760669L)), i0.l(k0.d(2295583699L)), i0.l(k0.b(1706012591))}), 0.0f, 100.0f, 0, 8, (Object) null);
        Modifier.a aVar = Modifier.a;
        Modifier modifierR = o2.r(androidx.compose.foundation.h.b(aVar, a0VarI, (x1) null, 0.0f, 6, (Object) null), 0.0f, u3.h.h(10), 0.0f, 0.0f, 13, (Object) null);
        y1.e.a aVar2 = y1.e.a;
        u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
        int iHashCode = Long.hashCode(k1.g.b(composer, 0));
        c0 c0VarI = composer.i();
        Modifier modifierE = androidx.compose.ui.c.e(composer, modifierR);
        w2.g.a aVar3 = w2.g.y0;
        Function0 function0A = aVar3.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = q3.a(composer);
        q3.b(composerA, d0VarI, aVar3.e());
        q3.b(composerA, c0VarI, aVar3.g());
        Function2 function2B = aVar3.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        q3.b(composerA, modifierE, aVar3.f());
        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
        float f = 30;
        Modifier modifierC = androidx.compose.foundation.h.c(g3.h(aVar, 0.0f, 1, (Object) null), i0.b.j(), n0.h.f(u3.h.h(f), u3.h.h(f), 0.0f, 0.0f, 12, (Object) null));
        u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.e(), aVar2.g(), composer, 54);
        int iHashCode2 = Long.hashCode(k1.g.b(composer, 0));
        c0 c0VarI2 = composer.i();
        Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierC);
        Function0 function0A2 = aVar3.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A2);
        } else {
            composer.j();
        }
        Composer composerA2 = q3.a(composer);
        q3.b(composerA2, d0VarA, aVar3.e());
        q3.b(composerA2, c0VarI2, aVar3.g());
        Function2 function2B2 = aVar3.b();
        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
            composerA2.I(Integer.valueOf(iHashCode2));
            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
        }
        q3.b(composerA2, modifierE2, aVar3.f());
        f0 f0Var = f0.a;
        j3.a(g3.k(aVar, u3.h.h(32), 0.0f, 2, (Object) null), composer, 6);
        Modifier modifierP = o2.p(aVar, u3.h.h(24), 0.0f, 2, (Object) null);
        boolean zChanged = composer.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new Function1() { // from class: sy.n
                public final Object invoke(Object obj) {
                    return r.o(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                }
            };
            composer.I(objO);
        }
        Modifier modifierC2 = d3.u.c(modifierP, (Function1) objO);
        String footerTitle = mobileOrderRecommendArrivalWindowNewOfferModel.getFooterTitle();
        z2 z2VarC = z2.c(cv.b.i(), 0L, u3.w.f(16), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null);
        long jT = cv.a.t();
        r3.j.a aVar4 = r3.j.b;
        y5.l(footerTitle, modifierC2, jT, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, z2VarC, composer, 0, 0, 65016);
        float f2 = 16;
        j3.a(g3.k(aVar, u3.h.h(f2), 0.0f, 2, (Object) null), composer, 6);
        Modifier modifierR2 = o2.r(aVar, u3.h.h(f2), 0.0f, u3.h.h(f2), 0.0f, 10, (Object) null);
        boolean zChanged2 = composer.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objO2 = composer.O();
        if (zChanged2 || objO2 == Composer.a.a()) {
            objO2 = new Function1() { // from class: sy.o
                public final Object invoke(Object obj) {
                    return r.p(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                }
            };
            composer.I(objO2);
        }
        y5.l(mobileOrderRecommendArrivalWindowNewOfferModel.getNewOffer(), d3.u.c(modifierR2, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, z2.c(cv.b.d(), cv.a.t(), u3.w.f(24), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null), composer, 0, 0, 65020);
        j3.a(g3.k(aVar, u3.h.h(f2), 0.0f, 2, (Object) null), composer, 6);
        float f3 = 44;
        Modifier modifierR3 = o2.r(g3.i(g3.h(aVar, 0.0f, 1, (Object) null), u3.h.h(f3)), u3.h.h(f2), 0.0f, u3.h.h(f2), 0.0f, 10, (Object) null);
        String primaryButtonText = mobileOrderRecommendArrivalWindowNewOfferModel.getPrimaryButtonText();
        boolean zChanged3 = composer.changed(function1) | composer.changed(mobileOrderRecommendArrivalWindowNewOfferModel);
        Object objO3 = composer.O();
        if (zChanged3 || objO3 == Composer.a.a()) {
            objO3 = new Function0() { // from class: sy.p
                public final Object invoke() {
                    return r.q(function1, mobileOrderRecommendArrivalWindowNewOfferModel);
                }
            };
            composer.I(objO3);
        }
        uu.h.c(modifierR3, (r2) null, primaryButtonText, 0L, (Function0) objO3, false, false, (z2) null, composer, 6, 234);
        j3.a(g3.k(aVar, u3.h.h(f2), 0.0f, 2, (Object) null), composer, 6);
        Modifier modifierR4 = o2.r(g3.i(g3.h(aVar, 0.0f, 1, (Object) null), u3.h.h(f3)), u3.h.h(f2), 0.0f, u3.h.h(f2), 0.0f, 10, (Object) null);
        String secondaryButtonText = mobileOrderRecommendArrivalWindowNewOfferModel.getSecondaryButtonText();
        boolean zChanged4 = composer.changed(function2);
        Object objO4 = composer.O();
        if (zChanged4 || objO4 == Composer.a.a()) {
            objO4 = new Function0() { // from class: sy.q
                public final Object invoke() {
                    return r.r(function2);
                }
            };
            composer.I(objO4);
        }
        uu.k.c(modifierR4, (r2) null, secondaryButtonText, 0L, (Function0) objO4, false, false, composer, 6, 106);
        j3.a(g3.k(aVar, u3.h.h(f2), 0.0f, 2, (Object) null), composer, 6);
        composer.l();
        composer.l();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getFooterTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getNewOffer());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function1 function1, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        function1.invoke(mobileOrderRecommendArrivalWindowNewOfferModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function1 function1) {
        function1.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        j(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
