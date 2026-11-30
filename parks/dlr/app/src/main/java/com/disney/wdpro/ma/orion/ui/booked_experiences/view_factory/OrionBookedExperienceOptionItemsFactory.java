package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionItemsFactory;", "", "getCtaViewItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "isCurrentlyOffered", "", "canModify", "canRedeem", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionBookedExperienceOptionItemsFactory {
    @NotNull
    List<MADiffUtilAdapterItem> getCtaViewItems(@NotNull OrionBookedExperienceModalScreenContent content, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @NotNull OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers ctaHandlers);
}
