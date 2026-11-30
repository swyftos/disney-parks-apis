package com.disney.wdpro.ma.compose.party.preview;

import com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/preview/AvatarsPartySectionComposableConfigProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;", "<init>", "()V", "", "sampleImg1", "Ljava/lang/String;", "sampleImg2", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class AvatarsPartySectionComposableConfigProvider implements a<MAAvatarsPartySectionComposableConfig> {
    public static final int $stable = 0;

    @NotNull
    private final String sampleImg1 = "https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/125/125/75/dam/wdpro-assets/avatars/avatar-mobile-square/avatar_125x125_Aurora.png?1623766866030";

    @NotNull
    private final String sampleImg2 = "https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/125/125/75/dam/wdpro-assets/avatars/avatar-mobile-square/RetAvatar_125x125_Anna.png?1623779601738";

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAAvatarsPartySectionComposableConfig> getValues() {
        ArrayList arrayList = new ArrayList(15);
        for (int i = 0; i < 15; i++) {
            arrayList.add(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(i % 2 == 0 ? this.sampleImg1 : this.sampleImg2, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), MAImageCropStrategy.CENTER_CIRCULAR));
        }
        return SequencesKt.sequenceOf(new MAAvatarsPartySectionComposableConfig(arrayList));
    }
}
