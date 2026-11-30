package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceHeaderDetailsContentConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardExperienceComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import j3.g3;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionClosedExperienceToComposeUiModelMapper;", "", "navigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionClosedExperienceToComposeUiModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final OrionExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final ScreenNavigationHelper navigationHelper;

    @Inject
    public OrionClosedExperienceToComposeUiModelMapper(@NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "navigationHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        this.navigationHelper = screenNavigationHelper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(OrionClosedExperienceToComposeUiModelMapper orionClosedExperienceToComposeUiModelMapper, OrionClosedFacility orionClosedFacility, OrionFacilityInfo orionFacilityInfo) {
        orionClosedExperienceToComposeUiModelMapper.analyticsHelper.trackActionClosedExperienceClicked(orionClosedFacility);
        com.disney.wdpro.aligator.c navigator = orionClosedExperienceToComposeUiModelMapper.navigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(orionClosedExperienceToComposeUiModelMapper.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(orionFacilityInfo)));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel invoke(@NotNull final OrionClosedFacility experience, @NotNull OrionTipBoardScreenContent screenContent) {
        TextWithAccessibility text;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Map closedExperienceStates = screenContent.getClosedExperienceStates();
        final OrionFacilityInfo orionFacilityInfo = new OrionFacilityInfo(experience.getId(), experience.getType(), null, 4, null);
        MAImageAssetType mAResourceImage = experience.getImageUrl().length() == 0 ? new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null) : new MAImageAssetType.MAImageUrl(experience.getImageUrl(), Integer.valueOf(R.drawable.ic_avatar_default_square), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        String name = experience.getName();
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) closedExperienceStates.get(experience.getReason());
        if (orionTextWithIcon == null || (text = orionTextWithIcon.getText()) == null) {
            OrionTextWithIcon orionTextWithIcon2 = (OrionTextWithIcon) closedExperienceStates.get("CLOSED");
            text = orionTextWithIcon2 != null ? orionTextWithIcon2.getText() : TextWithAccessibility.Companion.empty();
        }
        return new OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel(new OrionTipBoardExperienceCardDataConfig(new OrionExperienceHeaderDetailsContentConfig(mAResourceImage, name, "", text, (g3) null, (g3) null, 48, (DefaultConstructorMarker) null), CollectionsKt.emptyList(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.a
            public final Object invoke() {
                return OrionClosedExperienceToComposeUiModelMapper.invoke$lambda$0(this.a, experience, orionFacilityInfo);
            }
        }), orionFacilityInfo);
    }
}
