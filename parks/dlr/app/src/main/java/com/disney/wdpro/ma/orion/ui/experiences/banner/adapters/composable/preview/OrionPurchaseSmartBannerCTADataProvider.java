package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.preview;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaTextStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.FooterTextStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerFooterModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/preview/OrionPurchaseSmartBannerCTADataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseSmartBannerCTADataProvider implements a<OrionTipBoardSmartBannerCTADelegateAdapter.Model> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionTipBoardSmartBannerCTADelegateAdapter.Model> values;

    public OrionPurchaseSmartBannerCTADataProvider() {
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Purchase Another", (String) null, 2, (DefaultConstructorMarker) null);
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        CtaTextStyle ctaTextStyle = new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 24, null, 22, null);
        MAAssetType.MAImageAsset mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        OrionTipBoardSmartBannerCTADelegateAdapter.Model model = new OrionTipBoardSmartBannerCTADelegateAdapter.Model(mAImageAsset, textWithAccessibility, null, null, null, ctaTextStyle, false, new OrionTipBoardSmartBannerFooterModel(textWithAccessibility2, mAImageAsset2, new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), null, 348, null);
        MAAssetType.MAImageAsset mAImageAsset3 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility("Purchase Another or come back at 7:00 PM to purchase for tomorrow", (String) null, 2, (DefaultConstructorMarker) null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight3 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        this.values = SequencesKt.sequenceOf(new OrionTipBoardSmartBannerCTADelegateAdapter.Model[]{model, new OrionTipBoardSmartBannerCTADelegateAdapter.Model(mAImageAsset3, textWithAccessibility3, null, "Purchase Another", "7:00 PM", new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight3, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 19, mAHyperionColors.getOrange().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight3, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), 24, null, 16, null), false, new OrionTipBoardSmartBannerFooterModel(new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), null, 324, null), new OrionTipBoardSmartBannerCTADelegateAdapter.Model(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Purchase Another", (String) null, 2, (DefaultConstructorMarker) null), null, null, null, new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 24, null, 22, null), true, new OrionTipBoardSmartBannerFooterModel(new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), null, 284, null), new OrionTipBoardSmartBannerCTADelegateAdapter.Model(null, new TextWithAccessibility("Purchase is no longer available for today. Check back at 7:00 PM to purchase for tomorrow.", (String) null, 2, (DefaultConstructorMarker) null), null, "7:00 PM", null, new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight3, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, 21, null, 20, null), false, new OrionTipBoardSmartBannerFooterModel(new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), null, 341, null), new OrionTipBoardSmartBannerCTADelegateAdapter.Model(null, new TextWithAccessibility("Purchase is no longer available for today or tomorrow", (String) null, 2, (DefaultConstructorMarker) null), null, null, null, new CtaTextStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight3, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 21, null, 22, null), false, new OrionTipBoardSmartBannerFooterModel(new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null))), null, 349, null)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionTipBoardSmartBannerCTADelegateAdapter.Model> getValues() {
        return this.values;
    }
}
