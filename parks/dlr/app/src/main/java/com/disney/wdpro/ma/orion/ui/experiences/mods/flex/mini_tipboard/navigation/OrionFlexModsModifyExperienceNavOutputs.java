package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001JN\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/mini_tipboard/navigation/OrionFlexModsModifyExperienceNavOutputs;", "", "newExperienceSelected", "", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "selectedTime", "Ljava/time/LocalTime;", "modificationType", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "originalPlan", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData$OrionFlexOriginalPlanData;", "orionFlex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "navigateToStandByDetails", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "standByWait", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "navigateToDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexModsModifyExperienceNavOutputs {
    void navigateToDetails(@NotNull OrionExternalDeepLinkFactory deepLinkFactory, @NotNull OrionFacilityInfo facilityInfo);

    void navigateToStandByDetails(@NotNull OrionExternalDeepLinkFactory deepLinkFactory, @NotNull OrionStandbyWait standByWait, @NotNull OrionFacilityInfo facilityInfo);

    void newExperienceSelected(@NotNull String experienceId, @NotNull List<String> guestIds, @NotNull LocalTime selectedTime, @NotNull OrionFlexModificationType modificationType, @NotNull OrionFacilityInfo facilityInfo, @NotNull OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData originalPlan, @NotNull OrionFlex orionFlex, boolean showCloseIcon);
}
