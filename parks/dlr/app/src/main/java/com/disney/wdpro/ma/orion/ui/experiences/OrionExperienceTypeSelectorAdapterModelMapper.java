package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTypeSelectorDelegateAdapter;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceTypeSelectorAdapterModelMapper;", "", "<init>", "()V", "getExperienceTypeSelectorAdapterModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "parkId", "", "initialTabType", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "experienceTypeSelected", "Lkotlin/Function1;", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceTypeSelectorAdapterModelMapper {
    public static final int $stable = 0;

    @Inject
    public OrionExperienceTypeSelectorAdapterModelMapper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExperienceTypeSelectorAdapterModel$lambda$0(Function1 function1, OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType) {
        function1.invoke(experienceTypeSelectorTabType);
        return Unit.INSTANCE;
    }

    @NotNull
    public final OrionExperienceTypeSelectorDelegateAdapter.Model getExperienceTypeSelectorAdapterModel(@NotNull OrionTipBoardScreenContent screenContent, @NotNull String parkId, @NotNull OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType initialTabType, @NotNull final Function1<? super OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType, Unit> experienceTypeSelected) {
        MAColorType mAResourceColor;
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(initialTabType, "initialTabType");
        Intrinsics.checkNotNullParameter(experienceTypeSelected, "experienceTypeSelected");
        OrionTipBoardScreenContent.ParksThemeConfigContent parksThemeConfigContent = (OrionTipBoardScreenContent.ParksThemeConfigContent) screenContent.getParksThemeConfig().get(parkId);
        if (parksThemeConfigContent == null || (mAResourceColor = parksThemeConfigContent.getTabTextColor()) == null) {
            mAResourceColor = new MAColorType.MAResourceColor(R.color.black);
        }
        MAColorType mAColorType = mAResourceColor;
        return new OrionExperienceTypeSelectorDelegateAdapter.Model(new MAColorType.MAResourceColor(R.color.hyperion_slate_600), mAColorType, mAColorType, initialTabType, CollectionsKt.listOf(new OrionExperienceTypeSelectorDelegateAdapter.ExperienceSelectorTypeData[]{new OrionExperienceTypeSelectorDelegateAdapter.ExperienceSelectorTypeData(screenContent.getEntitlementOfferGroupsContent().getExperiences().getTabTitle(), OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES), new OrionExperienceTypeSelectorDelegateAdapter.ExperienceSelectorTypeData(screenContent.getEntitlementOfferGroupsContent().getDining().getTabTitle(), OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.DINING)}), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.o
            public final Object invoke(Object obj) {
                return OrionExperienceTypeSelectorAdapterModelMapper.getExperienceTypeSelectorAdapterModel$lambda$0(experienceTypeSelected, (OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType) obj);
            }
        });
    }
}
