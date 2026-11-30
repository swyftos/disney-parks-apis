package com.disney.wdpro.ma.orion.compose.ui.party.components;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderDefaults;", "", "<init>", "()V", "defaultPartyHeaderTextStyleConfiguration", "Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderTextStyleConfiguration;", "getDefaultPartyHeaderTextStyleConfiguration", "()Lcom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyHeaderTextStyleConfiguration;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class MAPartyHeaderDefaults {

    @NotNull
    public static final MAPartyHeaderDefaults INSTANCE = new MAPartyHeaderDefaults();

    @NotNull
    private static final MAPartyHeaderTextStyleConfiguration defaultPartyHeaderTextStyleConfiguration = new MAPartyHeaderTextStyleConfiguration(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 20, 28, null);

    private MAPartyHeaderDefaults() {
    }

    @NotNull
    public final MAPartyHeaderTextStyleConfiguration getDefaultPartyHeaderTextStyleConfiguration() {
        return defaultPartyHeaderTextStyleConfiguration;
    }
}
