package com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation;

import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment;
import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionGeniePlusV2IntroNavOutputs;", "", "navigateBackToFlex", "", "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "navigateToRouting", "config", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", OrionDeepLinkConstants.SELECTED_DATE_KEY, "Ljava/time/LocalDate;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusV2IntroNavOutputs {
    void navigateBackToFlex(@NotNull OrionFlexBookingFlowConfig flexBookingFlowConfig);

    void navigateToRouting(@NotNull OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig config, @Nullable LocalDate selectedDate);
}
