package com.disney.wdpro.ma.orion.compose.ui.genieintro.preview;

import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuSectionWarningConfig;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/preview/MAGenieIntroMenuSectionWarningComposableDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuSectionWarningConfig;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAGenieIntroMenuSectionWarningComposableDataProvider implements a<MAGenieIntroMenuSectionWarningConfig> {
    public static final int $stable = 0;

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAGenieIntroMenuSectionWarningConfig> getValues() {
        return SequencesKt.sequenceOf(new MAGenieIntroMenuSectionWarningConfig(new TextWithAccessibility("You can start purchasing for Feb 4 at 7:00 PM tonight. Pull to refresh to see the latest status.", (String) null, 2, (DefaultConstructorMarker) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 16.8269f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), 0L, null, 12, null));
    }
}
