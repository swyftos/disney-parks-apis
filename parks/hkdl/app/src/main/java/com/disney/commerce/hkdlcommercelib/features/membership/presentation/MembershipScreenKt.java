package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import c0.f2;
import c0.w0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerAccessibility;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountStickyBottomSectionKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.voucher.ErrorScreenKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.LaunchMaintenanceActivityComposeKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.LoadingScreenKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.LoginComposeKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.ObserveFragmentResultKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.HKDLNavigationBarAccessibility;
import com.disney.hkdlcore.views.components.HKDLNavigationBarKt;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdluilib.view.alert.AlertMessageBarDisplayModel;
import com.disney.hkdluilib.view.alert.AlertMessageBarKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import k0.d1;
import k0.h1;
import k1.d3;
import k1.h3;
import k1.k2;
import k1.l3;
import k1.m1;
import k1.n3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aA\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0017²\u0006\f\u0010\u000f\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "parentFragmentManager", "Landroidx/navigation/n0;", "navController", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, MembershipFragment.BUNDLE_KEY_IS_APPLIED_ENTITLEMENT, "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "productViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel;", "viewModel", C4Constants.LogDomain.DEFAULT, "MembershipScreen", "(Landroidx/fragment/app/FragmentManager;Landroidx/navigation/n0;Ljava/lang/String;ZLcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipViewModel;Landroidx/compose/runtime/Composer;II)V", "toolbarTitle", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "emptyViewState", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "loadingState", C4Constants.LogDomain.DEFAULT, "selectedTabIndex", "isDescriptionShown", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipScreenKt\n+ 2 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,328:1\n68#2:329\n57#2,10:330\n75#3:340\n75#3:433\n75#3:434\n75#3:435\n75#3:516\n75#3:517\n75#3:518\n75#3:519\n1282#4,6:341\n1282#4,6:347\n1282#4,6:353\n1282#4,6:359\n1282#4,6:365\n1282#4,6:409\n1282#4,6:415\n1282#4,6:421\n1282#4,6:427\n1282#4,6:436\n1282#4,6:442\n1282#4,6:452\n1282#4,6:458\n1282#4,6:464\n1282#4,6:470\n1282#4,6:476\n1282#4,6:482\n1282#4,6:488\n1282#4,6:494\n1282#4,6:500\n1282#4,6:520\n1282#4,6:526\n1282#4,6:532\n1282#4,6:538\n1282#4,6:544\n87#5:371\n84#5,9:372\n94#5:451\n80#6,6:381\n87#6,3:396\n90#6,2:405\n94#6:450\n391#7,9:387\n400#7:407\n401#7,2:448\n4360#8,6:399\n113#9:408\n85#10:506\n85#10:507\n85#10:508\n85#10:513\n117#10,2:514\n1#11:509\n78#12:510\n111#12,2:511\n*S KotlinDebug\n*F\n+ 1 MembershipScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipScreenKt\n*L\n68#1:329\n68#1:330,10\n77#1:340\n224#1:433\n226#1:434\n227#1:435\n147#1:516\n148#1:517\n152#1:518\n153#1:519\n86#1:341,6\n94#1:347,6\n95#1:353,6\n98#1:359,6\n103#1:365,6\n118#1:409,6\n123#1:415,6\n131#1:421,6\n138#1:427,6\n235#1:436,6\n238#1:442,6\n247#1:452,6\n255#1:458,6\n262#1:464,6\n274#1:470,6\n280#1:476,6\n296#1:482,6\n306#1:488,6\n316#1:494,6\n325#1:500,6\n160#1:520,6\n169#1:526,6\n196#1:532,6\n206#1:538,6\n209#1:544,6\n109#1:371\n109#1:372,9\n109#1:451\n109#1:381,6\n109#1:396,3\n109#1:405,2\n109#1:450\n109#1:387,9\n109#1:407\n109#1:448,2\n109#1:399,6\n117#1:408\n80#1:506\n82#1:507\n83#1:508\n131#1:513\n131#1:514,2\n95#1:510\n95#1:511,2\n*E\n"})
public final class MembershipScreenKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0231  */
    /* JADX WARN: Code duplicated, block: B:104:0x0283  */
    /* JADX WARN: Code duplicated, block: B:107:0x028f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0293  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x0322  */
    /* JADX WARN: Code duplicated, block: B:121:0x0328  */
    /* JADX WARN: Code duplicated, block: B:124:0x0382  */
    /* JADX WARN: Code duplicated, block: B:127:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:134:0x0451  */
    /* JADX WARN: Code duplicated, block: B:136:0x0457  */
    /* JADX WARN: Code duplicated, block: B:139:0x046c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0472  */
    /* JADX WARN: Code duplicated, block: B:144:0x0491  */
    /* JADX WARN: Code duplicated, block: B:146:0x049b  */
    /* JADX WARN: Code duplicated, block: B:148:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:150:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:156:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x050e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0514  */
    /* JADX WARN: Code duplicated, block: B:166:0x053c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0542  */
    /* JADX WARN: Code duplicated, block: B:171:0x0569  */
    /* JADX WARN: Code duplicated, block: B:173:0x056f  */
    /* JADX WARN: Code duplicated, block: B:176:0x058d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0593  */
    /* JADX WARN: Code duplicated, block: B:181:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:183:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:186:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:188:0x05de  */
    /* JADX WARN: Code duplicated, block: B:191:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:193:0x0600  */
    /* JADX WARN: Code duplicated, block: B:196:0x0613  */
    /* JADX WARN: Code duplicated, block: B:78:0x0132  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0202  */
    /* JADX WARN: Code duplicated, block: B:99:0x022b  */
    public static final void MembershipScreen(final FragmentManager fragmentManager, final androidx.navigation.n0 n0Var, final String str, final boolean z, final ProductViewModel productViewModel, MembershipViewModel membershipViewModel, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        MembershipViewModel membershipViewModel2;
        final MembershipViewModel membershipViewModel3;
        int i4;
        int i5;
        final MembershipViewModel membershipViewModel4;
        final Activity activity;
        final List list;
        final MembershipDisplayModel membershipDisplayModel;
        boolean zR;
        Object objO;
        boolean zR2;
        Object objO2;
        final d1 d1VarN;
        Object objO3;
        Composer.a aVar;
        m1 m1Var;
        boolean zR3;
        Object objO4;
        boolean zChanged;
        Object objO5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO6;
        boolean zR4;
        Object objO7;
        Composer composer2;
        Object objO8;
        final o1 o1Var;
        boolean zR5;
        Object objO9;
        Composer composer3;
        final m1 m1Var2;
        final MembershipViewModel membershipViewModel5;
        m1 m1Var3;
        Composer composer4;
        boolean zR6;
        Object objO10;
        boolean zR7;
        Object objO11;
        EmptyStatus emptyStatusMembershipScreen$lambda$1;
        boolean zR8;
        Object objO12;
        boolean zR9;
        Object objO13;
        boolean zR10;
        Object objO14;
        final Activity activity2;
        MembershipViewModel membershipViewModel6;
        boolean zR11;
        Object objO15;
        boolean zR12;
        Object objO16;
        boolean zR13;
        Object objO17;
        boolean zR14;
        Object objO18;
        boolean zR15;
        Object objO19;
        boolean zR16;
        Object objO20;
        Intrinsics.checkNotNullParameter(fragmentManager, "parentFragmentManager");
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Composer composerD = composer.D(-469647432);
        if ((i & 6) == 0) {
            i3 = (composerD.R(fragmentManager) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(n0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.w(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(productViewModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                membershipViewModel2 = membershipViewModel;
                int i6 = composerD.R(membershipViewModel2) ? 131072 : 65536;
                i3 |= i6;
            } else {
                membershipViewModel2 = membershipViewModel;
            }
            i3 |= i6;
        } else {
            membershipViewModel2 = membershipViewModel;
        }
        if (composerD.g((74899 & i3) != 74898, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 32) != 0) {
                    u1.c cVarCreateFactory = MembershipViewModel.INSTANCE.createFactory(str, z, (List) productViewModel.getStoredEntitlement().getValue(), (CardResponse) productViewModel.getStoredCard().getValue());
                    androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    i4 = 1;
                    r1 r1VarC = u5.d.c(Reflection.getOrCreateKotlinClass(MembershipViewModel.class), sVarC, (String) null, cVarCreateFactory, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
                    composerD = composerD;
                    membershipViewModel2 = (MembershipViewModel) r1VarC;
                    i3 &= -458753;
                }
                i5 = i3;
                membershipViewModel4 = membershipViewModel2;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-469647432, i5, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen (MembershipScreen.kt:75)");
                }
                activity = (Activity) composerD.p(d.s.c());
                list = (List) androidx.compose.runtime.d0.a(membershipViewModel4.getTabLabelList(), (CoroutineContext) null, composerD, 0, i4).getValue();
                n3 n3VarA = androidx.compose.runtime.d0.a(membershipViewModel4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, i4);
                membershipDisplayModel = (MembershipDisplayModel) androidx.compose.runtime.d0.a(membershipViewModel4.getMembershipDisplayModel(), (CoroutineContext) null, composerD, 0, i4).getValue();
                n3 n3VarA2 = androidx.compose.runtime.d0.a(membershipViewModel4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, i4);
                n3 n3VarA3 = androidx.compose.runtime.d0.a(membershipViewModel4.getLoadingState(), (CoroutineContext) null, composerD, 0, i4);
                zR = composerD.R(membershipViewModel4);
                objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h0
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$3$0(membershipViewModel4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO);
                }
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager, MembershipViewModel.REQUEST_KEY_MEMBERSHIP_POP_UP, (Function1) objO, composerD, (i5 & 14) | 48);
                zR2 = composerD.R(list);
                objO2 = composerD.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j0
                        public final Object invoke() {
                            return Integer.valueOf(list.size());
                        }
                    };
                    composerD.I(objO2);
                }
                int i7 = i5;
                d1VarN = h1.n(0, BitmapDescriptorFactory.HUE_RED, (Function0) objO2, composerD, 0, 3);
                objO3 = composerD.O();
                aVar = Composer.a;
                if (objO3 == aVar.a()) {
                    objO3 = h3.a(0);
                    composerD.I(objO3);
                }
                m1Var = (m1) objO3;
                Integer numValueOf = Integer.valueOf(m1Var.c());
                zR3 = composerD.R(membershipViewModel4) | composerD.changed(d1VarN);
                objO4 = composerD.O();
                if (zR3 || objO4 == aVar.a()) {
                    objO4 = new MembershipScreenKt$MembershipScreen$2$1(membershipViewModel4, d1VarN, m1Var, null);
                    composerD.I(objO4);
                }
                k1.q0.g(numValueOf, (Function2) objO4, composerD, 0);
                Integer numValueOf2 = Integer.valueOf(d1VarN.s());
                Boolean boolValueOf = Boolean.valueOf(d1VarN.isScrollInProgress());
                zChanged = composerD.changed(d1VarN);
                objO5 = composerD.O();
                if (zChanged || objO5 == aVar.a()) {
                    objO5 = new MembershipScreenKt$MembershipScreen$3$1(d1VarN, m1Var, null);
                    composerD.I(objO5);
                }
                k1.q0.f(numValueOf2, boolValueOf, (Function2) objO5, composerD, 0);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(g3.f(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null);
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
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
                q3.b(composerA, d0VarA, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                Modifier modifierR = o2.r(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(8), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    objO6 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.k0
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$0$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierF = d3.u.f(modifierR, false, (Function1) objO6, 1, (Object) null);
                String strMembershipScreen$lambda$0 = MembershipScreen$lambda$0(n3VarA);
                Integer numValueOf3 = Integer.valueOf(R.drawable.ic_close);
                zR4 = composerD.R(fragmentManager);
                objO7 = composerD.O();
                if (zR4 || objO7 == aVar.a()) {
                    objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$1$0(fragmentManager);
                        }
                    };
                    composerD.I(objO7);
                }
                composer2 = composerD;
                HKDLNavigationBarKt.HKDLNavigationBar(modifierF, strMembershipScreen$lambda$0, null, numValueOf3, null, (Function0) objO7, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.MEMBERSHIP_OFFER_TEXT_NAV_BAR_TITLE.getValue(), AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composer2, HKDLNavigationBarAccessibility.$stable << 27, 468);
                objO8 = composer2.O();
                if (objO8 == aVar.a()) {
                    objO8 = androidx.compose.runtime.d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                    composer2.I(objO8);
                }
                o1Var = (o1) objO8;
                Modifier modifierC = androidx.compose.foundation.layout.e0.c(f0Var, g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.0f, false, 2, (Object) null);
                zR5 = composer2.R(list) | composer2.changed(d1VarN) | composer2.R(membershipDisplayModel) | composer2.R(membershipViewModel4);
                objO9 = composer2.O();
                if (!zR5 || objO9 == aVar.a()) {
                    final MembershipViewModel membershipViewModel7 = membershipViewModel4;
                    composer3 = composer2;
                    m1Var2 = m1Var;
                    Function1 function1 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0(o1Var, list, m1Var2, d1VarN, membershipDisplayModel, membershipViewModel7, (LazyListScope) obj);
                        }
                    };
                    membershipViewModel5 = membershipViewModel7;
                    composer3.I(function1);
                    objO9 = function1;
                } else {
                    membershipViewModel5 = membershipViewModel4;
                    composer3 = composer2;
                    m1Var2 = m1Var;
                }
                Function1 function2 = (Function1) objO9;
                m1Var3 = m1Var2;
                composer4 = composer3;
                LazyDslKt.LazyColumn(modifierC, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function2, composer4, 0, 510);
                String strLocalize = ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "cta.lable.btn_confirm.text");
                DiscountBannerDisplayModel discountBannerDisplayModel = new DiscountBannerDisplayModel(ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.title.change_to_voucher.text"), ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.cta.change_to_voucher.text"), R.drawable.apply_vocuher, new DiscountBannerAccessibility(AutomationID.MEMBERSHIP_OFFER_BTN_SUBMIT.getValue(), AutomationID.MEMBERSHIP_OFFER_TEXT_CHANGE_TO_VOUCHER.getValue(), AutomationID.MEMBERSHIP_OFFER_BTN_CHANGE_TO_VOUCHER.getValue()));
                zR6 = composer4.R(membershipViewModel5);
                objO10 = composer4.O();
                if (zR6 || objO10 == aVar.a()) {
                    objO10 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.t
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$6$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO10);
                }
                Function0 function0 = (Function0) objO10;
                zR7 = composer4.R(membershipViewModel5);
                objO11 = composer4.O();
                if (zR7 || objO11 == aVar.a()) {
                    objO11 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.u
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$7$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO11);
                }
                DiscountStickyBottomSectionKt.DiscountStickyBottomSection(aVar2, true, strLocalize, discountBannerDisplayModel, function0, (Function0) objO11, composer4, 54);
                composerD = composer4;
                composerD.l();
                emptyStatusMembershipScreen$lambda$1 = MembershipScreen$lambda$1(n3VarA2);
                if (emptyStatusMembershipScreen$lambda$1 == null) {
                    composerD.v(1745041287);
                } else {
                    composerD.v(1745041288);
                    zR8 = composerD.R(membershipViewModel5);
                    objO12 = composerD.O();
                    if (zR8 || objO12 == aVar.a()) {
                        objO12 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.v
                            public final Object invoke() {
                                return MembershipScreenKt.MembershipScreen$lambda$11$0$0(membershipViewModel5);
                            }
                        };
                        composerD.I(objO12);
                    }
                    ErrorScreenKt.ErrorScreen(emptyStatusMembershipScreen$lambda$1, null, (Function0) objO12, composerD, 0, 2);
                    Unit unit = Unit.INSTANCE;
                }
                composerD.t();
                LoadingScreenKt.LoadingScreen(MembershipScreen$lambda$2(n3VarA3), composerD, LoadingState.$stable);
                ln0.i<Unit> routeToLoginEvent = membershipViewModel5.getRouteToLoginEvent();
                zR9 = composerD.R(activity) | composerD.R(membershipViewModel5);
                objO13 = composerD.O();
                if (zR9 || objO13 == aVar.a()) {
                    objO13 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.w
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$12$0(activity, membershipViewModel5, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO13);
                }
                LoginComposeKt.LaunchSignInActivity(routeToLoginEvent, (Function1) objO13, composerD, 0, 0);
                zR10 = composerD.R(membershipViewModel5) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO14 = composerD.O();
                if (!zR10 || objO14 == aVar.a()) {
                    activity2 = activity;
                    membershipViewModel6 = membershipViewModel5;
                    MembershipScreenKt$MembershipScreen$7$1 membershipScreenKt$MembershipScreen$7$1 = new MembershipScreenKt$MembershipScreen$7$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$7$1);
                    objO14 = membershipScreenKt$MembershipScreen$7$1;
                } else {
                    activity2 = activity;
                    membershipViewModel6 = membershipViewModel5;
                }
                int i8 = (i7 >> 15) & 14;
                k1.q0.g(membershipViewModel6, (Function2) objO14, composerD, i8);
                zR11 = composerD.R(membershipViewModel6);
                objO15 = composerD.O();
                if (zR11 || objO15 == aVar.a()) {
                    objO15 = new MembershipScreenKt$MembershipScreen$8$1(membershipViewModel6, m1Var3, null);
                    composerD.I(objO15);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO15, composerD, i8);
                zR12 = composerD.R(membershipViewModel6) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO16 = composerD.O();
                if (zR12 || objO16 == aVar.a()) {
                    MembershipScreenKt$MembershipScreen$9$1 membershipScreenKt$MembershipScreen$9$1 = new MembershipScreenKt$MembershipScreen$9$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$9$1);
                    objO16 = membershipScreenKt$MembershipScreen$9$1;
                }
                k1.q0.g(membershipViewModel6, (Function2) objO16, composerD, i8);
                zR13 = composerD.R(membershipViewModel6) | composerD.R(productViewModel);
                objO17 = composerD.O();
                if (zR13 || objO17 == aVar.a()) {
                    objO17 = new MembershipScreenKt$MembershipScreen$10$1(membershipViewModel6, productViewModel, null);
                    composerD.I(objO17);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO17, composerD, i8);
                zR14 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO18 = composerD.O();
                if (zR14 || objO18 == aVar.a()) {
                    objO18 = new MembershipScreenKt$MembershipScreen$11$1(membershipViewModel6, fragmentManager, n0Var, null);
                    composerD.I(objO18);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO18, composerD, i8);
                zR15 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager);
                objO19 = composerD.O();
                if (zR15 || objO19 == aVar.a()) {
                    objO19 = new MembershipScreenKt$MembershipScreen$12$1(membershipViewModel6, fragmentManager, null);
                    composerD.I(objO19);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO19, composerD, i8);
                ln0.i<String> routeToMaintenanceEvent = membershipViewModel6.getRouteToMaintenanceEvent();
                zR16 = composerD.R(activity2);
                objO20 = composerD.O();
                if (zR16 || objO20 == aVar.a()) {
                    objO20 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.x
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$19$0(activity2, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO20);
                }
                LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent, (Function1) objO20, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                membershipViewModel3 = membershipViewModel6;
            } else {
                composerD.r();
                if ((i2 & 32) != 0) {
                    i5 = i3 & (-458753);
                    membershipViewModel4 = membershipViewModel2;
                    i4 = 1;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-469647432, i5, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen (MembershipScreen.kt:75)");
                }
                activity = (Activity) composerD.p(d.s.c());
                list = (List) androidx.compose.runtime.d0.a(membershipViewModel4.getTabLabelList(), (CoroutineContext) null, composerD, 0, i4).getValue();
                n3 n3VarA4 = androidx.compose.runtime.d0.a(membershipViewModel4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, i4);
                membershipDisplayModel = (MembershipDisplayModel) androidx.compose.runtime.d0.a(membershipViewModel4.getMembershipDisplayModel(), (CoroutineContext) null, composerD, 0, i4).getValue();
                n3 n3VarA5 = androidx.compose.runtime.d0.a(membershipViewModel4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, i4);
                n3 n3VarA6 = androidx.compose.runtime.d0.a(membershipViewModel4.getLoadingState(), (CoroutineContext) null, composerD, 0, i4);
                zR = composerD.R(membershipViewModel4);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h0
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$3$0(membershipViewModel4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h0
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$3$0(membershipViewModel4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO);
                }
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager, MembershipViewModel.REQUEST_KEY_MEMBERSHIP_POP_UP, (Function1) objO, composerD, (i5 & 14) | 48);
                zR2 = composerD.R(list);
                objO2 = composerD.O();
                if (zR2) {
                    objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j0
                        public final Object invoke() {
                            return Integer.valueOf(list.size());
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j0
                        public final Object invoke() {
                            return Integer.valueOf(list.size());
                        }
                    };
                    composerD.I(objO2);
                }
                int i9 = i5;
                d1VarN = h1.n(0, BitmapDescriptorFactory.HUE_RED, (Function0) objO2, composerD, 0, 3);
                objO3 = composerD.O();
                aVar = Composer.a;
                if (objO3 == aVar.a()) {
                    objO3 = h3.a(0);
                    composerD.I(objO3);
                }
                m1Var = (m1) objO3;
                Integer numValueOf4 = Integer.valueOf(m1Var.c());
                zR3 = composerD.R(membershipViewModel4) | composerD.changed(d1VarN);
                objO4 = composerD.O();
                if (zR3) {
                    objO4 = new MembershipScreenKt$MembershipScreen$2$1(membershipViewModel4, d1VarN, m1Var, null);
                    composerD.I(objO4);
                } else {
                    objO4 = new MembershipScreenKt$MembershipScreen$2$1(membershipViewModel4, d1VarN, m1Var, null);
                    composerD.I(objO4);
                }
                k1.q0.g(numValueOf4, (Function2) objO4, composerD, 0);
                Integer numValueOf5 = Integer.valueOf(d1VarN.s());
                Boolean boolValueOf2 = Boolean.valueOf(d1VarN.isScrollInProgress());
                zChanged = composerD.changed(d1VarN);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new MembershipScreenKt$MembershipScreen$3$1(d1VarN, m1Var, null);
                    composerD.I(objO5);
                } else {
                    objO5 = new MembershipScreenKt$MembershipScreen$3$1(d1VarN, m1Var, null);
                    composerD.I(objO5);
                }
                k1.q0.f(numValueOf5, boolValueOf2, (Function2) objO5, composerD, 0);
                Modifier.a aVar4 = Modifier.a;
                Modifier modifierD2 = androidx.compose.foundation.h.d(g3.f(aVar4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD2);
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
                q3.b(composerA, d0VarA2, aVar5.e());
                q3.b(composerA, c0VarI2, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar5.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                Modifier modifierR2 = o2.r(g3.h(aVar4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(8), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
                objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    objO6 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.k0
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$0$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierF2 = d3.u.f(modifierR2, false, (Function1) objO6, 1, (Object) null);
                String strMembershipScreen$lambda$1 = MembershipScreen$lambda$0(n3VarA4);
                Integer numValueOf6 = Integer.valueOf(R.drawable.ic_close);
                zR4 = composerD.R(fragmentManager);
                objO7 = composerD.O();
                if (zR4) {
                    objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$1$0(fragmentManager);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$1$0(fragmentManager);
                        }
                    };
                    composerD.I(objO7);
                }
                composer2 = composerD;
                HKDLNavigationBarKt.HKDLNavigationBar(modifierF2, strMembershipScreen$lambda$1, null, numValueOf6, null, (Function0) objO7, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.MEMBERSHIP_OFFER_TEXT_NAV_BAR_TITLE.getValue(), AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composer2, HKDLNavigationBarAccessibility.$stable << 27, 468);
                objO8 = composer2.O();
                if (objO8 == aVar.a()) {
                    objO8 = androidx.compose.runtime.d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                    composer2.I(objO8);
                }
                o1Var = (o1) objO8;
                Modifier modifierC2 = androidx.compose.foundation.layout.e0.c(f0Var2, g3.h(aVar4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.0f, false, 2, (Object) null);
                zR5 = composer2.R(list) | composer2.changed(d1VarN) | composer2.R(membershipDisplayModel) | composer2.R(membershipViewModel4);
                objO9 = composer2.O();
                if (zR5) {
                    final MembershipViewModel membershipViewModel8 = membershipViewModel4;
                    composer3 = composer2;
                    m1Var2 = m1Var;
                    Function1 function3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0(o1Var, list, m1Var2, d1VarN, membershipDisplayModel, membershipViewModel8, (LazyListScope) obj);
                        }
                    };
                    membershipViewModel5 = membershipViewModel8;
                    composer3.I(function3);
                    objO9 = function3;
                } else {
                    final MembershipViewModel membershipViewModel9 = membershipViewModel4;
                    composer3 = composer2;
                    m1Var2 = m1Var;
                    Function1 function4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0(o1Var, list, m1Var2, d1VarN, membershipDisplayModel, membershipViewModel9, (LazyListScope) obj);
                        }
                    };
                    membershipViewModel5 = membershipViewModel9;
                    composer3.I(function4);
                    objO9 = function4;
                }
                Function1 function5 = (Function1) objO9;
                m1Var3 = m1Var2;
                composer4 = composer3;
                LazyDslKt.LazyColumn(modifierC2, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function5, composer4, 0, 510);
                String strLocalize2 = ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "cta.lable.btn_confirm.text");
                DiscountBannerDisplayModel discountBannerDisplayModel2 = new DiscountBannerDisplayModel(ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.title.change_to_voucher.text"), ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.cta.change_to_voucher.text"), R.drawable.apply_vocuher, new DiscountBannerAccessibility(AutomationID.MEMBERSHIP_OFFER_BTN_SUBMIT.getValue(), AutomationID.MEMBERSHIP_OFFER_TEXT_CHANGE_TO_VOUCHER.getValue(), AutomationID.MEMBERSHIP_OFFER_BTN_CHANGE_TO_VOUCHER.getValue()));
                zR6 = composer4.R(membershipViewModel5);
                objO10 = composer4.O();
                if (zR6) {
                    objO10 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.t
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$6$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO10);
                } else {
                    objO10 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.t
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$6$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO10);
                }
                Function0 function6 = (Function0) objO10;
                zR7 = composer4.R(membershipViewModel5);
                objO11 = composer4.O();
                if (zR7) {
                    objO11 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.u
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$7$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO11);
                } else {
                    objO11 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.u
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$7$0(membershipViewModel5);
                        }
                    };
                    composer4.I(objO11);
                }
                DiscountStickyBottomSectionKt.DiscountStickyBottomSection(aVar4, true, strLocalize2, discountBannerDisplayModel2, function6, (Function0) objO11, composer4, 54);
                composerD = composer4;
                composerD.l();
                emptyStatusMembershipScreen$lambda$1 = MembershipScreen$lambda$1(n3VarA5);
                if (emptyStatusMembershipScreen$lambda$1 == null) {
                    composerD.v(1745041287);
                } else {
                    composerD.v(1745041288);
                    zR8 = composerD.R(membershipViewModel5);
                    objO12 = composerD.O();
                    if (zR8) {
                        objO12 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.v
                            public final Object invoke() {
                                return MembershipScreenKt.MembershipScreen$lambda$11$0$0(membershipViewModel5);
                            }
                        };
                        composerD.I(objO12);
                    } else {
                        objO12 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.v
                            public final Object invoke() {
                                return MembershipScreenKt.MembershipScreen$lambda$11$0$0(membershipViewModel5);
                            }
                        };
                        composerD.I(objO12);
                    }
                    ErrorScreenKt.ErrorScreen(emptyStatusMembershipScreen$lambda$1, null, (Function0) objO12, composerD, 0, 2);
                    Unit unit2 = Unit.INSTANCE;
                }
                composerD.t();
                LoadingScreenKt.LoadingScreen(MembershipScreen$lambda$2(n3VarA6), composerD, LoadingState.$stable);
                ln0.i<Unit> routeToLoginEvent2 = membershipViewModel5.getRouteToLoginEvent();
                zR9 = composerD.R(activity) | composerD.R(membershipViewModel5);
                objO13 = composerD.O();
                if (zR9) {
                    objO13 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.w
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$12$0(activity, membershipViewModel5, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO13);
                } else {
                    objO13 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.w
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$12$0(activity, membershipViewModel5, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO13);
                }
                LoginComposeKt.LaunchSignInActivity(routeToLoginEvent2, (Function1) objO13, composerD, 0, 0);
                zR10 = composerD.R(membershipViewModel5) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO14 = composerD.O();
                if (zR10) {
                    activity2 = activity;
                    membershipViewModel6 = membershipViewModel5;
                    MembershipScreenKt$MembershipScreen$7$1 membershipScreenKt$MembershipScreen$7$2 = new MembershipScreenKt$MembershipScreen$7$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$7$2);
                    objO14 = membershipScreenKt$MembershipScreen$7$2;
                } else {
                    activity2 = activity;
                    membershipViewModel6 = membershipViewModel5;
                    MembershipScreenKt$MembershipScreen$7$1 membershipScreenKt$MembershipScreen$7$3 = new MembershipScreenKt$MembershipScreen$7$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$7$3);
                    objO14 = membershipScreenKt$MembershipScreen$7$3;
                }
                int i10 = (i9 >> 15) & 14;
                k1.q0.g(membershipViewModel6, (Function2) objO14, composerD, i10);
                zR11 = composerD.R(membershipViewModel6);
                objO15 = composerD.O();
                if (zR11) {
                    objO15 = new MembershipScreenKt$MembershipScreen$8$1(membershipViewModel6, m1Var3, null);
                    composerD.I(objO15);
                } else {
                    objO15 = new MembershipScreenKt$MembershipScreen$8$1(membershipViewModel6, m1Var3, null);
                    composerD.I(objO15);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO15, composerD, i10);
                zR12 = composerD.R(membershipViewModel6) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO16 = composerD.O();
                if (zR12) {
                    MembershipScreenKt$MembershipScreen$9$1 membershipScreenKt$MembershipScreen$9$2 = new MembershipScreenKt$MembershipScreen$9$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$9$2);
                    objO16 = membershipScreenKt$MembershipScreen$9$2;
                } else {
                    MembershipScreenKt$MembershipScreen$9$1 membershipScreenKt$MembershipScreen$9$3 = new MembershipScreenKt$MembershipScreen$9$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                    composerD.I(membershipScreenKt$MembershipScreen$9$3);
                    objO16 = membershipScreenKt$MembershipScreen$9$3;
                }
                k1.q0.g(membershipViewModel6, (Function2) objO16, composerD, i10);
                zR13 = composerD.R(membershipViewModel6) | composerD.R(productViewModel);
                objO17 = composerD.O();
                if (zR13) {
                    objO17 = new MembershipScreenKt$MembershipScreen$10$1(membershipViewModel6, productViewModel, null);
                    composerD.I(objO17);
                } else {
                    objO17 = new MembershipScreenKt$MembershipScreen$10$1(membershipViewModel6, productViewModel, null);
                    composerD.I(objO17);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO17, composerD, i10);
                zR14 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager) | composerD.R(n0Var);
                objO18 = composerD.O();
                if (zR14) {
                    objO18 = new MembershipScreenKt$MembershipScreen$11$1(membershipViewModel6, fragmentManager, n0Var, null);
                    composerD.I(objO18);
                } else {
                    objO18 = new MembershipScreenKt$MembershipScreen$11$1(membershipViewModel6, fragmentManager, n0Var, null);
                    composerD.I(objO18);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO18, composerD, i10);
                zR15 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager);
                objO19 = composerD.O();
                if (zR15) {
                    objO19 = new MembershipScreenKt$MembershipScreen$12$1(membershipViewModel6, fragmentManager, null);
                    composerD.I(objO19);
                } else {
                    objO19 = new MembershipScreenKt$MembershipScreen$12$1(membershipViewModel6, fragmentManager, null);
                    composerD.I(objO19);
                }
                k1.q0.g(membershipViewModel6, (Function2) objO19, composerD, i10);
                ln0.i<String> routeToMaintenanceEvent2 = membershipViewModel6.getRouteToMaintenanceEvent();
                zR16 = composerD.R(activity2);
                objO20 = composerD.O();
                if (zR16) {
                    objO20 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.x
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$19$0(activity2, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO20);
                } else {
                    objO20 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.x
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$19$0(activity2, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO20);
                }
                LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent2, (Function1) objO20, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                membershipViewModel3 = membershipViewModel6;
            }
            i4 = 1;
            i5 = i3;
            membershipViewModel4 = membershipViewModel2;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-469647432, i5, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen (MembershipScreen.kt:75)");
            }
            activity = (Activity) composerD.p(d.s.c());
            list = (List) androidx.compose.runtime.d0.a(membershipViewModel4.getTabLabelList(), (CoroutineContext) null, composerD, 0, i4).getValue();
            n3 n3VarA7 = androidx.compose.runtime.d0.a(membershipViewModel4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, i4);
            membershipDisplayModel = (MembershipDisplayModel) androidx.compose.runtime.d0.a(membershipViewModel4.getMembershipDisplayModel(), (CoroutineContext) null, composerD, 0, i4).getValue();
            n3 n3VarA8 = androidx.compose.runtime.d0.a(membershipViewModel4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, i4);
            n3 n3VarA9 = androidx.compose.runtime.d0.a(membershipViewModel4.getLoadingState(), (CoroutineContext) null, composerD, 0, i4);
            zR = composerD.R(membershipViewModel4);
            objO = composerD.O();
            if (zR) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h0
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$3$0(membershipViewModel4, (Bundle) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.h0
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$3$0(membershipViewModel4, (Bundle) obj);
                    }
                };
                composerD.I(objO);
            }
            ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager, MembershipViewModel.REQUEST_KEY_MEMBERSHIP_POP_UP, (Function1) objO, composerD, (i5 & 14) | 48);
            zR2 = composerD.R(list);
            objO2 = composerD.O();
            if (zR2) {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j0
                    public final Object invoke() {
                        return Integer.valueOf(list.size());
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.j0
                    public final Object invoke() {
                        return Integer.valueOf(list.size());
                    }
                };
                composerD.I(objO2);
            }
            int i11 = i5;
            d1VarN = h1.n(0, BitmapDescriptorFactory.HUE_RED, (Function0) objO2, composerD, 0, 3);
            objO3 = composerD.O();
            aVar = Composer.a;
            if (objO3 == aVar.a()) {
                objO3 = h3.a(0);
                composerD.I(objO3);
            }
            m1Var = (m1) objO3;
            Integer numValueOf7 = Integer.valueOf(m1Var.c());
            zR3 = composerD.R(membershipViewModel4) | composerD.changed(d1VarN);
            objO4 = composerD.O();
            if (zR3) {
                objO4 = new MembershipScreenKt$MembershipScreen$2$1(membershipViewModel4, d1VarN, m1Var, null);
                composerD.I(objO4);
            } else {
                objO4 = new MembershipScreenKt$MembershipScreen$2$1(membershipViewModel4, d1VarN, m1Var, null);
                composerD.I(objO4);
            }
            k1.q0.g(numValueOf7, (Function2) objO4, composerD, 0);
            Integer numValueOf8 = Integer.valueOf(d1VarN.s());
            Boolean boolValueOf3 = Boolean.valueOf(d1VarN.isScrollInProgress());
            zChanged = composerD.changed(d1VarN);
            objO5 = composerD.O();
            if (zChanged) {
                objO5 = new MembershipScreenKt$MembershipScreen$3$1(d1VarN, m1Var, null);
                composerD.I(objO5);
            } else {
                objO5 = new MembershipScreenKt$MembershipScreen$3$1(d1VarN, m1Var, null);
                composerD.I(objO5);
            }
            k1.q0.f(numValueOf8, boolValueOf3, (Function2) objO5, composerD, 0);
            Modifier.a aVar6 = Modifier.a;
            Modifier modifierD3 = androidx.compose.foundation.h.d(g3.f(aVar6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null);
            u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierD3);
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
            q3.b(composerA, d0VarA3, aVar7.e());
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
            androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
            Modifier modifierR3 = o2.r(g3.h(aVar6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(8), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
            objO6 = composerD.O();
            if (objO6 == aVar.a()) {
                objO6 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.k0
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$10$0$0((d3.f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            Modifier modifierF3 = d3.u.f(modifierR3, false, (Function1) objO6, 1, (Object) null);
            String strMembershipScreen$lambda$2 = MembershipScreen$lambda$0(n3VarA7);
            Integer numValueOf9 = Integer.valueOf(R.drawable.ic_close);
            zR4 = composerD.R(fragmentManager);
            objO7 = composerD.O();
            if (zR4) {
                objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$1$0(fragmentManager);
                    }
                };
                composerD.I(objO7);
            } else {
                objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$1$0(fragmentManager);
                    }
                };
                composerD.I(objO7);
            }
            composer2 = composerD;
            HKDLNavigationBarKt.HKDLNavigationBar(modifierF3, strMembershipScreen$lambda$2, null, numValueOf9, null, (Function0) objO7, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.MEMBERSHIP_OFFER_TEXT_NAV_BAR_TITLE.getValue(), AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composer2, HKDLNavigationBarAccessibility.$stable << 27, 468);
            objO8 = composer2.O();
            if (objO8 == aVar.a()) {
                objO8 = androidx.compose.runtime.d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                composer2.I(objO8);
            }
            o1Var = (o1) objO8;
            Modifier modifierC3 = androidx.compose.foundation.layout.e0.c(f0Var3, g3.h(aVar6, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), 1.0f, false, 2, (Object) null);
            zR5 = composer2.R(list) | composer2.changed(d1VarN) | composer2.R(membershipDisplayModel) | composer2.R(membershipViewModel4);
            objO9 = composer2.O();
            if (zR5) {
                final MembershipViewModel membershipViewModel10 = membershipViewModel4;
                composer3 = composer2;
                m1Var2 = m1Var;
                Function1 function7 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$10$5$0(o1Var, list, m1Var2, d1VarN, membershipDisplayModel, membershipViewModel10, (LazyListScope) obj);
                    }
                };
                membershipViewModel5 = membershipViewModel10;
                composer3.I(function7);
                objO9 = function7;
            } else {
                final MembershipViewModel membershipViewModel11 = membershipViewModel4;
                composer3 = composer2;
                m1Var2 = m1Var;
                Function1 function8 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.s
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$10$5$0(o1Var, list, m1Var2, d1VarN, membershipDisplayModel, membershipViewModel11, (LazyListScope) obj);
                    }
                };
                membershipViewModel5 = membershipViewModel11;
                composer3.I(function8);
                objO9 = function8;
            }
            Function1 function9 = (Function1) objO9;
            m1Var3 = m1Var2;
            composer4 = composer3;
            LazyDslKt.LazyColumn(modifierC3, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function9, composer4, 0, 510);
            String strLocalize3 = ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "cta.lable.btn_confirm.text");
            DiscountBannerDisplayModel discountBannerDisplayModel3 = new DiscountBannerDisplayModel(ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.title.change_to_voucher.text"), ViewKt.localize((Context) composer4.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.cta.change_to_voucher.text"), R.drawable.apply_vocuher, new DiscountBannerAccessibility(AutomationID.MEMBERSHIP_OFFER_BTN_SUBMIT.getValue(), AutomationID.MEMBERSHIP_OFFER_TEXT_CHANGE_TO_VOUCHER.getValue(), AutomationID.MEMBERSHIP_OFFER_BTN_CHANGE_TO_VOUCHER.getValue()));
            zR6 = composer4.R(membershipViewModel5);
            objO10 = composer4.O();
            if (zR6) {
                objO10 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.t
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$6$0(membershipViewModel5);
                    }
                };
                composer4.I(objO10);
            } else {
                objO10 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.t
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$6$0(membershipViewModel5);
                    }
                };
                composer4.I(objO10);
            }
            Function0 function10 = (Function0) objO10;
            zR7 = composer4.R(membershipViewModel5);
            objO11 = composer4.O();
            if (zR7) {
                objO11 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.u
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$7$0(membershipViewModel5);
                    }
                };
                composer4.I(objO11);
            } else {
                objO11 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.u
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$7$0(membershipViewModel5);
                    }
                };
                composer4.I(objO11);
            }
            DiscountStickyBottomSectionKt.DiscountStickyBottomSection(aVar6, true, strLocalize3, discountBannerDisplayModel3, function10, (Function0) objO11, composer4, 54);
            composerD = composer4;
            composerD.l();
            emptyStatusMembershipScreen$lambda$1 = MembershipScreen$lambda$1(n3VarA8);
            if (emptyStatusMembershipScreen$lambda$1 == null) {
                composerD.v(1745041287);
            } else {
                composerD.v(1745041288);
                zR8 = composerD.R(membershipViewModel5);
                objO12 = composerD.O();
                if (zR8) {
                    objO12 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.v
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$11$0$0(membershipViewModel5);
                        }
                    };
                    composerD.I(objO12);
                } else {
                    objO12 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.v
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$11$0$0(membershipViewModel5);
                        }
                    };
                    composerD.I(objO12);
                }
                ErrorScreenKt.ErrorScreen(emptyStatusMembershipScreen$lambda$1, null, (Function0) objO12, composerD, 0, 2);
                Unit unit3 = Unit.INSTANCE;
            }
            composerD.t();
            LoadingScreenKt.LoadingScreen(MembershipScreen$lambda$2(n3VarA9), composerD, LoadingState.$stable);
            ln0.i<Unit> routeToLoginEvent3 = membershipViewModel5.getRouteToLoginEvent();
            zR9 = composerD.R(activity) | composerD.R(membershipViewModel5);
            objO13 = composerD.O();
            if (zR9) {
                objO13 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.w
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$12$0(activity, membershipViewModel5, (ActivityResult) obj);
                    }
                };
                composerD.I(objO13);
            } else {
                objO13 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.w
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$12$0(activity, membershipViewModel5, (ActivityResult) obj);
                    }
                };
                composerD.I(objO13);
            }
            LoginComposeKt.LaunchSignInActivity(routeToLoginEvent3, (Function1) objO13, composerD, 0, 0);
            zR10 = composerD.R(membershipViewModel5) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
            objO14 = composerD.O();
            if (zR10) {
                activity2 = activity;
                membershipViewModel6 = membershipViewModel5;
                MembershipScreenKt$MembershipScreen$7$1 membershipScreenKt$MembershipScreen$7$4 = new MembershipScreenKt$MembershipScreen$7$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                composerD.I(membershipScreenKt$MembershipScreen$7$4);
                objO14 = membershipScreenKt$MembershipScreen$7$4;
            } else {
                activity2 = activity;
                membershipViewModel6 = membershipViewModel5;
                MembershipScreenKt$MembershipScreen$7$1 membershipScreenKt$MembershipScreen$7$5 = new MembershipScreenKt$MembershipScreen$7$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                composerD.I(membershipScreenKt$MembershipScreen$7$5);
                objO14 = membershipScreenKt$MembershipScreen$7$5;
            }
            int i12 = (i11 >> 15) & 14;
            k1.q0.g(membershipViewModel6, (Function2) objO14, composerD, i12);
            zR11 = composerD.R(membershipViewModel6);
            objO15 = composerD.O();
            if (zR11) {
                objO15 = new MembershipScreenKt$MembershipScreen$8$1(membershipViewModel6, m1Var3, null);
                composerD.I(objO15);
            } else {
                objO15 = new MembershipScreenKt$MembershipScreen$8$1(membershipViewModel6, m1Var3, null);
                composerD.I(objO15);
            }
            k1.q0.g(membershipViewModel6, (Function2) objO15, composerD, i12);
            zR12 = composerD.R(membershipViewModel6) | composerD.R(productViewModel) | composerD.R(fragmentManager) | composerD.R(n0Var);
            objO16 = composerD.O();
            if (zR12) {
                MembershipScreenKt$MembershipScreen$9$1 membershipScreenKt$MembershipScreen$9$4 = new MembershipScreenKt$MembershipScreen$9$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                composerD.I(membershipScreenKt$MembershipScreen$9$4);
                objO16 = membershipScreenKt$MembershipScreen$9$4;
            } else {
                MembershipScreenKt$MembershipScreen$9$1 membershipScreenKt$MembershipScreen$9$5 = new MembershipScreenKt$MembershipScreen$9$1(membershipViewModel6, productViewModel, fragmentManager, n0Var, null);
                composerD.I(membershipScreenKt$MembershipScreen$9$5);
                objO16 = membershipScreenKt$MembershipScreen$9$5;
            }
            k1.q0.g(membershipViewModel6, (Function2) objO16, composerD, i12);
            zR13 = composerD.R(membershipViewModel6) | composerD.R(productViewModel);
            objO17 = composerD.O();
            if (zR13) {
                objO17 = new MembershipScreenKt$MembershipScreen$10$1(membershipViewModel6, productViewModel, null);
                composerD.I(objO17);
            } else {
                objO17 = new MembershipScreenKt$MembershipScreen$10$1(membershipViewModel6, productViewModel, null);
                composerD.I(objO17);
            }
            k1.q0.g(membershipViewModel6, (Function2) objO17, composerD, i12);
            zR14 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager) | composerD.R(n0Var);
            objO18 = composerD.O();
            if (zR14) {
                objO18 = new MembershipScreenKt$MembershipScreen$11$1(membershipViewModel6, fragmentManager, n0Var, null);
                composerD.I(objO18);
            } else {
                objO18 = new MembershipScreenKt$MembershipScreen$11$1(membershipViewModel6, fragmentManager, n0Var, null);
                composerD.I(objO18);
            }
            k1.q0.g(membershipViewModel6, (Function2) objO18, composerD, i12);
            zR15 = composerD.R(membershipViewModel6) | composerD.R(fragmentManager);
            objO19 = composerD.O();
            if (zR15) {
                objO19 = new MembershipScreenKt$MembershipScreen$12$1(membershipViewModel6, fragmentManager, null);
                composerD.I(objO19);
            } else {
                objO19 = new MembershipScreenKt$MembershipScreen$12$1(membershipViewModel6, fragmentManager, null);
                composerD.I(objO19);
            }
            k1.q0.g(membershipViewModel6, (Function2) objO19, composerD, i12);
            ln0.i<String> routeToMaintenanceEvent3 = membershipViewModel6.getRouteToMaintenanceEvent();
            zR16 = composerD.R(activity2);
            objO20 = composerD.O();
            if (zR16) {
                objO20 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.x
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$19$0(activity2, (ActivityResult) obj);
                    }
                };
                composerD.I(objO20);
            } else {
                objO20 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.x
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$19$0(activity2, (ActivityResult) obj);
                    }
                };
                composerD.I(objO20);
            }
            LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent3, (Function1) objO20, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            membershipViewModel3 = membershipViewModel6;
        } else {
            composerD.r();
            membershipViewModel3 = membershipViewModel2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.i0
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipScreenKt.MembershipScreen$lambda$20(fragmentManager, n0Var, str, z, productViewModel, membershipViewModel3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MembershipScreen$lambda$0(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final EmptyStatus MembershipScreen$lambda$1(n3<? extends EmptyStatus> n3Var) {
        return (EmptyStatus) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$0$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.MEMBERSHIP_OFFER_BTN_NAV_BAR.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$1$0(FragmentManager fragmentManager) {
        fragmentManager.h1();
        return Unit.INSTANCE;
    }

    private static final boolean MembershipScreen$lambda$10$3(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void MembershipScreen$lambda$10$4(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0(final o1 o1Var, final List list, final m1 m1Var, final d1 d1Var, final MembershipDisplayModel membershipDisplayModel, final MembershipViewModel membershipViewModel, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(231821443, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.y
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MembershipScreenKt.MembershipScreen$lambda$10$5$0$0(o1Var, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-1385262449, true, new Function4() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.z
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MembershipScreenKt.MembershipScreen$lambda$10$5$0$1(list, m1Var, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(1965033274, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.a0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2(d1Var, membershipDisplayModel, membershipViewModel, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$0(final o1 o1Var, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(231821443, i, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipScreen.kt:140)");
            }
            Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            int i2 = R.color.white;
            int i3 = R.drawable.icon_info_purple;
            int i4 = R.color.hyperion_violet_200;
            String strLocalize = ViewKt.localize((Context) composer.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.title.notice.text");
            String strLocalize2 = ViewKt.localize((Context) composer.p(AndroidCompositionLocals_androidKt.g()), "membership_offer.description.notice.text");
            int i5 = R.dimen.font_size_14;
            String strLocalize3 = ViewKt.localize((Context) composer.p(AndroidCompositionLocals_androidKt.g()), "page_intro.accordion.showmore.text");
            String strLocalize4 = ViewKt.localize((Context) composer.p(AndroidCompositionLocals_androidKt.g()), "page_intro.accordion.showless.text");
            String value = AutomationID.MEMBER_BENEFITS_NOTICE_TITLE.getValue();
            AutomationID automationID = AutomationID.MEMBER_BENEFITS_NOTICE_SHOW_BTN;
            AlertMessageBarDisplayModel alertMessageBarDisplayModel = new AlertMessageBarDisplayModel(Integer.valueOf(i3), Integer.valueOf(i4), strLocalize, strLocalize2, true, strLocalize3, strLocalize4, Integer.valueOf(i2), 0, 0, 0, i5, 0, 0, 0, i5, 0, (String) null, value, automationID.getValue(), automationID.getValue(), AutomationID.MEMBER_BENEFITS_NOTICE_DESCRIPTION.getValue(), (String) null, 4421376, (DefaultConstructorMarker) null);
            boolean zMembershipScreen$lambda$10$3 = MembershipScreen$lambda$10$3(o1Var);
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.c0
                    public final Object invoke() {
                        return MembershipScreenKt.MembershipScreen$lambda$10$5$0$0$0$0(o1Var);
                    }
                };
                composer.I(objO);
            }
            AlertMessageBarKt.AlertMessageBar(modifierH, alertMessageBarDisplayModel, zMembershipScreen$lambda$10$3, (Function0) objO, composer, (AlertMessageBarDisplayModel.$stable << 3) | 3078, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$0$0$0(o1 o1Var) {
        MembershipScreen$lambda$10$4(o1Var, !MembershipScreen$lambda$10$3(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$1(List list, final m1 m1Var, h0.h hVar, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (composer.g((i2 & 129) != 128, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1385262449, i2, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipScreen.kt:165)");
            }
            int iC = m1Var.c();
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.f0
                    public final Object invoke(Object obj) {
                        return MembershipScreenKt.MembershipScreen$lambda$10$5$0$1$0$0(m1Var, ((Integer) obj).intValue());
                    }
                };
                composer.I(objO);
            }
            MembershipTabRowKt.MembershipTabRow(null, list, 0, 0, 0, iC, (Function1) objO, composer, 1572864, 29);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$1$0$0(m1 m1Var, int i) {
        m1Var.g(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2(final d1 d1Var, final MembershipDisplayModel membershipDisplayModel, final MembershipViewModel membershipViewModel, h0.h hVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(hVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1965033274, i2, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipScreen.kt:176)");
            }
            androidx.compose.foundation.layout.y.c(androidx.compose.foundation.h.d(h0.h.b(hVar, g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composer, 0), (x1) null, 2, (Object) null), (y1.e) null, false, s1.v.e(-1625262960, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.g0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2$0(d1Var, membershipDisplayModel, membershipViewModel, (androidx.compose.foundation.layout.z) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2$0(d1 d1Var, final MembershipDisplayModel membershipDisplayModel, final MembershipViewModel membershipViewModel, androidx.compose.foundation.layout.z zVar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(zVar, "$this$BoxWithConstraints");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(zVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1625262960, i2, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipScreen.kt:182)");
            }
            k0.c0.h(d1Var, g3.i(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), zVar.g()), (r2) null, (k0.o) null, 0, BitmapDescriptorFactory.HUE_RED, (y1.e.c) null, (f2) null, false, false, (Function1) null, (p2.a) null, (d0.o) null, (OverscrollEffect) null, s1.v.e(-1291273583, true, new Function4() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.e0
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2$0$0(membershipDisplayModel, membershipViewModel, (k0.r0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 0, 24576, 16380);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2$0$0(MembershipDisplayModel membershipDisplayModel, final MembershipViewModel membershipViewModel, k0.r0 r0Var, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1291273583, i2, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipScreen.kt:190)");
        }
        if (i == 0) {
            composer.v(1690937712);
            MembershipDiscountSectionDisplayModel discountSectionDisplayModel = membershipDisplayModel != null ? membershipDisplayModel.getDiscountSectionDisplayModel() : null;
            if (discountSectionDisplayModel == null) {
                composer.v(1690937711);
                composer.t();
            } else {
                composer.v(1690937712);
                boolean zR = composer.R(membershipViewModel);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.q
                        public final Object invoke(Object obj) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2$0$0$0$0$0(membershipViewModel, (String) obj);
                        }
                    };
                    composer.I(objO);
                }
                MembershipDiscountSectionKt.MembershipDiscountSection(null, discountSectionDisplayModel, (Function1) objO, composer, 0, 1);
                composer.t();
                Unit unit = Unit.INSTANCE;
            }
            composer.t();
        } else {
            composer.v(1691475252);
            MembershipEntitlementSectionDisplayModel entitlementDisplayModel = membershipDisplayModel != null ? membershipDisplayModel.getEntitlementDisplayModel() : null;
            if (entitlementDisplayModel == null) {
                composer.v(1691475251);
                composer.t();
            } else {
                composer.v(1691475252);
                boolean zR2 = composer.R(membershipViewModel);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2$0$0$1$0$0(membershipViewModel, (String) obj, (String) obj2);
                        }
                    };
                    composer.I(objO2);
                }
                Function2 function2 = (Function2) objO2;
                boolean zR3 = composer.R(membershipViewModel);
                Object objO3 = composer.O();
                if (zR3 || objO3 == Composer.a.a()) {
                    objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.d0
                        public final Object invoke() {
                            return MembershipScreenKt.MembershipScreen$lambda$10$5$0$2$0$0$1$1$0(membershipViewModel);
                        }
                    };
                    composer.I(objO3);
                }
                MembershipEntitlementSectionKt.MembershipEntitlementSection(null, entitlementDisplayModel, function2, (Function0) objO3, composer, 0, 1);
                composer.t();
                Unit unit2 = Unit.INSTANCE;
            }
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2$0$0$0$0$0(MembershipViewModel membershipViewModel, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        membershipViewModel.onClickDiscount(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2$0$0$1$0$0(MembershipViewModel membershipViewModel, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "itemId");
        Intrinsics.checkNotNullParameter(str2, "offerId");
        membershipViewModel.onClickEntitlement(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$5$0$2$0$0$1$1$0(MembershipViewModel membershipViewModel) {
        membershipViewModel.onClickToggleAllEntitlement();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$6$0(MembershipViewModel membershipViewModel) {
        membershipViewModel.onClickConfirm();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$10$7$0(MembershipViewModel membershipViewModel) {
        membershipViewModel.onClickApplyVoucher();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$11$0$0(MembershipViewModel membershipViewModel) {
        membershipViewModel.onClickErrorRetry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$12$0(Activity activity, MembershipViewModel membershipViewModel, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() != 0) {
            membershipViewModel.onLoginSuccess();
        } else if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$19$0(Activity activity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private static final LoadingState MembershipScreen$lambda$2(n3<? extends LoadingState> n3Var) {
        return (LoadingState) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MembershipScreen$lambda$20(FragmentManager fragmentManager, androidx.navigation.n0 n0Var, String str, boolean z, ProductViewModel productViewModel, MembershipViewModel membershipViewModel, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MembershipScreen(fragmentManager, n0Var, str, z, productViewModel, membershipViewModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipScreen$lambda$3$0(MembershipViewModel membershipViewModel, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcelable parcelable = bundle.getParcelable(GenericPopUpDialogFragment.RESULT_KEY_POP_UP_TYPE);
        MembershipPopUpType membershipPopUpType = parcelable instanceof MembershipPopUpType ? (MembershipPopUpType) parcelable : null;
        boolean z = bundle.getBoolean(GenericPopUpDialogFragment.RESULT_KEY_CLICK_CONFIRM);
        if (membershipPopUpType != null) {
            membershipViewModel.onPopUpResult(z, membershipPopUpType);
        }
        return Unit.INSTANCE;
    }
}
