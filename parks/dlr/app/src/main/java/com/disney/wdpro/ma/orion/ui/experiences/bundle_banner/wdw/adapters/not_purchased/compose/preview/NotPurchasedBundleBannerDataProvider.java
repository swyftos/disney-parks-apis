package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.preview;

import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.OrionNotPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.model.OrionNotPurchasedBundleBannerContentConfiguration;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/preview/NotPurchasedBundleBannerDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/OrionNotPurchasedBannerDataConfig;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotPurchasedBundleBannerDataProvider implements a<OrionNotPurchasedBannerDataConfig> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionNotPurchasedBannerDataConfig> values = SequencesKt.sequenceOf(new OrionNotPurchasedBannerDataConfig(new OrionNotPurchasedBundleBannerContentConfiguration(new TextWithAccessibility("You can book another Lightning\nLane after redeeming:", (String) null, 2, (DefaultConstructorMarker) null), null, 2, null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: h10.a
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    }));

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionNotPurchasedBannerDataConfig> getValues() {
        return this.values;
    }
}
