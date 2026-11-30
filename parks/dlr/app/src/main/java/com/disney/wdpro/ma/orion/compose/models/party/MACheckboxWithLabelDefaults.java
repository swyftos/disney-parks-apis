package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.MALabelTextStyleConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MACheckboxWithLabelDefaults;", "", "<init>", "()V", "defaultLabelTextStyleConfiguration", "Lcom/disney/wdpro/ma/orion/compose/models/MALabelTextStyleConfiguration;", "getDefaultLabelTextStyleConfiguration", "()Lcom/disney/wdpro/ma/orion/compose/models/MALabelTextStyleConfiguration;", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MACheckboxWithLabelDefaults {

    @NotNull
    public static final MACheckboxWithLabelDefaults INSTANCE = new MACheckboxWithLabelDefaults();

    @NotNull
    private static final MALabelTextStyleConfiguration defaultLabelTextStyleConfiguration = new MALabelTextStyleConfiguration(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, 24, null);

    private MACheckboxWithLabelDefaults() {
    }

    @NotNull
    public final MALabelTextStyleConfiguration getDefaultLabelTextStyleConfiguration() {
        return defaultLabelTextStyleConfiguration;
    }
}
