package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getProductIconTappedColor", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorState;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardCardColorsHelperKt {
    public static final int getProductIconTappedColor(@NotNull OrionTipBoardCardColorState orionTipBoardCardColorState) {
        Intrinsics.checkNotNullParameter(orionTipBoardCardColorState, "<this>");
        if (orionTipBoardCardColorState instanceof Available) {
            return ((Available) orionTipBoardCardColorState).getProductIconTappedColor();
        }
        if (orionTipBoardCardColorState instanceof BookedAvailable) {
            return ((BookedAvailable) orionTipBoardCardColorState).getProductIconTappedColor();
        }
        return orionTipBoardCardColorState instanceof BookedNotAvailable ? ((BookedNotAvailable) orionTipBoardCardColorState).getProductIconTappedColor() : R.color.white;
    }
}
