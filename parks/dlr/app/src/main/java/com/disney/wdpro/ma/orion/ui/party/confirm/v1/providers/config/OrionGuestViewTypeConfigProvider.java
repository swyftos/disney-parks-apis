package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config;

import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "", "getDisplayedTextConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "usesAdmissionTypeIcons", "", "displayedText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessageTextConfig", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getGuestContainerConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "needsGeniePlus", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGuestViewTypeConfigProvider {
    @NotNull
    MATextStyleConfig getDisplayedTextConfig(@NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean usesAdmissionTypeIcons, @NotNull TextWithAccessibility displayedText);

    @NotNull
    MAContainerConfig getGuestContainerConfig(boolean usesAdmissionTypeIcons, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean needsGeniePlus);

    @Nullable
    MATextStyleConfig getMessageTextConfig(@Nullable OrionAdmissionType admissionType, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState);
}
