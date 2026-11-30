package com.disney.wdpro.ma.compose.party.preview;

import com.disney.wdpro.ma.compose.party.MAPartyItemData;
import com.disney.wdpro.ma.compose.party.R;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/preview/PartyGuestItemDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "<init>", "()V", "getMAPartyItemData", "()Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyGuestItemDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyGuestItemDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyGuestItemDataProvider\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,53:1\n113#2:54\n113#2:55\n*S KotlinDebug\n*F\n+ 1 PartyGuestItemDataProvider.kt\ncom/disney/wdpro/ma/compose/party/preview/PartyGuestItemDataProvider\n*L\n34#1:54\n47#1:55\n*E\n"})
public final class PartyGuestItemDataProvider implements a<MAPartyItemData> {
    public static final int $stable = 0;

    private final MAPartyItemData getMAPartyItemData() {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText("Gready Quote", "Gready Quote");
        MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        float f = 16;
        return new MAPartyItemData(new MATextStyleConfig(accessibilityText, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, 0.0f, 0.0f, h.h(f), 7, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("This Guest does not have valid park admission.", "This Guest does not have valid park admission."), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 21, 8, (Object) null), new MAPadding(h.h(4), 0.0f, 0.0f, h.h(f), 6, (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), false, false, null, 56, null);
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAPartyItemData> getValues() {
        return SequencesKt.sequenceOf(new MAPartyItemData[]{MAPartyItemData.copy$default(getMAPartyItemData(), null, null, null, false, false, null, 61, null), MAPartyItemData.copy$default(getMAPartyItemData(), null, null, null, false, false, null, 47, null)});
    }
}
