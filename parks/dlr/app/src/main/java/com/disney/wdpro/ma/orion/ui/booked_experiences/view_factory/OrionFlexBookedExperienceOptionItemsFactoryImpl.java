package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.orion.cms.R;
import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionFlexBookedExperienceOptionItemsFactoryImpl;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;", "optionViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "customAssetColorHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "content", "", "isCurrentlyOffered", "canModify", "canRedeem", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "ctaHandlers", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getCtaViewItems", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;ZZZLcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/commons/n;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexBookedExperienceOptionItemsFactoryImpl implements OrionBookedExperienceOptionItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final CustomAssetColorHelper customAssetColorHelper;

    @NotNull
    private final OrionBookedExperienceOptionViewTypeProvider optionViewTypeProvider;

    @NotNull
    private final n parkAppConfiguration;

    @Inject
    public OrionFlexBookedExperienceOptionItemsFactoryImpl(@NotNull OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(orionBookedExperienceOptionViewTypeProvider, "optionViewTypeProvider");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customAssetColorHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.optionViewTypeProvider = orionBookedExperienceOptionViewTypeProvider;
        this.customAssetColorHelper = customAssetColorHelper;
        this.parkAppConfiguration = nVar;
    }

    @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperienceOptionItemsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> getCtaViewItems(@NotNull OrionBookedExperienceModalScreenContent content, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @NotNull OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers ctaHandlers) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ctaHandlers, "ctaHandlers");
        ArrayList arrayList = new ArrayList();
        if ((ctaHandlers instanceof OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers ? (OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers) ctaHandlers : null) != null) {
            OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers geniePlusLightningLaneCtaHandlers = (OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers) ctaHandlers;
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getGetDetailsFlex().getOptionText(), content.getGetDetailsFlex().getAsset(), true, geniePlusLightningLaneCtaHandlers.getDetailsHandler()));
            if (canModify) {
                arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getModifyPlanFlex().getOptionText(), content.getModifyPlanFlex().getAsset(), true, geniePlusLightningLaneCtaHandlers.getModifyPlanHandler()));
            }
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getCancelPlan().getOptionText(), content.getCancelPlan().getAsset(), true, geniePlusLightningLaneCtaHandlers.getCancelPlanHandler()));
            if (Intrinsics.areEqual(this.parkAppConfiguration.h(), "DLR") && canRedeem && content.getRedeem() != null) {
                OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider = this.optionViewTypeProvider;
                OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption redeem = content.getRedeem();
                Intrinsics.checkNotNull(redeem);
                TextWithAccessibility optionText = redeem.getOptionText();
                OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption redeem2 = content.getRedeem();
                Intrinsics.checkNotNull(redeem2);
                arrayList.add(orionBookedExperienceOptionViewTypeProvider.getBookedExperienceOptionViewType(optionText, redeem2.getAsset(), true, geniePlusLightningLaneCtaHandlers.getRedeemHandler()));
            }
            Triple triple = isCurrentlyOffered ? new Triple(content.getBookForAnotherGuest().getOptionText(), content.getBookForAnotherGuest().getAsset(), geniePlusLightningLaneCtaHandlers.getBookForAnotherGuestHandler()) : new Triple(content.getGeniePlusNotCurrentlyOffered().getOptionText(), this.customAssetColorHelper.getPeptasiaIconWithColor(content.getGeniePlusNotCurrentlyOffered().getAsset(), R.color.hyperion_cool_gray_700), (Object) null);
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType((TextWithAccessibility) triple.component1(), (MAAssetType) triple.component2(), isCurrentlyOffered, (Function0) triple.component3()));
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getViewMyDayFlex().getOptionText(), content.getViewMyDayFlex().getAsset(), true, geniePlusLightningLaneCtaHandlers.getViewMyDayHandler()));
        }
        return CollectionsKt.toList(arrayList);
    }
}
