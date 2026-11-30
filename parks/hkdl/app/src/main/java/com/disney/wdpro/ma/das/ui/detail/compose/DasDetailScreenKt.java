package com.disney.wdpro.ma.das.ui.detail.compose;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import b1.w0;
import b1.w3;
import b1.y5;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenKt;
import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderElapsedTimeConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderTextStyleConfiguration;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d3.f0;
import d3.j;
import d3.u;
import e0.m;
import g3.z2;
import java.util.Iterator;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q3;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import r3.k;
import s1.v;
import u2.h;
import z.e;
import z.e0;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001aA\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u000f\u001a7\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015\u001a7\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a5\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020!H\u0003¢\u0006\u0002\u0010\"\u001a\u0015\u0010#\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u0015\u0010&\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020'H\u0003¢\u0006\u0002\u0010(\u001a\u0015\u0010)\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020*H\u0003¢\u0006\u0002\u0010+\u001a\u0015\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.H\u0003¢\u0006\u0002\u0010/\u001a\u0010\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0002\u001a\u0015\u00102\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u000203H\u0003¢\u0006\u0002\u00104\u001a\u0015\u00105\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u000206H\u0003¢\u0006\u0002\u00107\u001a\u0017\u00108\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u00109¨\u0006:²\u0006\n\u0010;\u001a\u00020<X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020>X\u008a\u0084\u0002"}, d2 = {"DasDetailScreen", "", "uiState", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "onCancel", "Lkotlin/Function0;", "onMap", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DasDetailContentComposable", "state", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DasDetailItemRow", "item", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DasDetailDivider", "(Landroidx/compose/runtime/Composer;I)V", "DasDetailActionButtonsRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DasDetailActionButton", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onClick", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DasDetailHeaderRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;Landroidx/compose/runtime/Composer;I)V", "DasDetailTicketRedemptionInfoRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;Landroidx/compose/runtime/Composer;I)V", "DasDetailLabelValueRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;Landroidx/compose/runtime/Composer;I)V", "DasDetailPartyListRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;Landroidx/compose/runtime/Composer;I)V", "DasDetailGuestColumn", "guest", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;Landroidx/compose/runtime/Composer;I)V", "sanitizeGuestNameForDisplay", "displayedText", "DasDetailSummaryRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;Landroidx/compose/runtime/Composer;I)V", "DasDetailAccessibilityDropdownRow", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;Landroidx/compose/runtime/Composer;I)V", "DasDetailScreenPreview", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;Landroidx/compose/runtime/Composer;I)V", "ma-das-ui_release", "expanded", "", "chevronRotation", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailScreen.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,412:1\n87#2:413\n85#2,8:414\n94#2:454\n87#2,6:498\n94#2:534\n87#2:573\n83#2,10:574\n94#2:614\n87#2,6:663\n94#2:699\n87#2:700\n83#2,10:701\n94#2:783\n87#2:784\n84#2,9:785\n94#2:824\n87#2:825\n83#2,10:826\n94#2:866\n87#2:885\n84#2,9:886\n94#2:969\n80#3,6:422\n87#3,3:437\n90#3,2:446\n94#3:453\n80#3,6:461\n87#3,3:476\n90#3,2:485\n94#3:496\n80#3,6:504\n87#3,3:519\n90#3,2:528\n94#3:533\n80#3,6:546\n87#3,3:561\n90#3,2:570\n80#3,6:584\n87#3,3:599\n90#3,2:608\n94#3:613\n94#3:617\n80#3,6:625\n87#3,3:640\n90#3,2:649\n94#3:654\n80#3,6:669\n87#3,3:684\n90#3,2:693\n94#3:698\n80#3,6:711\n87#3,3:726\n90#3,2:735\n80#3,6:747\n87#3,3:762\n90#3,2:771\n94#3:778\n94#3:782\n80#3,6:794\n87#3,3:809\n90#3,2:818\n94#3:823\n80#3,6:836\n87#3,3:851\n90#3,2:860\n94#3:865\n80#3,6:895\n87#3,3:910\n90#3,2:919\n80#3,6:933\n87#3,3:948\n90#3,2:957\n94#3:962\n94#3:968\n391#4,9:428\n400#4:448\n401#4,2:451\n391#4,9:467\n400#4:487\n401#4,2:494\n391#4,9:510\n400#4,3:530\n391#4,9:552\n400#4:572\n391#4,9:590\n400#4,3:610\n401#4,2:615\n391#4,9:631\n400#4,3:651\n391#4,9:675\n400#4,3:695\n391#4,9:717\n400#4:737\n391#4,9:753\n400#4:773\n401#4,2:776\n401#4,2:780\n391#4,9:800\n400#4,3:820\n391#4,9:842\n400#4,3:862\n391#4,9:901\n400#4:921\n391#4,9:939\n400#4,3:959\n401#4,2:966\n4360#5,6:440\n4360#5,6:479\n4360#5,6:522\n4360#5,6:564\n4360#5,6:602\n4360#5,6:643\n4360#5,6:687\n4360#5,6:729\n4360#5,6:765\n4360#5,6:812\n4360#5,6:854\n4360#5,6:913\n4360#5,6:951\n1869#6,2:449\n1869#6,2:774\n1869#6,2:964\n99#7,6:455\n106#7:497\n99#7:535\n95#7,10:536\n106#7:618\n99#7,6:619\n106#7:655\n99#7:738\n97#7,8:739\n106#7:779\n99#7:922\n95#7,10:923\n106#7:963\n1282#8,6:488\n1282#8,6:656\n1282#8,6:867\n1282#8,6:873\n1282#8,6:879\n1282#8,6:974\n1282#8,6:980\n113#9:662\n85#10:970\n117#10,2:971\n85#10:973\n*S KotlinDebug\n*F\n+ 1 DasDetailScreen.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailScreenKt\n*L\n98#1:413\n98#1:414,8\n98#1:454\n183#1:498,6\n183#1:534\n214#1:573\n214#1:574,10\n214#1:614\n267#1:663,6\n267#1:699\n292#1:700\n292#1:701,10\n292#1:783\n313#1:784\n313#1:785,9\n313#1:824\n346#1:825\n346#1:826,10\n346#1:866\n365#1:885\n365#1:886,9\n365#1:969\n98#1:422,6\n98#1:437,3\n98#1:446,2\n98#1:453\n144#1:461,6\n144#1:476,3\n144#1:485,2\n144#1:496\n183#1:504,6\n183#1:519,3\n183#1:528,2\n183#1:533\n203#1:546,6\n203#1:561,3\n203#1:570,2\n214#1:584,6\n214#1:599,3\n214#1:608,2\n214#1:613\n203#1:617\n248#1:625,6\n248#1:640,3\n248#1:649,2\n248#1:654\n267#1:669,6\n267#1:684,3\n267#1:693,2\n267#1:698\n292#1:711,6\n292#1:726,3\n292#1:735,2\n297#1:747,6\n297#1:762,3\n297#1:771,2\n297#1:778\n292#1:782\n313#1:794,6\n313#1:809,3\n313#1:818,2\n313#1:823\n346#1:836,6\n346#1:851,3\n346#1:860,2\n346#1:865\n365#1:895,6\n365#1:910,3\n365#1:919,2\n374#1:933,6\n374#1:948,3\n374#1:957,2\n374#1:962\n365#1:968\n98#1:428,9\n98#1:448\n98#1:451,2\n144#1:467,9\n144#1:487\n144#1:494,2\n183#1:510,9\n183#1:530,3\n203#1:552,9\n203#1:572\n214#1:590,9\n214#1:610,3\n203#1:615,2\n248#1:631,9\n248#1:651,3\n267#1:675,9\n267#1:695,3\n292#1:717,9\n292#1:737\n297#1:753,9\n297#1:773\n297#1:776,2\n292#1:780,2\n313#1:800,9\n313#1:820,3\n346#1:842,9\n346#1:862,3\n365#1:901,9\n365#1:921\n374#1:939,9\n374#1:959,3\n365#1:966,2\n98#1:440,6\n144#1:479,6\n183#1:522,6\n203#1:564,6\n214#1:602,6\n248#1:643,6\n267#1:687,6\n292#1:729,6\n297#1:765,6\n313#1:812,6\n346#1:854,6\n365#1:913,6\n374#1:951,6\n110#1:449,2\n304#1:774,2\n388#1:964,2\n144#1:455,6\n144#1:497\n203#1:535\n203#1:536,10\n203#1:618\n248#1:619,6\n248#1:655\n297#1:738\n297#1:739,8\n297#1:779\n374#1:922\n374#1:923,10\n374#1:963\n153#1:488,6\n270#1:656,6\n358#1:867,6\n368#1:873,6\n370#1:879,6\n407#1:974,6\n408#1:980,6\n272#1:662\n358#1:970\n358#1:971,2\n359#1:973\n*E\n"})
public final class DasDetailScreenKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasDetailItem.LabelValue.ValueStyle.values().length];
            try {
                iArr[DasDetailItem.LabelValue.ValueStyle.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasDetailItem.LabelValue.ValueStyle.COMPACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void DasDetailAccessibilityDropdownRow(final DasDetailItem.AccessibilityDropdown accessibilityDropdown, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-724005712);
        if ((i & 6) == 0) {
            i2 = (composerD.R(accessibilityDropdown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(-724005712, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailAccessibilityDropdownRow (DasDetailScreen.kt:354)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            n3 n3VarE = e.e(DasDetailAccessibilityDropdownRow$lambda$1(o1Var) ? 180.0f : 0.0f, l.l(250, 0, (e0) null, 6, (Object) null), 0.0f, "das_detail_accessibility_chevron_rotation", (Function1) null, composerD, 3120, 20);
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierH = g3.h(aVar2, 0.0f, 1, (Object) null);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: zw.b
                    public final Object invoke() {
                        return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$4$0(o1Var);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierJ = z.j(modifierH, false, (String) null, (j) null, (m) null, (Function0) objO2, 15, (Object) null);
            boolean zR = composerD.R(accessibilityDropdown);
            Object objO3 = composerD.O();
            if (zR || objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: zw.c
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$5$0(accessibilityDropdown, o1Var, (f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF = u.f(modifierJ, false, (Function1) objO3, 1, (Object) null);
            i iVar = i.a;
            i.m mVarK = iVar.k();
            y1.e.a aVar3 = y1.e.a;
            u2.d0 d0VarA = b0.a(mVarK, aVar3.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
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
            q3.b(composerA, d0VarA, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            u2.d0 d0VarB = b3.b(iVar.j(), aVar3.i(), composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, aVar2);
            Function0 function0A2 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar4.e());
            q3.b(composerA2, c0VarI2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar4.f());
            y5.l(accessibilityDropdown.getTitle(), e3.c(f3.a, aVar2, 1.0f, false, 2, (Object) null), 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getAccordionTitle(), composerD, 0, 1572864, 65532);
            composerD = composerD;
            MAAssetComposableKt.MAAssetComposable(c2.k.a(g3.r(aVar2, DasDetailDimens.INSTANCE.m165getAccordionChevronSizeD9Ej5fM()), DasDetailAccessibilityDropdownRow$lambda$3(n3VarE)), DasDefaultPeptasiaAssetTypes.INSTANCE.getNorgiClosed(), (String) null, (h) null, composerD, 0, 12);
            composerD.l();
            if (DasDetailAccessibilityDropdownRow$lambda$1(o1Var)) {
                composerD.v(1642639298);
                Iterator<T> it = accessibilityDropdown.getDescriptions().iterator();
                while (it.hasNext()) {
                    Composer composer2 = composerD;
                    y5.l((String) it.next(), o2.r(Modifier.a, 0.0f, DasDetailDimens.INSTANCE.m166getAccordionDescriptionGapD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getAccordionDescription(), composer2, 48, 1572864, 65532);
                    composerD = composer2;
                }
            } else {
                composerD.v(1627959496);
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
            d3VarF.a(new Function2() { // from class: zw.d
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$7(accessibilityDropdown, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean DasDetailAccessibilityDropdownRow$lambda$1(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void DasDetailAccessibilityDropdownRow$lambda$2(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    private static final float DasDetailAccessibilityDropdownRow$lambda$3(n3<Float> n3Var) {
        return ((Number) n3Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$4$0(o1 o1Var) {
        DasDetailAccessibilityDropdownRow$lambda$2(o1Var, !DasDetailAccessibilityDropdownRow$lambda$1(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$5$0(DasDetailItem.AccessibilityDropdown accessibilityDropdown, o1 o1Var, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.r0(f0Var, DasDetailAccessibilityDropdownRow$lambda$1(o1Var) ? accessibilityDropdown.getExpandedAccessibility() : accessibilityDropdown.getCollapsedAccessibility());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$7(DasDetailItem.AccessibilityDropdown accessibilityDropdown, int i, Composer composer, int i2) {
        DasDetailAccessibilityDropdownRow(accessibilityDropdown, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailActionButton(Modifier modifier, final MAAssetType mAAssetType, final TextWithAccessibility textWithAccessibility, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function1;
        final Modifier modifier3;
        Composer composerD = composer.D(1069908632);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.R(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(textWithAccessibility) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i3 |= composerD.R(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1069908632, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailActionButton (DasDetailScreen.kt:181)");
            }
            Modifier modifierJ = z.j(modifier4, false, textWithAccessibility.getAccessibilityText(), j.j(j.b.a()), (m) null, function1, 9, (Object) null);
            modifier3 = modifier4;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            Modifier modifierP = o2.p(modifierJ, dasDetailDimens.m168getActionColumnHorizontalPaddingD9Ej5fM(), 0.0f, 2, (Object) null);
            u2.d0 d0VarA = b0.a(i.a.r(dasDetailDimens.m167getActionColumnGapD9Ej5fM()), y1.e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierP);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            MAAssetComposableKt.MAAssetComposable(g3.r(Modifier.a, dasDetailDimens.m172getActionIconSizeD9Ej5fM()), mAAssetType, (String) null, (h) null, composerD, (i3 & 112) | 6, 12);
            y5.l(textWithAccessibility.getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getActionLabel(), composerD, 0, 1572864, 65534);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.m
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailActionButton$lambda$1(modifier3, mAAssetType, textWithAccessibility, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailActionButton$lambda$1(Modifier modifier, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, Function0 function0, int i, int i2, Composer composer, int i3) {
        DasDetailActionButton(modifier, mAAssetType, textWithAccessibility, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DasDetailActionButtonsRow(final DasDetailItem.ActionButtons actionButtons, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1205865993);
        if ((i & 6) == 0) {
            i2 = (composerD.R(actionButtons) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-1205865993, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailActionButtonsRow (DasDetailScreen.kt:142)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            u2.d0 d0VarB = b3.b(i.a.e(), y1.e.a.i(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierH);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            Modifier modifierC = e3.c(f3Var, aVar, 1.0f, false, 2, (Object) null);
            MAAssetType mapIcon = actionButtons.getMapIcon();
            TextWithAccessibility mapLabel = actionButtons.getMapLabel();
            boolean zR = ((i2 & 896) == 256) | composerD.R(actionButtons);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: zw.o
                    public final Object invoke() {
                        return DasDetailScreenKt.DasDetailActionButtonsRow$lambda$0$0$0(function1, actionButtons);
                    }
                };
                composerD.I(objO);
            }
            DasDetailActionButton(modifierC, mapIcon, mapLabel, (Function0) objO, composerD, 0, 0);
            TextWithAccessibility cancelLabel = actionButtons.getCancelLabel();
            if (cancelLabel == null) {
                composerD.v(878043008);
            } else {
                composerD.v(878043009);
                DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
                w0.b(g3.i(g3.w(o2.p(aVar, dasDetailDimens.m170getActionDividerHorizontalPaddingD9Ej5fM(), 0.0f, 2, (Object) null), dasDetailDimens.m171getActionDividerWidthD9Ej5fM()), dasDetailDimens.m169getActionDividerHeightD9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), 0.0f, 0.0f, composerD, 6, 12);
                composerD = composerD;
                DasDetailActionButton(e3.c(f3Var, aVar, 1.0f, false, 2, (Object) null), actionButtons.getCancelIcon(), cancelLabel, function0, composerD, (i2 << 6) & 7168, 0);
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
            d3VarF.a(new Function2() { // from class: zw.p
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailActionButtonsRow$lambda$1(actionButtons, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailActionButtonsRow$lambda$0$0$0(Function1 function1, DasDetailItem.ActionButtons actionButtons) {
        function1.invoke(actionButtons.getMapDeeplink());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailActionButtonsRow$lambda$1(DasDetailItem.ActionButtons actionButtons, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        DasDetailActionButtonsRow(actionButtons, function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailContentComposable(Modifier modifier, DasDetailUiState.Content content, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        DasDetailUiState.Content content2;
        Modifier modifier3;
        Composer composerD = composer.D(-967274717);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            content2 = content;
            i3 |= composerD.R(content2) ? 32 : 16;
        } else {
            content2 = content;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(-967274717, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailContentComposable (DasDetailScreen.kt:96)");
            }
            Modifier modifierI = androidx.compose.foundation.k2.i(modifier3, androidx.compose.foundation.k2.d(0, composerD, 0, 1), false, (c0.w0) null, false, 14, (Object) null);
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            Modifier modifierR = o2.r(modifierI, dasDetailDimens.m183getScreenGutterD9Ej5fM(), dasDetailDimens.m173getContentTopPaddingD9Ej5fM(), dasDetailDimens.m183getScreenGutterD9Ej5fM(), 0.0f, 8, (Object) null);
            u2.d0 d0VarA = b0.a(i.a.r(dasDetailDimens.m184getSectionGapD9Ej5fM()), y1.e.a.k(), composerD, 6);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composerD.v(-431490802);
            Iterator<T> it = content2.getItems().iterator();
            while (it.hasNext()) {
                DasDetailItemRow((DasDetailItem) it.next(), function0, function1, composerD, (i3 >> 3) & 1008);
                DasDetailDivider(composerD, 0);
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final DasDetailUiState.Content content3 = content2;
            final Modifier modifier4 = modifier3;
            d3VarF.a(new Function2() { // from class: zw.f
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailContentComposable$lambda$1(modifier4, content3, function0, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailContentComposable$lambda$1(Modifier modifier, DasDetailUiState.Content content, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        DasDetailContentComposable(modifier, content, function0, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DasDetailDivider(Composer composer, final int i) {
        Composer composerD = composer.D(-673653389);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-673653389, i, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailDivider (DasDetailScreen.kt:130)");
            }
            w0.b((Modifier) null, MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), DasDetailDimens.INSTANCE.m174getDividerThicknessD9Ej5fM(), 0.0f, composerD, 384, 9);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.u
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailDivider$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailDivider$lambda$0(int i, Composer composer, int i2) {
        DasDetailDivider(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailGuestColumn(final DasDetailItem.PartyList.PartyGuest partyGuest, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(366423158);
        if ((i & 6) == 0) {
            i2 = (composerD.R(partyGuest) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(366423158, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailGuestColumn (DasDetailScreen.kt:311)");
            }
            Modifier.a aVar = Modifier.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            Modifier modifierY = g3.y(aVar, dasDetailDimens.m179getPartyGuestAvatarSizeD9Ej5fM(), 0.0f, 2, (Object) null);
            u2.d0 d0VarA = b0.a(i.a.k(), y1.e.a.g(), composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierY);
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
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            MAAssetType avatar = partyGuest.getAvatar();
            if (avatar instanceof MAAssetType.MAImageAsset) {
                composerD.v(-228180114);
                MAAssetComposableKt.MAAssetComposable(c2.e.a(g3.r(aVar, dasDetailDimens.m179getPartyGuestAvatarSizeD9Ej5fM()), n0.h.g()), avatar, partyGuest.getDisplayedName(), h.a.a(), composerD, 3072, 0);
            } else {
                composerD.v(-240365470);
            }
            composerD.t();
            y5.l(sanitizeGuestNameForDisplay(partyGuest.getDisplayedName()), o2.r(aVar, 0.0f, dasDetailDimens.m181getPartyGuestNameGapD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getGuestName(), composerD, 48, 1572864, 65020);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.a
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailGuestColumn$lambda$1(partyGuest, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailGuestColumn$lambda$1(DasDetailItem.PartyList.PartyGuest partyGuest, int i, Composer composer, int i2) {
        DasDetailGuestColumn(partyGuest, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailHeaderRow(final DasDetailItem.Header header, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(2052274394);
        if ((i & 6) == 0) {
            i2 = (composerD.R(header) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(2052274394, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailHeaderRow (DasDetailScreen.kt:201)");
            }
            i iVar = i.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            i.f fVarR = iVar.r(dasDetailDimens.m176getHeaderRowGapD9Ej5fM());
            Modifier.a aVar = Modifier.a;
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarB = b3.b(fVarR, aVar2.l(), composerD, 6);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f3 f3Var = f3.a;
            MAAssetType thumbnail = header.getThumbnail();
            if (thumbnail == null) {
                composerD.v(-518280712);
            } else {
                composerD.v(-518280711);
                MAAssetComposableKt.MAAssetComposable(c2.e.a(g3.r(aVar, dasDetailDimens.m185getThumbnailSizeD9Ej5fM()), n0.h.g()), thumbnail, header.getAttractionName().getAccessibilityText(), h.a.a(), composerD, 3072, 0);
            }
            composerD.t();
            u2.d0 d0VarA = b0.a(iVar.k(), aVar2.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, aVar);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (StringsKt.isBlank(header.getExperienceTypeTitle().getText())) {
                composerD.v(-1929323582);
            } else {
                composerD.v(-1920796815);
                y5.l(header.getExperienceTypeTitle().getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getExperienceType(), composerD, 0, 1572864, 65534);
                composerD = composerD;
            }
            composerD.t();
            String text = header.getAttractionName().getText();
            DasDetailTextStyles dasDetailTextStyles = DasDetailTextStyles.INSTANCE;
            Composer composer3 = composerD;
            y5.l(text, (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getAttractionName(), composer3, 0, 1572864, 65534);
            Composer composer4 = composer3;
            String parkName = header.getParkName();
            if (parkName == null) {
                composer4.v(-1920451104);
            } else {
                composer4.v(-1920451103);
                y5.l(parkName, o2.r(aVar, 0.0f, dasDetailDimens.m178getParkNameTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getParkName(), composer4, 48, 1572864, 65532);
                composer4 = composer4;
            }
            composer4.t();
            TextWithAccessibility landArea = header.getLandArea();
            if (landArea == null) {
                composer4.v(-1920168229);
                composer4.t();
                composer2 = composer4;
            } else {
                composer4.v(-1920168228);
                composer2 = composer4;
                y5.l(landArea.getText(), o2.r(aVar, 0.0f, dasDetailDimens.m178getParkNameTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getParkName(), composer2, 48, 1572864, 65532);
                composer2.t();
            }
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.t
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailHeaderRow$lambda$1(header, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailHeaderRow$lambda$1(DasDetailItem.Header header, int i, Composer composer, int i2) {
        DasDetailHeaderRow(header, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailItemRow(final DasDetailItem dasDetailItem, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-1476668350);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(dasDetailItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-1476668350, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailItemRow (DasDetailScreen.kt:117)");
            }
            if (dasDetailItem instanceof DasDetailItem.Header) {
                composerD.v(-1739072038);
                DasDetailHeaderRow((DasDetailItem.Header) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            } else if (dasDetailItem instanceof DasDetailItem.LabelValue) {
                composerD.v(-1739069986);
                DasDetailLabelValueRow((DasDetailItem.LabelValue) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            } else if (dasDetailItem instanceof DasDetailItem.TicketRedemptionInfo) {
                composerD.v(-1739067480);
                DasDetailTicketRedemptionInfoRow((DasDetailItem.TicketRedemptionInfo) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            } else if (dasDetailItem instanceof DasDetailItem.ActionButtons) {
                composerD.v(-1739064859);
                DasDetailActionButtonsRow((DasDetailItem.ActionButtons) dasDetailItem, function0, function1, composerD, i2 & 1022);
                composerD.t();
            } else if (dasDetailItem instanceof DasDetailItem.PartyList) {
                composerD.v(-1739061507);
                DasDetailPartyListRow((DasDetailItem.PartyList) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            } else if (dasDetailItem instanceof DasDetailItem.Summary) {
                composerD.v(-1739059461);
                DasDetailSummaryRow((DasDetailItem.Summary) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            } else {
                if (!(dasDetailItem instanceof DasDetailItem.AccessibilityDropdown)) {
                    composerD.v(-1739073067);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1739057015);
                DasDetailAccessibilityDropdownRow((DasDetailItem.AccessibilityDropdown) dasDetailItem, composerD, i2 & 14);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.r
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailItemRow$lambda$0(dasDetailItem, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailItemRow$lambda$0(DasDetailItem dasDetailItem, Function0 function0, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DasDetailItemRow(dasDetailItem, function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailLabelValueRow(final DasDetailItem.LabelValue labelValue, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composer2;
        z2 facetValue;
        Composer composerD = composer.D(-1181544774);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(labelValue) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(-1181544774, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailLabelValueRow (DasDetailScreen.kt:265)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: zw.j
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailLabelValueRow$lambda$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(modifierH, true, (Function1) objO);
            u2.d0 d0VarA = b0.a(i.a.r(labelValue.getFlush() ? u3.h.h(0) : DasDetailDimens.INSTANCE.m177getLabelValueGapD9Ej5fM()), y1.e.a.g(), composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierE);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composer2 = composerD;
            String label = labelValue.getLabel();
            r3.j.a aVar2 = r3.j.b;
            r3.j jVarH = r3.j.h(aVar2.a());
            DasDetailTextStyles dasDetailTextStyles = DasDetailTextStyles.INSTANCE;
            y5.l(label, (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, jVarH, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getFacetLabel(), composer2, 0, 1572864, 65022);
            String value = labelValue.getValue();
            r3.j jVarH2 = r3.j.h(aVar2.a());
            int i3 = WhenMappings.$EnumSwitchMapping$0[labelValue.getValueStyle().ordinal()];
            if (i3 == 1) {
                facetValue = dasDetailTextStyles.getFacetValue();
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                facetValue = dasDetailTextStyles.getFacetValueCompact();
            }
            y5.l(value, (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, jVarH2, 0L, 0, false, 0, 0, (Function1) null, facetValue, composer2, 0, 0, 65022);
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.k
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailLabelValueRow$lambda$2(labelValue, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailLabelValueRow$lambda$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailLabelValueRow$lambda$2(DasDetailItem.LabelValue labelValue, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DasDetailLabelValueRow(labelValue, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailPartyListRow(final DasDetailItem.PartyList partyList, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1116308752);
        if ((i & 6) == 0) {
            i2 = i | (composerD.R(partyList) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(1116308752, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailPartyListRow (DasDetailScreen.kt:290)");
            }
            Modifier.a aVar = Modifier.a;
            i iVar = i.a;
            i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            y5.l(partyList.getSectionTitle().getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getSectionTitle(), composerD, 0, 1572864, 65534);
            composerD = composerD;
            Modifier modifierC = androidx.compose.foundation.k2.c(g3.h(aVar, 0.0f, 1, (Object) null), androidx.compose.foundation.k2.d(0, composerD, 0, 1), false, (c0.w0) null, false, 14, (Object) null);
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            Modifier modifierR = o2.r(modifierC, 0.0f, dasDetailDimens.m182getPartyGuestRowTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
            u2.d0 d0VarB = b3.b(iVar.r(dasDetailDimens.m180getPartyGuestGapD9Ej5fM()), aVar2.l(), composerD, 6);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierR);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            composerD.v(-1581553790);
            Iterator<T> it = partyList.getGuests().iterator();
            while (it.hasNext()) {
                DasDetailGuestColumn((DasDetailItem.PartyList.PartyGuest) it.next(), composerD, 0);
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.e
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailPartyListRow$lambda$1(partyList, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailPartyListRow$lambda$1(DasDetailItem.PartyList partyList, int i, Composer composer, int i2) {
        DasDetailPartyListRow(partyList, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void DasDetailScreen(final DasDetailUiState dasDetailUiState, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(dasDetailUiState, "uiState");
        Intrinsics.checkNotNullParameter(function0, "onCancel");
        Intrinsics.checkNotNullParameter(function1, "onMap");
        Composer composerD = composer.D(-548877494);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(dasDetailUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(-548877494, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreen (DasDetailScreen.kt:65)");
                }
                if (Intrinsics.areEqual(dasDetailUiState, DasDetailUiState.Loading.INSTANCE)) {
                    composerD.v(-668721823);
                    MALoaderComposableKt.MALoaderComposable(g3.f(modifier4, 0.0f, 1, (Object) null), new MALoaderConfig((MAAssetType) null, (TextWithAccessibility) null, (MALoaderTextStyleConfiguration) null, (MALoaderElapsedTimeConfig) null, 0.0f, 31, (DefaultConstructorMarker) null), composerD, MALoaderConfig.$stable << 3, 0);
                    composerD.t();
                } else if (dasDetailUiState instanceof DasDetailUiState.Content) {
                    composerD.v(-668529313);
                    DasDetailContentComposable(g3.f(modifier4, 0.0f, 1, (Object) null), (DasDetailUiState.Content) dasDetailUiState, function0, function1, composerD, (i3 << 3) & 8176, 0);
                    composerD.t();
                } else {
                    if (dasDetailUiState instanceof DasDetailUiState.Error) {
                        composerD.v(809711152);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-668276787);
                    p.b(g3.f(modifier4, 0.0f, 1, (Object) null), composerD, 0);
                    composerD.t();
                }
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zw.q
                    public final Object invoke(Object obj, Object obj2) {
                        return DasDetailScreenKt.DasDetailScreen$lambda$0(dasDetailUiState, function0, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (d.P()) {
                d.Y(-548877494, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreen (DasDetailScreen.kt:65)");
            }
            if (Intrinsics.areEqual(dasDetailUiState, DasDetailUiState.Loading.INSTANCE)) {
                composerD.v(-668721823);
                MALoaderComposableKt.MALoaderComposable(g3.f(modifier4, 0.0f, 1, (Object) null), new MALoaderConfig((MAAssetType) null, (TextWithAccessibility) null, (MALoaderTextStyleConfiguration) null, (MALoaderElapsedTimeConfig) null, 0.0f, 31, (DefaultConstructorMarker) null), composerD, MALoaderConfig.$stable << 3, 0);
                composerD.t();
            } else if (dasDetailUiState instanceof DasDetailUiState.Content) {
                composerD.v(-668529313);
                DasDetailContentComposable(g3.f(modifier4, 0.0f, 1, (Object) null), (DasDetailUiState.Content) dasDetailUiState, function0, function1, composerD, (i3 << 3) & 8176, 0);
                composerD.t();
            } else {
                if (dasDetailUiState instanceof DasDetailUiState.Error) {
                    composerD.v(809711152);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-668276787);
                p.b(g3.f(modifier4, 0.0f, 1, (Object) null), composerD, 0);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.q
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreen$lambda$0(dasDetailUiState, function0, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreen$lambda$0(DasDetailUiState dasDetailUiState, Function0 function0, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DasDetailScreen(dasDetailUiState, function0, function1, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DasDetailScreenPreview(final DasDetailUiState dasDetailUiState, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-543424096);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(dasDetailUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(-543424096, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenPreview (DasDetailScreen.kt:402)");
            }
            MAHyperionThemeKt.MAHyperionTheme((b1.d0) null, (MAHyperionTypography) null, (w3) null, v.e(248703125, true, new Function2() { // from class: zw.g
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreenPreview$lambda$0(dasDetailUiState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, 3072, 7);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.h
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreenPreview$lambda$1(dasDetailUiState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$0(DasDetailUiState dasDetailUiState, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(248703125, i, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenPreview.<anonymous> (DasDetailScreen.kt:404)");
            }
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: zw.l
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: zw.n
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailScreenPreview$lambda$0$1$0((String) obj);
                    }
                };
                composer.I(objO2);
            }
            DasDetailScreen(dasDetailUiState, function0, (Function1) objO2, null, composer, 432, 8);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$1(DasDetailUiState dasDetailUiState, int i, Composer composer, int i2) {
        DasDetailScreenPreview(dasDetailUiState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailSummaryRow(final DasDetailItem.Summary summary, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-660774320);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(summary) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(-660774320, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailSummaryRow (DasDetailScreen.kt:344)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = b0.a(i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, aVar);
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
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composer2 = composerD;
            y5.l(summary.getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getSummaryText(), composer2, 0, 1572864, 65534);
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.i
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailSummaryRow$lambda$1(summary, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailSummaryRow$lambda$1(DasDetailItem.Summary summary, int i, Composer composer, int i2) {
        DasDetailSummaryRow(summary, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailTicketRedemptionInfoRow(final DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(2038512490);
        if ((i & 6) == 0) {
            i2 = (composerD.R(ticketRedemptionInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(2038512490, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailTicketRedemptionInfoRow (DasDetailScreen.kt:246)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            i iVar = i.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            u2.d0 d0VarB = b3.b(iVar.r(dasDetailDimens.m186getTicketRedemptionIconGapD9Ej5fM()), y1.e.a.l(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierH);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            MAAssetComposableKt.MAAssetComposable(g3.r(aVar, dasDetailDimens.m187getTicketRedemptionIconSizeD9Ej5fM()), ticketRedemptionInfo.getIcon(), (String) null, (h) null, composerD, 390, 8);
            y5.l(ticketRedemptionInfo.getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getTicketRedemptionInfo(), composerD, 0, 1572864, 65534);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zw.s
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailTicketRedemptionInfoRow$lambda$1(ticketRedemptionInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailTicketRedemptionInfoRow$lambda$1(DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo, int i, Composer composer, int i2) {
        DasDetailTicketRedemptionInfoRow(ticketRedemptionInfo, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final String sanitizeGuestNameForDisplay(String str) {
        return new Regex("\\s").replace(str, "\n");
    }
}
