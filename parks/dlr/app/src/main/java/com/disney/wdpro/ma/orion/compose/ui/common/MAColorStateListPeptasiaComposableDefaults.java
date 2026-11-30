package com.disney.wdpro.ma.orion.compose.ui.common;

import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorStateListPeptasiaComposableDefaults;", "", "<init>", "()V", "colorStates", "Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "getColorStates", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAColorStateListPeptasiaComposableDefaults {

    @NotNull
    public static final MAColorStateListPeptasiaComposableDefaults INSTANCE = new MAColorStateListPeptasiaComposableDefaults();

    @NotNull
    private static final MAColorSelectionStates colorStates = new MAColorSelectionStates(new MAColorType.MAHexColor("#00233C"), new MAColorType.MAHexColor("#FFFFFF"), new MAColorType.MAHexColor("#607682"));
    public static final int $stable = 8;

    private MAColorStateListPeptasiaComposableDefaults() {
    }

    @NotNull
    public final MAColorSelectionStates getColorStates() {
        return colorStates;
    }
}
