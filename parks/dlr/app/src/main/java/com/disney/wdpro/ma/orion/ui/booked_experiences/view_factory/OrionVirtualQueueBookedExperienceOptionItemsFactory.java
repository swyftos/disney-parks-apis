package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionVirtualQueueBookedExperienceOptionItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionItemsFactory;", "optionViewTypeProvider", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;", "customAssetColorHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;)V", "getCtaViewItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "isCurrentlyOffered", "", "canModify", "canRedeem", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionVirtualQueueBookedExperienceOptionItemsFactory implements OrionBookedExperienceOptionItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final CustomAssetColorHelper customAssetColorHelper;

    @NotNull
    private final OrionBookedExperienceOptionViewTypeProvider optionViewTypeProvider;

    @Inject
    public OrionVirtualQueueBookedExperienceOptionItemsFactory(@NotNull OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider, @NotNull CustomAssetColorHelper customAssetColorHelper) {
        Intrinsics.checkNotNullParameter(orionBookedExperienceOptionViewTypeProvider, "optionViewTypeProvider");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "customAssetColorHelper");
        this.optionViewTypeProvider = orionBookedExperienceOptionViewTypeProvider;
        this.customAssetColorHelper = customAssetColorHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperienceOptionItemsFactory
    @NotNull
    public List<MADiffUtilAdapterItem> getCtaViewItems(@NotNull OrionBookedExperienceModalScreenContent content, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @NotNull OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers ctaHandlers) {
        OrionBookedExperienceModalScreenContent.OrionBookedExperienceOption redeem;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ctaHandlers, "ctaHandlers");
        ArrayList arrayList = new ArrayList();
        if ((ctaHandlers instanceof OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers ? (OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers) ctaHandlers : null) != null) {
            OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers virtueQueueCtaHandlers = (OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers) ctaHandlers;
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getGetDetailsVQ().getOptionText(), content.getGetDetailsVQ().getAsset(), true, virtueQueueCtaHandlers.getDetailsHandler()));
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getLeaveQueue().getOptionText(), content.getLeaveQueue().getAsset(), true, virtueQueueCtaHandlers.getLeaveQueueHandler()));
            Function0<Unit> redeemHandler = virtueQueueCtaHandlers.getRedeemHandler();
            if (redeemHandler != null && (redeem = content.getRedeem()) != null) {
                arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(redeem.getOptionText(), redeem.getAsset(), true, redeemHandler));
            }
            Triple triple = isCurrentlyOffered ? new Triple(content.getJoinForAnotherGuest().getOptionText(), content.getJoinForAnotherGuest().getAsset(), virtueQueueCtaHandlers.getJoinAnotherGuestHandler()) : new Triple(content.getVirtualQueueNotAcceptingGuests().getOptionText(), this.customAssetColorHelper.getPeptasiaIconWithColor(content.getVirtualQueueNotAcceptingGuests().getAsset(), R.color.hyperion_cool_gray_700), (Object) null);
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType((TextWithAccessibility) triple.component1(), (MAAssetType) triple.component2(), isCurrentlyOffered, (Function0) triple.component3()));
            arrayList.add(this.optionViewTypeProvider.getBookedExperienceOptionViewType(content.getViewMyDayVQ().getOptionText(), content.getViewMyDayVQ().getAsset(), true, virtueQueueCtaHandlers.getViewMyDayHandler()));
        }
        return CollectionsKt.toList(arrayList);
    }
}
