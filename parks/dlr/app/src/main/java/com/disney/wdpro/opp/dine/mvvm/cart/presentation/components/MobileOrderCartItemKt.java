package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0099\u0001\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u000228\b\u0002\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "model", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkp/e;", "action", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onEdit", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newQuantity", "onQuantityChanged", "Lkotlin/Function0;", "onClick", "MobileOrderCartItem", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "MobileOrderCartItemPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItem.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1282#2,6:181\n1282#2,6:187\n1282#2,6:231\n1282#2,6:335\n1282#2,6:341\n1282#2,6:347\n113#3:193\n113#3:274\n113#3:275\n113#3:329\n113#3:330\n87#4:194\n84#4,9:195\n87#4:276\n84#4,9:277\n94#4:324\n94#4:334\n80#5,6:204\n87#5,3:219\n90#5,2:228\n80#5,6:247\n87#5,3:262\n90#5,2:271\n80#5,6:286\n87#5,3:301\n90#5,2:310\n94#5:323\n94#5:327\n94#5:333\n391#6,9:210\n400#6:230\n391#6,9:253\n400#6:273\n391#6,9:292\n400#6:312\n401#6,2:321\n401#6,2:325\n401#6,2:331\n4360#7,6:222\n4360#7,6:265\n4360#7,6:304\n99#8:237\n96#8,9:238\n106#8:328\n1869#9,2:313\n1869#9,2:315\n1869#9,2:317\n1869#9,2:319\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItem.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemKt\n*L\n54#1:181,6\n55#1:187,6\n66#1:231,6\n173#1:335,6\n177#1:341,6\n174#1:347,6\n62#1:193\n76#1:274\n77#1:275\n116#1:329\n118#1:330\n58#1:194\n58#1:195,9\n79#1:276\n79#1:277,9\n79#1:324\n58#1:334\n58#1:204,6\n58#1:219,3\n58#1:228,2\n65#1:247,6\n65#1:262,3\n65#1:271,2\n79#1:286,6\n79#1:301,3\n79#1:310,2\n79#1:323\n65#1:327\n58#1:333\n58#1:210,9\n58#1:230\n65#1:253,9\n65#1:273\n79#1:292,9\n79#1:312\n79#1:321,2\n65#1:325,2\n58#1:331,2\n58#1:222,6\n65#1:265,6\n79#1:304,6\n65#1:237\n65#1:238,9\n65#1:328\n91#1:313,2\n97#1:315,2\n103#1:317,2\n108#1:319,2\n*E\n"})
public final class MobileOrderCartItemKt {
    /* JADX WARN: Code duplicated, block: B:101:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0303  */
    /* JADX WARN: Code duplicated, block: B:112:0x030f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0319  */
    /* JADX WARN: Code duplicated, block: B:116:0x0328 A[LOOP:2: B:114:0x0322->B:116:0x0328, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x033b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0347  */
    /* JADX WARN: Code duplicated, block: B:122:0x0351  */
    /* JADX WARN: Code duplicated, block: B:125:0x0360 A[LOOP:3: B:123:0x035a->B:125:0x0360, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0378  */
    /* JADX WARN: Code duplicated, block: B:131:0x0382  */
    /* JADX WARN: Code duplicated, block: B:134:0x0394 A[LOOP:1: B:132:0x038e->B:134:0x0394, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:139:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c5 A[LOOP:0: B:140:0x03bf->B:142:0x03c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x041f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0424  */
    /* JADX WARN: Code duplicated, block: B:151:0x042f  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0208  */
    /* JADX WARN: Code duplicated, block: B:95:0x0225  */
    /* JADX WARN: Code duplicated, block: B:98:0x029c  */
    public static final void MobileOrderCartItem(@NotNull final MobileOrderCartItemModel mobileOrderCartItemModel, @Nullable Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function2, @Nullable Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function3, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function4;
        int i4;
        Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function5;
        int i5;
        boolean z;
        final Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function6;
        final Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function7;
        w3 w3VarC;
        Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function8;
        Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function9;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        boolean z2;
        Object objN;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        String itemImage;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        List<MobileOrderCartItemModifierModel> itemModifiers;
        Iterator<T> it;
        List<MobileOrderCartItemPromoModel> itemPromos;
        Iterator<T> it2;
        List<MobileOrderCartItemComboModifierModel> itemComboModifiers;
        Iterator<T> it3;
        List<MobileOrderCartItemModifierModel> itemModifiers2;
        Iterator<T> it4;
        Object objN2;
        Object objN3;
        int i6;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA4 = mVar.A(-1902244384);
        if ((i & 6) == 0) {
            i3 = (mVarA4.P(mobileOrderCartItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function4 = function2;
                i3 |= mVarA4.P(function4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function5 = function3;
                    if (mVarA4.P(function5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (mVarA4.P(function0)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA4.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        objN3 = mVarA4.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e0
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderCartItemKt.MobileOrderCartItem$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                                }
                            };
                            mVarA4.G(objN3);
                        }
                        function8 = (Function2) objN3;
                    } else {
                        function8 = function4;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA4.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f0
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderCartItemKt.MobileOrderCartItem$lambda$1$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                }
                            };
                            mVarA4.G(objN2);
                        }
                        function9 = (Function2) objN2;
                    } else {
                        function9 = function5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1902244384, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItem (MobileOrderCartItem.kt:56)");
                    }
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
                    androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                    float f = 16;
                    androidx.compose.ui.e eVarB = androidx.compose.foundation.q0.b(androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(eVarH, aVar2.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(f)), false, (f0.m) null, 2, (Object) null);
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                    b2.e.a aVar3 = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar3.k(), mVarA4, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF = mVarA4.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVarB);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A);
                    } else {
                        mVarA4.g();
                    }
                    mVarA = z4.a(mVarA4);
                    z4.b(mVarA, d0VarA, aVar4.e());
                    z4.b(mVarA, i0VarF, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar4.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA4.N();
                    if (z2 || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                            public final Object invoke() {
                                return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                            }
                        };
                        mVarA4.G(objN);
                    }
                    androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                    x2.d0 d0VarB = c3.b(jVar.j(), aVar3.l(), mVarA4, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF2 = mVarA4.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, eVarJ);
                    function0A2 = aVar4.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A2);
                    } else {
                        mVarA4.g();
                    }
                    mVarA2 = z4.a(mVarA4);
                    z4.b(mVarA2, d0VarB, aVar4.e());
                    z4.b(mVarA2, i0VarF2, aVar4.g());
                    function2B2 = aVar4.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar4.f());
                    g3 g3Var = g3.a;
                    itemImage = mobileOrderCartItemModel.getItemImage();
                    if (itemImage == null) {
                        itemImage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function10 = function8;
                    int i8 = i3;
                    com.disney.wdpro.fnb.commons.compose.ui.components.location.g.b(i3.r(androidx.compose.foundation.layout.p2.r(aVar, 0.0f, x3.h.h(10), x3.h.h(f), 0.0f, 9, (Object) null), x3.h.h(80)), itemImage, R.drawable.ic_product_placeholder, (Integer) null, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, mVarA4, 24582, 8);
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar3.g(), mVarA4, 48);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF3 = mVarA4.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, eVarD);
                    function0A3 = aVar4.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarA2, aVar4.e());
                    z4.b(mVarA3, i0VarF3, aVar4.g());
                    function2B3 = aVar4.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE3, aVar4.f());
                    MobileOrderCartItemTitleKt.MobileOrderCartItemTitle(mobileOrderCartItemModel.getItemName(), mobileOrderCartItemModel.getItemPrice(), mobileOrderCartItemModel.getItemPriceForAccessibility(), mVarA4, 0);
                    if (mobileOrderCartItemModel.isComboMeal()) {
                        mVarA4.s(1945836372);
                        itemModifiers2 = mobileOrderCartItemModel.getItemModifiers();
                        if (itemModifiers2 == null) {
                            mVarA4.s(1945836371);
                            mVarA4.q();
                        } else {
                            mVarA4.s(1945836372);
                            it4 = itemModifiers2.iterator();
                            while (it4.hasNext()) {
                                MobileOrderComboMealCartItemModifierKt.MobileOrderComboMealCartItemModifier((MobileOrderCartItemModifierModel) it4.next(), mVarA4, 0);
                            }
                            mVarA4.q();
                            Unit unit = Unit.INSTANCE;
                        }
                        mVarA4.q();
                    } else {
                        mVarA4.s(1946059293);
                        itemModifiers = mobileOrderCartItemModel.getItemModifiers();
                        if (itemModifiers == null) {
                            mVarA4.s(1946059292);
                            mVarA4.q();
                        } else {
                            mVarA4.s(1946059293);
                            it = itemModifiers.iterator();
                            while (it.hasNext()) {
                                MobileOrderCartItemModifierKt.MobileOrderCartItemModifier((MobileOrderCartItemModifierModel) it.next(), mVarA4, 0);
                            }
                            mVarA4.q();
                            Unit unit2 = Unit.INSTANCE;
                        }
                        mVarA4.q();
                    }
                    itemPromos = mobileOrderCartItemModel.getItemPromos();
                    if (itemPromos == null) {
                        mVarA4.s(1946259087);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1946259088);
                        it2 = itemPromos.iterator();
                        while (it2.hasNext()) {
                            MobileOrderCartItemPromoKt.MobileOrderCartItemPromo((MobileOrderCartItemPromoModel) it2.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit3 = Unit.INSTANCE;
                    }
                    itemComboModifiers = mobileOrderCartItemModel.getItemComboModifiers();
                    if (itemComboModifiers == null) {
                        mVarA4.s(1946430951);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1946430952);
                        it3 = itemComboModifiers.iterator();
                        while (it3.hasNext()) {
                            MobileOrderCartItemComboModifierKt.MobileOrderCartItemComboModifier((MobileOrderCartItemComboModifierModel) it3.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    mVarA4.i();
                    mVarA4.i();
                    androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                    l3.a(i3.r(aVar5, x3.h.h(f)), mVarA4, 6);
                    c1.h1.b((androidx.compose.ui.e) null, 0L, 0.0f, 0.0f, mVarA4, 0, 15);
                    l3.a(i3.r(aVar5, x3.h.h(f)), mVarA4, 6);
                    function6 = function10;
                    Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function11 = function9;
                    MobileOrderCartItemFooterKt.MobileOrderCartItemFooter(mobileOrderCartItemModel, function11, function6, mVarA4, (i8 & 14) | ((i8 >> 3) & 112) | ((i8 << 3) & 896), 0);
                    mVarA4.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function7 = function11;
                } else {
                    mVarA4.n();
                    function6 = function4;
                    function7 = function5;
                }
                w3VarC = mVarA4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h0
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$3(mobileOrderCartItemModel, function6, function7, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function5 = function3;
            if ((i & 3072) == 0) {
                if (mVarA4.P(function0)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i7 != 0) {
                    objN3 = mVarA4.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemKt.MobileOrderCartItem$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    function8 = (Function2) objN3;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    objN2 = mVarA4.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f0
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemKt.MobileOrderCartItem$lambda$1$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    function9 = (Function2) objN2;
                } else {
                    function9 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1902244384, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItem (MobileOrderCartItem.kt:56)");
                }
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH2 = i3.h(aVar6, 0.0f, 1, (Object) null);
                androidx.compose.ui.graphics.i0.a aVar7 = androidx.compose.ui.graphics.i0.b;
                float f2 = 16;
                androidx.compose.ui.e eVarB2 = androidx.compose.foundation.q0.b(androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(eVarH2, aVar7.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f2), x3.h.h(f2)), false, (f0.m) null, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                b2.e.a aVar8 = b2.e.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(mVarK2, aVar8.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF4 = mVarA4.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVarB2);
                z2.g.a aVar9 = z2.g.k0;
                function0A = aVar9.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA3, aVar9.e());
                z4.b(mVarA, i0VarF4, aVar9.g());
                function2B = aVar9.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar9.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                        public final Object invoke() {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                        public final Object invoke() {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(aVar6, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                x2.d0 d0VarB2 = c3.b(jVar2.j(), aVar8.l(), mVarA4, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF5 = mVarA4.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVarJ2);
                function0A2 = aVar9.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarB2, aVar9.e());
                z4.b(mVarA2, i0VarF5, aVar9.g());
                function2B2 = aVar9.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE5, aVar9.f());
                g3 g3Var2 = g3.a;
                itemImage = mobileOrderCartItemModel.getItemImage();
                if (itemImage == null) {
                    itemImage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function12 = function8;
                int i9 = i3;
                com.disney.wdpro.fnb.commons.compose.ui.components.location.g.b(i3.r(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, x3.h.h(10), x3.h.h(f2), 0.0f, 9, (Object) null), x3.h.h(80)), itemImage, R.drawable.ic_product_placeholder, (Integer) null, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, mVarA4, 24582, 8);
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(i3.h(aVar6, 0.0f, 1, (Object) null), aVar7.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar2.k(), aVar8.g(), mVarA4, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF6 = mVarA4.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA4, eVarD2);
                function0A3 = aVar9.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarA4, aVar9.e());
                z4.b(mVarA3, i0VarF6, aVar9.g());
                function2B3 = aVar9.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE6, aVar9.f());
                MobileOrderCartItemTitleKt.MobileOrderCartItemTitle(mobileOrderCartItemModel.getItemName(), mobileOrderCartItemModel.getItemPrice(), mobileOrderCartItemModel.getItemPriceForAccessibility(), mVarA4, 0);
                if (mobileOrderCartItemModel.isComboMeal()) {
                    mVarA4.s(1945836372);
                    itemModifiers2 = mobileOrderCartItemModel.getItemModifiers();
                    if (itemModifiers2 == null) {
                        mVarA4.s(1945836371);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1945836372);
                        it4 = itemModifiers2.iterator();
                        while (it4.hasNext()) {
                            MobileOrderComboMealCartItemModifierKt.MobileOrderComboMealCartItemModifier((MobileOrderCartItemModifierModel) it4.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit5 = Unit.INSTANCE;
                    }
                    mVarA4.q();
                } else {
                    mVarA4.s(1946059293);
                    itemModifiers = mobileOrderCartItemModel.getItemModifiers();
                    if (itemModifiers == null) {
                        mVarA4.s(1946059292);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1946059293);
                        it = itemModifiers.iterator();
                        while (it.hasNext()) {
                            MobileOrderCartItemModifierKt.MobileOrderCartItemModifier((MobileOrderCartItemModifierModel) it.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    mVarA4.q();
                }
                itemPromos = mobileOrderCartItemModel.getItemPromos();
                if (itemPromos == null) {
                    mVarA4.s(1946259087);
                    mVarA4.q();
                } else {
                    mVarA4.s(1946259088);
                    it2 = itemPromos.iterator();
                    while (it2.hasNext()) {
                        MobileOrderCartItemPromoKt.MobileOrderCartItemPromo((MobileOrderCartItemPromoModel) it2.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit7 = Unit.INSTANCE;
                }
                itemComboModifiers = mobileOrderCartItemModel.getItemComboModifiers();
                if (itemComboModifiers == null) {
                    mVarA4.s(1946430951);
                    mVarA4.q();
                } else {
                    mVarA4.s(1946430952);
                    it3 = itemComboModifiers.iterator();
                    while (it3.hasNext()) {
                        MobileOrderCartItemComboModifierKt.MobileOrderCartItemComboModifier((MobileOrderCartItemComboModifierModel) it3.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit8 = Unit.INSTANCE;
                }
                mVarA4.i();
                mVarA4.i();
                androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
                l3.a(i3.r(aVar10, x3.h.h(f2)), mVarA4, 6);
                c1.h1.b((androidx.compose.ui.e) null, 0L, 0.0f, 0.0f, mVarA4, 0, 15);
                l3.a(i3.r(aVar10, x3.h.h(f2)), mVarA4, 6);
                function6 = function12;
                Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function13 = function9;
                MobileOrderCartItemFooterKt.MobileOrderCartItemFooter(mobileOrderCartItemModel, function13, function6, mVarA4, (i9 & 14) | ((i9 >> 3) & 112) | ((i9 << 3) & 896), 0);
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = function13;
            } else {
                mVarA4.n();
                function6 = function4;
                function7 = function5;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemKt.MobileOrderCartItem$lambda$3(mobileOrderCartItemModel, function6, function7, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function4 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function5 = function3;
                if (mVarA4.P(function5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (mVarA4.P(function0)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i7 != 0) {
                    objN3 = mVarA4.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemKt.MobileOrderCartItem$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                            }
                        };
                        mVarA4.G(objN3);
                    }
                    function8 = (Function2) objN3;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    objN2 = mVarA4.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f0
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemKt.MobileOrderCartItem$lambda$1$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA4.G(objN2);
                    }
                    function9 = (Function2) objN2;
                } else {
                    function9 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1902244384, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItem (MobileOrderCartItem.kt:56)");
                }
                androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH3 = i3.h(aVar11, 0.0f, 1, (Object) null);
                androidx.compose.ui.graphics.i0.a aVar12 = androidx.compose.ui.graphics.i0.b;
                float f3 = 16;
                androidx.compose.ui.e eVarB3 = androidx.compose.foundation.q0.b(androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(eVarH3, aVar12.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f3), x3.h.h(f3)), false, (f0.m) null, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
                b2.e.a aVar13 = b2.e.a;
                x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(mVarK3, aVar13.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF7 = mVarA4.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA4, eVarB3);
                z2.g.a aVar14 = z2.g.k0;
                function0A = aVar14.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA5, aVar14.e());
                z4.b(mVarA, i0VarF7, aVar14.g());
                function2B = aVar14.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar14.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                        public final Object invoke() {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                        }
                    };
                    mVarA4.G(objN);
                } else {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                        public final Object invoke() {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                        }
                    };
                    mVarA4.G(objN);
                }
                androidx.compose.ui.e eVarJ3 = androidx.compose.foundation.z.j(aVar11, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                x2.d0 d0VarB3 = c3.b(jVar3.j(), aVar13.l(), mVarA4, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF8 = mVarA4.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA4, eVarJ3);
                function0A2 = aVar14.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarB3, aVar14.e());
                z4.b(mVarA2, i0VarF8, aVar14.g());
                function2B2 = aVar14.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE8, aVar14.f());
                g3 g3Var3 = g3.a;
                itemImage = mobileOrderCartItemModel.getItemImage();
                if (itemImage == null) {
                    itemImage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function14 = function8;
                int i10 = i3;
                com.disney.wdpro.fnb.commons.compose.ui.components.location.g.b(i3.r(androidx.compose.foundation.layout.p2.r(aVar11, 0.0f, x3.h.h(10), x3.h.h(f3), 0.0f, 9, (Object) null), x3.h.h(80)), itemImage, R.drawable.ic_product_placeholder, (Integer) null, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, mVarA4, 24582, 8);
                androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(i3.h(aVar11, 0.0f, 1, (Object) null), aVar12.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(jVar3.k(), aVar13.g(), mVarA4, 48);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF9 = mVarA4.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA4, eVarD3);
                function0A3 = aVar14.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarA6, aVar14.e());
                z4.b(mVarA3, i0VarF9, aVar14.g());
                function2B3 = aVar14.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE9, aVar14.f());
                MobileOrderCartItemTitleKt.MobileOrderCartItemTitle(mobileOrderCartItemModel.getItemName(), mobileOrderCartItemModel.getItemPrice(), mobileOrderCartItemModel.getItemPriceForAccessibility(), mVarA4, 0);
                if (mobileOrderCartItemModel.isComboMeal()) {
                    mVarA4.s(1945836372);
                    itemModifiers2 = mobileOrderCartItemModel.getItemModifiers();
                    if (itemModifiers2 == null) {
                        mVarA4.s(1945836371);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1945836372);
                        it4 = itemModifiers2.iterator();
                        while (it4.hasNext()) {
                            MobileOrderComboMealCartItemModifierKt.MobileOrderComboMealCartItemModifier((MobileOrderCartItemModifierModel) it4.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit9 = Unit.INSTANCE;
                    }
                    mVarA4.q();
                } else {
                    mVarA4.s(1946059293);
                    itemModifiers = mobileOrderCartItemModel.getItemModifiers();
                    if (itemModifiers == null) {
                        mVarA4.s(1946059292);
                        mVarA4.q();
                    } else {
                        mVarA4.s(1946059293);
                        it = itemModifiers.iterator();
                        while (it.hasNext()) {
                            MobileOrderCartItemModifierKt.MobileOrderCartItemModifier((MobileOrderCartItemModifierModel) it.next(), mVarA4, 0);
                        }
                        mVarA4.q();
                        Unit unit10 = Unit.INSTANCE;
                    }
                    mVarA4.q();
                }
                itemPromos = mobileOrderCartItemModel.getItemPromos();
                if (itemPromos == null) {
                    mVarA4.s(1946259087);
                    mVarA4.q();
                } else {
                    mVarA4.s(1946259088);
                    it2 = itemPromos.iterator();
                    while (it2.hasNext()) {
                        MobileOrderCartItemPromoKt.MobileOrderCartItemPromo((MobileOrderCartItemPromoModel) it2.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit11 = Unit.INSTANCE;
                }
                itemComboModifiers = mobileOrderCartItemModel.getItemComboModifiers();
                if (itemComboModifiers == null) {
                    mVarA4.s(1946430951);
                    mVarA4.q();
                } else {
                    mVarA4.s(1946430952);
                    it3 = itemComboModifiers.iterator();
                    while (it3.hasNext()) {
                        MobileOrderCartItemComboModifierKt.MobileOrderCartItemComboModifier((MobileOrderCartItemComboModifierModel) it3.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit12 = Unit.INSTANCE;
                }
                mVarA4.i();
                mVarA4.i();
                androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                l3.a(i3.r(aVar15, x3.h.h(f3)), mVarA4, 6);
                c1.h1.b((androidx.compose.ui.e) null, 0L, 0.0f, 0.0f, mVarA4, 0, 15);
                l3.a(i3.r(aVar15, x3.h.h(f3)), mVarA4, 6);
                function6 = function14;
                Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function15 = function9;
                MobileOrderCartItemFooterKt.MobileOrderCartItemFooter(mobileOrderCartItemModel, function15, function6, mVarA4, (i10 & 14) | ((i10 >> 3) & 112) | ((i10 << 3) & 896), 0);
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = function15;
            } else {
                mVarA4.n();
                function6 = function4;
                function7 = function5;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemKt.MobileOrderCartItem$lambda$3(mobileOrderCartItemModel, function6, function7, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function5 = function3;
        if ((i & 3072) == 0) {
            if (mVarA4.P(function0)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i7 != 0) {
                objN3 = mVarA4.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                        }
                    };
                    mVarA4.G(objN3);
                }
                function8 = (Function2) objN3;
            } else {
                function8 = function4;
            }
            if (i4 != 0) {
                objN2 = mVarA4.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f0
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemKt.MobileOrderCartItem$lambda$1$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVarA4.G(objN2);
                }
                function9 = (Function2) objN2;
            } else {
                function9 = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(-1902244384, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItem (MobileOrderCartItem.kt:56)");
            }
            androidx.compose.ui.e.a aVar16 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH4 = i3.h(aVar16, 0.0f, 1, (Object) null);
            androidx.compose.ui.graphics.i0.a aVar17 = androidx.compose.ui.graphics.i0.b;
            float f4 = 16;
            androidx.compose.ui.e eVarB4 = androidx.compose.foundation.q0.b(androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.d(eVarH4, aVar17.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f4), x3.h.h(f4)), false, (f0.m) null, 2, (Object) null);
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK4 = jVar4.k();
            b2.e.a aVar18 = b2.e.a;
            x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(mVarK4, aVar18.k(), mVarA4, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF10 = mVarA4.f();
            androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA4, eVarB4);
            z2.g.a aVar19 = z2.g.k0;
            function0A = aVar19.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarA7, aVar19.e());
            z4.b(mVarA, i0VarF10, aVar19.g());
            function2B = aVar19.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE10, aVar19.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA4.N();
            if (z2) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                    public final Object invoke() {
                        return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                    }
                };
                mVarA4.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g0
                    public final Object invoke() {
                        return MobileOrderCartItemKt.MobileOrderCartItem$lambda$2$0$0(function0);
                    }
                };
                mVarA4.G(objN);
            }
            androidx.compose.ui.e eVarJ4 = androidx.compose.foundation.z.j(aVar16, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            x2.d0 d0VarB4 = c3.b(jVar4.j(), aVar18.l(), mVarA4, 0);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF11 = mVarA4.f();
            androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA4, eVarJ4);
            function0A2 = aVar19.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarB4, aVar19.e());
            z4.b(mVarA2, i0VarF11, aVar19.g());
            function2B2 = aVar19.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE11, aVar19.f());
            g3 g3Var4 = g3.a;
            itemImage = mobileOrderCartItemModel.getItemImage();
            if (itemImage == null) {
                itemImage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function16 = function8;
            int i11 = i3;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.g.b(i3.r(androidx.compose.foundation.layout.p2.r(aVar16, 0.0f, x3.h.h(10), x3.h.h(f4), 0.0f, 9, (Object) null), x3.h.h(80)), itemImage, R.drawable.ic_product_placeholder, (Integer) null, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, mVarA4, 24582, 8);
            androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(i3.h(aVar16, 0.0f, 1, (Object) null), aVar17.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(jVar4.k(), aVar18.g(), mVarA4, 48);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF12 = mVarA4.f();
            androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA4, eVarD4);
            function0A3 = aVar19.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarA8, aVar19.e());
            z4.b(mVarA3, i0VarF12, aVar19.g());
            function2B3 = aVar19.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE12, aVar19.f());
            MobileOrderCartItemTitleKt.MobileOrderCartItemTitle(mobileOrderCartItemModel.getItemName(), mobileOrderCartItemModel.getItemPrice(), mobileOrderCartItemModel.getItemPriceForAccessibility(), mVarA4, 0);
            if (mobileOrderCartItemModel.isComboMeal()) {
                mVarA4.s(1945836372);
                itemModifiers2 = mobileOrderCartItemModel.getItemModifiers();
                if (itemModifiers2 == null) {
                    mVarA4.s(1945836371);
                    mVarA4.q();
                } else {
                    mVarA4.s(1945836372);
                    it4 = itemModifiers2.iterator();
                    while (it4.hasNext()) {
                        MobileOrderComboMealCartItemModifierKt.MobileOrderComboMealCartItemModifier((MobileOrderCartItemModifierModel) it4.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit13 = Unit.INSTANCE;
                }
                mVarA4.q();
            } else {
                mVarA4.s(1946059293);
                itemModifiers = mobileOrderCartItemModel.getItemModifiers();
                if (itemModifiers == null) {
                    mVarA4.s(1946059292);
                    mVarA4.q();
                } else {
                    mVarA4.s(1946059293);
                    it = itemModifiers.iterator();
                    while (it.hasNext()) {
                        MobileOrderCartItemModifierKt.MobileOrderCartItemModifier((MobileOrderCartItemModifierModel) it.next(), mVarA4, 0);
                    }
                    mVarA4.q();
                    Unit unit14 = Unit.INSTANCE;
                }
                mVarA4.q();
            }
            itemPromos = mobileOrderCartItemModel.getItemPromos();
            if (itemPromos == null) {
                mVarA4.s(1946259087);
                mVarA4.q();
            } else {
                mVarA4.s(1946259088);
                it2 = itemPromos.iterator();
                while (it2.hasNext()) {
                    MobileOrderCartItemPromoKt.MobileOrderCartItemPromo((MobileOrderCartItemPromoModel) it2.next(), mVarA4, 0);
                }
                mVarA4.q();
                Unit unit15 = Unit.INSTANCE;
            }
            itemComboModifiers = mobileOrderCartItemModel.getItemComboModifiers();
            if (itemComboModifiers == null) {
                mVarA4.s(1946430951);
                mVarA4.q();
            } else {
                mVarA4.s(1946430952);
                it3 = itemComboModifiers.iterator();
                while (it3.hasNext()) {
                    MobileOrderCartItemComboModifierKt.MobileOrderCartItemComboModifier((MobileOrderCartItemComboModifierModel) it3.next(), mVarA4, 0);
                }
                mVarA4.q();
                Unit unit16 = Unit.INSTANCE;
            }
            mVarA4.i();
            mVarA4.i();
            androidx.compose.ui.e.a aVar110 = androidx.compose.ui.e.a;
            l3.a(i3.r(aVar110, x3.h.h(f4)), mVarA4, 6);
            c1.h1.b((androidx.compose.ui.e) null, 0L, 0.0f, 0.0f, mVarA4, 0, 15);
            l3.a(i3.r(aVar110, x3.h.h(f4)), mVarA4, 6);
            function6 = function16;
            Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function17 = function9;
            MobileOrderCartItemFooterKt.MobileOrderCartItemFooter(mobileOrderCartItemModel, function17, function6, mVarA4, (i11 & 14) | ((i11 >> 3) & 112) | ((i11 << 3) & 896), 0);
            mVarA4.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function7 = function17;
        } else {
            mVarA4.n();
            function6 = function4;
            function7 = function5;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemKt.MobileOrderCartItem$lambda$3(mobileOrderCartItemModel, function6, function7, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItem$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel, kp.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItem$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItem$lambda$2$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItem$lambda$3(MobileOrderCartItemModel mobileOrderCartItemModel, Function2 function2, Function2 function3, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        MobileOrderCartItem(mobileOrderCartItemModel, function2, function3, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartItemPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1763185736);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1763185736, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemPreview (MobileOrderCartItem.kt:129)");
            }
            MobileOrderCartItemModel mobileOrderCartItemModel = new MobileOrderCartItemModel(CollectionsKt.listOf("1"), "1", "1/3 lb Angus Cheeseburger", "$4.45", null, CollectionsKt.listOf(new MobileOrderCartItemModifierModel[]{new MobileOrderCartItemModifierModel(null, "French Fries", null, 5, null), new MobileOrderCartItemModifierModel(null, "Bacon - Add Bacon - Add Bacon - Add Bacon - Add Bacon - Add Bacon - Add Bacon - Add", "$2.13", 1, null), new MobileOrderCartItemModifierModel(null, "Cheese - Add", "$1.05", 1, null), new MobileOrderCartItemModifierModel(null, "Tomato - No", null, 5, null)}), null, null, new MobileOrderCartItemSummaryModel("1 Meal", "+ $3.18", null, 4, null), new SwipeToRemoveCopy(57610, "Modify", 58160, "Remove", 58155), new MobileOrderCartStepperModel(0, 0, 1, 58155, "1/3 lb Angus Cheeseburger", false, 34, null), "$4.45 times quantity 1", false, 208, null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemKt.MobileOrderCartItemPreview$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                    }
                };
                mVarA.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemKt.MobileOrderCartItemPreview$lambda$1$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                    }
                };
                mVarA.G(objN2);
            }
            Function2 function3 = (Function2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN3);
            }
            MobileOrderCartItem(mobileOrderCartItemModel, function2, function3, (Function0) objN3, mVarA, 3504, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemKt.MobileOrderCartItemPreview$lambda$3(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemPreview$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel, kp.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemPreview$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemPreview$lambda$3(int i, n1.m mVar, int i2) {
        MobileOrderCartItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
