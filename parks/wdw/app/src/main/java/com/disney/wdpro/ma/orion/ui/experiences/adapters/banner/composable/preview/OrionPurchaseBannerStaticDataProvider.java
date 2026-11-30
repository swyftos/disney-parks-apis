package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.preview;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerStaticDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.MessageStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/preview/OrionPurchaseBannerStaticDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "<init>", "()V", "", "SAMPLE_IMG", "Ljava/lang/String;", "getSAMPLE_IMG", "()Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseBannerStaticDataProvider implements a<OrionPurchaseBannerStaticDelegateAdapter.Model> {
    public static final int $stable = 8;

    @NotNull
    private final String SAMPLE_IMG = "https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}";

    @NotNull
    private final Sequence<OrionPurchaseBannerStaticDelegateAdapter.Model> values;

    /* JADX WARN: Multi-variable type inference failed */
    public OrionPurchaseBannerStaticDataProvider() {
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 24, 8, (Object) null);
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
        MessageStyle messageStyle = new MessageStyle(g3Var, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight2, 12, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, null, null, 17, 124, null);
        MAAssetType.MAVideoLoopMode mAVideoLoopMode = MAAssetType.MAVideoLoopMode.LOOP;
        String str = "Purchase for Today";
        String str2 = "or come back at 7:00 PM to purchase for tomorrow";
        OrionPurchaseBannerStaticDelegateAdapter.Model model = new OrionPurchaseBannerStaticDelegateAdapter.Model(str, str2, null, null, "7:00 PM", "Purchase for Todayor come back at 7:00 PM to purchase for tomorrow", messageStyle, new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: q10.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, false, null, 3084, null);
        OrionPurchaseBannerStaticDelegateAdapter.Model model2 = new OrionPurchaseBannerStaticDelegateAdapter.Model("Purchase for Today or for Tomorrow", null, null, null, null, "Purchase for Today or for Tomorrow", new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 21, null, 187, null), new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: q10.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, false, null, 3102, null);
        OrionPurchaseBannerStaticDelegateAdapter.Model model3 = new OrionPurchaseBannerStaticDelegateAdapter.Model("Purchase for Today", null, null, null, null, "Purchase for Today", new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 21, null, 187, null), new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: q10.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, false, null == true ? 1 : 0, 3102, null);
        String str3 = null;
        String str4 = null;
        String str5 = null;
        OrionPurchaseBannerStaticDelegateAdapter.Model model4 = new OrionPurchaseBannerStaticDelegateAdapter.Model("Purchase for Today at $20 per Guest", null, str3, str4, str5, "Purchase for Today at $20 per Guest", new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 21, null, 187, null), new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30c", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: q10.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, false, null, 3102, null);
        String str6 = "Purchase is no longer available for today or tomorrow";
        String str7 = null;
        String str8 = "Purchase is no longer available for today or tomorrow";
        MAAssetType mAAssetType = null;
        boolean z = false;
        OrionAnnotatedStringHelper orionAnnotatedStringHelper = null;
        String str9 = "Purchase is no longer available for today. Check back at 7:00 PM to purchase for tomorrow.";
        String str10 = "7:00 PM";
        String str11 = null;
        String str12 = "Purchase is no longer available for today. Check back at 7:00 PM to purchase for tomorrow.";
        MAAssetType mAAssetType2 = null;
        boolean z2 = false;
        OrionAnnotatedStringHelper orionAnnotatedStringHelper2 = null;
        this.values = SequencesKt.sequenceOf(new OrionPurchaseBannerStaticDelegateAdapter.Model[]{model, model2, model3, model4, new OrionPurchaseBannerStaticDelegateAdapter.Model(str6, str3, str4, str5, str7, str8, new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, null, 21, null, 187, null), new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), mAAssetType, new Function0() { // from class: q10.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, z, orionAnnotatedStringHelper, 3358, null), new OrionPurchaseBannerStaticDelegateAdapter.Model(str9, str4, str10, str7, str11, str12, new MessageStyle(null, null, MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 14, mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (m) null, 8, (Object) null), null, null, 21, null, 179, null), new MAAssetType.MALottieAsset.MANetworkLottieAsset("https://cdn1.parksmedia.wdprapps.disney.com/vision-dam/digital/parks-platform/parks-standard-assets/genie/logo/GeniePlusCharacterBlue-{fileName}.{type}", mAVideoLoopMode), mAAssetType2, new Function0() { // from class: q10.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, z2, orionAnnotatedStringHelper2, 3354, null)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public final String getSAMPLE_IMG() {
        return this.SAMPLE_IMG;
    }

    @NotNull
    public Sequence<OrionPurchaseBannerStaticDelegateAdapter.Model> getValues() {
        return this.values;
    }
}
