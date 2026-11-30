package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferBottomSheetKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferType;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.u;
import g1.af;
import g1.k7;
import g3.z2;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import r3.v;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a7\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"ApplyOfferBottomSheetContent", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;", "onOptionSelected", "Lkotlin/Function1;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OfferSelectionButton", "text", C4Constants.LogDomain.DEFAULT, "iconResId", C4Constants.LogDomain.DEFAULT, "onClick", "Lkotlin/Function0;", "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function0;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;Landroidx/compose/runtime/Composer;II)V", "ApplyOfferBottomSheetPreview", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nApplyOfferBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplyOfferBottomSheet.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,170:1\n113#2:171\n113#2:209\n113#2:216\n113#2:231\n113#2:237\n113#2:238\n113#2:239\n113#2:240\n113#2:290\n113#2:328\n113#2:329\n87#3:172\n84#3,9:173\n94#3:236\n80#4,6:182\n87#4,3:197\n90#4,2:206\n94#4:235\n80#4,6:263\n87#4,3:278\n90#4,2:287\n80#4,6:301\n87#4,3:316\n90#4,2:325\n94#4:338\n94#4:342\n391#5,9:188\n400#5:208\n401#5,2:233\n391#5,9:269\n400#5:289\n391#5,9:307\n400#5:327\n401#5,2:336\n401#5,2:340\n4360#6,6:200\n4360#6,6:281\n4360#6,6:319\n1282#7,6:210\n1282#7,6:217\n1282#7,6:225\n1282#7,6:241\n1282#7,6:247\n1282#7,6:330\n1282#7,6:344\n1878#8,2:223\n1880#8:232\n70#9:253\n67#9,9:254\n77#9:343\n99#10:291\n96#10,9:292\n106#10:339\n*S KotlinDebug\n*F\n+ 1 ApplyOfferBottomSheet.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetKt\n*L\n37#1:171\n48#1:209\n63#1:216\n82#1:231\n100#1:237\n103#1:238\n106#1:239\n108#1:240\n123#1:290\n130#1:328\n132#1:329\n34#1:172\n34#1:173,9\n34#1:236\n34#1:182,6\n34#1:197,3\n34#1:206,2\n34#1:235\n97#1:263,6\n97#1:278,3\n97#1:287,2\n120#1:301,6\n120#1:316,3\n120#1:325,2\n120#1:338\n97#1:342\n34#1:188,9\n34#1:208\n34#1:233,2\n97#1:269,9\n97#1:289\n120#1:307,9\n120#1:327\n120#1:336,2\n97#1:340,2\n34#1:200,6\n97#1:281,6\n120#1:319,6\n49#1:210,6\n64#1:217,6\n78#1:225,6\n113#1:241,6\n115#1:247,6\n134#1:330,6\n166#1:344,6\n74#1:223,2\n74#1:232\n97#1:253\n97#1:254,9\n97#1:343\n120#1:291\n120#1:292,9\n120#1:339\n*E\n"})
public final class ApplyOfferBottomSheetKt {
    public static final void ApplyOfferBottomSheetContent(final ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, final Function1<? super ApplyOfferType, Unit> function1, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        List<ApplyOfferBottomSheetOptionItemDisplayModel> list;
        Intrinsics.checkNotNullParameter(function1, "onOptionSelected");
        Composer composerD = composer.D(1937076835);
        int i6 = (i & 6) == 0 ? (composerD.R(applyOfferBottomSheetDisplayModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i6 & 19) != 18, i6 & 1)) {
            if (d.P()) {
                d.Y(1937076835, i6, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferBottomSheetContent (ApplyOfferBottomSheet.kt:32)");
            }
            Modifier.a aVar = Modifier.a;
            float f = 24;
            Modifier modifierQ = o2.q(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(f), h.h(0), h.h(f), h.h(48));
            d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierQ);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            String title = applyOfferBottomSheetDisplayModel != null ? applyOfferBottomSheetDisplayModel.getTitle() : null;
            if (title == null) {
                composerD.v(2069655910);
                composerD.t();
                i2 = 16;
                i4 = 1;
                i3 = 24;
            } else {
                composerD.v(2069655911);
                long jF = w.f(24);
                long jF2 = w.f(32);
                l lVarB = m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                k3.d0 d0VarC = k3.d0.b.c();
                long jA = a.a(R.color.hyperion_slate_900, composerD, 0);
                Modifier modifierR = o2.r(aVar, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(16), 7, (Object) null);
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: mk.a
                        public final Object invoke(Object obj) {
                            return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetContent$lambda$0$0$0$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                i2 = 16;
                i3 = 24;
                String str = title;
                i4 = 1;
                af.g(str, u.f(modifierR, false, (Function1) objO, 1, (Object) null), jA, (i3) null, jF, (y) null, d0VarC, lVarB, 0L, (r3.k) null, (j) null, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                composerD = composerD;
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            String subtitle = applyOfferBottomSheetDisplayModel != null ? applyOfferBottomSheetDisplayModel.getSubtitle() : null;
            if (subtitle == null) {
                composerD.v(2070245685);
                composerD.t();
                i5 = 0;
                list = null;
            } else {
                composerD.v(2070245686);
                long jF3 = w.f(i2);
                long jF4 = w.f(i3);
                k[] kVarArr = new k[i4];
                kVarArr[0] = s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
                l lVarB2 = m.b(kVarArr);
                k3.d0 d0VarB = k3.d0.b.b();
                long jA2 = a.a(R.color.hyperion_slate_900, composerD, 0);
                Modifier modifierR2 = o2.r(aVar, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(i2), 7, (Object) null);
                Object objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: mk.b
                        public final Object invoke(Object obj) {
                            return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetContent$lambda$0$1$0$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Composer composer2 = composerD;
                i5 = 0;
                list = null;
                af.g(subtitle, u.f(modifierR2, false, (Function1) objO2, i4, (Object) null), jA2, (i3) null, jF3, (y) null, d0VarB, lVarB2, 0L, (r3.k) null, (j) null, jF4, v.a.b(), false, 3, 0, (Function1) null, (z2) null, composer2, 1597440, 25008, 239400);
                composerD = composer2;
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            List<ApplyOfferBottomSheetOptionItemDisplayModel> optionList = applyOfferBottomSheetDisplayModel != null ? applyOfferBottomSheetDisplayModel.getOptionList() : list;
            if (optionList == null) {
                composerD.v(2070914541);
            } else {
                composerD.v(2070914542);
                if (optionList.isEmpty()) {
                    composerD.v(1810898908);
                } else {
                    composerD.v(1813836220);
                    int i7 = i5;
                    for (Object obj : optionList) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final ApplyOfferBottomSheetOptionItemDisplayModel applyOfferBottomSheetOptionItemDisplayModel = (ApplyOfferBottomSheetOptionItemDisplayModel) obj;
                        String text = applyOfferBottomSheetOptionItemDisplayModel.getText();
                        int iconResId = applyOfferBottomSheetOptionItemDisplayModel.getIconResId();
                        int i9 = (composerD.changed(applyOfferBottomSheetOptionItemDisplayModel) ? 1 : 0) | ((i6 & 112) == 32 ? i4 : i5);
                        Object objO3 = composerD.O();
                        if (i9 != 0 || objO3 == Composer.a.a()) {
                            objO3 = new Function0() { // from class: mk.c
                                public final Object invoke() {
                                    return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetContent$lambda$0$2$0$0$0(function1, applyOfferBottomSheetOptionItemDisplayModel);
                                }
                            };
                            composerD.I(objO3);
                        }
                        OfferSelectionButton(text, iconResId, (Function0) objO3, applyOfferBottomSheetOptionItemDisplayModel.getAccessibility(), composerD, 0, 0);
                        if (i7 != CollectionsKt.getLastIndex(applyOfferBottomSheetDisplayModel.getOptionList())) {
                            composerD.v(-1911901322);
                            j3.a(g3.i(Modifier.a, h.h(12)), composerD, 6);
                        } else {
                            composerD.v(-1915244145);
                        }
                        composerD.t();
                        i7 = i8;
                    }
                }
                composerD.t();
                Unit unit3 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.d
                public final Object invoke(Object obj2, Object obj3) {
                    return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetContent$lambda$1(applyOfferBottomSheetDisplayModel, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetContent$lambda$0$0$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.OFFERS_TEXT_BOTTOM_SHEET_TITLE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetContent$lambda$0$1$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.OFFERS_TEXT_BOTTOM_SHEET_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetContent$lambda$0$2$0$0$0(Function1 function1, ApplyOfferBottomSheetOptionItemDisplayModel applyOfferBottomSheetOptionItemDisplayModel) {
        function1.invoke(applyOfferBottomSheetOptionItemDisplayModel.getType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetContent$lambda$1(ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, Function1 function1, int i, Composer composer, int i2) {
        ApplyOfferBottomSheetContent(applyOfferBottomSheetDisplayModel, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ApplyOfferBottomSheetPreview(Composer composer, final int i) {
        Composer composerD = composer.D(178517768);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(178517768, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferBottomSheetPreview (ApplyOfferBottomSheet.kt:147)");
            }
            ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel = new ApplyOfferBottomSheetDisplayModel("title", "subtitle", CollectionsKt.listOf(new ApplyOfferBottomSheetOptionItemDisplayModel[]{new ApplyOfferBottomSheetOptionItemDisplayModel("option1", R.drawable.icon_membership_offer_title, new ApplyOfferType.Membership(null, 1, null), null, 8, null), new ApplyOfferBottomSheetOptionItemDisplayModel("option2", R.drawable.icon_voucher_title, ApplyOfferType.Voucher.INSTANCE, null, 8, null)}));
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: mk.h
                    public final Object invoke(Object obj) {
                        return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetPreview$lambda$0$0((ApplyOfferType) obj);
                    }
                };
                composerD.I(objO);
            }
            ApplyOfferBottomSheetContent(applyOfferBottomSheetDisplayModel, (Function1) objO, composerD, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.i
                public final Object invoke(Object obj, Object obj2) {
                    return ApplyOfferBottomSheetKt.ApplyOfferBottomSheetPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetPreview$lambda$0$0(ApplyOfferType applyOfferType) {
        Intrinsics.checkNotNullParameter(applyOfferType, "action");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferBottomSheetPreview$lambda$1(int i, Composer composer, int i2) {
        ApplyOfferBottomSheetPreview(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02df  */
    /* JADX WARN: Code duplicated, block: B:101:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:63:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0179  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:79:0x01de  */
    /* JADX WARN: Code duplicated, block: B:84:0x020b  */
    /* JADX WARN: Code duplicated, block: B:87:0x022c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x0263  */
    /* JADX WARN: Code duplicated, block: B:92:0x0265  */
    /* JADX WARN: Code duplicated, block: B:97:0x0272  */
    private static final void OfferSelectionButton(final String str, final int i, final Function0<Unit> function0, OfferOptionItemAccessibility offerOptionItemAccessibility, Composer composer, final int i2, final int i3) {
        String str2;
        int i4;
        Function0<Unit> function1;
        OfferOptionItemAccessibility offerOptionItemAccessibility2;
        boolean z;
        final OfferOptionItemAccessibility offerOptionItemAccessibility3;
        d3 d3VarF;
        final OfferOptionItemAccessibility offerOptionItemAccessibility4;
        Object objO;
        Composer.a aVar;
        int i5;
        boolean z2;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        String iconContentDescription;
        final OfferOptionItemAccessibility offerOptionItemAccessibility5;
        boolean z3;
        Object objO3;
        Composer composerD = composer.D(2012188750);
        if ((i2 & 6) == 0) {
            str2 = str;
            i4 = (composerD.changed(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i4 |= composerD.R(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int i6 = i3 & 8;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                offerOptionItemAccessibility2 = offerOptionItemAccessibility;
                i4 |= composerD.changed(offerOptionItemAccessibility2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i6 != 0) {
                    offerOptionItemAccessibility4 = null;
                } else {
                    offerOptionItemAccessibility4 = offerOptionItemAccessibility2;
                }
                if (d.P()) {
                    d.Y(2012188750, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.OfferSelectionButton (ApplyOfferBottomSheet.kt:95)");
                }
                Modifier.a aVar2 = Modifier.a;
                float f = 12;
                Modifier modifierH = androidx.compose.foundation.m.h(androidx.compose.foundation.h.c(g3.i(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(60)), i0.b.j(), n0.h.d(h.h(f))), h.h(1), a.a(R.color.hyperion_cool_gray_200, composerD, 0), n0.h.d(h.h(f)));
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                Modifier modifierF = z.f(modifierH, (e0.m) objO, (e1) null, false, (String) null, (d3.j) null, function1, 28, (Object) null);
                i5 = i4 & 7168;
                if (i5 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: mk.e
                        public final Object invoke(Object obj) {
                            return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$1$0(offerOptionItemAccessibility4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF2 = u.f(modifierF, false, (Function1) objO2, 1, (Object) null);
                e.a aVar3 = e.a;
                d0 d0VarI = p.i(aVar3.o(), false);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierF2);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                float f2 = 16;
                Modifier modifierP = o2.p(g3.f(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(f2), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                d0 d0VarB = b3.b(i.a.j(), aVar3.i(), composerD, 48);
                iHashCode2 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierP);
                function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, aVar4.e());
                q3.b(composerA2, c0VarI2, aVar4.g());
                function2B2 = aVar4.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar4.f());
                f3 f3Var = f3.a;
                i2.d dVarC = b3.d.c(i, composerD, (i4 >> 3) & 14);
                if (offerOptionItemAccessibility4 != null) {
                    iconContentDescription = offerOptionItemAccessibility4.getIconContentDescription();
                } else {
                    iconContentDescription = null;
                }
                offerOptionItemAccessibility5 = offerOptionItemAccessibility4;
                k7.d(dVarC, iconContentDescription, g3.r(aVar2, h.h(24)), a.a(R.color.hyperion_blue_700, composerD, 0), composerD, 384, 0);
                j3.a(g3.w(aVar2, h.h(f2)), composerD, 6);
                if (i5 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO3 = composerD.O();
                if (z3 || objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: mk.f
                        public final Object invoke(Object obj) {
                            return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$2$0$0$0(offerOptionItemAccessibility5, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                int i7 = (i4 & 14) | 24576;
                offerOptionItemAccessibility3 = offerOptionItemAccessibility5;
                af.g(str2, u.f(aVar2, false, (Function1) objO3, 1, (Object) null), a.a(R.color.hyperion_blue_700, composerD, 0), (i3) null, w.f(16), (y) null, (k3.d0) null, m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, i7, 0, 261992);
                composerD = composerD;
                composerD.l();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                offerOptionItemAccessibility3 = offerOptionItemAccessibility2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk.g
                    public final Object invoke(Object obj, Object obj2) {
                        return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$3(str, i, function0, offerOptionItemAccessibility3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        offerOptionItemAccessibility2 = offerOptionItemAccessibility;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i6 != 0) {
                offerOptionItemAccessibility4 = null;
            } else {
                offerOptionItemAccessibility4 = offerOptionItemAccessibility2;
            }
            if (d.P()) {
                d.Y(2012188750, i4, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.OfferSelectionButton (ApplyOfferBottomSheet.kt:95)");
            }
            Modifier.a aVar5 = Modifier.a;
            float f3 = 12;
            Modifier modifierH2 = androidx.compose.foundation.m.h(androidx.compose.foundation.h.c(g3.i(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(60)), i0.b.j(), n0.h.d(h.h(f3))), h.h(1), a.a(R.color.hyperion_cool_gray_200, composerD, 0), n0.h.d(h.h(f3)));
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            Modifier modifierF3 = z.f(modifierH2, (e0.m) objO, (e1) null, false, (String) null, (d3.j) null, function1, 28, (Object) null);
            i5 = i4 & 7168;
            if (i5 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function1() { // from class: mk.e
                    public final Object invoke(Object obj) {
                        return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$1$0(offerOptionItemAccessibility4, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: mk.e
                    public final Object invoke(Object obj) {
                        return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$1$0(offerOptionItemAccessibility4, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF4 = u.f(modifierF3, false, (Function1) objO2, 1, (Object) null);
            e.a aVar6 = e.a;
            d0 d0VarI2 = p.i(aVar6.o(), false);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifierF4);
            w2.g.a aVar7 = w2.g.y0;
            function0A = aVar7.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI2, aVar7.e());
            q3.b(composerA, c0VarI3, aVar7.g());
            function2B = aVar7.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE3, aVar7.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            float f4 = 16;
            Modifier modifierP2 = o2.p(g3.f(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), h.h(f4), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            d0 d0VarB2 = b3.b(i.a.j(), aVar6.i(), composerD, 48);
            iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierP2);
            function0A2 = aVar7.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB2, aVar7.e());
            q3.b(composerA2, c0VarI4, aVar7.g());
            function2B2 = aVar7.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE4, aVar7.f());
            f3 f3Var2 = f3.a;
            i2.d dVarC2 = b3.d.c(i, composerD, (i4 >> 3) & 14);
            if (offerOptionItemAccessibility4 != null) {
                iconContentDescription = offerOptionItemAccessibility4.getIconContentDescription();
            } else {
                iconContentDescription = null;
            }
            offerOptionItemAccessibility5 = offerOptionItemAccessibility4;
            k7.d(dVarC2, iconContentDescription, g3.r(aVar5, h.h(24)), a.a(R.color.hyperion_blue_700, composerD, 0), composerD, 384, 0);
            j3.a(g3.w(aVar5, h.h(f4)), composerD, 6);
            if (i5 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO3 = composerD.O();
            if (z3) {
                objO3 = new Function1() { // from class: mk.f
                    public final Object invoke(Object obj) {
                        return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$2$0$0$0(offerOptionItemAccessibility5, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: mk.f
                    public final Object invoke(Object obj) {
                        return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$2$0$0$0(offerOptionItemAccessibility5, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            int i8 = (i4 & 14) | 24576;
            offerOptionItemAccessibility3 = offerOptionItemAccessibility5;
            af.g(str2, u.f(aVar5, false, (Function1) objO3, 1, (Object) null), a.a(R.color.hyperion_blue_700, composerD, 0), (i3) null, w.f(16), (y) null, (k3.d0) null, m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, i8, 0, 261992);
            composerD = composerD;
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            offerOptionItemAccessibility3 = offerOptionItemAccessibility2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.g
                public final Object invoke(Object obj, Object obj2) {
                    return ApplyOfferBottomSheetKt.OfferSelectionButton$lambda$3(str, i, function0, offerOptionItemAccessibility3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferSelectionButton$lambda$1$0(OfferOptionItemAccessibility offerOptionItemAccessibility, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String btnContentDescription = offerOptionItemAccessibility != null ? offerOptionItemAccessibility.getBtnContentDescription() : null;
        if (btnContentDescription == null) {
            btnContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, btnContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferSelectionButton$lambda$2$0$0$0(OfferOptionItemAccessibility offerOptionItemAccessibility, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = offerOptionItemAccessibility != null ? offerOptionItemAccessibility.getTitleContentDescription() : null;
        if (titleContentDescription == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferSelectionButton$lambda$3(String str, int i, Function0 function0, OfferOptionItemAccessibility offerOptionItemAccessibility, int i2, int i3, Composer composer, int i4) {
        OfferSelectionButton(str, i, function0, offerOptionItemAccessibility, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
