package com.disney.wdpro.ma.jetpack.compose.composable.loader.data;

import com.disney.wdpro.ma.jetpack.compose.R;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Deprecated(message = "Legacy MA loader. VistaRadialLoaderCompose supplies its own defaults via VistaRadialLoaderModel (EXOPT-1188).")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderDefaults;", "", "<init>", "()V", "", "defaultElapsedTimeInSeconds", "J", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "defaultTextStyleConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "getDefaultTextStyleConfiguration", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "defaultLoaderAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "getDefaultLoaderAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "Lx3/h;", "defaultTopPadding", "F", "getDefaultTopPadding-D9Ej5fM", "()F", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALoaderDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALoaderDefaults.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,34:1\n113#2:35\n*S KotlinDebug\n*F\n+ 1 MALoaderDefaults.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderDefaults\n*L\n32#1:35\n*E\n"})
public final class MALoaderDefaults {
    public static final long defaultElapsedTimeInSeconds = 3;

    @NotNull
    public static final MALoaderDefaults INSTANCE = new MALoaderDefaults();

    @NotNull
    private static final MALoaderTextStyleConfiguration defaultTextStyleConfiguration = new MALoaderTextStyleConfiguration(MAHyperionColors.INSTANCE.getCoolGrey().getColor700(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, null);

    @NotNull
    private static final MAAssetType.MALottieAsset.MALocalLottieAsset defaultLoaderAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP);
    private static final float defaultTopPadding = h.h(122);
    public static final int $stable = 8;

    private MALoaderDefaults() {
    }

    @NotNull
    public final MAAssetType.MALottieAsset.MALocalLottieAsset getDefaultLoaderAsset() {
        return defaultLoaderAsset;
    }

    @NotNull
    public final MALoaderTextStyleConfiguration getDefaultTextStyleConfiguration() {
        return defaultTextStyleConfiguration;
    }

    /* JADX INFO: renamed from: getDefaultTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m253getDefaultTopPaddingD9Ej5fM() {
        return defaultTopPadding;
    }
}
