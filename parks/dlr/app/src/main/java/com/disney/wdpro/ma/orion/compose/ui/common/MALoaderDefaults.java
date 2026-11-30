package com.disney.wdpro.ma.orion.compose.ui.common;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/MALoaderDefaults;", "", "<init>", "()V", "getDefaultTextStyleConfiguration", "Lcom/disney/wdpro/ma/orion/compose/ui/common/MALoaderTextStyleConfiguration;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALoaderDefaults {
    public static final int $stable = 0;

    @NotNull
    public static final MALoaderDefaults INSTANCE = new MALoaderDefaults();

    private MALoaderDefaults() {
    }

    @NotNull
    public final MALoaderTextStyleConfiguration getDefaultTextStyleConfiguration() {
        return new MALoaderTextStyleConfiguration(MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, null);
    }
}
