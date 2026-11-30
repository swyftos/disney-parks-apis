package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a7\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "model", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onOrderSummaryClicked", "onAddMoreItemsClicked", "MobileOrderCartFooter", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "MobileOrderCartFooterPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,170:1\n1282#2,6:171\n1282#2,6:177\n1282#2,6:304\n1282#2,6:359\n1282#2,6:365\n113#3:183\n113#3:265\n113#3:314\n113#3:351\n113#3:356\n113#3:357\n113#3:358\n87#4:184\n84#4,9:185\n94#4:374\n80#5,6:194\n87#5,3:209\n90#5,2:218\n80#5,6:233\n87#5,3:248\n90#5,2:257\n94#5:262\n80#5,6:277\n87#5,3:292\n90#5,2:301\n94#5:312\n80#5,6:324\n87#5,3:339\n90#5,2:348\n94#5:354\n94#5:373\n391#6,9:200\n400#6:220\n391#6,9:239\n400#6,3:259\n391#6,9:283\n400#6:303\n401#6,2:310\n391#6,9:330\n400#6:350\n401#6,2:352\n401#6,2:371\n4360#7,6:212\n4360#7,6:251\n4360#7,6:295\n4360#7,6:342\n1869#8:221\n1870#8:264\n99#9:222\n95#9,10:223\n106#9:263\n99#9:266\n95#9,10:267\n106#9:313\n99#9:315\n97#9,8:316\n106#9:355\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterKt\n*L\n63#1:171,6\n64#1:177,6\n109#1:304,6\n148#1:359,6\n149#1:365,6\n71#1:183\n95#1:265\n117#1:314\n124#1:351\n133#1:356\n135#1:357\n140#1:358\n67#1:184\n67#1:185,9\n67#1:374\n67#1:194,6\n67#1:209,3\n67#1:218,2\n75#1:233,6\n75#1:248,3\n75#1:257,2\n75#1:262\n97#1:277,6\n97#1:292,3\n97#1:301,2\n97#1:312\n118#1:324,6\n118#1:339,3\n118#1:348,2\n118#1:354\n67#1:373\n67#1:200,9\n67#1:220\n75#1:239,9\n75#1:259,3\n97#1:283,9\n97#1:303\n97#1:310,2\n118#1:330,9\n118#1:350\n118#1:352,2\n67#1:371,2\n67#1:212,6\n75#1:251,6\n97#1:295,6\n118#1:342,6\n74#1:221\n74#1:264\n75#1:222\n75#1:223,10\n75#1:263\n97#1:266\n97#1:267,10\n97#1:313\n118#1:315\n118#1:316,8\n118#1:355\n*E\n"})
public final class MobileOrderCartFooterKt {
    /* JADX WARN: Code duplicated, block: B:101:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:104:0x049d  */
    /* JADX WARN: Code duplicated, block: B:106:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:109:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:112:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:113:0x0503  */
    /* JADX WARN: Code duplicated, block: B:115:0x0544  */
    /* JADX WARN: Code duplicated, block: B:118:0x0550  */
    /* JADX WARN: Code duplicated, block: B:119:0x0554  */
    /* JADX WARN: Code duplicated, block: B:122:0x0573  */
    /* JADX WARN: Code duplicated, block: B:124:0x0581  */
    /* JADX WARN: Code duplicated, block: B:128:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:136:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:139:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:141:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:144:0x0728  */
    /* JADX WARN: Code duplicated, block: B:146:0x072f  */
    /* JADX WARN: Code duplicated, block: B:149:0x073c  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x0133  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0176  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0348  */
    /* JADX WARN: Code duplicated, block: B:89:0x0352  */
    /* JADX WARN: Code duplicated, block: B:92:0x0396  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:96:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x03c5  */
    public static final void MobileOrderCartFooter(@NotNull final MobileOrderCartFooterModel mobileOrderCartFooterModel, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        int i6;
        boolean z;
        n1.m mVar2;
        final Function0<Unit> function4;
        final Function0<Unit> function5;
        w3 w3VarC;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Object obj;
        float f;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        List<Pair<String, String>> additionalInfo;
        Iterator it;
        Function0<Unit> function8;
        Function0<Unit> function9;
        float f2;
        int i7;
        int i8;
        float f3;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        androidx.compose.ui.e.a aVar;
        androidx.compose.foundation.layout.j jVar;
        b2.e.a aVar2;
        int iHashCode3;
        z2.g.a aVar3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        n1.m mVar3;
        boolean zP;
        Object objN;
        String subTotalPrice;
        n1.m mVar4;
        String warningText;
        int iHashCode4;
        Function0 function0A4;
        n1.m mVarA4;
        Function2 function2B4;
        boolean z2;
        n1.m mVar5;
        boolean z3;
        Object objN2;
        final Function0<Unit> function10;
        boolean zP2;
        Object objN3;
        Object objN4;
        Object objN5;
        Intrinsics.checkNotNullParameter(mobileOrderCartFooterModel, "model");
        n1.m mVarA5 = mVar.A(269303160);
        if ((i & 6) == 0) {
            i3 = (mVarA5.P(mobileOrderCartFooterModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= mVarA5.P(function2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function3 = function1;
                    if (mVarA5.P(function3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = 0;
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA5.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        objN5 = mVarA5.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA5.G(objN5);
                        }
                        function6 = (Function0) objN5;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA5.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA5.G(objN4);
                        }
                        function7 = (Function0) objN4;
                    } else {
                        function7 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(269303160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooter (MobileOrderCartFooter.kt:64)");
                    }
                    obj = null;
                    f = 16;
                    androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(24));
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA5, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                    n1.i0 i0VarF = mVarA5.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA5, eVarO);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A);
                    } else {
                        mVarA5.g();
                    }
                    mVarA = z4.a(mVarA5);
                    z4.b(mVarA, d0VarA, aVar4.e());
                    z4.b(mVarA, i0VarF, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar4.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    additionalInfo = mobileOrderCartFooterModel.getAdditionalInfo();
                    if (additionalInfo == null) {
                        mVarA5.s(-2131506180);
                        mVarA5.q();
                        function8 = function6;
                        function9 = function7;
                        f2 = f;
                        i7 = 0;
                        i8 = 20;
                        f3 = 0.0f;
                    } else {
                        mVarA5.s(-2131506179);
                        it = additionalInfo.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA5, i6);
                            iHashCode2 = Long.hashCode(n1.h.b(mVarA5, i6));
                            n1.i0 i0VarF2 = mVarA5.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA5, aVar5);
                            z2.g.a aVar6 = z2.g.k0;
                            function0A2 = aVar6.a();
                            if (mVarA5.B() == null) {
                                n1.h.d();
                            }
                            mVarA5.k();
                            if (mVarA5.z()) {
                                mVarA5.T(function0A2);
                            } else {
                                mVarA5.g();
                            }
                            mVarA2 = z4.a(mVarA5);
                            z4.b(mVarA2, d0VarB, aVar6.e());
                            z4.b(mVarA2, i0VarF2, aVar6.g());
                            function2B2 = aVar6.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar6.f());
                            g3 g3Var = g3.a;
                            n1.m mVar6 = mVarA5;
                            int i10 = i6;
                            oa.l((String) pair.getFirst(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i6), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar6, 0, 0, 65534);
                            l3.a(f3.d(g3Var, aVar5, 1.0f, false, 2, (Object) null), mVar6, i10);
                            oa.l((String) pair.getSecond(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar6, i10), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar6, 0, 0, 65534);
                            mVarA5 = mVar6;
                            mVarA5.i();
                            i6 = i10;
                            obj = null;
                            f = f;
                            it = it;
                            function7 = function7;
                            function6 = function6;
                        }
                        function8 = function6;
                        function9 = function7;
                        f2 = f;
                        i7 = i6;
                        i8 = 20;
                        f3 = 0.0f;
                        mVarA5.q();
                        Unit unit = Unit.INSTANCE;
                    }
                    if (mobileOrderCartFooterModel.getAdditionalInfo() == null) {
                        mVarA5.s(-2130805394);
                    } else {
                        mVarA5.s(-2130805393);
                        l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(f2)), mVarA5, 6);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVarA5.q();
                    aVar = androidx.compose.ui.e.a;
                    jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
                    aVar2 = b2.e.a;
                    x2.d0 d0VarB2 = c3.b(eVarJ, aVar2.l(), mVarA5, i7);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA5, i7));
                    n1.i0 i0VarF3 = mVarA5.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA5, aVar);
                    aVar3 = z2.g.k0;
                    function0A3 = aVar3.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A3);
                    } else {
                        mVarA5.g();
                    }
                    mVarA3 = z4.a(mVarA5);
                    z4.b(mVarA3, d0VarB2, aVar3.e());
                    z4.b(mVarA3, i0VarF3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE3, aVar3.f());
                    g3 g3Var2 = g3.a;
                    mVar3 = mVarA5;
                    oa.l(mobileOrderCartFooterModel.getCopy().getSubtotal(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i7), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 0, 0, 65534);
                    l3.a(f3.d(g3Var2, aVar, 1.0f, false, 2, (Object) null), mVar3, i7);
                    zP = mVar3.P(mobileOrderCartFooterModel);
                    objN = mVar3.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                            public final Object invoke(Object obj2) {
                                return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                            }
                        };
                        mVar3.G(objN);
                    }
                    androidx.compose.ui.e eVarC = g3.u.c(aVar, (Function1) objN);
                    subTotalPrice = mobileOrderCartFooterModel.getSubTotalPrice();
                    if (subTotalPrice == null) {
                        subTotalPrice = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    oa.l(subTotalPrice, eVarC, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, ThemeKt.getDisneyUnevenCurrencyTextStyleBig(), mVar3, 0, 1572864, 65532);
                    mVar4 = mVar3;
                    mVar4.i();
                    warningText = mobileOrderCartFooterModel.getWarningText();
                    if (warningText == null) {
                        mVar4.s(-2130015080);
                        mVar4.q();
                        z2 = false;
                    } else {
                        mVar4.s(-2130015079);
                        l3.a(i3.i(aVar, x3.h.h(i8)), mVar4, 6);
                        androidx.compose.foundation.layout.j.e eVarJ2 = jVar.j();
                        androidx.compose.ui.e eVarH = i3.h(aVar, f3, 1, (Object) null);
                        x2.d0 d0VarB3 = c3.b(eVarJ2, aVar2.l(), mVar4, 6);
                        iHashCode4 = Long.hashCode(n1.h.b(mVar4, 0));
                        n1.i0 i0VarF4 = mVar4.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar4, eVarH);
                        function0A4 = aVar3.a();
                        if (mVar4.B() == null) {
                            n1.h.d();
                        }
                        mVar4.k();
                        if (mVar4.z()) {
                            mVar4.T(function0A4);
                        } else {
                            mVar4.g();
                        }
                        mVarA4 = z4.a(mVar4);
                        z4.b(mVarA4, d0VarB3, aVar3.e());
                        z4.b(mVarA4, i0VarF4, aVar3.g());
                        function2B4 = aVar3.b();
                        if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                            mVarA4.G(Integer.valueOf(iHashCode4));
                            mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                        }
                        z4.b(mVarA4, eVarE4, aVar3.f());
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_dine_plan_balance_alert, mVar4, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar4, 48, 124);
                        z2 = false;
                        oa.l(warningText, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar4, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar4, 48, 0, 65532);
                        mVar4 = mVar4;
                        mVar4.i();
                        Unit unit3 = Unit.INSTANCE;
                        mVar4.q();
                    }
                    l3.a(i3.i(aVar, x3.h.h(f2)), mVar4, 6);
                    mVar5 = mVar4;
                    Function0<Unit> function11 = function8;
                    fq.r.c(i3.h(aVar, f3, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f2)), mobileOrderCartFooterModel.getCopy().getReviewOrderSummary(), 0L, function11, false, false, (j3.g3) null, mVar5, ((i3 << 9) & 57344) | 54, 232);
                    l3.a(i3.i(aVar, x3.h.h(f2)), mVar5, 6);
                    String addMoreItems = mobileOrderCartFooterModel.getCopy().getAddMoreItems();
                    n3.m mVarF = nq.c.f();
                    long jD = nq.a.d();
                    long jI = x3.w.i(14);
                    n3.e0 e0VarB = n3.e0.b.b();
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    objN2 = mVar5.N();
                    if (!z3 || objN2 == n1.m.a.a()) {
                        function10 = function9;
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                            public final Object invoke() {
                                return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        function10 = function9;
                    }
                    androidx.compose.ui.e eVarJ3 = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                    zP2 = mVar5.P(mobileOrderCartFooterModel);
                    objN3 = mVar5.N();
                    if (zP2 || objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                            public final Object invoke(Object obj2) {
                                return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    androidx.compose.ui.e eVarC2 = g3.u.c(eVarJ3, (Function1) objN3);
                    Function0<Unit> function12 = function10;
                    mVar2 = mVar5;
                    oa.l(addMoreItems, eVarC2, jD, jI, (n3.z) null, e0VarB, mVarF, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 199680, 0, 130960);
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function4 = function11;
                    function5 = function12;
                } else {
                    mVar2 = mVarA5;
                    mVar2.n();
                    function4 = function2;
                    function5 = function3;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$3(mobileOrderCartFooterModel, function4, function5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function3 = function1;
            i6 = 0;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA5.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN5 = mVarA5.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA5.G(objN5);
                    }
                    function6 = (Function0) objN5;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    objN4 = mVarA5.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA5.G(objN4);
                    }
                    function7 = (Function0) objN4;
                } else {
                    function7 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(269303160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooter (MobileOrderCartFooter.kt:64)");
                }
                obj = null;
                f = 16;
                androidx.compose.ui.e eVarO2 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(24));
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA5, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                n1.i0 i0VarF5 = mVarA5.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA5, eVarO2);
                z2.g.a aVar7 = z2.g.k0;
                function0A = aVar7.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A);
                } else {
                    mVarA5.g();
                }
                mVarA = z4.a(mVarA5);
                z4.b(mVarA, d0VarA2, aVar7.e());
                z4.b(mVarA, i0VarF5, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE5, aVar7.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                additionalInfo = mobileOrderCartFooterModel.getAdditionalInfo();
                if (additionalInfo == null) {
                    mVarA5.s(-2131506180);
                    mVarA5.q();
                    function8 = function6;
                    function9 = function7;
                    f2 = f;
                    i7 = 0;
                    i8 = 20;
                    f3 = 0.0f;
                } else {
                    mVarA5.s(-2131506179);
                    it = additionalInfo.iterator();
                    while (it.hasNext()) {
                        Pair pair2 = (Pair) it.next();
                        androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
                        x2.d0 d0VarB4 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA5, i6);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA5, i6));
                        n1.i0 i0VarF6 = mVarA5.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA5, aVar8);
                        z2.g.a aVar9 = z2.g.k0;
                        function0A2 = aVar9.a();
                        if (mVarA5.B() == null) {
                            n1.h.d();
                        }
                        mVarA5.k();
                        if (mVarA5.z()) {
                            mVarA5.T(function0A2);
                        } else {
                            mVarA5.g();
                        }
                        mVarA2 = z4.a(mVarA5);
                        z4.b(mVarA2, d0VarB4, aVar9.e());
                        z4.b(mVarA2, i0VarF6, aVar9.g());
                        function2B2 = aVar9.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar9.f());
                        g3 g3Var3 = g3.a;
                        n1.m mVar7 = mVarA5;
                        int i11 = i6;
                        oa.l((String) pair2.getFirst(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i6), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar7, 0, 0, 65534);
                        l3.a(f3.d(g3Var3, aVar8, 1.0f, false, 2, (Object) null), mVar7, i11);
                        oa.l((String) pair2.getSecond(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar7, i11), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar7, 0, 0, 65534);
                        mVarA5 = mVar7;
                        mVarA5.i();
                        i6 = i11;
                        obj = null;
                        f = f;
                        it = it;
                        function7 = function7;
                        function6 = function6;
                    }
                    function8 = function6;
                    function9 = function7;
                    f2 = f;
                    i7 = i6;
                    i8 = 20;
                    f3 = 0.0f;
                    mVarA5.q();
                    Unit unit4 = Unit.INSTANCE;
                }
                if (mobileOrderCartFooterModel.getAdditionalInfo() == null) {
                    mVarA5.s(-2130805394);
                } else {
                    mVarA5.s(-2130805393);
                    l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(f2)), mVarA5, 6);
                    Unit unit5 = Unit.INSTANCE;
                }
                mVarA5.q();
                aVar = androidx.compose.ui.e.a;
                jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.e eVarJ4 = jVar.j();
                aVar2 = b2.e.a;
                x2.d0 d0VarB5 = c3.b(eVarJ4, aVar2.l(), mVarA5, i7);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA5, i7));
                n1.i0 i0VarF7 = mVarA5.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA5, aVar);
                aVar3 = z2.g.k0;
                function0A3 = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A3);
                } else {
                    mVarA5.g();
                }
                mVarA3 = z4.a(mVarA5);
                z4.b(mVarA3, d0VarB5, aVar3.e());
                z4.b(mVarA3, i0VarF7, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE7, aVar3.f());
                g3 g3Var4 = g3.a;
                mVar3 = mVarA5;
                oa.l(mobileOrderCartFooterModel.getCopy().getSubtotal(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i7), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 0, 0, 65534);
                l3.a(f3.d(g3Var4, aVar, 1.0f, false, 2, (Object) null), mVar3, i7);
                zP = mVar3.P(mobileOrderCartFooterModel);
                objN = mVar3.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar3.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar3.G(objN);
                }
                androidx.compose.ui.e eVarC3 = g3.u.c(aVar, (Function1) objN);
                subTotalPrice = mobileOrderCartFooterModel.getSubTotalPrice();
                if (subTotalPrice == null) {
                    subTotalPrice = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                oa.l(subTotalPrice, eVarC3, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, ThemeKt.getDisneyUnevenCurrencyTextStyleBig(), mVar3, 0, 1572864, 65532);
                mVar4 = mVar3;
                mVar4.i();
                warningText = mobileOrderCartFooterModel.getWarningText();
                if (warningText == null) {
                    mVar4.s(-2130015080);
                    mVar4.q();
                    z2 = false;
                } else {
                    mVar4.s(-2130015079);
                    l3.a(i3.i(aVar, x3.h.h(i8)), mVar4, 6);
                    androidx.compose.foundation.layout.j.e eVarJ5 = jVar.j();
                    androidx.compose.ui.e eVarH2 = i3.h(aVar, f3, 1, (Object) null);
                    x2.d0 d0VarB6 = c3.b(eVarJ5, aVar2.l(), mVar4, 6);
                    iHashCode4 = Long.hashCode(n1.h.b(mVar4, 0));
                    n1.i0 i0VarF8 = mVar4.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVar4, eVarH2);
                    function0A4 = aVar3.a();
                    if (mVar4.B() == null) {
                        n1.h.d();
                    }
                    mVar4.k();
                    if (mVar4.z()) {
                        mVar4.T(function0A4);
                    } else {
                        mVar4.g();
                    }
                    mVarA4 = z4.a(mVar4);
                    z4.b(mVarA4, d0VarB6, aVar3.e());
                    z4.b(mVarA4, i0VarF8, aVar3.g());
                    function2B4 = aVar3.b();
                    if (mVarA4.z()) {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    } else {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    }
                    z4.b(mVarA4, eVarE8, aVar3.f());
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_dine_plan_balance_alert, mVar4, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar4, 48, 124);
                    z2 = false;
                    oa.l(warningText, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar4, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar4, 48, 0, 65532);
                    mVar4 = mVar4;
                    mVar4.i();
                    Unit unit6 = Unit.INSTANCE;
                    mVar4.q();
                }
                l3.a(i3.i(aVar, x3.h.h(f2)), mVar4, 6);
                mVar5 = mVar4;
                Function0<Unit> function13 = function8;
                fq.r.c(i3.h(aVar, f3, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f2)), mobileOrderCartFooterModel.getCopy().getReviewOrderSummary(), 0L, function13, false, false, (j3.g3) null, mVar5, ((i3 << 9) & 57344) | 54, 232);
                l3.a(i3.i(aVar, x3.h.h(f2)), mVar5, 6);
                String addMoreItems2 = mobileOrderCartFooterModel.getCopy().getAddMoreItems();
                n3.m mVarF2 = nq.c.f();
                long jD2 = nq.a.d();
                long jI2 = x3.w.i(14);
                n3.e0 e0VarB2 = n3.e0.b.b();
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                objN2 = mVar5.N();
                if (z3) {
                    function10 = function9;
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                        public final Object invoke() {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    function10 = function9;
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                        public final Object invoke() {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                        }
                    };
                    mVar5.G(objN2);
                }
                androidx.compose.ui.e eVarJ6 = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                zP2 = mVar5.P(mobileOrderCartFooterModel);
                objN3 = mVar5.N();
                if (zP2) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar5.G(objN3);
                }
                androidx.compose.ui.e eVarC4 = g3.u.c(eVarJ6, (Function1) objN3);
                Function0<Unit> function14 = function10;
                mVar2 = mVar5;
                oa.l(addMoreItems2, eVarC4, jD2, jI2, (n3.z) null, e0VarB2, mVarF2, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 199680, 0, 130960);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function4 = function13;
                function5 = function14;
            } else {
                mVar2 = mVarA5;
                mVar2.n();
                function4 = function2;
                function5 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j
                    public final Object invoke(Object obj2, Object obj3) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$3(mobileOrderCartFooterModel, function4, function5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function0;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                if (mVarA5.P(function3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = 0;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA5.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN5 = mVarA5.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA5.G(objN5);
                    }
                    function6 = (Function0) objN5;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    objN4 = mVarA5.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA5.G(objN4);
                    }
                    function7 = (Function0) objN4;
                } else {
                    function7 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(269303160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooter (MobileOrderCartFooter.kt:64)");
                }
                obj = null;
                f = 16;
                androidx.compose.ui.e eVarO3 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(24));
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA5, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
                n1.i0 i0VarF9 = mVarA5.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA5, eVarO3);
                z2.g.a aVar10 = z2.g.k0;
                function0A = aVar10.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A);
                } else {
                    mVarA5.g();
                }
                mVarA = z4.a(mVarA5);
                z4.b(mVarA, d0VarA3, aVar10.e());
                z4.b(mVarA, i0VarF9, aVar10.g());
                function2B = aVar10.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE9, aVar10.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                additionalInfo = mobileOrderCartFooterModel.getAdditionalInfo();
                if (additionalInfo == null) {
                    mVarA5.s(-2131506180);
                    mVarA5.q();
                    function8 = function6;
                    function9 = function7;
                    f2 = f;
                    i7 = 0;
                    i8 = 20;
                    f3 = 0.0f;
                } else {
                    mVarA5.s(-2131506179);
                    it = additionalInfo.iterator();
                    while (it.hasNext()) {
                        Pair pair3 = (Pair) it.next();
                        androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                        x2.d0 d0VarB7 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA5, i6);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA5, i6));
                        n1.i0 i0VarF10 = mVarA5.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA5, aVar11);
                        z2.g.a aVar12 = z2.g.k0;
                        function0A2 = aVar12.a();
                        if (mVarA5.B() == null) {
                            n1.h.d();
                        }
                        mVarA5.k();
                        if (mVarA5.z()) {
                            mVarA5.T(function0A2);
                        } else {
                            mVarA5.g();
                        }
                        mVarA2 = z4.a(mVarA5);
                        z4.b(mVarA2, d0VarB7, aVar12.e());
                        z4.b(mVarA2, i0VarF10, aVar12.g());
                        function2B2 = aVar12.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE10, aVar12.f());
                        g3 g3Var5 = g3.a;
                        n1.m mVar8 = mVarA5;
                        int i12 = i6;
                        oa.l((String) pair3.getFirst(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i6), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar8, 0, 0, 65534);
                        l3.a(f3.d(g3Var5, aVar11, 1.0f, false, 2, (Object) null), mVar8, i12);
                        oa.l((String) pair3.getSecond(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar8, i12), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar8, 0, 0, 65534);
                        mVarA5 = mVar8;
                        mVarA5.i();
                        i6 = i12;
                        obj = null;
                        f = f;
                        it = it;
                        function7 = function7;
                        function6 = function6;
                    }
                    function8 = function6;
                    function9 = function7;
                    f2 = f;
                    i7 = i6;
                    i8 = 20;
                    f3 = 0.0f;
                    mVarA5.q();
                    Unit unit7 = Unit.INSTANCE;
                }
                if (mobileOrderCartFooterModel.getAdditionalInfo() == null) {
                    mVarA5.s(-2130805394);
                } else {
                    mVarA5.s(-2130805393);
                    l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(f2)), mVarA5, 6);
                    Unit unit8 = Unit.INSTANCE;
                }
                mVarA5.q();
                aVar = androidx.compose.ui.e.a;
                jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.e eVarJ7 = jVar.j();
                aVar2 = b2.e.a;
                x2.d0 d0VarB8 = c3.b(eVarJ7, aVar2.l(), mVarA5, i7);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA5, i7));
                n1.i0 i0VarF11 = mVarA5.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA5, aVar);
                aVar3 = z2.g.k0;
                function0A3 = aVar3.a();
                if (mVarA5.B() == null) {
                    n1.h.d();
                }
                mVarA5.k();
                if (mVarA5.z()) {
                    mVarA5.T(function0A3);
                } else {
                    mVarA5.g();
                }
                mVarA3 = z4.a(mVarA5);
                z4.b(mVarA3, d0VarB8, aVar3.e());
                z4.b(mVarA3, i0VarF11, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE11, aVar3.f());
                g3 g3Var6 = g3.a;
                mVar3 = mVarA5;
                oa.l(mobileOrderCartFooterModel.getCopy().getSubtotal(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i7), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 0, 0, 65534);
                l3.a(f3.d(g3Var6, aVar, 1.0f, false, 2, (Object) null), mVar3, i7);
                zP = mVar3.P(mobileOrderCartFooterModel);
                objN = mVar3.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar3.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar3.G(objN);
                }
                androidx.compose.ui.e eVarC5 = g3.u.c(aVar, (Function1) objN);
                subTotalPrice = mobileOrderCartFooterModel.getSubTotalPrice();
                if (subTotalPrice == null) {
                    subTotalPrice = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                oa.l(subTotalPrice, eVarC5, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, ThemeKt.getDisneyUnevenCurrencyTextStyleBig(), mVar3, 0, 1572864, 65532);
                mVar4 = mVar3;
                mVar4.i();
                warningText = mobileOrderCartFooterModel.getWarningText();
                if (warningText == null) {
                    mVar4.s(-2130015080);
                    mVar4.q();
                    z2 = false;
                } else {
                    mVar4.s(-2130015079);
                    l3.a(i3.i(aVar, x3.h.h(i8)), mVar4, 6);
                    androidx.compose.foundation.layout.j.e eVarJ8 = jVar.j();
                    androidx.compose.ui.e eVarH3 = i3.h(aVar, f3, 1, (Object) null);
                    x2.d0 d0VarB9 = c3.b(eVarJ8, aVar2.l(), mVar4, 6);
                    iHashCode4 = Long.hashCode(n1.h.b(mVar4, 0));
                    n1.i0 i0VarF12 = mVar4.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVar4, eVarH3);
                    function0A4 = aVar3.a();
                    if (mVar4.B() == null) {
                        n1.h.d();
                    }
                    mVar4.k();
                    if (mVar4.z()) {
                        mVar4.T(function0A4);
                    } else {
                        mVar4.g();
                    }
                    mVarA4 = z4.a(mVar4);
                    z4.b(mVarA4, d0VarB9, aVar3.e());
                    z4.b(mVarA4, i0VarF12, aVar3.g());
                    function2B4 = aVar3.b();
                    if (mVarA4.z()) {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    } else {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    }
                    z4.b(mVarA4, eVarE12, aVar3.f());
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_dine_plan_balance_alert, mVar4, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar4, 48, 124);
                    z2 = false;
                    oa.l(warningText, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar4, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar4, 48, 0, 65532);
                    mVar4 = mVar4;
                    mVar4.i();
                    Unit unit9 = Unit.INSTANCE;
                    mVar4.q();
                }
                l3.a(i3.i(aVar, x3.h.h(f2)), mVar4, 6);
                mVar5 = mVar4;
                Function0<Unit> function15 = function8;
                fq.r.c(i3.h(aVar, f3, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f2)), mobileOrderCartFooterModel.getCopy().getReviewOrderSummary(), 0L, function15, false, false, (j3.g3) null, mVar5, ((i3 << 9) & 57344) | 54, 232);
                l3.a(i3.i(aVar, x3.h.h(f2)), mVar5, 6);
                String addMoreItems3 = mobileOrderCartFooterModel.getCopy().getAddMoreItems();
                n3.m mVarF3 = nq.c.f();
                long jD3 = nq.a.d();
                long jI3 = x3.w.i(14);
                n3.e0 e0VarB3 = n3.e0.b.b();
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                objN2 = mVar5.N();
                if (z3) {
                    function10 = function9;
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                        public final Object invoke() {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    function10 = function9;
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                        public final Object invoke() {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                        }
                    };
                    mVar5.G(objN2);
                }
                androidx.compose.ui.e eVarJ9 = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                zP2 = mVar5.P(mobileOrderCartFooterModel);
                objN3 = mVar5.N();
                if (zP2) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                        }
                    };
                    mVar5.G(objN3);
                }
                androidx.compose.ui.e eVarC6 = g3.u.c(eVarJ9, (Function1) objN3);
                Function0<Unit> function16 = function10;
                mVar2 = mVar5;
                oa.l(addMoreItems3, eVarC6, jD3, jI3, (n3.z) null, e0VarB3, mVarF3, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 199680, 0, 130960);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function4 = function15;
                function5 = function16;
            } else {
                mVar2 = mVarA5;
                mVar2.n();
                function4 = function2;
                function5 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j
                    public final Object invoke(Object obj2, Object obj3) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$3(mobileOrderCartFooterModel, function4, function5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i6 = 0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA5.e(z, i3 & 1)) {
            if (i9 != 0) {
                objN5 = mVarA5.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA5.G(objN5);
                }
                function6 = (Function0) objN5;
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                objN4 = mVarA5.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA5.G(objN4);
                }
                function7 = (Function0) objN4;
            } else {
                function7 = function3;
            }
            if (n1.w.P()) {
                n1.w.Y(269303160, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooter (MobileOrderCartFooter.kt:64)");
            }
            obj = null;
            f = 16;
            androidx.compose.ui.e eVarO4 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(24));
            x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA5, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA5, 0));
            n1.i0 i0VarF13 = mVarA5.f();
            androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA5, eVarO4);
            z2.g.a aVar13 = z2.g.k0;
            function0A = aVar13.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A);
            } else {
                mVarA5.g();
            }
            mVarA = z4.a(mVarA5);
            z4.b(mVarA, d0VarA4, aVar13.e());
            z4.b(mVarA, i0VarF13, aVar13.g());
            function2B = aVar13.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE13, aVar13.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            additionalInfo = mobileOrderCartFooterModel.getAdditionalInfo();
            if (additionalInfo == null) {
                mVarA5.s(-2131506180);
                mVarA5.q();
                function8 = function6;
                function9 = function7;
                f2 = f;
                i7 = 0;
                i8 = 20;
                f3 = 0.0f;
            } else {
                mVarA5.s(-2131506179);
                it = additionalInfo.iterator();
                while (it.hasNext()) {
                    Pair pair4 = (Pair) it.next();
                    androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.a;
                    x2.d0 d0VarB10 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA5, i6);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA5, i6));
                    n1.i0 i0VarF14 = mVarA5.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA5, aVar14);
                    z2.g.a aVar15 = z2.g.k0;
                    function0A2 = aVar15.a();
                    if (mVarA5.B() == null) {
                        n1.h.d();
                    }
                    mVarA5.k();
                    if (mVarA5.z()) {
                        mVarA5.T(function0A2);
                    } else {
                        mVarA5.g();
                    }
                    mVarA2 = z4.a(mVarA5);
                    z4.b(mVarA2, d0VarB10, aVar15.e());
                    z4.b(mVarA2, i0VarF14, aVar15.g());
                    function2B2 = aVar15.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar15.f());
                    g3 g3Var7 = g3.a;
                    n1.m mVar9 = mVarA5;
                    int i13 = i6;
                    oa.l((String) pair4.getFirst(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i6), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar9, 0, 0, 65534);
                    l3.a(f3.d(g3Var7, aVar14, 1.0f, false, 2, (Object) null), mVar9, i13);
                    oa.l((String) pair4.getSecond(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar9, i13), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar9, 0, 0, 65534);
                    mVarA5 = mVar9;
                    mVarA5.i();
                    i6 = i13;
                    obj = null;
                    f = f;
                    it = it;
                    function7 = function7;
                    function6 = function6;
                }
                function8 = function6;
                function9 = function7;
                f2 = f;
                i7 = i6;
                i8 = 20;
                f3 = 0.0f;
                mVarA5.q();
                Unit unit10 = Unit.INSTANCE;
            }
            if (mobileOrderCartFooterModel.getAdditionalInfo() == null) {
                mVarA5.s(-2130805394);
            } else {
                mVarA5.s(-2130805393);
                l3.a(i3.i(androidx.compose.ui.e.a, x3.h.h(f2)), mVarA5, 6);
                Unit unit11 = Unit.INSTANCE;
            }
            mVarA5.q();
            aVar = androidx.compose.ui.e.a;
            jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ10 = jVar.j();
            aVar2 = b2.e.a;
            x2.d0 d0VarB11 = c3.b(eVarJ10, aVar2.l(), mVarA5, i7);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA5, i7));
            n1.i0 i0VarF15 = mVarA5.f();
            androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA5, aVar);
            aVar3 = z2.g.k0;
            function0A3 = aVar3.a();
            if (mVarA5.B() == null) {
                n1.h.d();
            }
            mVarA5.k();
            if (mVarA5.z()) {
                mVarA5.T(function0A3);
            } else {
                mVarA5.g();
            }
            mVarA3 = z4.a(mVarA5);
            z4.b(mVarA3, d0VarB11, aVar3.e());
            z4.b(mVarA3, i0VarF15, aVar3.g());
            function2B3 = aVar3.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE15, aVar3.f());
            g3 g3Var8 = g3.a;
            mVar3 = mVarA5;
            oa.l(mobileOrderCartFooterModel.getCopy().getSubtotal(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVarA5, i7), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 0, 0, 65534);
            l3.a(f3.d(g3Var8, aVar, 1.0f, false, 2, (Object) null), mVar3, i7);
            zP = mVar3.P(mobileOrderCartFooterModel);
            objN = mVar3.N();
            if (zP) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                    public final Object invoke(Object obj2) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                    }
                };
                mVar3.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g
                    public final Object invoke(Object obj2) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$2$0$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                    }
                };
                mVar3.G(objN);
            }
            androidx.compose.ui.e eVarC7 = g3.u.c(aVar, (Function1) objN);
            subTotalPrice = mobileOrderCartFooterModel.getSubTotalPrice();
            if (subTotalPrice == null) {
                subTotalPrice = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            oa.l(subTotalPrice, eVarC7, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, ThemeKt.getDisneyUnevenCurrencyTextStyleBig(), mVar3, 0, 1572864, 65532);
            mVar4 = mVar3;
            mVar4.i();
            warningText = mobileOrderCartFooterModel.getWarningText();
            if (warningText == null) {
                mVar4.s(-2130015080);
                mVar4.q();
                z2 = false;
            } else {
                mVar4.s(-2130015079);
                l3.a(i3.i(aVar, x3.h.h(i8)), mVar4, 6);
                androidx.compose.foundation.layout.j.e eVarJ11 = jVar.j();
                androidx.compose.ui.e eVarH4 = i3.h(aVar, f3, 1, (Object) null);
                x2.d0 d0VarB12 = c3.b(eVarJ11, aVar2.l(), mVar4, 6);
                iHashCode4 = Long.hashCode(n1.h.b(mVar4, 0));
                n1.i0 i0VarF16 = mVar4.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVar4, eVarH4);
                function0A4 = aVar3.a();
                if (mVar4.B() == null) {
                    n1.h.d();
                }
                mVar4.k();
                if (mVar4.z()) {
                    mVar4.T(function0A4);
                } else {
                    mVar4.g();
                }
                mVarA4 = z4.a(mVar4);
                z4.b(mVarA4, d0VarB12, aVar3.e());
                z4.b(mVarA4, i0VarF16, aVar3.g());
                function2B4 = aVar3.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA4, eVarE16, aVar3.f());
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_dine_plan_balance_alert, mVar4, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar4, 48, 124);
                z2 = false;
                oa.l(warningText, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar4, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar4, 48, 0, 65532);
                mVar4 = mVar4;
                mVar4.i();
                Unit unit12 = Unit.INSTANCE;
                mVar4.q();
            }
            l3.a(i3.i(aVar, x3.h.h(f2)), mVar4, 6);
            mVar5 = mVar4;
            Function0<Unit> function17 = function8;
            fq.r.c(i3.h(aVar, f3, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f2)), mobileOrderCartFooterModel.getCopy().getReviewOrderSummary(), 0L, function17, false, false, (j3.g3) null, mVar5, ((i3 << 9) & 57344) | 54, 232);
            l3.a(i3.i(aVar, x3.h.h(f2)), mVar5, 6);
            String addMoreItems4 = mobileOrderCartFooterModel.getCopy().getAddMoreItems();
            n3.m mVarF4 = nq.c.f();
            long jD4 = nq.a.d();
            long jI4 = x3.w.i(14);
            n3.e0 e0VarB4 = n3.e0.b.b();
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = z2;
            }
            objN2 = mVar5.N();
            if (z3) {
                function10 = function9;
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                    public final Object invoke() {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                    }
                };
                mVar5.G(objN2);
            } else {
                function10 = function9;
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h
                    public final Object invoke() {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$4$0(function10);
                    }
                };
                mVar5.G(objN2);
            }
            androidx.compose.ui.e eVarJ12 = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
            zP2 = mVar5.P(mobileOrderCartFooterModel);
            objN3 = mVar5.N();
            if (zP2) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                    public final Object invoke(Object obj2) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                    }
                };
                mVar5.G(objN3);
            } else {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i
                    public final Object invoke(Object obj2) {
                        return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$2$5$0(mobileOrderCartFooterModel, (g3.g0) obj2);
                    }
                };
                mVar5.G(objN3);
            }
            androidx.compose.ui.e eVarC8 = g3.u.c(eVarJ12, (Function1) objN3);
            Function0<Unit> function18 = function10;
            mVar2 = mVar5;
            oa.l(addMoreItems4, eVarC8, jD4, jI4, (n3.z) null, e0VarB4, mVarF4, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 199680, 0, 130960);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function4 = function17;
            function5 = function18;
        } else {
            mVar2 = mVarA5;
            mVar2.n();
            function4 = function2;
            function5 = function3;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j
                public final Object invoke(Object obj2, Object obj3) {
                    return MobileOrderCartFooterKt.MobileOrderCartFooter$lambda$3(mobileOrderCartFooterModel, function4, function5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartFooter$lambda$2$2$0$0(MobileOrderCartFooterModel mobileOrderCartFooterModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderCartFooterModel.getPriceContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartFooter$lambda$2$4$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartFooter$lambda$2$5$0(MobileOrderCartFooterModel mobileOrderCartFooterModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mobileOrderCartFooterModel.getCopy().getAddMoreItems());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartFooter$lambda$3(MobileOrderCartFooterModel mobileOrderCartFooterModel, Function0 function0, Function0 function1, int i, int i2, n1.m mVar, int i3) {
        MobileOrderCartFooter(mobileOrderCartFooterModel, function0, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartFooterPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1319245608);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1319245608, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooterPreview (MobileOrderCartFooter.kt:158)");
            }
            MobileOrderCartFooter(new MobileOrderCartFooterModel("$4.99", null, null, null, new MobileOrderCartFooterCopy("Subtotal", "Review Order Summary", "Add More Items"), 14, null), null, null, mVarA, 0, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartFooterKt.MobileOrderCartFooterPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartFooterPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartFooterPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
