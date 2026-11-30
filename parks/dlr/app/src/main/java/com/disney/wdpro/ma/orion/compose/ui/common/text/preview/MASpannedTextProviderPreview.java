package com.disney.wdpro.ma.orion.compose.ui.common.text.preview;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/text/preview/MASpannedTextProviderPreview;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/common/text/MASpannedTextModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASpannedTextProviderPreview implements a<MASpannedTextModel> {
    public static final int $stable = 0;

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MASpannedTextModel> getValues() {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText("Purchase for today \n", "");
        MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        long j = mAHyperionColors.getBlue().getColor900-0d7_KjU();
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MASpannedTextModel mASpannedTextModel = new MASpannedTextModel(CollectionsKt.listOf(new MATextStyleConfig[]{new MATextStyleConfig(accessibilityText, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 20, j, (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("or come back at ", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("7:00 PM ", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("to purchase for tomorrow", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null)}));
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(companion.toAccessibilityText("", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText("Purchase is not longer available for today. Check back at ", "");
        long j2 = mAHyperionColors.getCoolGrey().getColor700-0d7_KjU();
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        return SequencesKt.sequenceOf(new MASpannedTextModel[]{mASpannedTextModel, new MASpannedTextModel(CollectionsKt.listOf(new MATextStyleConfig[]{mATextStyleConfig, new MATextStyleConfig(accessibilityText2, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight2, 16, j2, (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("7:00 PM ", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 16, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText("to purchase for tomorrow", ""), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight2, 16, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), (MAPadding) null, 10, (DefaultConstructorMarker) null)}))});
    }
}
