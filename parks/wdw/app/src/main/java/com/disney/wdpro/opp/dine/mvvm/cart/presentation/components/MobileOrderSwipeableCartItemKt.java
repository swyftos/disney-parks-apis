package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.h8;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a°\u0001\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00050\u000228\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00050\u000728\b\u0002\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "model", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onRemove", "Lkotlin/Function2;", "Laq/e;", "action", "onEdit", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newQuantity", "onQuantityChanged", "MobileOrderSwipeableCartItem", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "MobileOrderDismissibleCartItemPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderSwipeableCartItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderSwipeableCartItem.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderSwipeableCartItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,144:1\n1282#2,6:145\n1282#2,6:151\n1282#2,6:157\n1282#2,3:170\n1285#2,3:174\n1282#2,6:179\n1282#2,6:185\n1282#2,6:191\n1282#2,6:197\n1282#2,6:203\n1282#2,6:256\n1282#2,6:300\n607#3:163\n604#3,6:164\n605#4:173\n75#5:177\n123#6:178\n66#7,5:209\n70#8:214\n66#8,10:215\n77#8:255\n70#8:262\n66#8,10:263\n77#8:309\n80#9,6:225\n87#9,3:240\n90#9,2:249\n94#9:254\n80#9,6:273\n87#9,3:288\n90#9,2:297\n94#9:308\n391#10,9:231\n400#10,3:251\n391#10,9:279\n400#10:299\n401#10,2:306\n4360#11,6:243\n4360#11,6:291\n*S KotlinDebug\n*F\n+ 1 MobileOrderSwipeableCartItem.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderSwipeableCartItemKt\n*L\n37#1:145,6\n38#1:151,6\n39#1:157,6\n41#1:170,3\n41#1:174,3\n44#1:179,6\n51#1:185,6\n138#1:191,6\n137#1:197,6\n141#1:203,6\n69#1:256,6\n81#1:300,6\n41#1:163\n41#1:164,6\n41#1:173\n43#1:177\n43#1:178\n53#1:209,5\n59#1:214\n59#1:215,10\n59#1:255\n76#1:262\n76#1:263,10\n76#1:309\n59#1:225,6\n59#1:240,3\n59#1:249,2\n59#1:254\n76#1:273,6\n76#1:288,3\n76#1:297,2\n76#1:308\n59#1:231,9\n59#1:251,3\n76#1:279,9\n76#1:299\n76#1:306,2\n59#1:243,6\n76#1:291,6\n*E\n"})
public final class MobileOrderSwipeableCartItemKt {
    public static final void MobileOrderDismissibleCartItemPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1702976868);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1702976868, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderDismissibleCartItemPreview (MobileOrderSwipeableCartItem.kt:93)");
            }
            MobileOrderCartItemModel mobileOrderCartItemModel = new MobileOrderCartItemModel(CollectionsKt.listOf("1"), "1", "1/3 lb Angus Cheeseburger", "$4.45", null, CollectionsKt.listOf(new MobileOrderCartItemModifierModel[]{new MobileOrderCartItemModifierModel(null, "French Fries", null, 5, null), new MobileOrderCartItemModifierModel(null, "Bacon - Add", "$2.13", 1, null), new MobileOrderCartItemModifierModel(null, "Cheese - Add", "$1.05", 1, null), new MobileOrderCartItemModifierModel(null, "Tomato - No", null, 5, null)}), null, null, new MobileOrderCartItemSummaryModel("1 Meal", "+ $3.18", null, 4, null), new SwipeToRemoveCopy(57610, "Modify", 58160, "Remove", 58155), new MobileOrderCartStepperModel(0, 0, 1, 58155, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, false, 34, null), "$4.45 times quantity 1", false, 208, null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j2
                    public final Object invoke(Object obj) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderDismissibleCartItemPreview$lambda$0$0((MobileOrderCartItemModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderDismissibleCartItemPreview$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            Function2 function2 = (Function2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderDismissibleCartItemPreview$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                    }
                };
                mVarA.G(objN3);
            }
            MobileOrderSwipeableCartItem(mobileOrderCartItemModel, function1, function2, (Function2) objN3, mVarA, 3504, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.r2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderSwipeableCartItemKt.MobileOrderDismissibleCartItemPreview$lambda$3(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderDismissibleCartItemPreview$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderDismissibleCartItemPreview$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel, aq.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderDismissibleCartItemPreview$lambda$2$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderDismissibleCartItemPreview$lambda$3(int i, n1.m mVar, int i2) {
        MobileOrderDismissibleCartItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0145  */
    /* JADX WARN: Code duplicated, block: B:82:0x014b  */
    /* JADX WARN: Code duplicated, block: B:85:0x018b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderSwipeableCartItem(@NotNull final MobileOrderCartItemModel mobileOrderCartItemModel, @Nullable Function1<? super MobileOrderCartItemModel, Unit> function1, @Nullable Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function2, @Nullable Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super MobileOrderCartItemModel, Unit> function4;
        int i4;
        Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function5;
        int i5;
        int i6;
        Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function6;
        int i7;
        boolean z;
        n1.m mVar2;
        final Function1<? super MobileOrderCartItemModel, Unit> function7;
        final Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function8;
        final Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function9;
        w3 w3VarC;
        int i8;
        final Function1<? super MobileOrderCartItemModel, Unit> function10;
        final Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function11;
        final Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function12;
        Object objN;
        n1.m.a aVar;
        final kotlinx.coroutines.p0 p0Var;
        final h8 h8VarJ;
        boolean zP;
        Object objN2;
        final Function0 function0;
        boolean zChanged;
        Object objN3;
        Object objN4;
        Object objN5;
        Object objN6;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "model");
        n1.m mVarA = mVar.A(1745690365);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mobileOrderCartItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function4 = function1;
                i3 |= mVarA.P(function4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function6 = function3;
                        if (mVarA.P(function6)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i9 != 0) {
                            objN6 = mVarA.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                                    public final Object invoke(Object obj) {
                                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            function10 = (Function1) objN6;
                            i8 = i4;
                        } else {
                            i8 = i4;
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objN5 = mVarA.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            function11 = (Function2) objN5;
                        } else {
                            function11 = function5;
                        }
                        if (i6 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function12 = (Function2) objN4;
                        } else {
                            function12 = function6;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                        }
                        objN = mVarA.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                            mVarA.G(objN);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN;
                        h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                        final float fH = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                        zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                        objN2 = mVarA.N();
                        if (zP || objN2 == aVar.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                                public final Object invoke() {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function0 = (Function0) objN2;
                        Unit unit = Unit.INSTANCE;
                        zChanged = mVarA.changed(function0);
                        objN3 = mVarA.N();
                        if (zChanged || objN3 == aVar.a()) {
                            objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        n1.z0.c(unit, (Function1) objN3, mVarA, 6);
                        mVar2 = mVarA;
                        z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVar2, 199686, 22);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function11;
                        function7 = function10;
                        function9 = function12;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        function7 = function4;
                        function8 = function5;
                        function9 = function6;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function6 = function3;
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function10 = (Function1) objN6;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN5 = mVarA.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        function11 = (Function2) objN5;
                    } else {
                        function11 = function5;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function12 = (Function2) objN4;
                    } else {
                        function12 = function6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                    final float fH2 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                    zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                    objN2 = mVarA.N();
                    if (zP) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function0 = (Function0) objN2;
                    Unit unit2 = Unit.INSTANCE;
                    zChanged = mVarA.changed(function0);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    n1.z0.c(unit2, (Function1) objN3, mVarA, 6);
                    mVar2 = mVarA;
                    z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH2, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVar2, 199686, 22);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function7 = function10;
                    function9 = function12;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    function7 = function4;
                    function8 = function5;
                    function9 = function6;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function5 = function2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function6 = function3;
                    if (mVarA.P(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function10 = (Function1) objN6;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN5 = mVarA.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        function11 = (Function2) objN5;
                    } else {
                        function11 = function5;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function12 = (Function2) objN4;
                    } else {
                        function12 = function6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                    final float fH3 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                    zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                    objN2 = mVarA.N();
                    if (zP) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function0 = (Function0) objN2;
                    Unit unit3 = Unit.INSTANCE;
                    zChanged = mVarA.changed(function0);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    n1.z0.c(unit3, (Function1) objN3, mVarA, 6);
                    mVar2 = mVarA;
                    z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH3, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVar2, 199686, 22);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function7 = function10;
                    function9 = function12;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    function7 = function4;
                    function8 = function5;
                    function9 = function6;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function10 = (Function1) objN6;
                    i8 = i4;
                } else {
                    i8 = i4;
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN5 = mVarA.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    function11 = (Function2) objN5;
                } else {
                    function11 = function5;
                }
                if (i6 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function12 = (Function2) objN4;
                } else {
                    function12 = function6;
                }
                if (n1.w.P()) {
                    n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                final float fH4 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                objN2 = mVarA.N();
                if (zP) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                }
                function0 = (Function0) objN2;
                Unit unit4 = Unit.INSTANCE;
                zChanged = mVarA.changed(function0);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                n1.z0.c(unit4, (Function1) objN3, mVarA, 6);
                mVar2 = mVarA;
                z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH4, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, 199686, 22);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function7 = function10;
                function9 = function12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                function7 = function4;
                function8 = function5;
                function9 = function6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function4 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function5 = function2;
                if (mVarA.P(function5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function6 = function3;
                    if (mVarA.P(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function10 = (Function1) objN6;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN5 = mVarA.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        function11 = (Function2) objN5;
                    } else {
                        function11 = function5;
                    }
                    if (i6 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function12 = (Function2) objN4;
                    } else {
                        function12 = function6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                    }
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                    final float fH5 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                    zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                    objN2 = mVarA.N();
                    if (zP) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function0 = (Function0) objN2;
                    Unit unit5 = Unit.INSTANCE;
                    zChanged = mVarA.changed(function0);
                    objN3 = mVarA.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    n1.z0.c(unit5, (Function1) objN3, mVarA, 6);
                    mVar2 = mVarA;
                    z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH5, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVar2, 199686, 22);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function7 = function10;
                    function9 = function12;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    function7 = function4;
                    function8 = function5;
                    function9 = function6;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function10 = (Function1) objN6;
                    i8 = i4;
                } else {
                    i8 = i4;
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN5 = mVarA.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    function11 = (Function2) objN5;
                } else {
                    function11 = function5;
                }
                if (i6 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function12 = (Function2) objN4;
                } else {
                    function12 = function6;
                }
                if (n1.w.P()) {
                    n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                final float fH6 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                objN2 = mVarA.N();
                if (zP) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                }
                function0 = (Function0) objN2;
                Unit unit6 = Unit.INSTANCE;
                zChanged = mVarA.changed(function0);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                n1.z0.c(unit6, (Function1) objN3, mVarA, 6);
                mVar2 = mVarA;
                z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH6, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, 199686, 22);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function7 = function10;
                function9 = function12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                function7 = function4;
                function8 = function5;
                function9 = function6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function5 = function2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function6 = function3;
                if (mVarA.P(function6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function10 = (Function1) objN6;
                    i8 = i4;
                } else {
                    i8 = i4;
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN5 = mVarA.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    function11 = (Function2) objN5;
                } else {
                    function11 = function5;
                }
                if (i6 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function12 = (Function2) objN4;
                } else {
                    function12 = function6;
                }
                if (n1.w.P()) {
                    n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
                final float fH7 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
                zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
                objN2 = mVarA.N();
                if (zP) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                        }
                    };
                    mVarA.G(objN2);
                }
                function0 = (Function0) objN2;
                Unit unit7 = Unit.INSTANCE;
                zChanged = mVarA.changed(function0);
                objN3 = mVarA.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                n1.z0.c(unit7, (Function1) objN3, mVarA, 6);
                mVar2 = mVarA;
                z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH7, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, 199686, 22);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function7 = function10;
                function9 = function12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                function7 = function4;
                function8 = function5;
                function9 = function6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function6 = function3;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i9 != 0) {
                objN6 = mVarA.N();
                if (objN6 == n1.m.a.a()) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$0$0((MobileOrderCartItemModel) obj);
                        }
                    };
                    mVarA.G(objN6);
                }
                function10 = (Function1) objN6;
                i8 = i4;
            } else {
                i8 = i4;
                function10 = function4;
            }
            if (i8 != 0) {
                objN5 = mVarA.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                        }
                    };
                    mVarA.G(objN5);
                }
                function11 = (Function2) objN5;
            } else {
                function11 = function5;
            }
            if (i6 != 0) {
                objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$2$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                function12 = (Function2) objN4;
            } else {
                function12 = function6;
            }
            if (n1.w.P()) {
                n1.w.Y(1745690365, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem (MobileOrderSwipeableCartItem.kt:39)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            p0Var = (kotlinx.coroutines.p0) objN;
            h8VarJ = lq.h.j((lq.j) null, (Function1) null, mVarA, 0, 3);
            final float fH8 = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp * 0.4f);
            zP = mVarA.P(p0Var) | mVarA.changed(h8VarJ);
            objN2 = mVarA.N();
            if (zP) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                    public final Object invoke() {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v2
                    public final Object invoke() {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$3$0(p0Var, h8VarJ);
                    }
                };
                mVarA.G(objN2);
            }
            function0 = (Function0) objN2;
            Unit unit8 = Unit.INSTANCE;
            zChanged = mVarA.changed(function0);
            objN3 = mVarA.N();
            if (zChanged) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                    public final Object invoke(Object obj) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w2
                    public final Object invoke(Object obj) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$4$0(function0, (n1.w0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            n1.z0.c(unit8, (Function1) objN3, mVarA, 6);
            mVar2 = mVarA;
            z.d.g(true, (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, androidx.compose.animation.f.q(a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), 0.0f, 2, (Object) null), (String) null, v1.v.e(1391952853, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5(fH8, h8VarJ, mobileOrderCartItemModel, function11, function0, function10, function12, p0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 199686, 22);
            if (n1.w.P()) {
                n1.w.X();
            }
            function8 = function11;
            function7 = function10;
            function9 = function12;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            function7 = function4;
            function8 = function5;
            function9 = function6;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$6(mobileOrderCartItemModel, function7, function8, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel, aq.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$2$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.f2 MobileOrderSwipeableCartItem$lambda$3$0(kotlinx.coroutines.p0 p0Var, h8 h8Var) {
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1(h8Var, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n1.v0 MobileOrderSwipeableCartItem$lambda$4$0(Function0 function0, n1.w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        function0.invoke();
        return new n1.v0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$lambda$4$0$$inlined$onDispose$1
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$5(float f, final h8 h8Var, final MobileOrderCartItemModel mobileOrderCartItemModel, final Function2 function2, final Function0 function0, final Function1 function1, final Function2 function3, final kotlinx.coroutines.p0 p0Var, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(1391952853, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem.<anonymous> (MobileOrderSwipeableCartItem.kt:58)");
        }
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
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
        lq.h.f(f, SetsKt.setOf(lq.i.EndToStart), h8Var, v1.v.e(-155398573, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l2
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5$0$0(mobileOrderCartItemModel, h8Var, function2, function0, function1, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), v1.v.e(939427860, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m2
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5$0$1(mobileOrderCartItemModel, function2, function3, p0Var, h8Var, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), mVar, 27696, 0);
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$5$0$0(MobileOrderCartItemModel mobileOrderCartItemModel, h8 h8Var, Function2 function2, final Function0 function0, final Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-155398573, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem.<anonymous>.<anonymous>.<anonymous> (MobileOrderSwipeableCartItem.kt:64)");
            }
            boolean zChanged = mVar.changed(function0) | mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.n2
                    public final Object invoke(Object obj) {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5$0$0$0$0(function0, function1, (MobileOrderCartItemModel) obj);
                    }
                };
                mVar.G(objN);
            }
            MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground(mobileOrderCartItemModel, h8Var, function2, (Function1) objN, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$5$0$0$0$0(Function0 function0, Function1 function1, MobileOrderCartItemModel mobileOrderCartItemModel) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
        function0.invoke();
        function1.invoke(mobileOrderCartItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$5$0$1(MobileOrderCartItemModel mobileOrderCartItemModel, Function2 function2, Function2 function3, final kotlinx.coroutines.p0 p0Var, final h8 h8Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(939427860, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItem.<anonymous>.<anonymous>.<anonymous> (MobileOrderSwipeableCartItem.kt:75)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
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
            boolean zP = mVar.P(p0Var) | mVar.changed(h8Var);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.o2
                    public final Object invoke() {
                        return MobileOrderSwipeableCartItemKt.MobileOrderSwipeableCartItem$lambda$5$0$1$0$0$0(p0Var, h8Var);
                    }
                };
                mVar.G(objN);
            }
            MobileOrderCartItemKt.MobileOrderCartItem(mobileOrderCartItemModel, function2, function3, (Function0) objN, mVar, 0, 0);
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
    public static final Unit MobileOrderSwipeableCartItem$lambda$5$0$1$0$0$0(kotlinx.coroutines.p0 p0Var, h8 h8Var) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$5$1$2$1$1$1$1(h8Var, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItem$lambda$6(MobileOrderCartItemModel mobileOrderCartItemModel, Function1 function1, Function2 function2, Function2 function3, int i, int i2, n1.m mVar, int i3) {
        MobileOrderSwipeableCartItem(mobileOrderCartItemModel, function1, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
