package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.preview;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/preview/OrionTipBoardSmartBannerFooterDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerFooterDataProvider implements a<OrionTipBoardSmartBannerFooterModel> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final OrionTipBoardSmartBannerFooterModel data;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/preview/OrionTipBoardSmartBannerFooterDataProvider$Companion;", "", "<init>", "()V", "data", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "getData", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionTipBoardSmartBannerFooterModel getData() {
            return OrionTipBoardSmartBannerFooterDataProvider.data;
        }

        private Companion() {
        }
    }

    static {
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        data = new OrionTipBoardSmartBannerFooterModel(new TextWithAccessibility("You have Disney Genie+ Service for Tomorrow", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 0.0f, new MAColorType.MAIntColor(k0.j(mAHyperionColors.getBlue().getColor600-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new FooterTextStyle(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 18, 8, (Object) null)));
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionTipBoardSmartBannerFooterModel> getValues() {
        return SequencesKt.sequenceOf(data);
    }
}
