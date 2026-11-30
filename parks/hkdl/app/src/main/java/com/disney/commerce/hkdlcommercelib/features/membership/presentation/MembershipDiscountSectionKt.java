package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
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
import com.disney.dpep_database.util.objects.MethodChannelParams;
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
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"MembershipDiscountSection", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionDisplayModel;", "onSelectedOfferItem", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipDiscountSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipDiscountSection.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n87#2:105\n85#2,8:106\n87#2:149\n85#2,8:150\n94#2:188\n94#2:192\n80#3,6:114\n87#3,3:129\n90#3,2:138\n80#3,6:158\n87#3,3:173\n90#3,2:182\n94#3:187\n94#3:191\n391#4,9:120\n400#4:140\n391#4,9:164\n400#4,3:184\n401#4,2:189\n4360#5,6:132\n4360#5,6:176\n113#6:141\n113#6:142\n113#6:193\n113#6:194\n1282#7,6:143\n1282#7,6:195\n1282#7,6:201\n*S KotlinDebug\n*F\n+ 1 MembershipDiscountSection.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDiscountSectionKt\n*L\n35#1:105\n35#1:106,8\n83#1:149\n83#1:150,8\n83#1:188\n35#1:192\n35#1:114,6\n35#1:129,3\n35#1:138,2\n83#1:158,6\n83#1:173,3\n83#1:182,2\n83#1:187\n35#1:191\n35#1:120,9\n35#1:140\n83#1:164,9\n83#1:184,3\n35#1:189,2\n35#1:132,6\n83#1:176,6\n42#1:141\n43#1:142\n50#1:193\n56#1:194\n44#1:143,6\n57#1:195,6\n74#1:201,6\n*E\n"})
public final class MembershipDiscountSectionKt {
    public static final void MembershipDiscountSection(Modifier modifier, final MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, final Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        androidx.compose.foundation.layout.i iVar;
        int i4;
        Intrinsics.checkNotNullParameter(membershipDiscountSectionDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function1, "onSelectedOfferItem");
        Composer composerD = composer.D(-1987146023);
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
            i3 |= composerD.R(membershipDiscountSectionDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            modifier3 = i5 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1987146023, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipDiscountSection (MembershipDiscountSection.kt:33)");
            }
            Modifier modifierF = g3.f(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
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
            final List<DiscountItemDisplayModel> itemList = membershipDiscountSectionDisplayModel.getItemList();
            if (itemList == null) {
                composerD.v(436251271);
                composerD.t();
                iVar = iVar2;
                i4 = 1;
            } else {
                composerD.v(436251272);
                y1.e.b bVarG = aVar.g();
                androidx.compose.foundation.layout.i.f fVarR = iVar2.r(u3.h.h(12));
                Modifier modifierP = o2.p(Modifier.a, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                boolean zR = ((i3 & 896) == 256) | composerD.R(itemList) | ((i3 & 14) == 4) | composerD.R(membershipDiscountSectionDisplayModel);
                Object objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.e
                        public final Object invoke(Object obj) {
                            return MembershipDiscountSectionKt.MembershipDiscountSection$lambda$0$0$0$0(itemList, modifier3, membershipDiscountSectionDisplayModel, function1, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                }
                iVar = iVar2;
                i4 = 1;
                LazyDslKt.LazyColumn(modifierP, (LazyListState) null, (r2) null, false, fVarR, bVarG, (w0) null, false, (OverscrollEffect) null, (Function1) objO, composerD, 221190, 462);
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            String emptyLabel = membershipDiscountSectionDisplayModel.getEmptyLabel();
            if (emptyLabel == null) {
                composerD.v(438332828);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(438332829);
                Modifier modifierF2 = g3.f(modifier3, BitmapDescriptorFactory.HUE_RED, i4, (Object) r7);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.e(), aVar.k(), composerD, 6);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
                Function0 function0A2 = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA2, aVar2.e());
                q3.b(composerA2, c0VarI2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar2.f());
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, i4, (Object) 0), AutomationID.MEMBERSHIP_OFFER_TEXT_DISCOUNT_NO_DISCOUNT_AVAILABLE.getValue());
                int iA = r3.j.b.a();
                long jA = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                k3.k[] kVarArr = new k3.k[i4];
                kVarArr[0] = k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null);
                composer2 = composerD;
                af.g(emptyLabel, semanticsDescription, jA, (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iA), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                composer2.l();
                Unit unit2 = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.f
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipDiscountSectionKt.MembershipDiscountSection$lambda$1(modifier3, membershipDiscountSectionDisplayModel, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipDiscountSection$lambda$0$0$0$0(final List list, final Modifier modifier, final MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, final Function1 function1, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, s1.v.c(-1799787054, true, new Function4() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.d
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MembershipDiscountSectionKt.MembershipDiscountSection$lambda$0$0$0$0$0(list, modifier, membershipDiscountSectionDisplayModel, function1, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipDiscountSection$lambda$0$0$0$0$0(List list, Modifier modifier, MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, final Function1 function1, h0.h hVar, int i, Composer composer, int i2) {
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer2.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer2.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1799787054, i3, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipDiscountSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipDiscountSection.kt:45)");
            }
            DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) CollectionsKt.getOrNull(list, i);
            if (discountItemDisplayModel == null) {
                composer2.v(915715258);
                composer2.t();
            } else {
                composer2.v(915715259);
                if (i == 0) {
                    composer2.v(-1939533820);
                    float f = 16;
                    j3.a(g3.r(modifier, u3.h.h(f)), composer2, 0);
                    String title = membershipDiscountSectionDisplayModel.getTitle();
                    if (title == null) {
                        composer2.v(-1939356842);
                    } else {
                        composer2.v(-1939356841);
                        Modifier modifierR = o2.r(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, u3.h.h(f), 7, (Object) null);
                        Object objO = composer2.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.b
                                public final Object invoke(Object obj) {
                                    return MembershipDiscountSectionKt.MembershipDiscountSection$lambda$0$0$0$0$0$0$0$0$0((d3.f0) obj);
                                }
                            };
                            composer2.I(objO);
                        }
                        af.g(title, d3.u.f(modifierR, false, (Function1) objO, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                        composer2 = composer;
                    }
                    composer2.t();
                } else {
                    composer2.v(-1941677532);
                }
                composer2.t();
                boolean zChanged = composer2.changed(function1);
                Object objO2 = composer2.O();
                if (zChanged || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.c
                        public final Object invoke(Object obj) {
                            return MembershipDiscountSectionKt.MembershipDiscountSection$lambda$0$0$0$0$0$0$1$0(function1, (String) obj);
                        }
                    };
                    composer2.I(objO2);
                }
                DiscountCardKt.DiscountCard(null, discountItemDisplayModel, (Function1) objO2, null, composer2, 0, 9);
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
    public static final Unit MembershipDiscountSection$lambda$0$0$0$0$0$0$0$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.MEMBERSHIP_OFFER_TEXT_DISCOUNT_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipDiscountSection$lambda$0$0$0$0$0$0$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipDiscountSection$lambda$1(Modifier modifier, MembershipDiscountSectionDisplayModel membershipDiscountSectionDisplayModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        MembershipDiscountSection(modifier, membershipDiscountSectionDisplayModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
