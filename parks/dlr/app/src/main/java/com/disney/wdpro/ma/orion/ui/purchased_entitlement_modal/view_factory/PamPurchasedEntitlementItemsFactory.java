package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifiableProductData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&JX\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactory;", "", "getBookedStatusItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "groups", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "getCtaViewItems", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "externalBenefitList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay$DomainExternalBenefits;", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifiableProductData;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamPurchasedEntitlementItemsFactory {
    @NotNull
    List<MADiffUtilAdapterItem> getBookedStatusItems(@NotNull PamPurchasedEntitlementModalScreenContent content, @NotNull List<? extends PamPurchasedEntitlementModalBookedStatusGroup> groups);

    @NotNull
    List<MADiffUtilAdapterItem> getCtaViewItems(@NotNull PamPurchasedEntitlementModalScreenContent content, @NotNull PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers ctaHandlers, @Nullable List<? extends LightningLanePurchasedBannerDisplay.DomainExternalBenefits> externalBenefitList, @Nullable List<ModifiableProductData> modifiableProducts, @Nullable ModifyState modifyState, @Nullable List<String> onboardedGuestIds);
}
