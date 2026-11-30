package com.disney.commerce.hkdlcommercelib.features.checkout.payment;

import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import bb.t;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodListComposableKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentMethodItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentProfileDisplayModel;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g1.b6;
import g1.d1;
import g1.j1;
import g3.z2;
import j70.c;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import rb.f;
import rb.g;
import rb.k;
import s1.v;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a7\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001aG\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0010\u001a7\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\r2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"PaymentMethodListComposable", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;", "onClickPaymentMethod", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PaymentMethodGrid", "paymentMethodList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;", "rowSize", C4Constants.LogDomain.DEFAULT, "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PaymentMethodCard", "paymentMethodItemDisplayModel", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewPaymentMethodListComposable", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPaymentMethodListComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodListComposable.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentMethodListComposableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,254:1\n75#2:255\n75#2:400\n87#3:256\n84#3,9:257\n94#3:305\n87#3:307\n85#3,8:308\n94#3:393\n87#3:413\n84#3,9:414\n94#3:456\n80#4,6:266\n87#4,3:281\n90#4,2:290\n94#4:304\n80#4,6:316\n87#4,3:331\n90#4,2:340\n80#4,6:355\n87#4,3:370\n90#4,2:379\n94#4:387\n94#4:392\n80#4,6:423\n87#4,3:438\n90#4,2:447\n94#4:455\n391#5,9:272\n400#5:292\n401#5,2:302\n391#5,9:322\n400#5:342\n391#5,9:361\n400#5:381\n401#5,2:385\n401#5,2:390\n391#5,9:429\n400#5:449\n401#5,2:453\n4360#6,6:284\n4360#6,6:334\n4360#6,6:373\n4360#6,6:441\n113#7:293\n113#7:300\n113#7:301\n113#7:306\n113#7:345\n113#7:450\n113#7:451\n113#7:452\n1282#8,6:294\n1282#8,6:394\n1282#8,6:401\n1282#8,6:407\n1878#9,2:343\n1878#9,3:382\n1880#9:389\n99#10:346\n97#10,8:347\n106#10:388\n*S KotlinDebug\n*F\n+ 1 PaymentMethodListComposable.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentMethodListComposableKt\n*L\n54#1:255\n134#1:400\n56#1:256\n56#1:257,9\n56#1:305\n95#1:307\n95#1:308,8\n95#1:393\n142#1:413\n142#1:414,9\n142#1:456\n56#1:266,6\n56#1:281,3\n56#1:290,2\n56#1:304\n95#1:316,6\n95#1:331,3\n95#1:340,2\n102#1:355,6\n102#1:370,3\n102#1:379,2\n102#1:387\n95#1:392\n142#1:423,6\n142#1:438,3\n142#1:447,2\n142#1:455\n56#1:272,9\n56#1:292\n56#1:302,2\n95#1:322,9\n95#1:342\n102#1:361,9\n102#1:381\n102#1:385,2\n95#1:390,2\n142#1:429,9\n142#1:449\n142#1:453,2\n56#1:284,6\n95#1:334,6\n102#1:373,6\n142#1:441,6\n61#1:293\n76#1:300\n77#1:301\n97#1:306\n104#1:345\n165#1:450\n176#1:451\n189#1:452\n61#1:294,6\n131#1:394,6\n144#1:401,6\n156#1:407,6\n101#1:343,2\n106#1:382,3\n101#1:389\n102#1:346\n102#1:347,8\n102#1:388\n*E\n"})
public final class PaymentMethodListComposableKt {
    /* JADX WARN: Code duplicated, block: B:102:0x01df  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0110  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    /* JADX WARN: Code duplicated, block: B:85:0x0168  */
    /* JADX WARN: Code duplicated, block: B:88:0x0174  */
    /* JADX WARN: Code duplicated, block: B:89:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d7  */
    private static final void PaymentMethodCard(Modifier modifier, final PaymentMethodItemDisplayModel paymentMethodItemDisplayModel, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super String, Unit> function2;
        boolean z;
        final Modifier modifier3;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        Modifier modifier4;
        final Function1<? super String, Unit> function4;
        Object objO;
        Composer.a aVar;
        Integer fallbackImage;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i4;
        boolean z2;
        Object objO2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO3;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        float f;
        int i5;
        Composer composerD = composer.D(771906310);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= composerD.changed(paymentMethodItemDisplayModel) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(771906310, i3, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodCard (PaymentMethodListComposable.kt:129)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                m mVar = (m) objO;
                fallbackImage = paymentMethodItemDisplayModel.getFallbackImage();
                f.a aVarA = g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(paymentMethodItemDisplayModel.getImageUrl()), true);
                if (fallbackImage != null) {
                    iIntValue = fallbackImage.intValue();
                } else {
                    iIntValue = c.white;
                }
                f.a aVarU = k.u(aVarA, iIntValue);
                if (fallbackImage != null) {
                    iIntValue2 = fallbackImage.intValue();
                } else {
                    iIntValue2 = c.white;
                }
                f.a aVarE = k.e(aVarU, iIntValue2);
                if (fallbackImage != null) {
                    iIntValue3 = fallbackImage.intValue();
                } else {
                    iIntValue3 = c.white;
                }
                final f fVarA = k.g(aVarE, iIntValue3).a();
                i4 = i3 & 112;
                if (i4 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: nk.d
                        public final Object invoke(Object obj) {
                            return PaymentMethodListComposableKt.PaymentMethodCard$lambda$1$0(paymentMethodItemDisplayModel, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF = u.f(modifier4, false, (Function1) objO2, 1, (Object) null);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i4 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objO3 = composerD.O();
                if (z5 || objO3 == aVar.a()) {
                    objO3 = new Function0() { // from class: nk.e
                        public final Object invoke() {
                            return PaymentMethodListComposableKt.PaymentMethodCard$lambda$2$0(function4, paymentMethodItemDisplayModel);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF2 = z.f(modifierF, mVar, (e1) null, false, (String) null, (j) null, (Function0) objO3, 28, (Object) null);
                d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF2);
                w2.g.a aVar2 = w2.g.y0;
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
                Modifier.a aVar3 = Modifier.a;
                Modifier modifierB = androidx.compose.foundation.layout.j.b(g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.7333333f, false, 2, (Object) null);
                if (paymentMethodItemDisplayModel.isSelected()) {
                    f = 2;
                } else {
                    f = 1;
                }
                float fH = h.h(f);
                if (paymentMethodItemDisplayModel.isSelected()) {
                    i5 = c.hyperion_blue_700;
                } else {
                    i5 = c.hyperion_cool_gray_100;
                }
                Function1<? super String, Unit> function5 = function4;
                Modifier modifier5 = modifier4;
                float f2 = 8;
                j1.k(modifierB, n0.h.d(h.h(f2)), d1.a.b(a.a(c.white, composerD, 0), 0L, 0L, 0L, composerD, d1.b << 12, 14), (g1.e1) null, androidx.compose.foundation.u.a(fH, a.a(i5, composerD, 0)), v.e(-300016656, true, new Function3() { // from class: nk.f
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$3$0(fVarA, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 196614, 8);
                Modifier modifierN = o2.n(g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(f2));
                af.g(paymentMethodItemDisplayModel.getLocalizedName(), modifierN, a.a(c.hyperion_slate_900, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{s.b(j70.f.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597488, 48, 258856);
                composerD = composerD;
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                function3 = function5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nk.g
                    public final Object invoke(Object obj, Object obj2) {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$4(modifier3, paymentMethodItemDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function1;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i7 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(771906310, i3, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodCard (PaymentMethodListComposable.kt:129)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar2 = (m) objO;
            fallbackImage = paymentMethodItemDisplayModel.getFallbackImage();
            f.a aVarA2 = g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(paymentMethodItemDisplayModel.getImageUrl()), true);
            if (fallbackImage != null) {
                iIntValue = fallbackImage.intValue();
            } else {
                iIntValue = c.white;
            }
            f.a aVarU2 = k.u(aVarA2, iIntValue);
            if (fallbackImage != null) {
                iIntValue2 = fallbackImage.intValue();
            } else {
                iIntValue2 = c.white;
            }
            f.a aVarE2 = k.e(aVarU2, iIntValue2);
            if (fallbackImage != null) {
                iIntValue3 = fallbackImage.intValue();
            } else {
                iIntValue3 = c.white;
            }
            final f fVarA2 = k.g(aVarE2, iIntValue3).a();
            i4 = i3 & 112;
            if (i4 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function1() { // from class: nk.d
                    public final Object invoke(Object obj) {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$1$0(paymentMethodItemDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: nk.d
                    public final Object invoke(Object obj) {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$1$0(paymentMethodItemDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF3 = u.f(modifier4, false, (Function1) objO2, 1, (Object) null);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i4 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objO3 = composerD.O();
            if (z5) {
                objO3 = new Function0() { // from class: nk.e
                    public final Object invoke() {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$2$0(function4, paymentMethodItemDisplayModel);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: nk.e
                    public final Object invoke() {
                        return PaymentMethodListComposableKt.PaymentMethodCard$lambda$2$0(function4, paymentMethodItemDisplayModel);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF4 = z.f(modifierF3, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objO3, 28, (Object) null);
            d0 d0VarA2 = b0.a(i.a.k(), e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF4);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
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
            q3.b(composerA, d0VarA2, aVar4.e());
            q3.b(composerA, c0VarI2, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            Modifier.a aVar5 = Modifier.a;
            Modifier modifierB2 = androidx.compose.foundation.layout.j.b(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.7333333f, false, 2, (Object) null);
            if (paymentMethodItemDisplayModel.isSelected()) {
                f = 2;
            } else {
                f = 1;
            }
            float fH2 = h.h(f);
            if (paymentMethodItemDisplayModel.isSelected()) {
                i5 = c.hyperion_blue_700;
            } else {
                i5 = c.hyperion_cool_gray_100;
            }
            Function1<? super String, Unit> function6 = function4;
            Modifier modifier6 = modifier4;
            float f3 = 8;
            j1.k(modifierB2, n0.h.d(h.h(f3)), d1.a.b(a.a(c.white, composerD, 0), 0L, 0L, 0L, composerD, d1.b << 12, 14), (g1.e1) null, androidx.compose.foundation.u.a(fH2, a.a(i5, composerD, 0)), v.e(-300016656, true, new Function3() { // from class: nk.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PaymentMethodListComposableKt.PaymentMethodCard$lambda$3$0(fVarA2, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 196614, 8);
            Modifier modifierN2 = o2.n(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(f3));
            af.g(paymentMethodItemDisplayModel.getLocalizedName(), modifierN2, a.a(c.hyperion_slate_900, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{s.b(j70.f.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597488, 48, 258856);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier6;
            function3 = function6;
        } else {
            composerD.r();
            modifier3 = modifier2;
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nk.g
                public final Object invoke(Object obj, Object obj2) {
                    return PaymentMethodListComposableKt.PaymentMethodCard$lambda$4(modifier3, paymentMethodItemDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodCard$lambda$1$0(PaymentMethodItemDisplayModel paymentMethodItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String paymentMethodAccessibility = paymentMethodItemDisplayModel.getPaymentMethodAccessibility();
        String strApplyValue = paymentMethodAccessibility != null ? ViewXKt.applyValue(AutomationID.GENERAL_CON_PAYMENT_METHOD_PAYMENT_OPTION_BTN, MapsKt.mapOf(TuplesKt.to("{paymentMethod}", paymentMethodAccessibility))) : null;
        if (strApplyValue == null) {
            strApplyValue = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, strApplyValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodCard$lambda$2$0(Function1 function1, PaymentMethodItemDisplayModel paymentMethodItemDisplayModel) {
        if (function1 != null) {
            function1.invoke(paymentMethodItemDisplayModel.getPaymentMethod());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodCard$lambda$3$0(f fVar, e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$OutlinedCard");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-300016656, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodCard.<anonymous>.<anonymous> (PaymentMethodListComposable.kt:177)");
            }
            t.b(fVar, (String) null, g3.f(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.d.c(j70.e.card_placeholder, composer, 0), (i2.d) null, (i2.d) null, (Function1) null, (Function1) null, (Function1) null, (e) null, u2.h.a.c(), BitmapDescriptorFactory.HUE_RED, (j0) null, 0, false, composer, 432, 6, 31728);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodCard$lambda$4(Modifier modifier, PaymentMethodItemDisplayModel paymentMethodItemDisplayModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        PaymentMethodCard(modifier, paymentMethodItemDisplayModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0232  */
    /* JADX WARN: Code duplicated, block: B:102:0x0241 A[LOOP:2: B:101:0x023f->B:102:0x0241, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x025b  */
    /* JADX WARN: Code duplicated, block: B:109:0x027a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0280  */
    /* JADX WARN: Code duplicated, block: B:114:0x028c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0107  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x0146  */
    /* JADX WARN: Code duplicated, block: B:78:0x014e  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Code duplicated, block: B:84:0x019a  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fe  */
    private static final void PaymentMethodGrid(Modifier modifier, final List<PaymentMethodItemDisplayModel> list, int i, Function1<? super String, Unit> function1, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        Function1<? super String, Unit> function2;
        int i7;
        int i8;
        boolean z;
        final Modifier modifier3;
        final int i9;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        int i10;
        Object obj;
        Function1<? super String, Unit> function4;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i11;
        List list2;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        f3 f3Var;
        int i12;
        int size;
        int i13;
        Composer composerD = composer.D(-1082317244);
        int i14 = i3 & 1;
        if (i14 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i15 = 16;
        if ((i2 & 48) == 0) {
            i4 |= composerD.R(list) ? 32 : 16;
        }
        int i16 = i3 & 4;
        if (i16 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= composerD.z(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    function2 = function1;
                    if (composerD.R(function2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = 1;
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i4 & 1)) {
                    if (i14 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i16 != 0) {
                        i10 = 3;
                    } else {
                        i10 = i5;
                    }
                    obj = null;
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (d.P()) {
                        d.Y(-1082317244, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodGrid (PaymentMethodListComposable.kt:93)");
                    }
                    d0 d0VarA = b0.a(i.a.r(h.h(24)), e.a.k(), composerD, 6);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.a aVar = w2.g.y0;
                    function0A = aVar.a();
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
                    q3.b(composerA, d0VarA, aVar.e());
                    q3.b(composerA, c0VarI, aVar.g());
                    function2B = aVar.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    List listChunked = CollectionsKt.chunked(list, i10);
                    composerD.v(220287898);
                    i11 = 0;
                    for (Object obj2 : listChunked) {
                        int i17 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        list2 = (List) obj2;
                        Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i8, obj);
                        d0 d0VarB = b3.b(i.a.r(h.h(i15)), e.a.l(), composerD, 6);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH);
                        w2.g.a aVar2 = w2.g.y0;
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
                        q3.b(composerA2, d0VarB, aVar2.e());
                        q3.b(composerA2, c0VarI2, aVar2.g());
                        function2B2 = aVar2.b();
                        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, aVar2.f());
                        f3Var = f3.a;
                        composerD.v(-768869148);
                        i12 = 0;
                        for (Object obj3 : list2) {
                            int i18 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            PaymentMethodCard(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), (PaymentMethodItemDisplayModel) list2.get(i12), function4, composerD, (i4 >> 3) & 896, 0);
                            i12 = i18;
                        }
                        composerD.t();
                        if (list2.size() < i10) {
                            composerD.v(1935299987);
                            size = i10 - list2.size();
                            for (i13 = 0; i13 < size; i13++) {
                                j3.a(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
                            }
                        } else {
                            composerD.v(1930629713);
                        }
                        composerD.t();
                        composerD.l();
                        i11 = i17;
                        obj = null;
                        i15 = 16;
                        i8 = 1;
                    }
                    composerD.t();
                    composerD.l();
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    i9 = i10;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    i9 = i5;
                    function3 = function2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nk.a
                        public final Object invoke(Object obj4, Object obj5) {
                            return PaymentMethodListComposableKt.PaymentMethodGrid$lambda$1(modifier3, list, i9, function3, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function2 = function1;
            i8 = 1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i14 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i16 != 0) {
                    i10 = 3;
                } else {
                    i10 = i5;
                }
                obj = null;
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(-1082317244, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodGrid (PaymentMethodListComposable.kt:93)");
                }
                d0 d0VarA2 = b0.a(i.a.r(h.h(24)), e.a.k(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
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
                q3.b(composerA, d0VarA2, aVar3.e());
                q3.b(composerA, c0VarI3, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                List listChunked2 = CollectionsKt.chunked(list, i10);
                composerD.v(220287898);
                i11 = 0;
                while (r0.hasNext()) {
                    int i19 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    list2 = (List) obj2;
                    Modifier modifierH2 = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i8, obj);
                    d0 d0VarB2 = b3.b(i.a.r(h.h(i15)), e.a.l(), composerD, 6);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierH2);
                    w2.g.a aVar4 = w2.g.y0;
                    function0A2 = aVar4.a();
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
                    q3.b(composerA2, d0VarB2, aVar4.e());
                    q3.b(composerA2, c0VarI4, aVar4.g());
                    function2B2 = aVar4.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE4, aVar4.f());
                    f3Var = f3.a;
                    composerD.v(-768869148);
                    i12 = 0;
                    while (r12.hasNext()) {
                        int i110 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PaymentMethodCard(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), (PaymentMethodItemDisplayModel) list2.get(i12), function4, composerD, (i4 >> 3) & 896, 0);
                        i12 = i110;
                    }
                    composerD.t();
                    if (list2.size() < i10) {
                        composerD.v(1935299987);
                        size = i10 - list2.size();
                        while (i13 < size) {
                            j3.a(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
                        }
                    } else {
                        composerD.v(1930629713);
                    }
                    composerD.t();
                    composerD.l();
                    i11 = i19;
                    obj = null;
                    i15 = 16;
                    i8 = 1;
                }
                composerD.t();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                i9 = i10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                i9 = i5;
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nk.a
                    public final Object invoke(Object obj4, Object obj5) {
                        return PaymentMethodListComposableKt.PaymentMethodGrid$lambda$1(modifier3, list, i9, function3, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                function2 = function1;
                if (composerD.R(function2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = 1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i14 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i16 != 0) {
                    i10 = 3;
                } else {
                    i10 = i5;
                }
                obj = null;
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(-1082317244, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodGrid (PaymentMethodListComposable.kt:93)");
                }
                d0 d0VarA3 = b0.a(i.a.r(h.h(24)), e.a.k(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar5 = w2.g.y0;
                function0A = aVar5.a();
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
                q3.b(composerA, d0VarA3, aVar5.e());
                q3.b(composerA, c0VarI5, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE5, aVar5.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                List listChunked3 = CollectionsKt.chunked(list, i10);
                composerD.v(220287898);
                i11 = 0;
                while (r0.hasNext()) {
                    int i111 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    list2 = (List) obj2;
                    Modifier modifierH3 = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i8, obj);
                    d0 d0VarB3 = b3.b(i.a.r(h.h(i15)), e.a.l(), composerD, 6);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI6 = composerD.i();
                    Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierH3);
                    w2.g.a aVar6 = w2.g.y0;
                    function0A2 = aVar6.a();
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
                    q3.b(composerA2, d0VarB3, aVar6.e());
                    q3.b(composerA2, c0VarI6, aVar6.g());
                    function2B2 = aVar6.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE6, aVar6.f());
                    f3Var = f3.a;
                    composerD.v(-768869148);
                    i12 = 0;
                    while (r12.hasNext()) {
                        int i112 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PaymentMethodCard(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), (PaymentMethodItemDisplayModel) list2.get(i12), function4, composerD, (i4 >> 3) & 896, 0);
                        i12 = i112;
                    }
                    composerD.t();
                    if (list2.size() < i10) {
                        composerD.v(1935299987);
                        size = i10 - list2.size();
                        while (i13 < size) {
                            j3.a(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
                        }
                    } else {
                        composerD.v(1930629713);
                    }
                    composerD.t();
                    composerD.l();
                    i11 = i111;
                    obj = null;
                    i15 = 16;
                    i8 = 1;
                }
                composerD.t();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                i9 = i10;
            } else {
                composerD.r();
                modifier3 = modifier2;
                i9 = i5;
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nk.a
                    public final Object invoke(Object obj4, Object obj5) {
                        return PaymentMethodListComposableKt.PaymentMethodGrid$lambda$1(modifier3, list, i9, function3, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function2 = function1;
        i8 = 1;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i14 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i16 != 0) {
                i10 = 3;
            } else {
                i10 = i5;
            }
            obj = null;
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(-1082317244, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodGrid (PaymentMethodListComposable.kt:93)");
            }
            d0 d0VarA4 = b0.a(i.a.r(h.h(24)), e.a.k(), composerD, 6);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI7 = composerD.i();
            Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifier3);
            w2.g.a aVar7 = w2.g.y0;
            function0A = aVar7.a();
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
            q3.b(composerA, d0VarA4, aVar7.e());
            q3.b(composerA, c0VarI7, aVar7.g());
            function2B = aVar7.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE7, aVar7.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            List listChunked4 = CollectionsKt.chunked(list, i10);
            composerD.v(220287898);
            i11 = 0;
            while (r0.hasNext()) {
                int i113 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                list2 = (List) obj2;
                Modifier modifierH4 = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i8, obj);
                d0 d0VarB4 = b3.b(i.a.r(h.h(i15)), e.a.l(), composerD, 6);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI8 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierH4);
                w2.g.a aVar8 = w2.g.y0;
                function0A2 = aVar8.a();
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
                q3.b(composerA2, d0VarB4, aVar8.e());
                q3.b(composerA2, c0VarI8, aVar8.g());
                function2B2 = aVar8.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE8, aVar8.f());
                f3Var = f3.a;
                composerD.v(-768869148);
                i12 = 0;
                while (r12.hasNext()) {
                    int i114 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PaymentMethodCard(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), (PaymentMethodItemDisplayModel) list2.get(i12), function4, composerD, (i4 >> 3) & 896, 0);
                    i12 = i114;
                }
                composerD.t();
                if (list2.size() < i10) {
                    composerD.v(1935299987);
                    size = i10 - list2.size();
                    while (i13 < size) {
                        j3.a(e3.c(f3Var, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
                    }
                } else {
                    composerD.v(1930629713);
                }
                composerD.t();
                composerD.l();
                i11 = i113;
                obj = null;
                i15 = 16;
                i8 = 1;
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            function3 = function4;
            i9 = i10;
        } else {
            composerD.r();
            modifier3 = modifier2;
            i9 = i5;
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nk.a
                public final Object invoke(Object obj4, Object obj5) {
                    return PaymentMethodListComposableKt.PaymentMethodGrid$lambda$1(modifier3, list, i9, function3, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodGrid$lambda$1(Modifier modifier, List list, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        PaymentMethodGrid(modifier, list, i, function1, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:67:0x021b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0220  */
    /* JADX WARN: Code duplicated, block: B:72:0x022b  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void PaymentMethodListComposable(Modifier modifier, final PaymentProfileDisplayModel paymentProfileDisplayModel, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super String, Unit> function2;
        boolean z;
        final Modifier modifier3;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        Function1<? super String, Unit> function4;
        Context context;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO;
        int i4;
        Function1<? super String, Unit> function5;
        Intrinsics.checkNotNullParameter(paymentProfileDisplayModel, "displayModel");
        Composer composerD = composer.D(1437528214);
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
            i3 |= composerD.R(paymentProfileDisplayModel) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(1437528214, i3, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodListComposable (PaymentMethodListComposable.kt:52)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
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
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                if (paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList() == null) {
                    composerD.v(1179223979);
                    composerD.t();
                    i4 = i3;
                    function5 = function4;
                } else {
                    composerD.v(1179223980);
                    Modifier.a aVar2 = Modifier.a;
                    Modifier modifierR = o2.r(aVar2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(16), 7, (Object) null);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: nk.b
                            public final Object invoke(Object obj) {
                                return PaymentMethodListComposableKt.PaymentMethodListComposable$lambda$0$0$0$0((f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    i4 = i3;
                    af.g(ViewKt.localize(context, "payment.title.checkout_payment_partners.text"), u.f(modifierR, false, (Function1) objO, 1, (Object) null), a.a(c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{s.b(j70.f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                    composerD = composerD;
                    Function1<? super String, Unit> function6 = function4;
                    PaymentMethodGrid(null, paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList(), 0, function6, composerD, (i4 << 3) & 7168, 5);
                    function5 = function6;
                    b6.c(o2.p(aVar2, BitmapDescriptorFactory.HUE_RED, h.h(24), 1, (Object) null), h.h(1), 0L, composerD, 54, 4);
                    composerD.t();
                }
                function2 = function5;
                PaymentMethodGrid(null, paymentProfileDisplayModel.getPaymentMethodList(), 0, function2, composerD, (i4 << 3) & 7168, 5);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function3 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nk.c
                    public final Object invoke(Object obj, Object obj2) {
                        return PaymentMethodListComposableKt.PaymentMethodListComposable$lambda$1(modifier3, paymentProfileDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function1;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i5 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(1437528214, i3, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentMethodListComposable (PaymentMethodListComposable.kt:52)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            d0 d0VarA2 = b0.a(i.a.k(), e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier3);
            w2.g.a aVar3 = w2.g.y0;
            function0A = aVar3.a();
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
            q3.b(composerA, d0VarA2, aVar3.e());
            q3.b(composerA, c0VarI2, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            if (paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList() == null) {
                composerD.v(1179223979);
                composerD.t();
                i4 = i3;
                function5 = function4;
            } else {
                composerD.v(1179223980);
                Modifier.a aVar4 = Modifier.a;
                Modifier modifierR2 = o2.r(aVar4, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(16), 7, (Object) null);
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: nk.b
                        public final Object invoke(Object obj) {
                            return PaymentMethodListComposableKt.PaymentMethodListComposable$lambda$0$0$0$0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                i4 = i3;
                af.g(ViewKt.localize(context, "payment.title.checkout_payment_partners.text"), u.f(modifierR2, false, (Function1) objO, 1, (Object) null), a.a(c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{s.b(j70.f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                composerD = composerD;
                Function1<? super String, Unit> function7 = function4;
                PaymentMethodGrid(null, paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList(), 0, function7, composerD, (i4 << 3) & 7168, 5);
                function5 = function7;
                b6.c(o2.p(aVar4, BitmapDescriptorFactory.HUE_RED, h.h(24), 1, (Object) null), h.h(1), 0L, composerD, 54, 4);
                composerD.t();
            }
            function2 = function5;
            PaymentMethodGrid(null, paymentProfileDisplayModel.getPaymentMethodList(), 0, function2, composerD, (i4 << 3) & 7168, 5);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        function3 = function2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nk.c
                public final Object invoke(Object obj, Object obj2) {
                    return PaymentMethodListComposableKt.PaymentMethodListComposable$lambda$1(modifier3, paymentProfileDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodListComposable$lambda$0$0$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.GENERAL_CON_PAYMENT_METHOD_LBL_TITLE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentMethodListComposable$lambda$1(Modifier modifier, PaymentProfileDisplayModel paymentProfileDisplayModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        PaymentMethodListComposable(modifier, paymentProfileDisplayModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PreviewPaymentMethodListComposable(Composer composer, final int i) {
        Composer composerD = composer.D(-1591629778);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1591629778, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.payment.PreviewPaymentMethodListComposable (PaymentMethodListComposable.kt:202)");
            }
            PaymentMethodListComposable(null, new PaymentProfileDisplayModel(CollectionsKt.listOf(new PaymentMethodItemDisplayModel[]{new PaymentMethodItemDisplayModel("WECHATPAY", "WECHATPAY", C4Constants.LogDomain.DEFAULT, null, 1, true, false, null, 200, null), new PaymentMethodItemDisplayModel("UNIONPAY", "UNIONPAY", C4Constants.LogDomain.DEFAULT, null, 1, true, false, null, 200, null)}), CollectionsKt.listOf(new PaymentMethodItemDisplayModel[]{new PaymentMethodItemDisplayModel("VISA", "VISA", C4Constants.LogDomain.DEFAULT, null, 1, false, false, null, 200, null), new PaymentMethodItemDisplayModel("MASTER", "MASTER", C4Constants.LogDomain.DEFAULT, null, 1, false, false, null, 200, null), new PaymentMethodItemDisplayModel("MASTER", "MASTER", C4Constants.LogDomain.DEFAULT, null, 1, false, false, null, 200, null), new PaymentMethodItemDisplayModel("MASTER", "MASTER", C4Constants.LogDomain.DEFAULT, null, 1, false, false, null, 200, null)})), null, composerD, 0, 5);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nk.h
                public final Object invoke(Object obj, Object obj2) {
                    return PaymentMethodListComposableKt.PreviewPaymentMethodListComposable$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPaymentMethodListComposable$lambda$0(int i, Composer composer, int i2) {
        PreviewPaymentMethodListComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
