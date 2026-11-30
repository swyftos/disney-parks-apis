package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H&J\b\u0010\u0010\u001a\u00020\u0011H&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u0017\u001a\u00020\u000bH&J\b\u0010\u0018\u001a\u00020\u000bH&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013H'¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "initPartyManager", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "needsGenieGuests", "ineligibleGuests", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", MooPath.PATH_GUEST, "getAllSelectableGuestsCount", "", "getNotEligibleGuests", "", "getActiveGuestId", "isGuestSelected", "getGuest", "hasSelectedGuests", "isAllGuestsSelected", "getNeedsGeniePlusGuests", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyManager extends OrionPartyManagerAccessibility {
    @Nullable
    String getActiveGuestId();

    int getAllSelectableGuestsCount();

    @Nullable
    OrionPartySelectUIModel getGuest(@NotNull String guestId);

    @Deprecated(message = "No longer need to separate needsGenieGuests from ineligibleGuests")
    @NotNull
    Set<OrionPartyUIModel> getNeedsGeniePlusGuests();

    @NotNull
    Set<OrionPartySelectUIModel> getNotEligibleGuests();

    boolean hasSelectedGuests();

    @Deprecated(message = "No longer need to separate needsGenieGuests from ineligibleGuests")
    void initPartyManager(@NotNull List<OrionPartySelectUIModel> eligibleGuests, @NotNull List<OrionPartySelectUIModel> needsGenieGuests, @NotNull List<OrionPartySelectUIModel> ineligibleGuests);

    boolean isAllGuestsSelected();

    boolean isGuestSelected(@NotNull OrionPartySelectUIModel guest);

    @NotNull
    OrionPartySelectUIModel selectGuest(@NotNull OrionPartySelectUIModel guest);

    @NotNull
    OrionPartySelectUIModel selectGuest(@NotNull String guestId, boolean isSelected);

    void setAllPartyMembers(boolean isSelected);
}
