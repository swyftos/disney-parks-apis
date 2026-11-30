package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import c0.w0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountCardKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.ImageLabelRowKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MembershipEntitlementSection", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;", "onSelectedOfferItem", "Lkotlin/Function2;", C4Constants.LogDomain.DEFAULT, "onClickToggleAll", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipEntitlementSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipEntitlementSection.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,114:1\n87#2:115\n85#2,8:116\n87#2:159\n85#2,8:160\n94#2:198\n94#2:202\n80#3,6:124\n87#3,3:139\n90#3,2:148\n80#3,6:168\n87#3,3:183\n90#3,2:192\n94#3:197\n94#3:201\n391#4,9:130\n400#4:150\n391#4,9:174\n400#4,3:194\n401#4,2:199\n4360#5,6:142\n4360#5,6:186\n113#6:151\n113#6:152\n113#6:203\n1282#7,6:153\n1282#7,6:204\n1282#7,6:210\n1282#7,6:216\n1282#7,6:222\n*S KotlinDebug\n*F\n+ 1 MembershipEntitlementSection.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionKt\n*L\n35#1:115\n35#1:116,8\n93#1:159\n93#1:160,8\n93#1:198\n35#1:202\n35#1:124,6\n35#1:139,3\n35#1:148,2\n93#1:168,6\n93#1:183,3\n93#1:192,2\n93#1:197\n35#1:201\n35#1:130,9\n35#1:150\n93#1:174,9\n93#1:194,3\n35#1:199,2\n35#1:142,6\n93#1:186,6\n42#1:151\n43#1:152\n54#1:203\n44#1:153,6\n55#1:204,6\n72#1:210,6\n77#1:216,6\n84#1:222,6\n*E\n"})
public final class MembershipEntitlementSectionKt {
    public static final void MembershipEntitlementSection(Modifier modifier, final MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, final Function2<? super String, ? super String, Unit> function2, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        androidx.compose.foundation.layout.i iVar;
        Object obj;
        int i4;
        Composer composer3;
        Intrinsics.checkNotNullParameter(membershipEntitlementSectionDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function2, "onSelectedOfferItem");
        Intrinsics.checkNotNullParameter(function0, "onClickToggleAll");
        Composer composerD = composer.D(32338998);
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
            i3 |= composerD.R(membershipEntitlementSectionDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function0) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            Modifier modifier4 = i5 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(32338998, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipEntitlementSection (MembershipEntitlementSection.kt:33)");
            }
            Modifier modifierF = g3.f(modifier4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar2.k();
            y1.e.a aVar = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            final List<DiscountItemDisplayModel> itemList = membershipEntitlementSectionDisplayModel.getItemList();
            if (itemList == null) {
                composerD.v(121717066);
                composerD.t();
                iVar = iVar2;
                i4 = 1;
                composer3 = composerD;
                obj = null;
            } else {
                composerD.v(121717067);
                y1.e.b bVarG = aVar.g();
                androidx.compose.foundation.layout.i.f fVarR = iVar2.r(u3.h.h(12));
                Modifier modifierN = o2.n(Modifier.a, u3.h.h(16));
                boolean zR = ((i3 & 896) == 256) | composerD.R(itemList) | composerD.R(membershipEntitlementSectionDisplayModel) | ((i3 & 7168) == 2048);
                Object objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h
                        public final Object invoke(Object obj2) {
                            return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0(itemList, membershipEntitlementSectionDisplayModel, function2, function0, (LazyListScope) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                iVar = iVar2;
                obj = null;
                i4 = 1;
                LazyDslKt.LazyColumn(modifierN, (LazyListState) null, (r2) null, false, fVarR, bVarG, (w0) null, false, (OverscrollEffect) null, (Function1) objO, composerD, 221190, 462);
                composer3 = composerD;
                Unit unit = Unit.INSTANCE;
                composer3.t();
            }
            String emptyLabel = membershipEntitlementSectionDisplayModel.getEmptyLabel();
            if (emptyLabel == null) {
                composer3.v(124433069);
                composer3.t();
                composer2 = composer3;
            } else {
                composer3.v(124433070);
                Modifier modifierF2 = g3.f(modifier4, BitmapDescriptorFactory.HUE_RED, i4, obj);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.e(), aVar.k(), composer3, 6);
                int iHashCode2 = Long.hashCode(k1.g.b(composer3, 0));
                k1.c0 c0VarI2 = composer3.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composer3, modifierF2);
                Function0 function0A2 = aVar2.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A2);
                } else {
                    composer3.j();
                }
                Composer composerA2 = q3.a(composer3);
                q3.b(composerA2, d0VarA2, aVar2.e());
                q3.b(composerA2, c0VarI2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar2.f());
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i4, obj), AutomationID.MEMBERSHIP_OFFER_TEXT_ENTITLEMENT_NO_ENTITLEMENT_AVAILABLE.getValue());
                int iA = r3.j.b.a();
                long jA = b3.a.a(j70.c.hyperion_cool_gray_700, composer3, 0);
                k3.k[] kVarArr = new k3.k[i4];
                kVarArr[0] = k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                composer2 = composer3;
                af.g(emptyLabel, semanticsDescription, jA, (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iA), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                composer2.l();
                Unit unit2 = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.i
                public final Object invoke(Object obj2, Object obj3) {
                    return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$1(modifier3, membershipEntitlementSectionDisplayModel, function2, function0, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0(final List list, final MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, final Function2 function2, final Function0 function0, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, s1.v.c(-422356835, true, new Function4() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.g
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0$0(list, membershipEntitlementSectionDisplayModel, function2, function0, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0$0(List list, MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, final Function2 function2, final Function0 function0, h0.h hVar, int i, Composer composer, int i2) {
        int i3;
        DiscountItemDisplayModel discountItemDisplayModel;
        float f;
        Object obj;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer2.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer2.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-422356835, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipEntitlementSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipEntitlementSection.kt:45)");
            }
            DiscountItemDisplayModel discountItemDisplayModel2 = (DiscountItemDisplayModel) CollectionsKt.getOrNull(list, i);
            if (discountItemDisplayModel2 == null) {
                composer2.v(1821844366);
                composer2.t();
            } else {
                composer2.v(1821844367);
                if (i == 0) {
                    composer2.v(-1089763785);
                    String title = membershipEntitlementSectionDisplayModel.getTitle();
                    if (title == null) {
                        composer2.v(-1089704607);
                        composer2.t();
                        discountItemDisplayModel = discountItemDisplayModel2;
                        f = 0.0f;
                        obj = null;
                    } else {
                        composer2.v(-1089704606);
                        Modifier modifierR = o2.r(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 7, (Object) null);
                        Object objO = composer2.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j
                                public final Object invoke(Object obj2) {
                                    return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0$0$0$0$0$0((d3.f0) obj2);
                                }
                            };
                            composer2.I(objO);
                        }
                        f = 0.0f;
                        discountItemDisplayModel = discountItemDisplayModel2;
                        obj = null;
                        af.g(title, d3.u.f(modifierR, false, (Function1) objO, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        composer2 = composer;
                        composer2.t();
                    }
                    String toggleOnAllLabel = membershipEntitlementSectionDisplayModel.getToggleOnAllLabel();
                    if (toggleOnAllLabel == null) {
                        composer2.v(-1088590250);
                    } else {
                        composer2.v(-1088590249);
                        Modifier modifierH = g3.h(Modifier.a, f, 1, obj);
                        Object objO2 = composer2.O();
                        Composer.a aVar = Composer.a;
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.k
                                public final Object invoke(Object obj2) {
                                    return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0$0$0$1$0$0((d3.f0) obj2);
                                }
                            };
                            composer2.I(objO2);
                        }
                        Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO2, 1, obj);
                        int toggleOnAllCheckboxRes = membershipEntitlementSectionDisplayModel.getToggleOnAllCheckboxRes();
                        boolean zChanged = composer2.changed(function0);
                        Object objO3 = composer2.O();
                        if (zChanged || objO3 == aVar.a()) {
                            objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.l
                                public final Object invoke() {
                                    return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0$0$0$1$1$0(function0);
                                }
                            };
                            composer2.I(objO3);
                        }
                        Composer composer3 = composer2;
                        ImageLabelRowKt.ImageLabelRow(modifierF, toggleOnAllCheckboxRes, toggleOnAllLabel, (Function0) objO3, composer3, 0);
                        composer2 = composer3;
                    }
                    composer2.t();
                } else {
                    discountItemDisplayModel = discountItemDisplayModel2;
                    composer2.v(-1091939055);
                }
                composer2.t();
                final DiscountItemDisplayModel discountItemDisplayModel3 = discountItemDisplayModel;
                boolean zChanged2 = composer2.changed(function2) | composer2.R(discountItemDisplayModel3);
                Object objO4 = composer2.O();
                if (zChanged2 || objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.m
                        public final Object invoke(Object obj2) {
                            return MembershipEntitlementSectionKt.MembershipEntitlementSection$lambda$0$0$0$0$0$0$2$0(function2, discountItemDisplayModel3, (String) obj2);
                        }
                    };
                    composer2.I(objO4);
                }
                DiscountCardKt.DiscountCard(null, discountItemDisplayModel3, (Function1) objO4, null, composer2, 0, 9);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0$0$0$0$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.MEMBERSHIP_OFFER_TEXT_ENTITLEMENT_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0$0$0$1$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.MEMBERSHIP_OFFER_CHECK_BOX_ENTITLEMENT_SELECT_ALL_OFFERS.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0$0$0$1$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$0$0$0$0$0$0$2$0(Function2 function2, DiscountItemDisplayModel discountItemDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(str, "offerId");
        function2.invoke(discountItemDisplayModel.getId(), str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipEntitlementSection$lambda$1(Modifier modifier, MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        MembershipEntitlementSection(modifier, membershipEntitlementSectionDisplayModel, function2, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
