package pl;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.column.OrderItemRowDisplayModel;
import com.disney.hkdluilib.view.column.OrderItemRowKt;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.icontitle.IconTitleKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g1.b6;
import g3.z2;
import jl.MyOrderItemModel;
import jl.MyOrderSectionDisplayModel;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/d;", "model", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onClickItem", "onClickViewReceipt", "j", "(Landroidx/compose/ui/Modifier;Ljl/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "viewReceiptText", "viewReceiptTextContentDescriptionValue", "Lkotlin/Function0;", "r", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyOrderSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyOrderSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyOrderSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,225:1\n113#2:226\n113#2:276\n113#2:283\n113#2:284\n113#2:305\n113#2:306\n113#2:307\n113#2:314\n113#2:368\n1282#3,6:227\n1282#3,6:270\n1282#3,6:277\n1282#3,6:286\n1282#3,6:292\n1282#3,6:298\n1282#3,6:308\n1282#3,6:319\n1282#3,6:325\n1282#3,6:373\n1282#3,6:379\n87#4:233\n84#4,9:234\n94#4:318\n80#5,6:243\n87#5,3:258\n90#5,2:267\n94#5:317\n80#5,6:341\n87#5,3:356\n90#5,2:365\n94#5:371\n391#6,9:249\n400#6:269\n401#6,2:315\n391#6,9:347\n400#6:367\n401#6,2:369\n4360#7,6:261\n4360#7,6:359\n1869#8:285\n1870#8:304\n99#9:331\n96#9,9:332\n106#9:372\n*S KotlinDebug\n*F\n+ 1 MyOrderSection.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyOrderSectionKt\n*L\n49#1:226\n68#1:276\n90#1:283\n93#1:284\n112#1:305\n114#1:306\n123#1:307\n131#1:314\n171#1:368\n50#1:227,6\n59#1:270,6\n75#1:277,6\n100#1:286,6\n101#1:292,6\n105#1:298,6\n126#1:308,6\n149#1:319,6\n152#1:325,6\n222#1:373,6\n223#1:379,6\n47#1:233\n47#1:234,9\n47#1:318\n47#1:243,6\n47#1:258,3\n47#1:267,2\n47#1:317\n145#1:341,6\n145#1:356,3\n145#1:365,2\n145#1:371\n47#1:249,9\n47#1:269\n47#1:315,2\n145#1:347,9\n145#1:367\n145#1:369,2\n47#1:261,6\n145#1:359,6\n95#1:285\n95#1:304\n145#1:331\n145#1:332,9\n145#1:372\n*E\n"})
public final class t0 {
    public static final void j(Modifier modifier, final MyOrderSectionDisplayModel myOrderSectionDisplayModel, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        int i4;
        int i5;
        Modifier modifier4;
        int i6;
        Object obj;
        int i7;
        Intrinsics.checkNotNullParameter(myOrderSectionDisplayModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onClickItem");
        Intrinsics.checkNotNullParameter(function2, "onClickViewReceipt");
        Composer composerD = composer.D(-184892983);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= composerD.R(myOrderSectionDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            Modifier modifier5 = i8 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-184892983, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyOrderSection (MyOrderSection.kt:45)");
            }
            float f = 16;
            Modifier modifierN = o2.n(modifier5, u3.h.h(f));
            boolean zR = composerD.R(myOrderSectionDisplayModel);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: pl.k0
                    public final Object invoke(Object obj2) {
                        return t0.k(myOrderSectionDisplayModel, (d3.f0) obj2);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierN, false, (Function1) objO, 1, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (myOrderSectionDisplayModel.getMyOrderSectionTitle() == null || StringsKt.isBlank(myOrderSectionDisplayModel.getMyOrderSectionTitle())) {
                composerD.v(1642302467);
            } else {
                composerD.v(1644622135);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierA = g3.A(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), (y1.e.c) null, false, 3, (Object) null);
                boolean zR2 = composerD.R(myOrderSectionDisplayModel);
                Object objO2 = composerD.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: pl.l0
                        public final Object invoke(Object obj2) {
                            return t0.l(myOrderSectionDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                IconTitleKt.IconTitle(d3.u.f(modifierA, false, (Function1) objO2, 1, (Object) null), new IconTitleDisplayModel(myOrderSectionDisplayModel.getMyOrderSectionTitle(), 0, 0, Integer.valueOf(zk.b.h), 0, (String) null, (String) null, 118, (DefaultConstructorMarker) null), composerD, 0);
                j3.a(g3.i(aVar2, u3.h.h(f)), composerD, 6);
            }
            composerD.t();
            if (myOrderSectionDisplayModel.getItemCountText() == null || StringsKt.isBlank(myOrderSectionDisplayModel.getItemCountText())) {
                i4 = i3;
                i5 = 1642302467;
                composerD.v(1642302467);
            } else {
                composerD.v(1645299516);
                Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                boolean zR3 = composerD.R(myOrderSectionDisplayModel);
                Object objO3 = composerD.O();
                if (zR3 || objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: pl.m0
                        public final Object invoke(Object obj2) {
                            return t0.m(myOrderSectionDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                i5 = 1642302467;
                i4 = i3;
                af.g(myOrderSectionDisplayModel.getItemCountText(), d3.u.f(modifierH, false, (Function1) objO3, 1, (Object) null), b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
            }
            composerD.t();
            if (myOrderSectionDisplayModel.d().isEmpty()) {
                modifier4 = modifier5;
                i6 = i4;
                obj = null;
                i7 = 1;
                composerD.v(i5);
            } else {
                composerD.v(1646018437);
                i7 = 1;
                float f2 = 1;
                b6.c((Modifier) null, u3.h.h(f2), b3.a.a(j70.c.hyperion_cool_gray_300, composerD, 0), composerD, 48, 1);
                j3.a(g3.i(Modifier.a, u3.h.h(f)), composerD, 6);
                composerD.v(191652739);
                for (final MyOrderItemModel myOrderItemModel : myOrderSectionDisplayModel.d()) {
                    Object objO4 = composerD.O();
                    Composer.a aVar3 = Composer.a;
                    if (objO4 == aVar3.a()) {
                        objO4 = e0.l.a();
                        composerD.I(objO4);
                    }
                    e0.m mVar = (e0.m) objO4;
                    int i9 = i4;
                    boolean zR4 = ((i9 & 896) == 256) | composerD.R(myOrderItemModel);
                    Object objO5 = composerD.O();
                    if (zR4 || objO5 == aVar3.a()) {
                        objO5 = new Function0() { // from class: pl.n0
                            public final Object invoke() {
                                return t0.n(function1, myOrderItemModel);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifier6 = modifier5;
                    Modifier modifierF2 = androidx.compose.foundation.z.f(modifier6, mVar, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, (Function0) objO5, 28, (Object) null);
                    boolean zR5 = composerD.R(myOrderSectionDisplayModel);
                    Object objO6 = composerD.O();
                    if (zR5 || objO6 == aVar3.a()) {
                        objO6 = new Function1() { // from class: pl.o0
                            public final Object invoke(Object obj2) {
                                return t0.o(myOrderSectionDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO6);
                    }
                    OrderItemRowKt.OrderItemRow(d3.u.f(modifierF2, false, (Function1) objO6, 1, (Object) null), myOrderItemModel.getDisplayModel(), composerD, OrderItemRowDisplayModel.$stable << 3, 0);
                    i4 = i9;
                    modifier5 = modifier6;
                }
                modifier4 = modifier5;
                i6 = i4;
                composerD.t();
                j3.a(g3.i(Modifier.a, u3.h.h(f)), composerD, 6);
                obj = null;
                b6.c((Modifier) null, u3.h.h(f2), b3.a.a(j70.c.hyperion_cool_gray_300, composerD, 0), composerD, 48, 1);
            }
            composerD.t();
            if (myOrderSectionDisplayModel.getViewReceiptText() == null || StringsKt.isBlank(myOrderSectionDisplayModel.getViewReceiptText())) {
                composerD.v(i5);
            } else {
                composerD.v(1647226259);
                Modifier modifierI = g3.i(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i7, obj), u3.h.h(72));
                String viewReceiptText = myOrderSectionDisplayModel.getViewReceiptText();
                String viewReceiptTextContentDescriptionValue = myOrderSectionDisplayModel.getViewReceiptTextContentDescriptionValue();
                int i10 = (composerD.R(myOrderSectionDisplayModel) ? 1 : 0) | ((i6 & 7168) == 2048 ? i7 : 0);
                Object objO7 = composerD.O();
                if (i10 != 0 || objO7 == Composer.a.a()) {
                    objO7 = new Function0() { // from class: pl.p0
                        public final Object invoke() {
                            return t0.p(function2, myOrderSectionDisplayModel);
                        }
                    };
                    composerD.I(objO7);
                }
                r(modifierI, viewReceiptText, viewReceiptTextContentDescriptionValue, (Function0) objO7, composerD, 6, 0);
                b6.c((Modifier) null, u3.h.h(i7), b3.a.a(j70.c.hyperion_cool_gray_300, composerD, 0), composerD, 48, 1);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.q0
                public final Object invoke(Object obj2, Object obj3) {
                    return t0.q(modifier3, myOrderSectionDisplayModel, function1, function2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(MyOrderSectionDisplayModel myOrderSectionDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescriptionValue = myOrderSectionDisplayModel.getContainerContentDescriptionValue();
        if (containerContentDescriptionValue == null) {
            containerContentDescriptionValue = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, containerContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(MyOrderSectionDisplayModel myOrderSectionDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String myOrderSectionTitleContentDescriptionValue = myOrderSectionDisplayModel.getMyOrderSectionTitleContentDescriptionValue();
        if (myOrderSectionTitleContentDescriptionValue == null) {
            myOrderSectionTitleContentDescriptionValue = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, myOrderSectionTitleContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(MyOrderSectionDisplayModel myOrderSectionDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String itemCountTextContentDescriptionValue = myOrderSectionDisplayModel.getItemCountTextContentDescriptionValue();
        if (itemCountTextContentDescriptionValue == null) {
            itemCountTextContentDescriptionValue = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, itemCountTextContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, MyOrderItemModel myOrderItemModel) {
        function1.invoke(myOrderItemModel.getOrderId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(MyOrderSectionDisplayModel myOrderSectionDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescriptionValue = myOrderSectionDisplayModel.getContainerContentDescriptionValue();
        if (containerContentDescriptionValue == null) {
            containerContentDescriptionValue = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, containerContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function1 function1, MyOrderSectionDisplayModel myOrderSectionDisplayModel) {
        String orderId;
        MyOrderItemModel myOrderItemModel = (MyOrderItemModel) CollectionsKt.firstOrNull(myOrderSectionDisplayModel.d());
        if (myOrderItemModel == null || (orderId = myOrderItemModel.getOrderId()) == null) {
            orderId = C4Constants.LogDomain.DEFAULT;
        }
        function1.invoke(orderId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, MyOrderSectionDisplayModel myOrderSectionDisplayModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        j(modifier, myOrderSectionDisplayModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0121  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0223  */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0237  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void r(Modifier modifier, final String str, String str2, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str3;
        int i4;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final String str4;
        d3 d3VarF;
        Modifier modifier4;
        Object objO;
        Composer.a aVar;
        final String str5;
        boolean z2;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i5;
        Intrinsics.checkNotNullParameter(str, "viewReceiptText");
        Intrinsics.checkNotNullParameter(function0, "onClickViewReceipt");
        Composer composerD = composer.D(932438624);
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
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                str3 = str2;
                i3 |= composerD.changed(str3) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (composerD.R(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(932438624, i4, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.ViewReceiptSection (MyOrderSection.kt:143)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                Modifier modifier5 = modifier4;
                str5 = str3;
                Modifier modifierF = androidx.compose.foundation.z.f(modifier5, (e0.m) objO, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, function0, 28, (Object) null);
                if ((i4 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: pl.r0
                        public final Object invoke(Object obj) {
                            return t0.s(str5, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF2 = d3.u.f(modifierF, false, (Function1) objO2, 1, (Object) null);
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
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
                q3.b(composerA, d0VarB, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                f3 f3Var = f3.a;
                Modifier.a aVar3 = Modifier.a;
                af.g(str, e3.c(f3Var, aVar3, 1.0f, false, 2, (Object) null), b3.a.a(j70.c.hyperion_blue_actionable, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i4 >> 3) & 14) | 1597440, 48, 258856);
                composer2 = composerD;
                androidx.compose.foundation.d1.c(b3.d.c(zk.b.i, composer2, 0), (String) null, g3.r(aVar3, u3.h.h(16)), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composer2, 432, 120);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str5;
                modifier3 = modifier5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                str4 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return t0.t(modifier3, str, str4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str3 = str2;
        if ((i & 3072) == 0) {
            if (composerD.R(function0)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i7 != 0) {
                str3 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(932438624, i4, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.ViewReceiptSection (MyOrderSection.kt:143)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            Modifier modifier6 = modifier4;
            str5 = str3;
            Modifier modifierF3 = androidx.compose.foundation.z.f(modifier6, (e0.m) objO, (androidx.compose.foundation.e1) null, false, (String) null, (d3.j) null, function0, 28, (Object) null);
            if ((i4 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function1() { // from class: pl.r0
                    public final Object invoke(Object obj) {
                        return t0.s(str5, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: pl.r0
                    public final Object invoke(Object obj) {
                        return t0.s(str5, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF4 = d3.u.f(modifierF3, false, (Function1) objO2, 1, (Object) null);
            u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.i(), composerD, 48);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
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
            q3.b(composerA, d0VarB2, aVar4.e());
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
            f3 f3Var2 = f3.a;
            Modifier.a aVar5 = Modifier.a;
            af.g(str, e3.c(f3Var2, aVar5, 1.0f, false, 2, (Object) null), b3.a.a(j70.c.hyperion_blue_actionable, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, ((i4 >> 3) & 14) | 1597440, 48, 258856);
            composer2 = composerD;
            androidx.compose.foundation.d1.c(b3.d.c(zk.b.i, composer2, 0), (String) null, g3.r(aVar5, u3.h.h(16)), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composer2, 432, 120);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str4 = str5;
            modifier3 = modifier6;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            str4 = str3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.s0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.t(modifier3, str, str4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Modifier modifier, String str, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        r(modifier, str, str2, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
