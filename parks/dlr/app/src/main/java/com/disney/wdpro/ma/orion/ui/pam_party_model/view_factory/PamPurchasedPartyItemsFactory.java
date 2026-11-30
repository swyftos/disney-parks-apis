package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContent;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyItemsFactory;", "", "getShowPartyGuestHeading", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "guestHeading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getShowPartyGuestItems", "", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "showPartyGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamPurchasedPartyItemsFactory {
    @NotNull
    MADiffUtilAdapterItem getShowPartyGuestHeading(@NotNull TextWithAccessibility guestHeading);

    @NotNull
    List<MADiffUtilAdapterItem> getShowPartyGuestItems(@NotNull PamPurchasedPartyModalScreenContent content, @Nullable List<ShowPartyGuests> showPartyGuests);
}
