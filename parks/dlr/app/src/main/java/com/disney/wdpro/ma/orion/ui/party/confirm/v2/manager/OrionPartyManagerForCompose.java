package com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\nH&J\b\u0010\u0011\u001a\u00020\nH&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics;", "init", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "ineligibleGuests", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", "getSelectedCount", "", "hasGuestSelected", "isAllSelected", "getSelectedGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "getNotSelectedGuests", "getNotEligibleGuests", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyManagerForCompose extends OrionPartyDemographics {
    @NotNull
    Set<OrionPartyUIModel> getNotEligibleGuests();

    @NotNull
    Set<OrionPartyUIModel> getNotSelectedGuests();

    int getSelectedCount();

    @NotNull
    Set<OrionPartyUIModel> getSelectedGuests();

    boolean hasGuestSelected();

    void init(@NotNull List<OrionPartySelectUIModel> eligibleGuests, @NotNull List<OrionPartySelectUIModel> ineligibleGuests);

    boolean isAllSelected();

    void selectGuest(@NotNull String guestId, boolean isSelected);

    void setAllPartyMembers(boolean isSelected);
}
