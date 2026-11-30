package com.disney.wdpro.ma.orion.compose.ui.party.components;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.ma.compose.party.MAPartyAdmissionTypeItemComposableKt;
import com.disney.wdpro.ma.compose.party.MAPartyGuestItemComposableKt;
import com.disney.wdpro.ma.compose.party.MAPartyItemData;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAGuestType;
import com.disney.wdpro.ma.orion.compose.models.party.MANotEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.j4;
import n1.v4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\b\u001a!\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\b\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\b\u001ag\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\f\u0010\"\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAEligibleGuestData;", "data", "", "MAEligibleGuestListItem", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAEligibleGuestData;Ln1/m;II)V", "MAEligibleWDWGuestListItemPreview", "(Ln1/m;I)V", "MAEligibleDLRGuestListItemPreview", "MAEligibleSpecialEventTicketItemPreview", "Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;", "MANotEligibleGuestListItem", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;Ln1/m;II)V", "MANotEligibleGuestListItemPreview", "MATicketNotEligibleSpecialEventTicketPreview", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "avatarAsset", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestName", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "isChecked", "isEligible", "usesAdmissionTypeIcons", "Lj3/g3;", "fontStyle", "Lkotlin/Function1;", "onCheckedChange", "MAYourPartyGuestListItem", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZZLj3/g3;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "assetType", "getSizeCorrectedPeptasiaIcon", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Z)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "correctedPeptasiaSize", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGuestListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGuestListItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAGuestListItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,290:1\n1282#2,6:291\n1282#2,6:297\n1282#2,6:303\n1282#2,6:309\n1282#2,6:315\n1282#2,6:321\n1282#2,6:327\n113#3:333\n113#3:334\n113#3:335\n85#4:336\n*S KotlinDebug\n*F\n+ 1 MAGuestListItem.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAGuestListItemKt\n*L\n51#1:291,6\n74#1:297,6\n98#1:303,6\n122#1:309,6\n217#1:315,6\n212#1:321,6\n224#1:327,6\n244#1:333\n257#1:334\n265#1:335\n224#1:336\n*E\n"})
public final class MAGuestListItemKt {
    private static final void MAEligibleDLRGuestListItemPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1625769085);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1625769085, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAEligibleDLRGuestListItemPreview (MAGuestListItem.kt:81)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Mickey Mouse", (String) null, 2, (DefaultConstructorMarker) null);
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE);
            MAGuestType mAGuestType = MAGuestType.MANAGED_GUEST;
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.h
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGuestListItemKt.MAEligibleDLRGuestListItemPreview$lambda$0$0(((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
                mVarA.G(objN);
            }
            MAEligibleGuestListItem(null, new MAEligibleGuestData("123", textWithAccessibility, mAImageAsset, mAGuestType, true, null, false, (Function2) objN), mVarA, MAEligibleGuestData.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MAEligibleDLRGuestListItemPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleDLRGuestListItemPreview$lambda$0$0(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleDLRGuestListItemPreview$lambda$1(int i, n1.m mVar, int i2) {
        MAEligibleDLRGuestListItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MAEligibleGuestListItem(@Nullable androidx.compose.ui.e eVar, @NotNull final MAEligibleGuestData mAEligibleGuestData, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAEligibleGuestData, "data");
        n1.m mVarA = mVar.A(209186011);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mAEligibleGuestData) : mVarA.P(mAEligibleGuestData) ? 32 : 16;
        }
        boolean z = true;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(209186011, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAEligibleGuestListItem (MAGuestListItem.kt:41)");
            }
            MAAssetType avatarAsset = mAEligibleGuestData.getAvatarAsset();
            int i5 = i3;
            TextWithAccessibility guestName = mAEligibleGuestData.getGuestName();
            TextWithAccessibility description = mAEligibleGuestData.getDescription();
            boolean zIsChecked = mAEligibleGuestData.isChecked();
            boolean usesAdmissionTypeIcons = mAEligibleGuestData.getUsesAdmissionTypeIcons();
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            if ((i5 & 112) != 32 && ((i5 & 64) == 0 || !mVarA.P(mAEligibleGuestData))) {
                z = false;
            }
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.f
                    public final Object invoke(Object obj) {
                        return MAGuestListItemKt.MAEligibleGuestListItem$lambda$0$0(mAEligibleGuestData, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN);
            }
            MAYourPartyGuestListItem(eVar3, avatarAsset, guestName, description, zIsChecked, true, usesAdmissionTypeIcons, g3Var, (Function1) objN, mVarA, (i5 & 14) | 196608);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.g
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MAEligibleGuestListItem$lambda$1(eVar3, mAEligibleGuestData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleGuestListItem$lambda$0$0(MAEligibleGuestData mAEligibleGuestData, boolean z) {
        mAEligibleGuestData.getOnCheckListener().invoke(Boolean.valueOf(z), mAEligibleGuestData.getGuestId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleGuestListItem$lambda$1(androidx.compose.ui.e eVar, MAEligibleGuestData mAEligibleGuestData, int i, int i2, n1.m mVar, int i3) {
        MAEligibleGuestListItem(eVar, mAEligibleGuestData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void MAEligibleSpecialEventTicketItemPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1295286428);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1295286428, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAEligibleSpecialEventTicketItemPreview (MAGuestListItem.kt:105)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Mickey Mouse", (String) null, 2, (DefaultConstructorMarker) null);
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue144", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE);
            MAGuestType mAGuestType = MAGuestType.MANAGED_GUEST;
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Special Event Ticket", (String) null, 2, (DefaultConstructorMarker) null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.o
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGuestListItemKt.MAEligibleSpecialEventTicketItemPreview$lambda$0$0(((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
                mVarA.G(objN);
            }
            MAEligibleGuestListItem(null, new MAEligibleGuestData("123", textWithAccessibility, mAImageAsset, mAGuestType, true, textWithAccessibility2, false, (Function2) objN), mVarA, MAEligibleGuestData.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.p
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MAEligibleSpecialEventTicketItemPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleSpecialEventTicketItemPreview$lambda$0$0(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleSpecialEventTicketItemPreview$lambda$1(int i, n1.m mVar, int i2) {
        MAEligibleSpecialEventTicketItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MAEligibleWDWGuestListItemPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(494697181);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(494697181, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAEligibleWDWGuestListItemPreview (MAGuestListItem.kt:64)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Mickey Mouse", (String) null, 2, (DefaultConstructorMarker) null);
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            MAGuestType mAGuestType = MAGuestType.MANAGED_GUEST;
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.q
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGuestListItemKt.MAEligibleWDWGuestListItemPreview$lambda$0$0(((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
                mVarA.G(objN);
            }
            MAEligibleGuestListItem(null, new MAEligibleGuestData("123", textWithAccessibility, mAImageAsset, mAGuestType, false, null, false, (Function2) objN), mVarA, MAEligibleGuestData.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.r
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MAEligibleWDWGuestListItemPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleWDWGuestListItemPreview$lambda$0$0(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAEligibleWDWGuestListItemPreview$lambda$1(int i, n1.m mVar, int i2) {
        MAEligibleWDWGuestListItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MANotEligibleGuestListItem(@Nullable androidx.compose.ui.e eVar, @NotNull final MANotEligibleGuestData mANotEligibleGuestData, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mANotEligibleGuestData, "data");
        n1.m mVarA = mVar.A(-1307362117);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mANotEligibleGuestData) : mVarA.P(mANotEligibleGuestData) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1307362117, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MANotEligibleGuestListItem (MAGuestListItem.kt:134)");
            }
            MAYourPartyGuestListItem(eVar3, mANotEligibleGuestData.getAvatarAsset(), mANotEligibleGuestData.getGuestName(), mANotEligibleGuestData.getDescription(), false, false, mANotEligibleGuestData.getUsesAdmissionTypeIcons(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), null, mVarA, (i3 & 14) | 100884480);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.e
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MANotEligibleGuestListItem$lambda$0(eVar3, mANotEligibleGuestData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANotEligibleGuestListItem$lambda$0(androidx.compose.ui.e eVar, MANotEligibleGuestData mANotEligibleGuestData, int i, int i2, n1.m mVar, int i3) {
        MANotEligibleGuestListItem(eVar, mANotEligibleGuestData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void MANotEligibleGuestListItemPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2010599372);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2010599372, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MANotEligibleGuestListItemPreview (MAGuestListItem.kt:155)");
            }
            MANotEligibleGuestListItem(null, new MANotEligibleGuestData("123", new TextWithAccessibility("Mickey Mouse", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), MAGuestType.MANAGED_GUEST, false, TextWithAccessibility.Companion.toAccessibilityText("This Guest does not have valid park admission.", "This Guest does not have valid park admission.")), mVarA, MANotEligibleGuestData.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.m
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MANotEligibleGuestListItemPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANotEligibleGuestListItemPreview$lambda$0(int i, n1.m mVar, int i2) {
        MANotEligibleGuestListItemPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MATicketNotEligibleSpecialEventTicketPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2063660940);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2063660940, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MATicketNotEligibleSpecialEventTicketPreview (MAGuestListItem.kt:173)");
            }
            MANotEligibleGuestListItem(null, new MANotEligibleGuestData("123", new TextWithAccessibility("Mickey Mouse", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue144", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE), MAGuestType.MANAGED_GUEST, true, TextWithAccessibility.Companion.toAccessibilityText("This Guest does not have valid park admission.", "This Guest does not have valid park admission.")), mVarA, MANotEligibleGuestData.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.n
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MATicketNotEligibleSpecialEventTicketPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MATicketNotEligibleSpecialEventTicketPreview$lambda$0(int i, n1.m mVar, int i2) {
        MATicketNotEligibleSpecialEventTicketPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void MAYourPartyGuestListItem(final androidx.compose.ui.e eVar, final MAAssetType mAAssetType, final TextWithAccessibility textWithAccessibility, final TextWithAccessibility textWithAccessibility2, final boolean z, final boolean z2, final boolean z3, final g3 g3Var, final Function1<? super Boolean, Unit> function1, n1.m mVar, final int i) {
        int i2;
        TextWithAccessibility textWithAccessibility3;
        androidx.compose.ui.e eVarF;
        androidx.compose.ui.e eVar2;
        int i3;
        MATextStyleConfig mATextStyleConfig;
        n1.m mVarA = mVar.A(77300877);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            textWithAccessibility3 = textWithAccessibility;
            i2 |= mVarA.P(textWithAccessibility3) ? 256 : Gestures.TYPE_LONG_PRESS;
        } else {
            textWithAccessibility3 = textWithAccessibility;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(textWithAccessibility2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.t(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.t(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.t(z3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.changed(g3Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= mVarA.P(function1) ? 67108864 : 33554432;
        }
        if (mVarA.e((i2 & 38347923) != 38347922, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(77300877, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAYourPartyGuestListItem (MAGuestListItem.kt:207)");
            }
            if (function1 != null) {
                mVarA.s(768372104);
                Object objN = mVarA.N();
                n1.m.a aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                f0.m mVar2 = (f0.m) objN;
                boolean z4 = ((458752 & i2) == 131072) | ((234881024 & i2) == 67108864) | ((i2 & 57344) == 16384);
                Object objN2 = mVarA.N();
                if (z4 || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.j
                        public final Object invoke() {
                            return MAGuestListItemKt.MAYourPartyGuestListItem$lambda$1$0(z2, function1, z);
                        }
                    };
                    mVarA.G(objN2);
                }
                eVarF = androidx.compose.foundation.z.f(eVar, mVar2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(768674013);
                mVarA.q();
                eVarF = eVar;
            }
            Object objN3 = mVarA.N();
            if (objN3 == n1.m.a.a()) {
                objN3 = j4.d(new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.k
                    public final Object invoke() {
                        return MAGuestListItemKt.getSizeCorrectedPeptasiaIcon(mAAssetType, z3);
                    }
                });
                mVarA.G(objN3);
            }
            v4 v4Var = (v4) objN3;
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility3, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null);
            if (textWithAccessibility2 != null) {
                eVar2 = eVarF;
                i3 = 1;
                mATextStyleConfig = new MATextStyleConfig(textWithAccessibility2, 0, g3Var, new MAPadding(x3.h.h(4), 0.0f, 0.0f, x3.h.h(16), 6, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null);
            } else {
                eVar2 = eVarF;
                i3 = 1;
                mATextStyleConfig = null;
            }
            MAPartyItemData mAPartyItemData = new MAPartyItemData(mATextStyleConfig2, mATextStyleConfig, MAYourPartyGuestListItem$lambda$3(v4Var), z, z2, function1);
            if (z3) {
                mVarA.s(769786262);
                float f = 8;
                MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposable(p2.r(i3.h(eVar2, 0.0f, i3, (Object) null), 0.0f, x3.h.h(f), x3.h.h(16), x3.h.h(f), 1, (Object) null), mAPartyItemData, mVarA, MAPartyItemData.$stable << 3, 0);
                mVarA.q();
            } else {
                mVarA.s(770013709);
                MAPartyGuestItemComposableKt.MAPartyGuestItemComposable(p2.p(i3.h(eVar2, 0.0f, i3, (Object) null), 0.0f, x3.h.h(10), i3, (Object) null), mAPartyItemData, mVarA, MAPartyItemData.$stable << 3, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAGuestListItemKt.MAYourPartyGuestListItem$lambda$5(eVar, mAAssetType, textWithAccessibility, textWithAccessibility2, z, z2, z3, g3Var, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAYourPartyGuestListItem$lambda$1$0(boolean z, Function1 function1, boolean z2) {
        if (z) {
            function1.invoke(Boolean.valueOf(!z2));
        }
        return Unit.INSTANCE;
    }

    private static final MAAssetType MAYourPartyGuestListItem$lambda$3(v4<? extends MAAssetType> v4Var) {
        return (MAAssetType) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAYourPartyGuestListItem$lambda$5(androidx.compose.ui.e eVar, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, boolean z3, g3 g3Var, Function1 function1, int i, n1.m mVar, int i2) {
        MAYourPartyGuestListItem(eVar, mAAssetType, textWithAccessibility, textWithAccessibility2, z, z2, z3, g3Var, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAAssetType getSizeCorrectedPeptasiaIcon(MAAssetType mAAssetType, boolean z) {
        if (mAAssetType instanceof MAAssetType.MAImageAsset) {
            MAAssetType.MAImageAsset mAImageAsset = (MAAssetType.MAImageAsset) mAAssetType;
            if (mAImageAsset.getImageType() instanceof MAImageAssetType.MAPeptasiaIcon) {
                MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
                Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAPeptasiaIcon");
                return new MAAssetType.MAImageAsset(MAImageAssetType.MAPeptasiaIcon.copy$default(imageType, (String) null, z ? 42.0f : 56.0f, (MAColorType) null, 5, (Object) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
        }
        return mAAssetType;
    }
}
