package com.disney.wdpro.ma.das.ui.detail.compose;

import a0.e;
import a0.e0;
import a0.l;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import c1.h1;
import c1.oa;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenKt;
import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import g3.g0;
import g3.j;
import g3.u;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import n1.b2;
import n1.b3;
import n1.h;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aC\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020 H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020#H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020&H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010*\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020)H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102\u001a\u0017\u00104\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u000203H\u0003¢\u0006\u0004\b4\u00105\u001a\u0017\u00107\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u000206H\u0003¢\u0006\u0004\b7\u00108\u001a\u0019\u00109\u001a\u00020\u00032\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b9\u0010:¨\u0006?²\u0006\u000e\u0010<\u001a\u00020;8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "uiState", "Lkotlin/Function0;", "", "onCancel", "Lkotlin/Function1;", "", "onMap", "Landroidx/compose/ui/e;", "modifier", "DasDetailScreen", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;", "state", "DasDetailContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "item", "DasDetailItemRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "DasDetailDivider", "(Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;", "DasDetailActionButtonsRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$ActionButtons;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "label", "onClick", "DasDetailActionButton", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;", "DasDetailHeaderRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Header;Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;", "DasDetailTicketRedemptionInfoRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$TicketRedemptionInfo;Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "DasDetailLabelValueRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;", "DasDetailPartyListRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList;Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;", "guest", "DasDetailGuestColumn", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$PartyList$PartyGuest;Ln1/m;I)V", "displayedText", "sanitizeGuestNameForDisplay", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;", "DasDetailSummaryRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$Summary;Ln1/m;I)V", "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;", "DasDetailAccessibilityDropdownRow", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$AccessibilityDropdown;Ln1/m;I)V", "DasDetailScreenPreview", "(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;Ln1/m;I)V", "", "expanded", "", "chevronRotation", "ma-das-ui_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailScreen.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,412:1\n87#2:413\n85#2,8:414\n94#2:454\n87#2,6:498\n94#2:534\n87#2:573\n83#2,10:574\n94#2:614\n87#2,6:663\n94#2:699\n87#2:700\n83#2,10:701\n94#2:783\n87#2:784\n84#2,9:785\n94#2:824\n87#2:825\n83#2,10:826\n94#2:866\n87#2:885\n84#2,9:886\n94#2:969\n80#3,6:422\n87#3,3:437\n90#3,2:446\n94#3:453\n80#3,6:461\n87#3,3:476\n90#3,2:485\n94#3:496\n80#3,6:504\n87#3,3:519\n90#3,2:528\n94#3:533\n80#3,6:546\n87#3,3:561\n90#3,2:570\n80#3,6:584\n87#3,3:599\n90#3,2:608\n94#3:613\n94#3:617\n80#3,6:625\n87#3,3:640\n90#3,2:649\n94#3:654\n80#3,6:669\n87#3,3:684\n90#3,2:693\n94#3:698\n80#3,6:711\n87#3,3:726\n90#3,2:735\n80#3,6:747\n87#3,3:762\n90#3,2:771\n94#3:778\n94#3:782\n80#3,6:794\n87#3,3:809\n90#3,2:818\n94#3:823\n80#3,6:836\n87#3,3:851\n90#3,2:860\n94#3:865\n80#3,6:895\n87#3,3:910\n90#3,2:919\n80#3,6:933\n87#3,3:948\n90#3,2:957\n94#3:962\n94#3:968\n391#4,9:428\n400#4:448\n401#4,2:451\n391#4,9:467\n400#4:487\n401#4,2:494\n391#4,9:510\n400#4,3:530\n391#4,9:552\n400#4:572\n391#4,9:590\n400#4,3:610\n401#4,2:615\n391#4,9:631\n400#4,3:651\n391#4,9:675\n400#4,3:695\n391#4,9:717\n400#4:737\n391#4,9:753\n400#4:773\n401#4,2:776\n401#4,2:780\n391#4,9:800\n400#4,3:820\n391#4,9:842\n400#4,3:862\n391#4,9:901\n400#4:921\n391#4,9:939\n400#4,3:959\n401#4,2:966\n4360#5,6:440\n4360#5,6:479\n4360#5,6:522\n4360#5,6:564\n4360#5,6:602\n4360#5,6:643\n4360#5,6:687\n4360#5,6:729\n4360#5,6:765\n4360#5,6:812\n4360#5,6:854\n4360#5,6:913\n4360#5,6:951\n1869#6,2:449\n1869#6,2:774\n1869#6,2:964\n99#7,6:455\n106#7:497\n99#7:535\n95#7,10:536\n106#7:618\n99#7,6:619\n106#7:655\n99#7:738\n97#7,8:739\n106#7:779\n99#7:922\n95#7,10:923\n106#7:963\n1282#8,6:488\n1282#8,6:656\n1282#8,6:867\n1282#8,6:873\n1282#8,6:879\n1282#8,6:974\n1282#8,6:980\n113#9:662\n85#10:970\n117#10,2:971\n85#10:973\n*S KotlinDebug\n*F\n+ 1 DasDetailScreen.kt\ncom/disney/wdpro/ma/das/ui/detail/compose/DasDetailScreenKt\n*L\n98#1:413\n98#1:414,8\n98#1:454\n183#1:498,6\n183#1:534\n214#1:573\n214#1:574,10\n214#1:614\n267#1:663,6\n267#1:699\n292#1:700\n292#1:701,10\n292#1:783\n313#1:784\n313#1:785,9\n313#1:824\n346#1:825\n346#1:826,10\n346#1:866\n365#1:885\n365#1:886,9\n365#1:969\n98#1:422,6\n98#1:437,3\n98#1:446,2\n98#1:453\n144#1:461,6\n144#1:476,3\n144#1:485,2\n144#1:496\n183#1:504,6\n183#1:519,3\n183#1:528,2\n183#1:533\n203#1:546,6\n203#1:561,3\n203#1:570,2\n214#1:584,6\n214#1:599,3\n214#1:608,2\n214#1:613\n203#1:617\n248#1:625,6\n248#1:640,3\n248#1:649,2\n248#1:654\n267#1:669,6\n267#1:684,3\n267#1:693,2\n267#1:698\n292#1:711,6\n292#1:726,3\n292#1:735,2\n297#1:747,6\n297#1:762,3\n297#1:771,2\n297#1:778\n292#1:782\n313#1:794,6\n313#1:809,3\n313#1:818,2\n313#1:823\n346#1:836,6\n346#1:851,3\n346#1:860,2\n346#1:865\n365#1:895,6\n365#1:910,3\n365#1:919,2\n374#1:933,6\n374#1:948,3\n374#1:957,2\n374#1:962\n365#1:968\n98#1:428,9\n98#1:448\n98#1:451,2\n144#1:467,9\n144#1:487\n144#1:494,2\n183#1:510,9\n183#1:530,3\n203#1:552,9\n203#1:572\n214#1:590,9\n214#1:610,3\n203#1:615,2\n248#1:631,9\n248#1:651,3\n267#1:675,9\n267#1:695,3\n292#1:717,9\n292#1:737\n297#1:753,9\n297#1:773\n297#1:776,2\n292#1:780,2\n313#1:800,9\n313#1:820,3\n346#1:842,9\n346#1:862,3\n365#1:901,9\n365#1:921\n374#1:939,9\n374#1:959,3\n365#1:966,2\n98#1:440,6\n144#1:479,6\n183#1:522,6\n203#1:564,6\n214#1:602,6\n248#1:643,6\n267#1:687,6\n292#1:729,6\n297#1:765,6\n313#1:812,6\n346#1:854,6\n365#1:913,6\n374#1:951,6\n110#1:449,2\n304#1:774,2\n388#1:964,2\n144#1:455,6\n144#1:497\n203#1:535\n203#1:536,10\n203#1:618\n248#1:619,6\n248#1:655\n297#1:738\n297#1:739,8\n297#1:779\n374#1:922\n374#1:923,10\n374#1:963\n153#1:488,6\n270#1:656,6\n358#1:867,6\n368#1:873,6\n370#1:879,6\n407#1:974,6\n408#1:980,6\n272#1:662\n358#1:970\n358#1:971,2\n359#1:973\n*E\n"})
public final class DasDetailScreenKt {

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailAccessibilityDropdownRow(final DasDetailItem.AccessibilityDropdown accessibilityDropdown, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-724005712);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(accessibilityDropdown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-724005712, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailAccessibilityDropdownRow (DasDetailScreen.kt:354)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            v4 v4VarE = e.e(DasDetailAccessibilityDropdownRow$lambda$1(b2Var) ? 180.0f : 0.0f, l.l(250, 0, (e0) null, 6, (Object) null), 0.0f, "das_detail_accessibility_chevron_rotation", (Function1) null, mVarA, 3120, 20);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, 1, (Object) null);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: zy.b
                    public final Object invoke() {
                        return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$4$0(b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarJ = z.j(eVarH, false, (String) null, (j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
            boolean zP = mVarA.P(accessibilityDropdown);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: zy.c
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$5$0(accessibilityDropdown, b2Var, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarF = u.f(eVarJ, false, (Function1) objN3, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar3.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarF);
            g.a aVar4 = g.k0;
            Function0 function0A = aVar4.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            d0 d0VarB = c3.b(jVar.j(), aVar3.i(), mVarA, 48);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA, aVar2);
            Function0 function0A2 = aVar4.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar4.f());
            oa.l(accessibilityDropdown.getTitle(), f3.d(g3.a, aVar2, 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getAccordionTitle(), mVarA, 0, 1572864, 65532);
            mVarA = mVarA;
            MAAssetComposableKt.MAAssetComposable(f2.k.a(i3.r(aVar2, DasDetailDimens.INSTANCE.m127getAccordionChevronSizeD9Ej5fM()), DasDetailAccessibilityDropdownRow$lambda$3(v4VarE)), DasDefaultPeptasiaAssetTypes.INSTANCE.getNorgiClosed(), null, null, mVarA, 0, 12);
            mVarA.i();
            if (DasDetailAccessibilityDropdownRow$lambda$1(b2Var)) {
                mVarA.s(1642639298);
                Iterator<T> it = accessibilityDropdown.getDescriptions().iterator();
                while (it.hasNext()) {
                    m mVar2 = mVarA;
                    oa.l((String) it.next(), p2.r(androidx.compose.ui.e.a, 0.0f, DasDetailDimens.INSTANCE.m128getAccordionDescriptionGapD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getAccordionDescription(), mVar2, 48, 1572864, 65532);
                    mVarA = mVar2;
                }
            } else {
                mVarA.s(1627959496);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.d
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailAccessibilityDropdownRow$lambda$7(accessibilityDropdown, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean DasDetailAccessibilityDropdownRow$lambda$1(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void DasDetailAccessibilityDropdownRow$lambda$2(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final float DasDetailAccessibilityDropdownRow$lambda$3(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$4$0(b2 b2Var) {
        DasDetailAccessibilityDropdownRow$lambda$2(b2Var, !DasDetailAccessibilityDropdownRow$lambda$1(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$5$0(DasDetailItem.AccessibilityDropdown accessibilityDropdown, b2 b2Var, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v0(g0Var, DasDetailAccessibilityDropdownRow$lambda$1(b2Var) ? accessibilityDropdown.getExpandedAccessibility() : accessibilityDropdown.getCollapsedAccessibility());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailAccessibilityDropdownRow$lambda$7(DasDetailItem.AccessibilityDropdown accessibilityDropdown, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailAccessibilityDropdownRow(accessibilityDropdown, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailActionButton(androidx.compose.ui.e eVar, final MAAssetType mAAssetType, final TextWithAccessibility textWithAccessibility, final Function0<Unit> function0, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function1;
        final androidx.compose.ui.e eVar3;
        m mVarA = mVar.A(1069908632);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(textWithAccessibility) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(1069908632, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailActionButton (DasDetailScreen.kt:181)");
            }
            androidx.compose.ui.e eVarJ = z.j(eVar4, false, textWithAccessibility.getAccessibilityText(), j.j(j.b.a()), (f0.m) null, function1, 9, (Object) null);
            eVar3 = eVar4;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            androidx.compose.ui.e eVarP = p2.p(eVarJ, dasDetailDimens.m130getActionColumnHorizontalPaddingD9Ej5fM(), 0.0f, 2, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.r(dasDetailDimens.m129getActionColumnGapD9Ej5fM()), b2.e.a.g(), mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarP);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(androidx.compose.ui.e.a, dasDetailDimens.m134getActionIconSizeD9Ej5fM()), mAAssetType, null, null, mVarA, (i3 & 112) | 6, 12);
            oa.l(textWithAccessibility.getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getActionLabel(), mVarA, 0, 1572864, 65534);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.m
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailActionButton$lambda$1(eVar3, mAAssetType, textWithAccessibility, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailActionButton$lambda$1(androidx.compose.ui.e eVar, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, Function0 function0, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        DasDetailActionButton(eVar, mAAssetType, textWithAccessibility, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailActionButtonsRow(final DasDetailItem.ActionButtons actionButtons, final Function0<Unit> function0, final Function1<? super String, Unit> function1, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-1205865993);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(actionButtons) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1205865993, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailActionButtonsRow (DasDetailScreen.kt:142)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.e(), b2.e.a.i(), mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarH);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarD = f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null);
            MAAssetType mapIcon = actionButtons.getMapIcon();
            TextWithAccessibility mapLabel = actionButtons.getMapLabel();
            boolean zP = ((i2 & 896) == 256) | mVarA.P(actionButtons);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: zy.o
                    public final Object invoke() {
                        return DasDetailScreenKt.DasDetailActionButtonsRow$lambda$0$0$0(function1, actionButtons);
                    }
                };
                mVarA.G(objN);
            }
            DasDetailActionButton(eVarD, mapIcon, mapLabel, (Function0) objN, mVarA, 0, 0);
            TextWithAccessibility cancelLabel = actionButtons.getCancelLabel();
            if (cancelLabel == null) {
                mVarA.s(878043008);
            } else {
                mVarA.s(878043009);
                DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
                h1.b(i3.i(i3.w(p2.p(aVar, dasDetailDimens.m132getActionDividerHorizontalPaddingD9Ej5fM(), 0.0f, 2, (Object) null), dasDetailDimens.m133getActionDividerWidthD9Ej5fM()), dasDetailDimens.m131getActionDividerHeightD9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300(), 0.0f, 0.0f, mVarA, 6, 12);
                mVarA = mVarA;
                DasDetailActionButton(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), actionButtons.getCancelIcon(), cancelLabel, function0, mVarA, (i2 << 6) & 7168, 0);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.p
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailActionButtonsRow$lambda$1(actionButtons, function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailActionButtonsRow$lambda$1(DasDetailItem.ActionButtons actionButtons, Function0 function0, Function1 function1, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailActionButtonsRow(actionButtons, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailContentComposable(androidx.compose.ui.e eVar, DasDetailUiState.Content content, final Function0<Unit> function0, final Function1<? super String, Unit> function1, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        DasDetailUiState.Content content2;
        androidx.compose.ui.e eVar3;
        m mVarA = mVar.A(-967274717);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            content2 = content;
            i3 |= mVarA.P(content2) ? 32 : 16;
        } else {
            content2 = content;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-967274717, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailContentComposable (DasDetailScreen.kt:96)");
            }
            androidx.compose.ui.e eVarI = l2.i(eVar3, l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            androidx.compose.ui.e eVarR = p2.r(eVarI, dasDetailDimens.m145getScreenGutterD9Ej5fM(), dasDetailDimens.m135getContentTopPaddingD9Ej5fM(), dasDetailDimens.m145getScreenGutterD9Ej5fM(), 0.0f, 8, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.r(dasDetailDimens.m146getSectionGapD9Ej5fM()), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarR);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(-431490802);
            Iterator<T> it = content2.getItems().iterator();
            while (it.hasNext()) {
                DasDetailItemRow((DasDetailItem) it.next(), function0, function1, mVarA, (i3 >> 3) & 1008);
                DasDetailDivider(mVarA, 0);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final DasDetailUiState.Content content3 = content2;
            final androidx.compose.ui.e eVar4 = eVar3;
            w3VarC.a(new Function2() { // from class: zy.f
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailContentComposable$lambda$1(eVar4, content3, function0, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailContentComposable$lambda$1(androidx.compose.ui.e eVar, DasDetailUiState.Content content, Function0 function0, Function1 function1, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        DasDetailContentComposable(eVar, content, function0, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DasDetailDivider(m mVar, final int i) {
        m mVarA = mVar.A(-673653389);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-673653389, i, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailDivider (DasDetailScreen.kt:130)");
            }
            h1.b((androidx.compose.ui.e) null, MAHyperionColors.INSTANCE.getCoolGrey().getColor300(), DasDetailDimens.INSTANCE.m136getDividerThicknessD9Ej5fM(), 0.0f, mVarA, 384, 9);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.u
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailDivider$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailDivider$lambda$0(int i, m mVar, int i2) {
        DasDetailDivider(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailGuestColumn(final DasDetailItem.PartyList.PartyGuest partyGuest, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(366423158);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(partyGuest) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(366423158, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailGuestColumn (DasDetailScreen.kt:311)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            androidx.compose.ui.e eVarY = i3.y(aVar, dasDetailDimens.m141getPartyGuestAvatarSizeD9Ej5fM(), 0.0f, 2, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA, 48);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarY);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            MAAssetType avatar = partyGuest.getAvatar();
            if (avatar instanceof MAAssetType.MAImageAsset) {
                mVarA.s(-228180114);
                MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(aVar, dasDetailDimens.m141getPartyGuestAvatarSizeD9Ej5fM()), o0.h.g()), avatar, partyGuest.getDisplayedName(), x2.h.a.a(), mVarA, 3072, 0);
            } else {
                mVarA.s(-240365470);
            }
            mVarA.q();
            oa.l(sanitizeGuestNameForDisplay(partyGuest.getDisplayedName()), p2.r(aVar, 0.0f, dasDetailDimens.m143getPartyGuestNameGapD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getGuestName(), mVarA, 48, 1572864, 65020);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.a
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailGuestColumn$lambda$1(partyGuest, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailGuestColumn$lambda$1(DasDetailItem.PartyList.PartyGuest partyGuest, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailGuestColumn(partyGuest, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailHeaderRow(final DasDetailItem.Header header, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVar2;
        m mVarA = mVar.A(2052274394);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(header) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(2052274394, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailHeaderRow (DasDetailScreen.kt:201)");
            }
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(dasDetailDimens.m138getHeaderRowGapD9Ej5fM());
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(fVarR, aVar2.l(), mVarA, 6);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, aVar);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            MAAssetType thumbnail = header.getThumbnail();
            if (thumbnail == null) {
                mVarA.s(-518280712);
            } else {
                mVarA.s(-518280711);
                MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(aVar, dasDetailDimens.m147getThumbnailSizeD9Ej5fM()), o0.h.g()), thumbnail, header.getAttractionName().getAccessibilityText(), x2.h.a.a(), mVarA, 3072, 0);
            }
            mVarA.q();
            d0 d0VarA = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA, aVar);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (StringsKt.isBlank(header.getExperienceTypeTitle().getText())) {
                mVarA.s(-1929323582);
            } else {
                mVarA.s(-1920796815);
                oa.l(header.getExperienceTypeTitle().getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getExperienceType(), mVarA, 0, 1572864, 65534);
                mVarA = mVarA;
            }
            mVarA.q();
            String text = header.getAttractionName().getText();
            DasDetailTextStyles dasDetailTextStyles = DasDetailTextStyles.INSTANCE;
            m mVar3 = mVarA;
            oa.l(text, (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getAttractionName(), mVar3, 0, 1572864, 65534);
            m mVar4 = mVar3;
            String parkName = header.getParkName();
            if (parkName == null) {
                mVar4.s(-1920451104);
            } else {
                mVar4.s(-1920451103);
                oa.l(parkName, p2.r(aVar, 0.0f, dasDetailDimens.m140getParkNameTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getParkName(), mVar4, 48, 1572864, 65532);
                mVar4 = mVar4;
            }
            mVar4.q();
            TextWithAccessibility landArea = header.getLandArea();
            if (landArea == null) {
                mVar4.s(-1920168229);
                mVar4.q();
                mVar2 = mVar4;
            } else {
                mVar4.s(-1920168228);
                mVar2 = mVar4;
                oa.l(landArea.getText(), p2.r(aVar, 0.0f, dasDetailDimens.m140getParkNameTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getParkName(), mVar2, 48, 1572864, 65532);
                mVar2.q();
            }
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.t
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailHeaderRow$lambda$1(header, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailHeaderRow$lambda$1(DasDetailItem.Header header, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailHeaderRow(header, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailItemRow(final DasDetailItem dasDetailItem, final Function0<Unit> function0, final Function1<? super String, Unit> function1, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-1476668350);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(dasDetailItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1476668350, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailItemRow (DasDetailScreen.kt:117)");
            }
            if (dasDetailItem instanceof DasDetailItem.Header) {
                mVarA.s(-1739072038);
                DasDetailHeaderRow((DasDetailItem.Header) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            } else if (dasDetailItem instanceof DasDetailItem.LabelValue) {
                mVarA.s(-1739069986);
                DasDetailLabelValueRow((DasDetailItem.LabelValue) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            } else if (dasDetailItem instanceof DasDetailItem.TicketRedemptionInfo) {
                mVarA.s(-1739067480);
                DasDetailTicketRedemptionInfoRow((DasDetailItem.TicketRedemptionInfo) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            } else if (dasDetailItem instanceof DasDetailItem.ActionButtons) {
                mVarA.s(-1739064859);
                DasDetailActionButtonsRow((DasDetailItem.ActionButtons) dasDetailItem, function0, function1, mVarA, i2 & 1022);
                mVarA.q();
            } else if (dasDetailItem instanceof DasDetailItem.PartyList) {
                mVarA.s(-1739061507);
                DasDetailPartyListRow((DasDetailItem.PartyList) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            } else if (dasDetailItem instanceof DasDetailItem.Summary) {
                mVarA.s(-1739059461);
                DasDetailSummaryRow((DasDetailItem.Summary) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            } else {
                if (!(dasDetailItem instanceof DasDetailItem.AccessibilityDropdown)) {
                    mVarA.s(-1739073067);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-1739057015);
                DasDetailAccessibilityDropdownRow((DasDetailItem.AccessibilityDropdown) dasDetailItem, mVarA, i2 & 14);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.r
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailItemRow$lambda$0(dasDetailItem, function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailItemRow$lambda$0(DasDetailItem dasDetailItem, Function0 function0, Function1 function1, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailItemRow(dasDetailItem, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailLabelValueRow(final DasDetailItem.LabelValue labelValue, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVar2;
        j3.g3 facetValue;
        m mVarA = mVar.A(-1181544774);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(labelValue) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1181544774, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailLabelValueRow (DasDetailScreen.kt:265)");
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: zy.j
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailLabelValueRow$lambda$0$0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = u.e(eVarH, true, (Function1) objN);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.r(labelValue.getFlush() ? x3.h.h(0) : DasDetailDimens.INSTANCE.m139getLabelValueGapD9Ej5fM()), b2.e.a.g(), mVarA, 48);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA, eVarE);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar2 = mVarA;
            String label = labelValue.getLabel();
            u3.j.a aVar2 = u3.j.b;
            u3.j jVarH = u3.j.h(aVar2.a());
            DasDetailTextStyles dasDetailTextStyles = DasDetailTextStyles.INSTANCE;
            oa.l(label, (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, jVarH, 0L, 0, false, 0, 0, (Function1) null, dasDetailTextStyles.getFacetLabel(), mVar2, 0, 1572864, 65022);
            String value = labelValue.getValue();
            u3.j jVarH2 = u3.j.h(aVar2.a());
            int i3 = WhenMappings.$EnumSwitchMapping$0[labelValue.getValueStyle().ordinal()];
            if (i3 == 1) {
                facetValue = dasDetailTextStyles.getFacetValue();
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                facetValue = dasDetailTextStyles.getFacetValueCompact();
            }
            oa.l(value, (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, jVarH2, 0L, 0, false, 0, 0, (Function1) null, facetValue, mVar2, 0, 0, 65022);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.k
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailLabelValueRow$lambda$2(labelValue, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailLabelValueRow$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailLabelValueRow$lambda$2(DasDetailItem.LabelValue labelValue, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailLabelValueRow(labelValue, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailPartyListRow(final DasDetailItem.PartyList partyList, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(1116308752);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.P(partyList) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1116308752, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailPartyListRow (DasDetailScreen.kt:290)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, aVar);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            oa.l(partyList.getSectionTitle().getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getSectionTitle(), mVarA, 0, 1572864, 65534);
            mVarA = mVarA;
            androidx.compose.ui.e eVarC = l2.c(i3.h(aVar, 0.0f, 1, (Object) null), l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            androidx.compose.ui.e eVarR = p2.r(eVarC, 0.0f, dasDetailDimens.m144getPartyGuestRowTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarB = c3.b(jVar.r(dasDetailDimens.m142getPartyGuestGapD9Ej5fM()), aVar2.l(), mVarA, 6);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA, eVarR);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            mVarA.s(-1581553790);
            Iterator<T> it = partyList.getGuests().iterator();
            while (it.hasNext()) {
                DasDetailGuestColumn((DasDetailItem.PartyList.PartyGuest) it.next(), mVarA, 0);
            }
            mVarA.q();
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.e
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailPartyListRow$lambda$1(partyList, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailPartyListRow$lambda$1(DasDetailItem.PartyList partyList, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailPartyListRow(partyList, mVar, b3.a(i | 1));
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
    public static final void DasDetailScreen(@NotNull final DasDetailUiState dasDetailUiState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(dasDetailUiState, "uiState");
        Intrinsics.checkNotNullParameter(function0, "onCancel");
        Intrinsics.checkNotNullParameter(function1, "onMap");
        m mVarA = mVar.A(-548877494);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(dasDetailUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(-548877494, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreen (DasDetailScreen.kt:65)");
                }
                if (Intrinsics.areEqual(dasDetailUiState, DasDetailUiState.Loading.INSTANCE)) {
                    mVarA.s(-668721823);
                    MALoaderComposableKt.MALoaderComposable(i3.f(eVar4, 0.0f, 1, (Object) null), new MALoaderConfig(null, null, null, null, 0.0f, 31, null), mVarA, MALoaderConfig.$stable << 3, 0);
                    mVarA.q();
                } else if (dasDetailUiState instanceof DasDetailUiState.Content) {
                    mVarA.s(-668529313);
                    DasDetailContentComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (DasDetailUiState.Content) dasDetailUiState, function0, function1, mVarA, (i3 << 3) & 8176, 0);
                    mVarA.q();
                } else {
                    if (dasDetailUiState instanceof DasDetailUiState.Error) {
                        mVarA.s(809711152);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-668276787);
                    q.b(i3.f(eVar4, 0.0f, 1, (Object) null), mVarA, 0);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: zy.q
                    public final Object invoke(Object obj, Object obj2) {
                        return DasDetailScreenKt.DasDetailScreen$lambda$0(dasDetailUiState, function0, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(-548877494, i3, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreen (DasDetailScreen.kt:65)");
            }
            if (Intrinsics.areEqual(dasDetailUiState, DasDetailUiState.Loading.INSTANCE)) {
                mVarA.s(-668721823);
                MALoaderComposableKt.MALoaderComposable(i3.f(eVar4, 0.0f, 1, (Object) null), new MALoaderConfig(null, null, null, null, 0.0f, 31, null), mVarA, MALoaderConfig.$stable << 3, 0);
                mVarA.q();
            } else if (dasDetailUiState instanceof DasDetailUiState.Content) {
                mVarA.s(-668529313);
                DasDetailContentComposable(i3.f(eVar4, 0.0f, 1, (Object) null), (DasDetailUiState.Content) dasDetailUiState, function0, function1, mVarA, (i3 << 3) & 8176, 0);
                mVarA.q();
            } else {
                if (dasDetailUiState instanceof DasDetailUiState.Error) {
                    mVarA.s(809711152);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-668276787);
                q.b(i3.f(eVar4, 0.0f, 1, (Object) null), mVarA, 0);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.q
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreen$lambda$0(dasDetailUiState, function0, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreen$lambda$0(DasDetailUiState dasDetailUiState, Function0 function0, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, m mVar, int i3) {
        DasDetailScreen(dasDetailUiState, function0, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DasDetailScreenPreview(final DasDetailUiState dasDetailUiState, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-543424096);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(dasDetailUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-543424096, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenPreview (DasDetailScreen.kt:402)");
            }
            MAHyperionThemeKt.MAHyperionTheme(null, null, null, v.e(248703125, true, new Function2() { // from class: zy.g
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreenPreview$lambda$0(dasDetailUiState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.h
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailScreenPreview$lambda$1(dasDetailUiState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$0(DasDetailUiState dasDetailUiState, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(248703125, i, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenPreview.<anonymous> (DasDetailScreen.kt:404)");
            }
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: zy.l
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: zy.n
                    public final Object invoke(Object obj) {
                        return DasDetailScreenKt.DasDetailScreenPreview$lambda$0$1$0((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            DasDetailScreen(dasDetailUiState, function0, (Function1) objN2, null, mVar, 432, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailScreenPreview$lambda$1(DasDetailUiState dasDetailUiState, int i, m mVar, int i2) {
        DasDetailScreenPreview(dasDetailUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DasDetailSummaryRow(final DasDetailItem.Summary summary, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(-660774320);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(summary) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-660774320, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailSummaryRow (DasDetailScreen.kt:344)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, aVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar2 = mVarA;
            oa.l(summary.getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getSummaryText(), mVar2, 0, 1572864, 65534);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.i
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailSummaryRow$lambda$1(summary, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DasDetailSummaryRow$lambda$1(DasDetailItem.Summary summary, int i, m mVar, int i2) {
        DasDetailSummaryRow(summary, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DasDetailTicketRedemptionInfoRow(final DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(2038512490);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(ticketRedemptionInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(2038512490, i2, -1, "com.disney.wdpro.ma.das.ui.detail.compose.DasDetailTicketRedemptionInfoRow (DasDetailScreen.kt:246)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            DasDetailDimens dasDetailDimens = DasDetailDimens.INSTANCE;
            d0 d0VarB = c3.b(jVar.r(dasDetailDimens.m148getTicketRedemptionIconGapD9Ej5fM()), b2.e.a.l(), mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarH);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(aVar, dasDetailDimens.m149getTicketRedemptionIconSizeD9Ej5fM()), ticketRedemptionInfo.getIcon(), null, null, mVarA, 390, 8);
            oa.l(ticketRedemptionInfo.getText(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, DasDetailTextStyles.INSTANCE.getTicketRedemptionInfo(), mVarA, 0, 1572864, 65534);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zy.s
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailScreenKt.DasDetailTicketRedemptionInfoRow$lambda$1(ticketRedemptionInfo, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DasDetailTicketRedemptionInfoRow$lambda$1(DasDetailItem.TicketRedemptionInfo ticketRedemptionInfo, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DasDetailTicketRedemptionInfoRow(ticketRedemptionInfo, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final String sanitizeGuestNameForDisplay(String str) {
        return new Regex("\\s").replace(str, "\n");
    }
}
