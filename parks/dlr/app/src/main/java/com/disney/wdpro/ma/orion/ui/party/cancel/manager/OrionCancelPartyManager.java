package com.disney.wdpro.ma.orion.ui.party.cancel.manager;

import com.disney.wdpro.ma.orion.ui.party.cancel.model.OrionCancelPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0014\u001a\u00020\bH&J\b\u0010\u0015\u001a\u00020\u0010H&J\u0012\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\bH&J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\fH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "getSelectedParty", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "getUnselectedParty", "getEntireParty", "getSelectedPartyCount", "", "initPartyManager", "", "guestList", "", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/model/OrionCancelPartyUIModel;", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", "getTotalGuestCount", "hasSelectedGuests", "isAllGuestsSelected", "selectedCount", "getGuest", "getSelectedGuestsPlanIds", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionCancelPartyManager extends OrionPartyManagerAccessibility {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isAllGuestsSelected$default(OrionCancelPartyManager orionCancelPartyManager, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isAllGuestsSelected");
        }
        if ((i2 & 1) != 0) {
            i = orionCancelPartyManager.getSelectedPartyCount();
        }
        return orionCancelPartyManager.isAllGuestsSelected(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    Set<OrionPartyUIModel> getEntireParty();

    @Nullable
    OrionCancelPartyUIModel getGuest(@NotNull String guestId);

    @NotNull
    List<String> getSelectedGuestsPlanIds();

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    Set<OrionPartyUIModel> getSelectedParty();

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    int getSelectedPartyCount();

    int getTotalGuestCount();

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    Set<OrionPartyUIModel> getUnselectedParty();

    boolean hasSelectedGuests();

    void initPartyManager(@NotNull List<OrionCancelPartyUIModel> guestList);

    boolean isAllGuestsSelected(int selectedCount);

    @NotNull
    OrionCancelPartyUIModel selectGuest(@NotNull String guestId, boolean isSelected);

    void setAllPartyMembers(boolean isSelected);
}
