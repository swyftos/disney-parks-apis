package com.disney.wdpro.ma.compose.party.preview;

import com.disney.wdpro.ma.compose.party.MAPartyItemData;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import w3.a;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/preview/PartyAdmissionTypeItemDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "<init>", "()V", "getDLREligibleTicket", "()Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "getDLRNotEligibleTicket", "getDLRSpecialEventTicket", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyAdmissionTypeItemDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyAdmissionTypeItemDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyAdmissionTypeItemDataProvider\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n113#2:120\n113#2:121\n113#2:122\n113#2:123\n113#2:124\n*S KotlinDebug\n*F\n+ 1 PartyAdmissionTypeItemDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyAdmissionTypeItemDataProvider\n*L\n36#1:120\n61#1:121\n71#1:122\n95#1:123\n105#1:124\n*E\n"})
public final class PartyAdmissionTypeItemDataProvider implements a<MAPartyItemData> {
    public static final int $stable = 0;

    private final MAPartyItemData getDLREligibleTicket() {
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText("Gready Quote", "Gready Quote");
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        return new MAPartyItemData(new MATextStyleConfig(accessibilityText, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, 0.0f, h.h(16), 7, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), null, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(mAHyperionColors.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE), false, true, null, 40, null);
    }

    private final MAPartyItemData getDLRNotEligibleTicket() {
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText("Gready Quote", "Gready Quote");
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        float f = 16;
        return new MAPartyItemData(new MATextStyleConfig(accessibilityText, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, 0.0f, h.h(f), 7, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility("This Guest is not in a park.  Please enter a park to select this Guest.", (String) null, 2, (DefaultConstructorMarker) null), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 21, 8, (Object) null), new MAPadding(h.h(4), 0.0f, 0.0f, h.h(f), 6, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(mAHyperionColors.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE), false, false, null, 40, null);
    }

    private final MAPartyItemData getDLRSpecialEventTicket() {
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText("Gready Quote", "Gready Quote");
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        float f = 16;
        return new MAPartyItemData(new MATextStyleConfig(accessibilityText, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, 0.0f, h.h(f), 7, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility("Special Event Ticket", (String) null, 2, (DefaultConstructorMarker) null), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 21, 8, (Object) null), new MAPadding(h.h(4), 0.0f, 0.0f, h.h(f), 6, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAHexColor(Long.toUnsignedString(mAHyperionColors.getSlate().getColor900-0d7_KjU()))), MAImageCropStrategy.NONE), false, true, null, 40, null);
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAPartyItemData> getValues() {
        return SequencesKt.sequenceOf(new MAPartyItemData[]{getDLREligibleTicket(), getDLRNotEligibleTicket(), getDLRSpecialEventTicket()});
    }
}
