package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.preview;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerMessageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaHeadingStyle;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n3.m;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/preview/OrionTipBoardSmartBannerMessageDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerMessageDataProvider implements a<OrionTipBoardSmartBannerMessageDelegateAdapter.Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final OrionTipBoardSmartBannerMessageDelegateAdapter.Model data;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/preview/OrionTipBoardSmartBannerMessageDataProvider$Companion;", "", "<init>", "()V", "data", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "getData", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionTipBoardSmartBannerMessageDelegateAdapter.Model getData() {
            return OrionTipBoardSmartBannerMessageDataProvider.data;
        }

        private Companion() {
        }
    }

    static {
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("You can make Disney Genie+ service Lightning Lane selections at EPCOT and Disney’s Animal Kingdom.", (String) null, 2, (DefaultConstructorMarker) null);
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        data = new OrionTipBoardSmartBannerMessageDelegateAdapter.Model(textWithAccessibility, "EPCOT and Disney’s Animal Kingdom", new CtaHeadingStyle(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 12, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null), MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(companion, hyperionFontWeight, 12, mAHyperionColors.getOrange().getColor900-0d7_KjU(), (m) null, 8, (Object) null), 18), null, 8, null);
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionTipBoardSmartBannerMessageDelegateAdapter.Model> getValues() {
        return SequencesKt.sequenceOf(data);
    }
}
