package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkMoreBtnConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"getSecondaryStyleBtnConfig", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "buttonText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class LinkMoreBtnConfigurationKt {
    public static final MAHyperionButton.Config getSecondaryStyleBtnConfig(TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "buttonText");
        return new MAHyperionButton.Config(MAHyperionButton.Style.SECONDARY, new MATextStyleConfig(textWithAccessibility, Integer.valueOf(R$style.HawkeyeHyperionSecondaryButtons), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null);
    }
}
