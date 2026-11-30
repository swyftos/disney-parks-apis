package com.disney.wdpro.ma.orion.ui.experiences.helper.vq;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueDisplayType;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionMultiVQDeepLinkExceptionHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJt\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\"0!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionExperienceToComposeUIModelVQActionViewHelper;", "", "orionVQNotPreExistingAvailableViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQNotPreExistingAvailableViewHelper;", "orionVQPreExistingViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQPreExistingViewHelper;", "orionVQUnavailableViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQUnavailableViewHelper;", "deepLinkExceptionHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQNotPreExistingAvailableViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQPreExistingViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionVQUnavailableViewHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionMultiVQDeepLinkExceptionHelper;)V", "configureVirtualQueueActionView", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "vq", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "onBoardedGuestsSize", "", "currentExperienceIndex", "currentItemIndex", "totalItemsCount", "section", "", "accessibilityCurrentItemIndex", "navigateToVQ", "Lkotlin/Function1;", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceToComposeUIModelVQActionViewHelper {
    public static final int $stable = 8;

    @NotNull
    private final OrionMultiVQDeepLinkExceptionHelper deepLinkExceptionHelper;

    @NotNull
    private final OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper;

    @NotNull
    private final OrionVQPreExistingViewHelper orionVQPreExistingViewHelper;

    @NotNull
    private final OrionVQUnavailableViewHelper orionVQUnavailableViewHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionVirtualQueueDisplayType.values().length];
            try {
                iArr[OrionVirtualQueueDisplayType.SINGLE_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionExperienceToComposeUIModelVQActionViewHelper(@NotNull OrionVQNotPreExistingAvailableViewHelper orionVQNotPreExistingAvailableViewHelper, @NotNull OrionVQPreExistingViewHelper orionVQPreExistingViewHelper, @NotNull OrionVQUnavailableViewHelper orionVQUnavailableViewHelper, @NotNull OrionMultiVQDeepLinkExceptionHelper orionMultiVQDeepLinkExceptionHelper) {
        Intrinsics.checkNotNullParameter(orionVQNotPreExistingAvailableViewHelper, "orionVQNotPreExistingAvailableViewHelper");
        Intrinsics.checkNotNullParameter(orionVQPreExistingViewHelper, "orionVQPreExistingViewHelper");
        Intrinsics.checkNotNullParameter(orionVQUnavailableViewHelper, "orionVQUnavailableViewHelper");
        Intrinsics.checkNotNullParameter(orionMultiVQDeepLinkExceptionHelper, "deepLinkExceptionHelper");
        this.orionVQNotPreExistingAvailableViewHelper = orionVQNotPreExistingAvailableViewHelper;
        this.orionVQPreExistingViewHelper = orionVQPreExistingViewHelper;
        this.orionVQUnavailableViewHelper = orionVQUnavailableViewHelper;
        this.deepLinkExceptionHelper = orionMultiVQDeepLinkExceptionHelper;
    }

    @Nullable
    public final OrionActionItemConfigurationModel configureVirtualQueueActionView(@NotNull OrionExperience experience, @NotNull OrionVirtualQueue vq, @NotNull OrionFacilityInfo facilityInfo, @NotNull OrionTipBoardScreenContent screenContent, @NotNull OrionParkUiModel park, int onBoardedGuestsSize, int currentExperienceIndex, int currentItemIndex, int totalItemsCount, @NotNull String section, int accessibilityCurrentItemIndex, @NotNull Function1<? super OrionVirtualQueue, Unit> navigateToVQ) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(navigateToVQ, "navigateToVQ");
        OrionTipBoardScreenContent.OrionVirtualQueueOfferContent virtualQueueOffer = screenContent.getVirtualQueueOffer();
        String title = virtualQueueOffer.getTitle();
        MAAssetType productIcon = virtualQueueOffer.getProductIcon();
        if (vq.getPreExistingPlan()) {
            return this.orionVQPreExistingViewHelper.getConfig$orion_ui_release(experience, vq, facilityInfo, screenContent, park, currentExperienceIndex, totalItemsCount, section, accessibilityCurrentItemIndex, virtualQueueOffer, title, productIcon);
        }
        if (vq.getDisplayType() == OrionVirtualQueueDisplayType.MULTIPLE_QUEUES) {
            return this.orionVQNotPreExistingAvailableViewHelper.getMultipleConfig$orion_ui_release(experience, vq, facilityInfo, park, onBoardedGuestsSize, currentExperienceIndex, currentItemIndex, section, navigateToVQ, virtualQueueOffer, title, productIcon);
        }
        if (!vq.isAvailable()) {
            return this.orionVQUnavailableViewHelper.getConfig$orion_ui_release(vq, totalItemsCount, accessibilityCurrentItemIndex, virtualQueueOffer, title, productIcon);
        }
        String waitTime = vq.getWaitTime();
        boolean z = (waitTime == null || waitTime.length() == 0 || Intrinsics.areEqual(waitTime, "0")) ? false : true;
        LocalTime availableTime = vq.getAvailableTime();
        if (WhenMappings.$EnumSwitchMapping$0[vq.getDisplayType().ordinal()] == 1) {
            return this.orionVQNotPreExistingAvailableViewHelper.getSingleConfig$orion_ui_release(experience, vq, facilityInfo, park, onBoardedGuestsSize, currentExperienceIndex, currentItemIndex, totalItemsCount, section, accessibilityCurrentItemIndex, navigateToVQ, availableTime, z, virtualQueueOffer, title, waitTime, productIcon);
        }
        this.deepLinkExceptionHelper.reportException(vq);
        return null;
    }
}
