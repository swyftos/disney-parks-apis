package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.domain.viewmodel.ProductViewModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountBannerDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.DiscountStickyBottomSectionKt;
import com.disney.commerce.hkdlcommercelib.view.genericpopup.GenericPopUpDialogFragment;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.HKDLNavigationBarAccessibility;
import com.disney.hkdlcore.views.components.HKDLNavigationBarKt;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.n3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aQ\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006#²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\"\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "parentFragmentManager", "Landroidx/navigation/n0;", "navController", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_IS_MANUAL, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;", "productViewModel", C4Constants.LogDomain.DEFAULT, "VoucherSelectionScreen", "(Landroidx/fragment/app/FragmentManager;Landroidx/navigation/n0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModelV2;Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/ProductViewModel;Landroidx/compose/runtime/Composer;II)V", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "loadingState", "toolbarTitle", "title", "subtitle", "emptyLabel", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "voucherList", "addVoucherButton", C4Constants.LogDomain.DEFAULT, "toggleOnAllVoucherCheckboxRes", "toggleOnAllVoucherLabel", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "emptyViewState", "confirmButton", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;", "discountBannerDisplayModel", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherSelectionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherSelectionScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherSelectionScreenKt\n+ 2 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n68#2:346\n57#2,10:347\n1282#3,6:357\n1282#3,6:364\n1282#3,6:370\n1282#3,6:414\n1282#3,6:424\n1282#3,6:464\n1282#3,6:476\n1282#3,6:482\n1282#3,6:488\n1282#3,6:498\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n1282#3,6:534\n1282#3,6:540\n1282#3,6:546\n1282#3,6:565\n1282#3,6:571\n1282#3,6:579\n75#4:363\n87#5:376\n84#5,9:377\n87#5,6:430\n94#5:473\n94#5:497\n80#6,6:386\n87#6,3:401\n90#6,2:410\n80#6,6:436\n87#6,3:451\n90#6,2:460\n94#6:472\n94#6:496\n391#7,9:392\n400#7:412\n391#7,9:442\n400#7:462\n401#7,2:470\n401#7,2:494\n4360#8,6:404\n4360#8,6:454\n113#9:413\n113#9:420\n113#9:421\n113#9:422\n113#9:423\n113#9:463\n113#9:474\n113#9:475\n113#9:577\n113#9:578\n113#9:585\n85#10:552\n85#10:553\n85#10:554\n85#10:555\n85#10:556\n85#10:557\n85#10:558\n85#10:559\n85#10:560\n85#10:561\n85#10:562\n85#10:563\n1#11:564\n*S KotlinDebug\n*F\n+ 1 VoucherSelectionScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/VoucherSelectionScreenKt\n*L\n65#1:346\n65#1:347,10\n74#1:357,6\n95#1:364,6\n101#1:370,6\n121#1:414,6\n170#1:424,6\n202#1:464,6\n218#1:476,6\n259#1:482,6\n260#1:488,6\n268#1:498,6\n277#1:504,6\n284#1:510,6\n288#1:516,6\n301#1:522,6\n307#1:528,6\n316#1:534,6\n322#1:540,6\n334#1:546,6\n223#1:565,6\n226#1:571,6\n241#1:579,6\n80#1:363\n107#1:376\n107#1:377,9\n176#1:430,6\n176#1:473\n107#1:497\n107#1:386,6\n107#1:401,3\n107#1:410,2\n176#1:436,6\n176#1:451,3\n176#1:460,2\n176#1:472\n107#1:496\n107#1:392,9\n107#1:412\n176#1:442,9\n176#1:462\n176#1:470,2\n107#1:494,2\n107#1:404,6\n176#1:454,6\n115#1:413\n130#1:420\n142#1:421\n147#1:422\n159#1:423\n194#1:463\n214#1:474\n216#1:475\n233#1:577\n235#1:578\n245#1:585\n82#1:552\n83#1:553\n84#1:554\n85#1:555\n86#1:556\n87#1:557\n88#1:558\n89#1:559\n90#1:560\n91#1:561\n92#1:562\n93#1:563\n*E\n"})
public final class VoucherSelectionScreenKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x017f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x01af  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:112:0x0231  */
    /* JADX WARN: Code duplicated, block: B:114:0x0239  */
    /* JADX WARN: Code duplicated, block: B:117:0x0256  */
    /* JADX WARN: Code duplicated, block: B:119:0x025e  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0347  */
    /* JADX WARN: Code duplicated, block: B:136:0x034f  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0482  */
    /* JADX WARN: Code duplicated, block: B:144:0x0490  */
    /* JADX WARN: Code duplicated, block: B:147:0x054c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0556  */
    /* JADX WARN: Code duplicated, block: B:151:0x0574  */
    /* JADX WARN: Code duplicated, block: B:153:0x057c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0597  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:165:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x0616  */
    /* JADX WARN: Code duplicated, block: B:170:0x0624  */
    /* JADX WARN: Code duplicated, block: B:173:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:176:0x06de  */
    /* JADX WARN: Code duplicated, block: B:178:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:182:0x070b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0716  */
    /* JADX WARN: Code duplicated, block: B:186:0x075b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0763  */
    /* JADX WARN: Code duplicated, block: B:191:0x078c  */
    /* JADX WARN: Code duplicated, block: B:192:0x078f  */
    /* JADX WARN: Code duplicated, block: B:196:0x079e  */
    /* JADX WARN: Code duplicated, block: B:198:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:200:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:202:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:205:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:207:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:211:0x0805  */
    /* JADX WARN: Code duplicated, block: B:213:0x080f  */
    /* JADX WARN: Code duplicated, block: B:215:0x081f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0827  */
    /* JADX WARN: Code duplicated, block: B:221:0x0858  */
    /* JADX WARN: Code duplicated, block: B:223:0x0860  */
    /* JADX WARN: Code duplicated, block: B:226:0x087c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0884  */
    /* JADX WARN: Code duplicated, block: B:231:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:235:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:238:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:240:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:243:0x090b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0913  */
    /* JADX WARN: Code duplicated, block: B:248:0x0930  */
    /* JADX WARN: Code duplicated, block: B:250:0x0938  */
    /* JADX WARN: Code duplicated, block: B:253:0x0955  */
    /* JADX WARN: Code duplicated, block: B:254:0x0958  */
    /* JADX WARN: Code duplicated, block: B:257:0x0961  */
    /* JADX WARN: Code duplicated, block: B:259:0x0969  */
    /* JADX WARN: Code duplicated, block: B:262:0x098b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0993  */
    /* JADX WARN: Code duplicated, block: B:267:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x016e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:0x017d  */
    public static final void VoucherSelectionScreen(FragmentManager fragmentManager, androidx.navigation.n0 n0Var, final String str, final String str2, final String str3, final boolean z, VoucherViewModelV2 voucherViewModelV2, ProductViewModel productViewModel, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        VoucherViewModelV2 voucherViewModelV3;
        final ProductViewModel productViewModel2;
        int i4;
        int i5;
        final VoucherViewModelV2 voucherViewModelV4;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO;
        Object objP;
        final androidx.appcompat.app.d dVar;
        final n3 n3VarA;
        n3 n3VarA2;
        n3 n3VarA3;
        boolean zR;
        Object objO2;
        boolean zR2;
        Object objO3;
        Modifier modifier;
        androidx.compose.foundation.layout.i iVar;
        y1.e.a aVar;
        int iHashCode;
        w2.g.a aVar2;
        Function0 function0A;
        Composer composerA;
        int i6;
        Function2 function2B;
        androidx.compose.foundation.layout.f0 f0Var;
        float f;
        boolean zR3;
        Object objO4;
        String strVoucherSelectionScreen$lambda$3;
        Modifier modifier2;
        int i7;
        int i8;
        char c;
        String strVoucherSelectionScreen$lambda$4;
        String strVoucherSelectionScreen$lambda$9;
        boolean zR4;
        Object objO5;
        String strVoucherSelectionScreen$lambda$5;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Composer composer2;
        String strVoucherSelectionScreen$lambda$7;
        boolean zR5;
        Object objO6;
        final List<DiscountItemDisplayModel> listVoucherSelectionScreen$lambda$6;
        boolean z5;
        String strVoucherSelectionScreen$lambda$11;
        boolean zR6;
        Object objO7;
        boolean zR7;
        Object objO8;
        EmptyStatus emptyStatusVoucherSelectionScreen$lambda$10;
        boolean zR8;
        Object objO9;
        boolean zR9;
        Object objO10;
        boolean zR10;
        Object objO11;
        boolean zR11;
        Object objO12;
        boolean zR12;
        Object objO13;
        boolean zR13;
        Object objO14;
        boolean zR14;
        Object objO15;
        boolean z6;
        boolean z7;
        Object objO16;
        boolean zR15;
        Object objO17;
        boolean zR16;
        Object objO18;
        final FragmentManager fragmentManager2 = fragmentManager;
        final androidx.navigation.n0 n0Var2 = n0Var;
        Intrinsics.checkNotNullParameter(fragmentManager2, "parentFragmentManager");
        Intrinsics.checkNotNullParameter(n0Var2, "navController");
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(str2, VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE);
        Intrinsics.checkNotNullParameter(str3, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Composer composerD = composer.D(278068634);
        if ((i & 6) == 0) {
            i3 = (composerD.R(fragmentManager2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(n0Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.changed(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.changed(str3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerD.w(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                voucherViewModelV3 = voucherViewModelV2;
                int i9 = composerD.R(voucherViewModelV3) ? 1048576 : 524288;
                i3 |= i9;
            } else {
                voucherViewModelV3 = voucherViewModelV2;
            }
            i3 |= i9;
        } else {
            voucherViewModelV3 = voucherViewModelV2;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerD.R(productViewModel) ? 8388608 : 4194304;
        }
        if (composerD.g((i3 & 4793491) != 4793490, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 64) != 0) {
                    androidx.lifecycle.u1.c cVarCreateFactory = VoucherViewModelV2.INSTANCE.createFactory(str, str3, (List) productViewModel.getStoredVoucher().getValue());
                    androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    i4 = 2048;
                    androidx.lifecycle.r1 r1VarC = u5.d.c(Reflection.getOrCreateKotlinClass(VoucherViewModelV2.class), sVarC, (String) null, cVarCreateFactory, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
                    composerD = composerD;
                    voucherViewModelV3 = (VoucherViewModelV2) r1VarC;
                    i3 &= -3670017;
                }
                VoucherViewModelV2 voucherViewModelV5 = voucherViewModelV3;
                i5 = i3;
                voucherViewModelV4 = voucherViewModelV5;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(278068634, i5, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreen (VoucherSelectionScreen.kt:72)");
                }
                if ((i5 & 7168) == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zR17 = z2 | composerD.R(voucherViewModelV4);
                if ((458752 & i5) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zR17 | z3;
                objO = composerD.O();
                if (z4 || objO == Composer.a.a()) {
                    objO = new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(str2, voucherViewModelV4, z, null);
                    composerD.I(objO);
                }
                int i10 = (i5 >> 18) & 14;
                k1.q0.g(voucherViewModelV4, (Function2) objO, composerD, i10);
                objP = composerD.p(AndroidCompositionLocals_androidKt.g());
                if (objP instanceof androidx.appcompat.app.d) {
                    dVar = (androidx.appcompat.app.d) objP;
                } else {
                    dVar = null;
                }
                n3 n3VarA4 = androidx.compose.runtime.d0.a(voucherViewModelV4.getLoadingState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA5 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA6 = androidx.compose.runtime.d0.a(voucherViewModelV4.getTitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA7 = androidx.compose.runtime.d0.a(voucherViewModelV4.getSubtitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA8 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyVoucher(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA9 = androidx.compose.runtime.d0.a(voucherViewModelV4.getVoucherDisplayList(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA = androidx.compose.runtime.d0.a(voucherViewModelV4.getAddVoucherButton(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA2 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherCheckboxRes(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA10 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherLabel(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA11 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA12 = androidx.compose.runtime.d0.a(voucherViewModelV4.getConfirmButton(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA3 = androidx.compose.runtime.d0.a(voucherViewModelV4.getDiscountBannerDisplayModel(), (CoroutineContext) null, composerD, 0, 1);
                zR = composerD.R(voucherViewModelV4);
                objO2 = composerD.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$13$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i11 = (i5 & 14) | 48;
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_POP_UP, (Function1) objO2, composerD, i11);
                zR2 = composerD.R(voucherViewModelV4);
                objO3 = composerD.O();
                if (zR2 || objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$14$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_SCAN, (Function1) objO3, composerD, i11);
                modifier = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(g3.f(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                aVar = y1.e.a;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                aVar2 = w2.g.y0;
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
                i6 = i5;
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                f0Var = androidx.compose.foundation.layout.f0.a;
                f = 8;
                Modifier semanticsDescription = ViewKt.setSemanticsDescription(o2.r(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null), AutomationID.VOUCHER_BTN_NAV_BAR.getValue());
                String strVoucherSelectionScreen$lambda$2 = VoucherSelectionScreen$lambda$2(n3VarA5);
                Integer numValueOf = Integer.valueOf(R.drawable.ic_close);
                zR3 = composerD.R(voucherViewModelV4);
                objO4 = composerD.O();
                if (zR3 || objO4 == Composer.a.a()) {
                    objO4 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO4);
                }
                Composer composer3 = composerD;
                HKDLNavigationBarKt.HKDLNavigationBar(semanticsDescription, strVoucherSelectionScreen$lambda$2, null, numValueOf, null, (Function0) objO4, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.VOUCHER_TEXT_NAV_BAR_TITLE.getValue(), null, null, 13, null), composer3, HKDLNavigationBarAccessibility.$stable << 27, 468);
                composerD = composer3;
                strVoucherSelectionScreen$lambda$3 = VoucherSelectionScreen$lambda$3(n3VarA6);
                if (strVoucherSelectionScreen$lambda$3 == null) {
                    composerD.v(1625285105);
                    composerD.t();
                    i7 = 24;
                    modifier2 = modifier;
                    i8 = 16;
                    c = 6;
                } else {
                    composerD.v(1625285106);
                    float f2 = 16;
                    Modifier modifierR = o2.r(modifier, u3.h.h(f2), u3.h.h(24), u3.h.h(f2), BitmapDescriptorFactory.HUE_RED, 8, (Object) null);
                    modifier2 = modifier;
                    i7 = 24;
                    i8 = 16;
                    af.g(strVoucherSelectionScreen$lambda$3, ViewKt.setSemanticsDescription(modifierR, AutomationID.VOUCHER_TEXT_NUMBER_OF_IMPORTED.getValue()), b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    c = 6;
                    j3.a(g3.r(modifier2, u3.h.h(f)), composerD, 6);
                    Unit unit = Unit.INSTANCE;
                    composerD.t();
                }
                strVoucherSelectionScreen$lambda$4 = VoucherSelectionScreen$lambda$4(n3VarA7);
                if (strVoucherSelectionScreen$lambda$4 == null) {
                    composerD.v(1626014411);
                    composerD.t();
                } else {
                    composerD.v(1626014412);
                    float f3 = i8;
                    Composer composer4 = composerD;
                    af.g(strVoucherSelectionScreen$lambda$4, ViewKt.setSemanticsDescription(o2.p(modifier2, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), AutomationID.VOUCHER_TEXT_DESCRIPTION.getValue()), b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer4, 1597440, 48, 258856);
                    composerD = composer4;
                    j3.a(g3.r(modifier2, u3.h.h(f3)), composerD, 6);
                    Unit unit2 = Unit.INSTANCE;
                    composerD.t();
                }
                strVoucherSelectionScreen$lambda$9 = VoucherSelectionScreen$lambda$9(n3VarA10);
                if (strVoucherSelectionScreen$lambda$9 == null) {
                    composerD.v(1626725117);
                } else {
                    composerD.v(1626725118);
                    Modifier semanticsDescription2 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_CHECK_BOX_SELECT_ALL_OFFERS.getValue());
                    int iVoucherSelectionScreen$lambda$8 = VoucherSelectionScreen$lambda$8(n3VarA2);
                    zR4 = composerD.R(voucherViewModelV4);
                    objO5 = composerD.O();
                    if (zR4 || objO5 == Composer.a.a()) {
                        objO5 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$3$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Composer composer5 = composerD;
                    ImageLabelRowKt.ImageLabelRow(semanticsDescription2, iVoucherSelectionScreen$lambda$8, strVoucherSelectionScreen$lambda$9, (Function0) objO5, composer5, 0);
                    composerD = composer5;
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
                strVoucherSelectionScreen$lambda$5 = VoucherSelectionScreen$lambda$5(n3VarA8);
                if (strVoucherSelectionScreen$lambda$5 == null) {
                    composerD.v(1627215196);
                } else {
                    composerD.v(1627215197);
                    androidx.compose.foundation.layout.i.f fVarE = iVar.e();
                    y1.e.b bVarG = aVar.g();
                    Modifier modifier3 = modifier2;
                    Modifier modifierC = androidx.compose.foundation.layout.e0.c(f0Var, modifier3, 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(fVarE, bVarG, composerD, 54);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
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
                    q3.b(composerA2, d0VarA2, aVar2.e());
                    q3.b(composerA2, c0VarI2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar2.f());
                    Modifier semanticsDescription3 = ViewKt.setSemanticsDescription(g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), AutomationID.VOUCHER_TEXT_NO_VOUCHER.getValue());
                    int iA = r3.j.b.a();
                    long jA = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                    k3.l lVarB = k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                    composer2 = composerD;
                    long jF = u3.w.f(i8);
                    k3.d0 d0VarF = k3.d0.b.f();
                    long jF2 = u3.w.f(i7);
                    r3.j jVarH = r3.j.h(iA);
                    modifier2 = modifier3;
                    af.g(strVoucherSelectionScreen$lambda$5, semanticsDescription3, jA, (i3) null, jF, (k3.y) null, d0VarF, lVarB, 0L, (r3.k) null, jVarH, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                    j3.a(g3.r(modifier2, u3.h.h(i8)), composer2, 6);
                    Modifier semanticsDescription4 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_BTN_ADD_VOUCHER.getValue());
                    ButtonStyle.Secondary secondary = ButtonStyle.Secondary.INSTANCE;
                    strVoucherSelectionScreen$lambda$7 = VoucherSelectionScreen$lambda$7(n3VarA);
                    if (strVoucherSelectionScreen$lambda$7 == null) {
                        strVoucherSelectionScreen$lambda$7 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str4 = strVoucherSelectionScreen$lambda$7;
                    zR5 = composer2.R(voucherViewModelV4);
                    objO6 = composer2.O();
                    if (zR5 || objO6 == Composer.a.a()) {
                        objO6 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$4$0$0$0(voucherViewModelV4);
                            }
                        };
                        composer2.I(objO6);
                    }
                    LargeButtonKt.LargeButton(semanticsDescription4, secondary, str4, false, (Function0) objO6, composer2, 48, 8);
                    composerD = composer2;
                    composerD.l();
                    Unit unit4 = Unit.INSTANCE;
                }
                composerD.t();
                listVoucherSelectionScreen$lambda$6 = VoucherSelectionScreen$lambda$6(n3VarA9);
                if (listVoucherSelectionScreen$lambda$6 != null) {
                    if (!listVoucherSelectionScreen$lambda$6.isEmpty()) {
                        composerD.v(1628792849);
                        y1.e.b bVarG2 = aVar.g();
                        androidx.compose.foundation.layout.i.f fVarR = iVar.r(u3.h.h(12));
                        Modifier modifierC2 = androidx.compose.foundation.layout.e0.c(f0Var, o2.p(modifier2, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), 1.0f, false, 2, (Object) null);
                        zR16 = composerD.R(listVoucherSelectionScreen$lambda$6) | composerD.R(voucherViewModelV4) | composerD.changed(n3VarA);
                        objO18 = composerD.O();
                        if (zR16 || objO18 == Composer.a.a()) {
                            objO18 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t1
                                public final Object invoke(Object obj) {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0(listVoucherSelectionScreen$lambda$6, voucherViewModelV4, n3VarA, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO18);
                        }
                        Composer composer6 = composerD;
                        z5 = true;
                        LazyDslKt.LazyColumn(modifierC2, (LazyListState) null, (r2) null, false, fVarR, bVarG2, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO18, composer6, 221184, 462);
                        composerD = composer6;
                    } else {
                        z5 = true;
                    }
                    composerD.t();
                    strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA12);
                    if (strVoucherSelectionScreen$lambda$11 == null) {
                        composerD.v(1630606565);
                    } else {
                        composerD.v(1630606566);
                        DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$12 = VoucherSelectionScreen$lambda$12(n3VarA3);
                        zR6 = composerD.R(voucherViewModelV4);
                        objO7 = composerD.O();
                        if (zR6 || objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO7);
                        }
                        Function0 function0 = (Function0) objO7;
                        zR7 = composerD.R(voucherViewModelV4);
                        objO8 = composerD.O();
                        if (zR7 || objO8 == Composer.a.a()) {
                            objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO8);
                        }
                        Composer composer7 = composerD;
                        DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$12, function0, (Function0) objO8, composer7, 54);
                        composerD = composer7;
                        Unit unit5 = Unit.INSTANCE;
                    }
                    composerD.t();
                    composerD.l();
                    emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA11);
                    if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                        composerD.v(-1040477083);
                    } else {
                        composerD.v(-1040477082);
                        zR8 = composerD.R(voucherViewModelV4);
                        objO9 = composerD.O();
                        if (zR8 || objO9 == Composer.a.a()) {
                            objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO9);
                        }
                        ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composerD.t();
                    LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA4), composerD, LoadingState.$stable);
                    ln0.i<Unit> routeToLoginEvent = voucherViewModelV4.getRouteToLoginEvent();
                    zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
                    objO10 = composerD.O();
                    if (zR9 || objO10 == Composer.a.a()) {
                        objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO10);
                    }
                    LoginComposeKt.LaunchSignInActivity(routeToLoginEvent, (Function1) objO10, composerD, 0, 0);
                    ln0.i<String> routeToMaintenanceEvent = voucherViewModelV4.getRouteToMaintenanceEvent();
                    zR10 = composerD.R(dVar);
                    objO11 = composerD.O();
                    if (zR10 || objO11 == Composer.a.a()) {
                        objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO11);
                    }
                    LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent, (Function1) objO11, composerD, 0, 0);
                    zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                    objO12 = composerD.O();
                    if (!zR11 || objO12 == Composer.a.a()) {
                        VoucherViewModelV2 voucherViewModelV6 = voucherViewModelV4;
                        VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$1 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV6, productViewModel, fragmentManager2, n0Var2, null);
                        voucherViewModelV3 = voucherViewModelV6;
                        productViewModel2 = productViewModel;
                        fragmentManager2 = fragmentManager2;
                        n0Var2 = n0Var2;
                        composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$1);
                        objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$1;
                    } else {
                        productViewModel2 = productViewModel;
                        voucherViewModelV3 = voucherViewModelV4;
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
                    zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
                    objO13 = composerD.O();
                    if (zR12 || objO13 == Composer.a.a()) {
                        objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                        composerD.I(objO13);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
                    zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
                    objO14 = composerD.O();
                    if (zR13 || objO14 == Composer.a.a()) {
                        objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                        composerD.I(objO14);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
                    zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                    objO15 = composerD.O();
                    if (zR14 || objO15 == Composer.a.a()) {
                        objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                        composerD.I(objO15);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
                    boolean zR18 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                    if ((i6 & 896) == 256) {
                        z6 = z5;
                    } else {
                        z6 = false;
                    }
                    z7 = zR18 | z6;
                    objO16 = composerD.O();
                    if (z7 || objO16 == Composer.a.a()) {
                        objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                        composerD.I(objO16);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
                    zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                    objO17 = composerD.O();
                    if (zR15 || objO17 == Composer.a.a()) {
                        objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                        composerD.I(objO17);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i10);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    z5 = true;
                }
                composerD.v(1618913118);
                composerD.t();
                strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA12);
                if (strVoucherSelectionScreen$lambda$11 == null) {
                    composerD.v(1630606565);
                } else {
                    composerD.v(1630606566);
                    DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$13 = VoucherSelectionScreen$lambda$12(n3VarA3);
                    zR6 = composerD.R(voucherViewModelV4);
                    objO7 = composerD.O();
                    if (zR6) {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    }
                    Function0 function1 = (Function0) objO7;
                    zR7 = composerD.R(voucherViewModelV4);
                    objO8 = composerD.O();
                    if (zR7) {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    } else {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    }
                    Composer composer8 = composerD;
                    DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$13, function1, (Function0) objO8, composer8, 54);
                    composerD = composer8;
                    Unit unit7 = Unit.INSTANCE;
                }
                composerD.t();
                composerD.l();
                emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA11);
                if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                    composerD.v(-1040477083);
                } else {
                    composerD.v(-1040477082);
                    zR8 = composerD.R(voucherViewModelV4);
                    objO9 = composerD.O();
                    if (zR8) {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                    Unit unit8 = Unit.INSTANCE;
                }
                composerD.t();
                LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA4), composerD, LoadingState.$stable);
                ln0.i<Unit> routeToLoginEvent2 = voucherViewModelV4.getRouteToLoginEvent();
                zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
                objO10 = composerD.O();
                if (zR9) {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                }
                LoginComposeKt.LaunchSignInActivity(routeToLoginEvent2, (Function1) objO10, composerD, 0, 0);
                ln0.i<String> routeToMaintenanceEvent2 = voucherViewModelV4.getRouteToMaintenanceEvent();
                zR10 = composerD.R(dVar);
                objO11 = composerD.O();
                if (zR10) {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                } else {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                }
                LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent2, (Function1) objO11, composerD, 0, 0);
                zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO12 = composerD.O();
                if (zR11) {
                    VoucherViewModelV2 voucherViewModelV7 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$2 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV7, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV7;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$2);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$2;
                } else {
                    VoucherViewModelV2 voucherViewModelV8 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$3 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV8, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV8;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$3);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$3;
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
                zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
                objO13 = composerD.O();
                if (zR12) {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                } else {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
                zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
                objO14 = composerD.O();
                if (zR13) {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                } else {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
                zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                objO15 = composerD.O();
                if (zR14) {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                } else {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
                boolean zR19 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                if ((i6 & 896) == 256) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                z7 = zR19 | z6;
                objO16 = composerD.O();
                if (z7) {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                } else {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
                zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO17 = composerD.O();
                if (zR15) {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                } else {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i10);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                if ((i2 & 64) != 0) {
                    VoucherViewModelV2 voucherViewModelV9 = voucherViewModelV3;
                    i5 = i3 & (-3670017);
                    voucherViewModelV4 = voucherViewModelV9;
                    i4 = 2048;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(278068634, i5, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreen (VoucherSelectionScreen.kt:72)");
                }
                if ((i5 & 7168) == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zR110 = z2 | composerD.R(voucherViewModelV4);
                if ((458752 & i5) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zR110 | z3;
                objO = composerD.O();
                if (z4) {
                    objO = new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(str2, voucherViewModelV4, z, null);
                    composerD.I(objO);
                } else {
                    objO = new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(str2, voucherViewModelV4, z, null);
                    composerD.I(objO);
                }
                int i12 = (i5 >> 18) & 14;
                k1.q0.g(voucherViewModelV4, (Function2) objO, composerD, i12);
                objP = composerD.p(AndroidCompositionLocals_androidKt.g());
                if (objP instanceof androidx.appcompat.app.d) {
                    dVar = (androidx.appcompat.app.d) objP;
                } else {
                    dVar = null;
                }
                n3 n3VarA13 = androidx.compose.runtime.d0.a(voucherViewModelV4.getLoadingState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA14 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA15 = androidx.compose.runtime.d0.a(voucherViewModelV4.getTitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA16 = androidx.compose.runtime.d0.a(voucherViewModelV4.getSubtitle(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA17 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyVoucher(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA18 = androidx.compose.runtime.d0.a(voucherViewModelV4.getVoucherDisplayList(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA = androidx.compose.runtime.d0.a(voucherViewModelV4.getAddVoucherButton(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA2 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherCheckboxRes(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA19 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherLabel(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA110 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA111 = androidx.compose.runtime.d0.a(voucherViewModelV4.getConfirmButton(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA3 = androidx.compose.runtime.d0.a(voucherViewModelV4.getDiscountBannerDisplayModel(), (CoroutineContext) null, composerD, 0, 1);
                zR = composerD.R(voucherViewModelV4);
                objO2 = composerD.O();
                if (zR) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$13$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$13$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i13 = (i5 & 14) | 48;
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_POP_UP, (Function1) objO2, composerD, i13);
                zR2 = composerD.R(voucherViewModelV4);
                objO3 = composerD.O();
                if (zR2) {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$14$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$14$0(voucherViewModelV4, (Bundle) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_SCAN, (Function1) objO3, composerD, i13);
                modifier = Modifier.a;
                Modifier modifierD2 = androidx.compose.foundation.h.d(g3.f(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK2 = iVar.k();
                aVar = y1.e.a;
                u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(mVarK2, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierD2);
                aVar2 = w2.g.y0;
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
                i6 = i5;
                q3.b(composerA, d0VarA3, aVar2.e());
                q3.b(composerA, c0VarI3, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar2.f());
                f0Var = androidx.compose.foundation.layout.f0.a;
                f = 8;
                Modifier semanticsDescription5 = ViewKt.setSemanticsDescription(o2.r(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null), AutomationID.VOUCHER_BTN_NAV_BAR.getValue());
                String strVoucherSelectionScreen$lambda$6 = VoucherSelectionScreen$lambda$2(n3VarA14);
                Integer numValueOf2 = Integer.valueOf(R.drawable.ic_close);
                zR3 = composerD.R(voucherViewModelV4);
                objO4 = composerD.O();
                if (zR3) {
                    objO4 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO4);
                }
                Composer composer9 = composerD;
                HKDLNavigationBarKt.HKDLNavigationBar(semanticsDescription5, strVoucherSelectionScreen$lambda$6, null, numValueOf2, null, (Function0) objO4, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.VOUCHER_TEXT_NAV_BAR_TITLE.getValue(), null, null, 13, null), composer9, HKDLNavigationBarAccessibility.$stable << 27, 468);
                composerD = composer9;
                strVoucherSelectionScreen$lambda$3 = VoucherSelectionScreen$lambda$3(n3VarA15);
                if (strVoucherSelectionScreen$lambda$3 == null) {
                    composerD.v(1625285105);
                    composerD.t();
                    i7 = 24;
                    modifier2 = modifier;
                    i8 = 16;
                    c = 6;
                } else {
                    composerD.v(1625285106);
                    float f4 = 16;
                    Modifier modifierR2 = o2.r(modifier, u3.h.h(f4), u3.h.h(24), u3.h.h(f4), BitmapDescriptorFactory.HUE_RED, 8, (Object) null);
                    modifier2 = modifier;
                    i7 = 24;
                    i8 = 16;
                    af.g(strVoucherSelectionScreen$lambda$3, ViewKt.setSemanticsDescription(modifierR2, AutomationID.VOUCHER_TEXT_NUMBER_OF_IMPORTED.getValue()), b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    c = 6;
                    j3.a(g3.r(modifier2, u3.h.h(f)), composerD, 6);
                    Unit unit9 = Unit.INSTANCE;
                    composerD.t();
                }
                strVoucherSelectionScreen$lambda$4 = VoucherSelectionScreen$lambda$4(n3VarA16);
                if (strVoucherSelectionScreen$lambda$4 == null) {
                    composerD.v(1626014411);
                    composerD.t();
                } else {
                    composerD.v(1626014412);
                    float f5 = i8;
                    Composer composer10 = composerD;
                    af.g(strVoucherSelectionScreen$lambda$4, ViewKt.setSemanticsDescription(o2.p(modifier2, u3.h.h(f5), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), AutomationID.VOUCHER_TEXT_DESCRIPTION.getValue()), b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer10, 1597440, 48, 258856);
                    composerD = composer10;
                    j3.a(g3.r(modifier2, u3.h.h(f5)), composerD, 6);
                    Unit unit10 = Unit.INSTANCE;
                    composerD.t();
                }
                strVoucherSelectionScreen$lambda$9 = VoucherSelectionScreen$lambda$9(n3VarA19);
                if (strVoucherSelectionScreen$lambda$9 == null) {
                    composerD.v(1626725117);
                } else {
                    composerD.v(1626725118);
                    Modifier semanticsDescription6 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_CHECK_BOX_SELECT_ALL_OFFERS.getValue());
                    int iVoucherSelectionScreen$lambda$9 = VoucherSelectionScreen$lambda$8(n3VarA2);
                    zR4 = composerD.R(voucherViewModelV4);
                    objO5 = composerD.O();
                    if (zR4) {
                        objO5 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$3$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$3$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Composer composer11 = composerD;
                    ImageLabelRowKt.ImageLabelRow(semanticsDescription6, iVoucherSelectionScreen$lambda$9, strVoucherSelectionScreen$lambda$9, (Function0) objO5, composer11, 0);
                    composerD = composer11;
                    Unit unit11 = Unit.INSTANCE;
                }
                composerD.t();
                strVoucherSelectionScreen$lambda$5 = VoucherSelectionScreen$lambda$5(n3VarA17);
                if (strVoucherSelectionScreen$lambda$5 == null) {
                    composerD.v(1627215196);
                } else {
                    composerD.v(1627215197);
                    androidx.compose.foundation.layout.i.f fVarE2 = iVar.e();
                    y1.e.b bVarG3 = aVar.g();
                    Modifier modifier4 = modifier2;
                    Modifier modifierC3 = androidx.compose.foundation.layout.e0.c(f0Var, modifier4, 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(fVarE2, bVarG3, composerD, 54);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC3);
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
                    q3.b(composerA2, d0VarA4, aVar2.e());
                    q3.b(composerA2, c0VarI4, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE4, aVar2.f());
                    Modifier semanticsDescription7 = ViewKt.setSemanticsDescription(g3.h(modifier4, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), AutomationID.VOUCHER_TEXT_NO_VOUCHER.getValue());
                    int iA2 = r3.j.b.a();
                    long jA2 = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                    k3.l lVarB2 = k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                    composer2 = composerD;
                    long jF3 = u3.w.f(i8);
                    k3.d0 d0VarF2 = k3.d0.b.f();
                    long jF4 = u3.w.f(i7);
                    r3.j jVarH2 = r3.j.h(iA2);
                    modifier2 = modifier4;
                    af.g(strVoucherSelectionScreen$lambda$5, semanticsDescription7, jA2, (i3) null, jF3, (k3.y) null, d0VarF2, lVarB2, 0L, (r3.k) null, jVarH2, jF4, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                    j3.a(g3.r(modifier2, u3.h.h(i8)), composer2, 6);
                    Modifier semanticsDescription8 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_BTN_ADD_VOUCHER.getValue());
                    ButtonStyle.Secondary secondary2 = ButtonStyle.Secondary.INSTANCE;
                    strVoucherSelectionScreen$lambda$7 = VoucherSelectionScreen$lambda$7(n3VarA);
                    if (strVoucherSelectionScreen$lambda$7 == null) {
                        strVoucherSelectionScreen$lambda$7 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str5 = strVoucherSelectionScreen$lambda$7;
                    zR5 = composer2.R(voucherViewModelV4);
                    objO6 = composer2.O();
                    if (zR5) {
                        objO6 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$4$0$0$0(voucherViewModelV4);
                            }
                        };
                        composer2.I(objO6);
                    } else {
                        objO6 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$4$0$0$0(voucherViewModelV4);
                            }
                        };
                        composer2.I(objO6);
                    }
                    LargeButtonKt.LargeButton(semanticsDescription8, secondary2, str5, false, (Function0) objO6, composer2, 48, 8);
                    composerD = composer2;
                    composerD.l();
                    Unit unit12 = Unit.INSTANCE;
                }
                composerD.t();
                listVoucherSelectionScreen$lambda$6 = VoucherSelectionScreen$lambda$6(n3VarA18);
                if (listVoucherSelectionScreen$lambda$6 != null) {
                    if (!listVoucherSelectionScreen$lambda$6.isEmpty()) {
                        composerD.v(1628792849);
                        y1.e.b bVarG4 = aVar.g();
                        androidx.compose.foundation.layout.i.f fVarR2 = iVar.r(u3.h.h(12));
                        Modifier modifierC4 = androidx.compose.foundation.layout.e0.c(f0Var, o2.p(modifier2, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), 1.0f, false, 2, (Object) null);
                        zR16 = composerD.R(listVoucherSelectionScreen$lambda$6) | composerD.R(voucherViewModelV4) | composerD.changed(n3VarA);
                        objO18 = composerD.O();
                        if (zR16) {
                            objO18 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t1
                                public final Object invoke(Object obj) {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0(listVoucherSelectionScreen$lambda$6, voucherViewModelV4, n3VarA, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO18);
                        } else {
                            objO18 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t1
                                public final Object invoke(Object obj) {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0(listVoucherSelectionScreen$lambda$6, voucherViewModelV4, n3VarA, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO18);
                        }
                        Composer composer12 = composerD;
                        z5 = true;
                        LazyDslKt.LazyColumn(modifierC4, (LazyListState) null, (r2) null, false, fVarR2, bVarG4, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO18, composer12, 221184, 462);
                        composerD = composer12;
                    } else {
                        z5 = true;
                    }
                    composerD.t();
                    strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA111);
                    if (strVoucherSelectionScreen$lambda$11 == null) {
                        composerD.v(1630606565);
                    } else {
                        composerD.v(1630606566);
                        DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$14 = VoucherSelectionScreen$lambda$12(n3VarA3);
                        zR6 = composerD.R(voucherViewModelV4);
                        objO7 = composerD.O();
                        if (zR6) {
                            objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO7);
                        } else {
                            objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO7);
                        }
                        Function0 function2 = (Function0) objO7;
                        zR7 = composerD.R(voucherViewModelV4);
                        objO8 = composerD.O();
                        if (zR7) {
                            objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO8);
                        } else {
                            objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO8);
                        }
                        Composer composer13 = composerD;
                        DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$14, function2, (Function0) objO8, composer13, 54);
                        composerD = composer13;
                        Unit unit13 = Unit.INSTANCE;
                    }
                    composerD.t();
                    composerD.l();
                    emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA110);
                    if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                        composerD.v(-1040477083);
                    } else {
                        composerD.v(-1040477082);
                        zR8 = composerD.R(voucherViewModelV4);
                        objO9 = composerD.O();
                        if (zR8) {
                            objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO9);
                        } else {
                            objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                                public final Object invoke() {
                                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                                }
                            };
                            composerD.I(objO9);
                        }
                        ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                        Unit unit14 = Unit.INSTANCE;
                    }
                    composerD.t();
                    LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA13), composerD, LoadingState.$stable);
                    ln0.i<Unit> routeToLoginEvent3 = voucherViewModelV4.getRouteToLoginEvent();
                    zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
                    objO10 = composerD.O();
                    if (zR9) {
                        objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO10);
                    } else {
                        objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO10);
                    }
                    LoginComposeKt.LaunchSignInActivity(routeToLoginEvent3, (Function1) objO10, composerD, 0, 0);
                    ln0.i<String> routeToMaintenanceEvent3 = voucherViewModelV4.getRouteToMaintenanceEvent();
                    zR10 = composerD.R(dVar);
                    objO11 = composerD.O();
                    if (zR10) {
                        objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO11);
                    } else {
                        objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                            }
                        };
                        composerD.I(objO11);
                    }
                    LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent3, (Function1) objO11, composerD, 0, 0);
                    zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                    objO12 = composerD.O();
                    if (zR11) {
                        VoucherViewModelV2 voucherViewModelV10 = voucherViewModelV4;
                        VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$4 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV10, productViewModel, fragmentManager2, n0Var2, null);
                        voucherViewModelV3 = voucherViewModelV10;
                        productViewModel2 = productViewModel;
                        fragmentManager2 = fragmentManager2;
                        n0Var2 = n0Var2;
                        composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$4);
                        objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$4;
                    } else {
                        VoucherViewModelV2 voucherViewModelV11 = voucherViewModelV4;
                        VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$5 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV11, productViewModel, fragmentManager2, n0Var2, null);
                        voucherViewModelV3 = voucherViewModelV11;
                        productViewModel2 = productViewModel;
                        fragmentManager2 = fragmentManager2;
                        n0Var2 = n0Var2;
                        composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$5);
                        objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$5;
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
                    zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
                    objO13 = composerD.O();
                    if (zR12) {
                        objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                        composerD.I(objO13);
                    } else {
                        objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                        composerD.I(objO13);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
                    zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
                    objO14 = composerD.O();
                    if (zR13) {
                        objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                        composerD.I(objO14);
                    } else {
                        objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                        composerD.I(objO14);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
                    zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                    objO15 = composerD.O();
                    if (zR14) {
                        objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                        composerD.I(objO15);
                    } else {
                        objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                        composerD.I(objO15);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
                    boolean zR111 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                    if ((i6 & 896) == 256) {
                        z6 = z5;
                    } else {
                        z6 = false;
                    }
                    z7 = zR111 | z6;
                    objO16 = composerD.O();
                    if (z7) {
                        objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                        composerD.I(objO16);
                    } else {
                        objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                        composerD.I(objO16);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
                    zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                    objO17 = composerD.O();
                    if (zR15) {
                        objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                        composerD.I(objO17);
                    } else {
                        objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                        composerD.I(objO17);
                    }
                    k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i12);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    z5 = true;
                }
                composerD.v(1618913118);
                composerD.t();
                strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA111);
                if (strVoucherSelectionScreen$lambda$11 == null) {
                    composerD.v(1630606565);
                } else {
                    composerD.v(1630606566);
                    DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$15 = VoucherSelectionScreen$lambda$12(n3VarA3);
                    zR6 = composerD.R(voucherViewModelV4);
                    objO7 = composerD.O();
                    if (zR6) {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    }
                    Function0 function3 = (Function0) objO7;
                    zR7 = composerD.R(voucherViewModelV4);
                    objO8 = composerD.O();
                    if (zR7) {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    } else {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    }
                    Composer composer14 = composerD;
                    DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$15, function3, (Function0) objO8, composer14, 54);
                    composerD = composer14;
                    Unit unit15 = Unit.INSTANCE;
                }
                composerD.t();
                composerD.l();
                emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA110);
                if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                    composerD.v(-1040477083);
                } else {
                    composerD.v(-1040477082);
                    zR8 = composerD.R(voucherViewModelV4);
                    objO9 = composerD.O();
                    if (zR8) {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                    Unit unit16 = Unit.INSTANCE;
                }
                composerD.t();
                LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA13), composerD, LoadingState.$stable);
                ln0.i<Unit> routeToLoginEvent4 = voucherViewModelV4.getRouteToLoginEvent();
                zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
                objO10 = composerD.O();
                if (zR9) {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                }
                LoginComposeKt.LaunchSignInActivity(routeToLoginEvent4, (Function1) objO10, composerD, 0, 0);
                ln0.i<String> routeToMaintenanceEvent4 = voucherViewModelV4.getRouteToMaintenanceEvent();
                zR10 = composerD.R(dVar);
                objO11 = composerD.O();
                if (zR10) {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                } else {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                }
                LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent4, (Function1) objO11, composerD, 0, 0);
                zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO12 = composerD.O();
                if (zR11) {
                    VoucherViewModelV2 voucherViewModelV12 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$6 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV12, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV12;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$6);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$6;
                } else {
                    VoucherViewModelV2 voucherViewModelV13 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$7 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV13, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV13;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$7);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$7;
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
                zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
                objO13 = composerD.O();
                if (zR12) {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                } else {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
                zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
                objO14 = composerD.O();
                if (zR13) {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                } else {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
                zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                objO15 = composerD.O();
                if (zR14) {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                } else {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
                boolean zR112 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                if ((i6 & 896) == 256) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                z7 = zR112 | z6;
                objO16 = composerD.O();
                if (z7) {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                } else {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
                zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO17 = composerD.O();
                if (zR15) {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                } else {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i12);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            i4 = 2048;
            VoucherViewModelV2 voucherViewModelV14 = voucherViewModelV3;
            i5 = i3;
            voucherViewModelV4 = voucherViewModelV14;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(278068634, i5, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreen (VoucherSelectionScreen.kt:72)");
            }
            if ((i5 & 7168) == i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zR113 = z2 | composerD.R(voucherViewModelV4);
            if ((458752 & i5) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zR113 | z3;
            objO = composerD.O();
            if (z4) {
                objO = new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(str2, voucherViewModelV4, z, null);
                composerD.I(objO);
            } else {
                objO = new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(str2, voucherViewModelV4, z, null);
                composerD.I(objO);
            }
            int i14 = (i5 >> 18) & 14;
            k1.q0.g(voucherViewModelV4, (Function2) objO, composerD, i14);
            objP = composerD.p(AndroidCompositionLocals_androidKt.g());
            if (objP instanceof androidx.appcompat.app.d) {
                dVar = (androidx.appcompat.app.d) objP;
            } else {
                dVar = null;
            }
            n3 n3VarA112 = androidx.compose.runtime.d0.a(voucherViewModelV4.getLoadingState(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA113 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA114 = androidx.compose.runtime.d0.a(voucherViewModelV4.getTitle(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA115 = androidx.compose.runtime.d0.a(voucherViewModelV4.getSubtitle(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA116 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyVoucher(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA117 = androidx.compose.runtime.d0.a(voucherViewModelV4.getVoucherDisplayList(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA = androidx.compose.runtime.d0.a(voucherViewModelV4.getAddVoucherButton(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA2 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherCheckboxRes(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA118 = androidx.compose.runtime.d0.a(voucherViewModelV4.getToggleOnAllVoucherLabel(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA119 = androidx.compose.runtime.d0.a(voucherViewModelV4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA1110 = androidx.compose.runtime.d0.a(voucherViewModelV4.getConfirmButton(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA3 = androidx.compose.runtime.d0.a(voucherViewModelV4.getDiscountBannerDisplayModel(), (CoroutineContext) null, composerD, 0, 1);
            zR = composerD.R(voucherViewModelV4);
            objO2 = composerD.O();
            if (zR) {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$13$0(voucherViewModelV4, (Bundle) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$13$0(voucherViewModelV4, (Bundle) obj);
                    }
                };
                composerD.I(objO2);
            }
            int i15 = (i5 & 14) | 48;
            ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_POP_UP, (Function1) objO2, composerD, i15);
            zR2 = composerD.R(voucherViewModelV4);
            objO3 = composerD.O();
            if (zR2) {
                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$14$0(voucherViewModelV4, (Bundle) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.p1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$14$0(voucherViewModelV4, (Bundle) obj);
                    }
                };
                composerD.I(objO3);
            }
            ObserveFragmentResultKt.ObserveFragmentResult(fragmentManager2, VoucherViewModelV2.REQUEST_KEY_VOUCHER_SCAN, (Function1) objO3, composerD, i15);
            modifier = Modifier.a;
            Modifier modifierD3 = androidx.compose.foundation.h.d(g3.f(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK3 = iVar.k();
            aVar = y1.e.a;
            u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(mVarK3, aVar.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierD3);
            aVar2 = w2.g.y0;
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
            i6 = i5;
            q3.b(composerA, d0VarA5, aVar2.e());
            q3.b(composerA, c0VarI5, aVar2.g());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE5, aVar2.f());
            f0Var = androidx.compose.foundation.layout.f0.a;
            f = 8;
            Modifier semanticsDescription9 = ViewKt.setSemanticsDescription(o2.r(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null), AutomationID.VOUCHER_BTN_NAV_BAR.getValue());
            String strVoucherSelectionScreen$lambda$8 = VoucherSelectionScreen$lambda$2(n3VarA113);
            Integer numValueOf3 = Integer.valueOf(R.drawable.ic_close);
            zR3 = composerD.R(voucherViewModelV4);
            objO4 = composerD.O();
            if (zR3) {
                objO4 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q1
                    public final Object invoke() {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$0$0(voucherViewModelV4);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q1
                    public final Object invoke() {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$0$0(voucherViewModelV4);
                    }
                };
                composerD.I(objO4);
            }
            Composer composer15 = composerD;
            HKDLNavigationBarKt.HKDLNavigationBar(semanticsDescription9, strVoucherSelectionScreen$lambda$8, null, numValueOf3, null, (Function0) objO4, null, null, null, new HKDLNavigationBarAccessibility(null, AutomationID.VOUCHER_TEXT_NAV_BAR_TITLE.getValue(), null, null, 13, null), composer15, HKDLNavigationBarAccessibility.$stable << 27, 468);
            composerD = composer15;
            strVoucherSelectionScreen$lambda$3 = VoucherSelectionScreen$lambda$3(n3VarA114);
            if (strVoucherSelectionScreen$lambda$3 == null) {
                composerD.v(1625285105);
                composerD.t();
                i7 = 24;
                modifier2 = modifier;
                i8 = 16;
                c = 6;
            } else {
                composerD.v(1625285106);
                float f6 = 16;
                Modifier modifierR3 = o2.r(modifier, u3.h.h(f6), u3.h.h(24), u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, 8, (Object) null);
                modifier2 = modifier;
                i7 = 24;
                i8 = 16;
                af.g(strVoucherSelectionScreen$lambda$3, ViewKt.setSemanticsDescription(modifierR3, AutomationID.VOUCHER_TEXT_NUMBER_OF_IMPORTED.getValue()), b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(18), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
                c = 6;
                j3.a(g3.r(modifier2, u3.h.h(f)), composerD, 6);
                Unit unit17 = Unit.INSTANCE;
                composerD.t();
            }
            strVoucherSelectionScreen$lambda$4 = VoucherSelectionScreen$lambda$4(n3VarA115);
            if (strVoucherSelectionScreen$lambda$4 == null) {
                composerD.v(1626014411);
                composerD.t();
            } else {
                composerD.v(1626014412);
                float f7 = i8;
                Composer composer16 = composerD;
                af.g(strVoucherSelectionScreen$lambda$4, ViewKt.setSemanticsDescription(o2.p(modifier2, u3.h.h(f7), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), AutomationID.VOUCHER_TEXT_DESCRIPTION.getValue()), b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer16, 1597440, 48, 258856);
                composerD = composer16;
                j3.a(g3.r(modifier2, u3.h.h(f7)), composerD, 6);
                Unit unit18 = Unit.INSTANCE;
                composerD.t();
            }
            strVoucherSelectionScreen$lambda$9 = VoucherSelectionScreen$lambda$9(n3VarA118);
            if (strVoucherSelectionScreen$lambda$9 == null) {
                composerD.v(1626725117);
            } else {
                composerD.v(1626725118);
                Modifier semanticsDescription10 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_CHECK_BOX_SELECT_ALL_OFFERS.getValue());
                int iVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$8(n3VarA2);
                zR4 = composerD.R(voucherViewModelV4);
                objO5 = composerD.O();
                if (zR4) {
                    objO5 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$3$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$3$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO5);
                }
                Composer composer17 = composerD;
                ImageLabelRowKt.ImageLabelRow(semanticsDescription10, iVoucherSelectionScreen$lambda$10, strVoucherSelectionScreen$lambda$9, (Function0) objO5, composer17, 0);
                composerD = composer17;
                Unit unit19 = Unit.INSTANCE;
            }
            composerD.t();
            strVoucherSelectionScreen$lambda$5 = VoucherSelectionScreen$lambda$5(n3VarA116);
            if (strVoucherSelectionScreen$lambda$5 == null) {
                composerD.v(1627215196);
            } else {
                composerD.v(1627215197);
                androidx.compose.foundation.layout.i.f fVarE3 = iVar.e();
                y1.e.b bVarG5 = aVar.g();
                Modifier modifier5 = modifier2;
                Modifier modifierC5 = androidx.compose.foundation.layout.e0.c(f0Var, modifier5, 1.0f, false, 2, (Object) null);
                u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(fVarE3, bVarG5, composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierC5);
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
                q3.b(composerA2, d0VarA6, aVar2.e());
                q3.b(composerA2, c0VarI6, aVar2.g());
                function2B2 = aVar2.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE6, aVar2.f());
                Modifier semanticsDescription11 = ViewKt.setSemanticsDescription(g3.h(modifier5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), AutomationID.VOUCHER_TEXT_NO_VOUCHER.getValue());
                int iA3 = r3.j.b.a();
                long jA3 = b3.a.a(j70.c.hyperion_cool_gray_700, composerD, 0);
                k3.l lVarB3 = k3.m.b(new k3.k[]{k3.s.b(R.font.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
                composer2 = composerD;
                long jF5 = u3.w.f(i8);
                k3.d0 d0VarF3 = k3.d0.b.f();
                long jF6 = u3.w.f(i7);
                r3.j jVarH3 = r3.j.h(iA3);
                modifier2 = modifier5;
                af.g(strVoucherSelectionScreen$lambda$5, semanticsDescription11, jA3, (i3) null, jF5, (k3.y) null, d0VarF3, lVarB3, 0L, (r3.k) null, jVarH3, jF6, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                j3.a(g3.r(modifier2, u3.h.h(i8)), composer2, 6);
                Modifier semanticsDescription12 = ViewKt.setSemanticsDescription(modifier2, AutomationID.VOUCHER_BTN_ADD_VOUCHER.getValue());
                ButtonStyle.Secondary secondary3 = ButtonStyle.Secondary.INSTANCE;
                strVoucherSelectionScreen$lambda$7 = VoucherSelectionScreen$lambda$7(n3VarA);
                if (strVoucherSelectionScreen$lambda$7 == null) {
                    strVoucherSelectionScreen$lambda$7 = C4Constants.LogDomain.DEFAULT;
                }
                String str6 = strVoucherSelectionScreen$lambda$7;
                zR5 = composer2.R(voucherViewModelV4);
                objO6 = composer2.O();
                if (zR5) {
                    objO6 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$4$0$0$0(voucherViewModelV4);
                        }
                    };
                    composer2.I(objO6);
                } else {
                    objO6 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$4$0$0$0(voucherViewModelV4);
                        }
                    };
                    composer2.I(objO6);
                }
                LargeButtonKt.LargeButton(semanticsDescription12, secondary3, str6, false, (Function0) objO6, composer2, 48, 8);
                composerD = composer2;
                composerD.l();
                Unit unit110 = Unit.INSTANCE;
            }
            composerD.t();
            listVoucherSelectionScreen$lambda$6 = VoucherSelectionScreen$lambda$6(n3VarA117);
            if (listVoucherSelectionScreen$lambda$6 != null) {
                if (!listVoucherSelectionScreen$lambda$6.isEmpty()) {
                    composerD.v(1628792849);
                    y1.e.b bVarG6 = aVar.g();
                    androidx.compose.foundation.layout.i.f fVarR3 = iVar.r(u3.h.h(12));
                    Modifier modifierC6 = androidx.compose.foundation.layout.e0.c(f0Var, o2.p(modifier2, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), 1.0f, false, 2, (Object) null);
                    zR16 = composerD.R(listVoucherSelectionScreen$lambda$6) | composerD.R(voucherViewModelV4) | composerD.changed(n3VarA);
                    objO18 = composerD.O();
                    if (zR16) {
                        objO18 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0(listVoucherSelectionScreen$lambda$6, voucherViewModelV4, n3VarA, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO18);
                    } else {
                        objO18 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t1
                            public final Object invoke(Object obj) {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0(listVoucherSelectionScreen$lambda$6, voucherViewModelV4, n3VarA, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO18);
                    }
                    Composer composer18 = composerD;
                    z5 = true;
                    LazyDslKt.LazyColumn(modifierC6, (LazyListState) null, (r2) null, false, fVarR3, bVarG6, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO18, composer18, 221184, 462);
                    composerD = composer18;
                } else {
                    z5 = true;
                }
                composerD.t();
                strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA1110);
                if (strVoucherSelectionScreen$lambda$11 == null) {
                    composerD.v(1630606565);
                } else {
                    composerD.v(1630606566);
                    DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$16 = VoucherSelectionScreen$lambda$12(n3VarA3);
                    zR6 = composerD.R(voucherViewModelV4);
                    objO7 = composerD.O();
                    if (zR6) {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO7);
                    }
                    Function0 function4 = (Function0) objO7;
                    zR7 = composerD.R(voucherViewModelV4);
                    objO8 = composerD.O();
                    if (zR7) {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    } else {
                        objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO8);
                    }
                    Composer composer19 = composerD;
                    DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$16, function4, (Function0) objO8, composer19, 54);
                    composerD = composer19;
                    Unit unit111 = Unit.INSTANCE;
                }
                composerD.t();
                composerD.l();
                emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA119);
                if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                    composerD.v(-1040477083);
                } else {
                    composerD.v(-1040477082);
                    zR8 = composerD.R(voucherViewModelV4);
                    objO9 = composerD.O();
                    if (zR8) {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    } else {
                        objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                            }
                        };
                        composerD.I(objO9);
                    }
                    ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                    Unit unit112 = Unit.INSTANCE;
                }
                composerD.t();
                LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA112), composerD, LoadingState.$stable);
                ln0.i<Unit> routeToLoginEvent5 = voucherViewModelV4.getRouteToLoginEvent();
                zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
                objO10 = composerD.O();
                if (zR9) {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                } else {
                    objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO10);
                }
                LoginComposeKt.LaunchSignInActivity(routeToLoginEvent5, (Function1) objO10, composerD, 0, 0);
                ln0.i<String> routeToMaintenanceEvent5 = voucherViewModelV4.getRouteToMaintenanceEvent();
                zR10 = composerD.R(dVar);
                objO11 = composerD.O();
                if (zR10) {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                } else {
                    objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO11);
                }
                LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent5, (Function1) objO11, composerD, 0, 0);
                zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO12 = composerD.O();
                if (zR11) {
                    VoucherViewModelV2 voucherViewModelV15 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$8 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV15, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV15;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$8);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$8;
                } else {
                    VoucherViewModelV2 voucherViewModelV16 = voucherViewModelV4;
                    VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$9 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV16, productViewModel, fragmentManager2, n0Var2, null);
                    voucherViewModelV3 = voucherViewModelV16;
                    productViewModel2 = productViewModel;
                    fragmentManager2 = fragmentManager2;
                    n0Var2 = n0Var2;
                    composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$9);
                    objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$9;
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
                zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
                objO13 = composerD.O();
                if (zR12) {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                } else {
                    objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                    composerD.I(objO13);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
                zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
                objO14 = composerD.O();
                if (zR13) {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                } else {
                    objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                    composerD.I(objO14);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
                zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                objO15 = composerD.O();
                if (zR14) {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                } else {
                    objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                    composerD.I(objO15);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
                boolean zR114 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
                if ((i6 & 896) == 256) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                z7 = zR114 | z6;
                objO16 = composerD.O();
                if (z7) {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                } else {
                    objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                    composerD.I(objO16);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
                zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
                objO17 = composerD.O();
                if (zR15) {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                } else {
                    objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                    composerD.I(objO17);
                }
                k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                z5 = true;
            }
            composerD.v(1618913118);
            composerD.t();
            strVoucherSelectionScreen$lambda$11 = VoucherSelectionScreen$lambda$11(n3VarA1110);
            if (strVoucherSelectionScreen$lambda$11 == null) {
                composerD.v(1630606565);
            } else {
                composerD.v(1630606566);
                DiscountBannerDisplayModel discountBannerDisplayModelVoucherSelectionScreen$lambda$17 = VoucherSelectionScreen$lambda$12(n3VarA3);
                zR6 = composerD.R(voucherViewModelV4);
                objO7 = composerD.O();
                if (zR6) {
                    objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    objO7 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO7);
                }
                Function0 function5 = (Function0) objO7;
                zR7 = composerD.R(voucherViewModelV4);
                objO8 = composerD.O();
                if (zR7) {
                    objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO8);
                } else {
                    objO8 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$6$1$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO8);
                }
                Composer composer110 = composerD;
                DiscountStickyBottomSectionKt.DiscountStickyBottomSection(modifier2, true, strVoucherSelectionScreen$lambda$11, discountBannerDisplayModelVoucherSelectionScreen$lambda$17, function5, (Function0) objO8, composer110, 54);
                composerD = composer110;
                Unit unit113 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            emptyStatusVoucherSelectionScreen$lambda$10 = VoucherSelectionScreen$lambda$10(n3VarA119);
            if (emptyStatusVoucherSelectionScreen$lambda$10 == null) {
                composerD.v(-1040477083);
            } else {
                composerD.v(-1040477082);
                zR8 = composerD.R(voucherViewModelV4);
                objO9 = composerD.O();
                if (zR8) {
                    objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO9);
                } else {
                    objO9 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h1
                        public final Object invoke() {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$16$0$0(voucherViewModelV4);
                        }
                    };
                    composerD.I(objO9);
                }
                ErrorScreenKt.ErrorScreen(emptyStatusVoucherSelectionScreen$lambda$10, null, (Function0) objO9, composerD, 0, 2);
                Unit unit114 = Unit.INSTANCE;
            }
            composerD.t();
            LoadingScreenKt.LoadingScreen(VoucherSelectionScreen$lambda$1(n3VarA112), composerD, LoadingState.$stable);
            ln0.i<Unit> routeToLoginEvent6 = voucherViewModelV4.getRouteToLoginEvent();
            zR9 = composerD.R(dVar) | composerD.R(voucherViewModelV4);
            objO10 = composerD.O();
            if (zR9) {
                objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                    }
                };
                composerD.I(objO10);
            } else {
                objO10 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$17$0(dVar, voucherViewModelV4, (ActivityResult) obj);
                    }
                };
                composerD.I(objO10);
            }
            LoginComposeKt.LaunchSignInActivity(routeToLoginEvent6, (Function1) objO10, composerD, 0, 0);
            ln0.i<String> routeToMaintenanceEvent6 = voucherViewModelV4.getRouteToMaintenanceEvent();
            zR10 = composerD.R(dVar);
            objO11 = composerD.O();
            if (zR10) {
                objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                    }
                };
                composerD.I(objO11);
            } else {
                objO11 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n1
                    public final Object invoke(Object obj) {
                        return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$18$0(dVar, (ActivityResult) obj);
                    }
                };
                composerD.I(objO11);
            }
            LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose(routeToMaintenanceEvent6, (Function1) objO11, composerD, 0, 0);
            zR11 = composerD.R(voucherViewModelV4) | composerD.R(productViewModel) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
            objO12 = composerD.O();
            if (zR11) {
                VoucherViewModelV2 voucherViewModelV17 = voucherViewModelV4;
                VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$10 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV17, productViewModel, fragmentManager2, n0Var2, null);
                voucherViewModelV3 = voucherViewModelV17;
                productViewModel2 = productViewModel;
                fragmentManager2 = fragmentManager2;
                n0Var2 = n0Var2;
                composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$10);
                objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$10;
            } else {
                VoucherViewModelV2 voucherViewModelV18 = voucherViewModelV4;
                VoucherSelectionScreenKt$VoucherSelectionScreen$8$1 voucherSelectionScreenKt$VoucherSelectionScreen$8$11 = new VoucherSelectionScreenKt$VoucherSelectionScreen$8$1(voucherViewModelV18, productViewModel, fragmentManager2, n0Var2, null);
                voucherViewModelV3 = voucherViewModelV18;
                productViewModel2 = productViewModel;
                fragmentManager2 = fragmentManager2;
                n0Var2 = n0Var2;
                composerD.I(voucherSelectionScreenKt$VoucherSelectionScreen$8$11);
                objO12 = voucherSelectionScreenKt$VoucherSelectionScreen$8$11;
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO12, composerD, (int) r63);
            zR12 = composerD.R(voucherViewModelV3) | composerD.R(productViewModel2);
            objO13 = composerD.O();
            if (zR12) {
                objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                composerD.I(objO13);
            } else {
                objO13 = new VoucherSelectionScreenKt$VoucherSelectionScreen$9$1(voucherViewModelV3, productViewModel2, null);
                composerD.I(objO13);
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO13, composerD, (int) r63);
            zR13 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2);
            objO14 = composerD.O();
            if (zR13) {
                objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                composerD.I(objO14);
            } else {
                objO14 = new VoucherSelectionScreenKt$VoucherSelectionScreen$10$1(voucherViewModelV3, fragmentManager2, null);
                composerD.I(objO14);
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO14, composerD, (int) r63);
            zR14 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
            objO15 = composerD.O();
            if (zR14) {
                objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                composerD.I(objO15);
            } else {
                objO15 = new VoucherSelectionScreenKt$VoucherSelectionScreen$11$1(voucherViewModelV3, n0Var2, null);
                composerD.I(objO15);
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO15, composerD, (int) r63);
            boolean zR115 = composerD.R(voucherViewModelV3) | composerD.R(n0Var2);
            if ((i6 & 896) == 256) {
                z6 = z5;
            } else {
                z6 = false;
            }
            z7 = zR115 | z6;
            objO16 = composerD.O();
            if (z7) {
                objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                composerD.I(objO16);
            } else {
                objO16 = new VoucherSelectionScreenKt$VoucherSelectionScreen$12$1(voucherViewModelV3, n0Var2, str, null);
                composerD.I(objO16);
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO16, composerD, (int) r63);
            zR15 = composerD.R(voucherViewModelV3) | composerD.R(fragmentManager2) | composerD.R(n0Var2);
            objO17 = composerD.O();
            if (zR15) {
                objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                composerD.I(objO17);
            } else {
                objO17 = new VoucherSelectionScreenKt$VoucherSelectionScreen$13$1(voucherViewModelV3, fragmentManager2, n0Var2, null);
                composerD.I(objO17);
            }
            k1.q0.g(voucherViewModelV3, (Function2) objO17, composerD, i14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            productViewModel2 = productViewModel;
            composerD.r();
        }
        final VoucherViewModelV2 voucherViewModelV19 = voucherViewModelV3;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.o1
                public final Object invoke(Object obj, Object obj2) {
                    return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$25(fragmentManager2, n0Var2, str, str2, str3, z, voucherViewModelV19, productViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LoadingState VoucherSelectionScreen$lambda$1(n3<? extends LoadingState> n3Var) {
        return (LoadingState) n3Var.getValue();
    }

    private static final EmptyStatus VoucherSelectionScreen$lambda$10(n3<? extends EmptyStatus> n3Var) {
        return (EmptyStatus) n3Var.getValue();
    }

    private static final String VoucherSelectionScreen$lambda$11(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final DiscountBannerDisplayModel VoucherSelectionScreen$lambda$12(n3<DiscountBannerDisplayModel> n3Var) {
        return (DiscountBannerDisplayModel) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$13$0(VoucherViewModelV2 voucherViewModelV2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcelable parcelable = bundle.getParcelable(GenericPopUpDialogFragment.RESULT_KEY_POP_UP_TYPE);
        VoucherPopUpType voucherPopUpType = parcelable instanceof VoucherPopUpType ? (VoucherPopUpType) parcelable : null;
        boolean z = bundle.getBoolean(GenericPopUpDialogFragment.RESULT_KEY_CLICK_CONFIRM);
        if (voucherPopUpType != null) {
            voucherViewModelV2.onPopUpResult(z, voucherPopUpType);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$14$0(VoucherViewModelV2 voucherViewModelV2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString(VoucherScannerFragmentV2.BUNDLE_KEY_VALID_CODE);
        if (string == null) {
            return Unit.INSTANCE;
        }
        voucherViewModelV2.onScannedVoucher(string, bundle.getBoolean(VoucherScannerFragmentV2.BUNDLE_KEY_IS_FROM_MANUAL, false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickClose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$3$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickToggleAllVoucher();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$4$0$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickAddVoucher();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$5$0(final List list, final VoucherViewModelV2 voucherViewModelV2, final n3 n3Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, s1.v.c(2024115851, true, new Function4() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j1
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0$0(list, voucherViewModelV2, n3Var, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$5$0$0(List list, final VoucherViewModelV2 voucherViewModelV2, n3 n3Var, h0.h hVar, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2024115851, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoucherSelectionScreen.kt:219)");
            }
            DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) CollectionsKt.getOrNull(list, i);
            if (discountItemDisplayModel == null) {
                composer.v(-905436641);
            } else {
                composer.v(-905436640);
                boolean zR = composer.R(voucherViewModelV2);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0$0$0$0$0(voucherViewModelV2, (String) obj);
                        }
                    };
                    composer.I(objO);
                }
                Function1 function1 = (Function1) objO;
                boolean zR2 = composer.R(voucherViewModelV2);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.l1
                        public final Object invoke(Object obj) {
                            return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0$0$0$1$0(voucherViewModelV2, (String) obj);
                        }
                    };
                    composer.I(objO2);
                }
                DiscountCardKt.DiscountCard(null, discountItemDisplayModel, function1, (Function1) objO2, composer, 0, 1);
            }
            composer.t();
            String strVoucherSelectionScreen$lambda$7 = VoucherSelectionScreen$lambda$7(n3Var);
            if (strVoucherSelectionScreen$lambda$7 == null) {
                composer.v(-904918414);
            } else {
                composer.v(-904918413);
                if (i == list.size() - 1) {
                    composer.v(2107435018);
                    Modifier.a aVar = Modifier.a;
                    float f = 24;
                    j3.a(g3.r(aVar, u3.h.h(f)), composer, 6);
                    Modifier semanticsDescription = ViewKt.setSemanticsDescription(o2.n(aVar, u3.h.h(16)), AutomationID.VOUCHER_BTN_ADD_VOUCHER.getValue());
                    ButtonStyle.Secondary secondary = ButtonStyle.Secondary.INSTANCE;
                    boolean zR3 = composer.R(voucherViewModelV2);
                    Object objO3 = composer.O();
                    if (zR3 || objO3 == Composer.a.a()) {
                        objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.m1
                            public final Object invoke() {
                                return VoucherSelectionScreenKt.VoucherSelectionScreen$lambda$15$5$0$0$1$0$0(voucherViewModelV2);
                            }
                        };
                        composer.I(objO3);
                    }
                    LargeButtonKt.LargeButton(semanticsDescription, secondary, strVoucherSelectionScreen$lambda$7, false, (Function0) objO3, composer, 48, 8);
                    j3.a(g3.r(aVar, u3.h.h(f)), composer, 6);
                } else {
                    composer.v(2096618064);
                }
                composer.t();
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$5$0$0$0$0$0(VoucherViewModelV2 voucherViewModelV2, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        voucherViewModelV2.onVoucherItemOfferSelected(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$5$0$0$0$1$0(VoucherViewModelV2 voucherViewModelV2, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        voucherViewModelV2.onClickRemove(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$5$0$0$1$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickAddVoucher();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$6$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickConfirm();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$15$6$1$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickApplyMembershipOffer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$16$0$0(VoucherViewModelV2 voucherViewModelV2) {
        voucherViewModelV2.onClickErrorRetry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$17$0(androidx.appcompat.app.d dVar, VoucherViewModelV2 voucherViewModelV2, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() != 0) {
            voucherViewModelV2.onLoginSuccess();
        } else if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoucherSelectionScreen$lambda$18$0(androidx.appcompat.app.d dVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    private static final String VoucherSelectionScreen$lambda$2(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit VoucherSelectionScreen$lambda$25(FragmentManager fragmentManager, androidx.navigation.n0 n0Var, String str, String str2, String str3, boolean z, VoucherViewModelV2 voucherViewModelV2, ProductViewModel productViewModel, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        VoucherSelectionScreen(fragmentManager, n0Var, str, str2, str3, z, voucherViewModelV2, productViewModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final String VoucherSelectionScreen$lambda$3(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final String VoucherSelectionScreen$lambda$4(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final String VoucherSelectionScreen$lambda$5(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final List<DiscountItemDisplayModel> VoucherSelectionScreen$lambda$6(n3<? extends List<DiscountItemDisplayModel>> n3Var) {
        return (List) n3Var.getValue();
    }

    private static final String VoucherSelectionScreen$lambda$7(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final int VoucherSelectionScreen$lambda$8(n3<Integer> n3Var) {
        return ((Number) n3Var.getValue()).intValue();
    }

    private static final String VoucherSelectionScreen$lambda$9(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }
}
