package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface PartySelectInteractor {

    public static class PartySelectData {
        private String partySelectButton;
        private String partySelectTitle;
        private String selectedEntitlement;
        private List<SelectableGuestItem> selectedGuestItems;
        private List<SelectableGuestItem> unselectedGuestItems;

        PartySelectData(String str, List<SelectableGuestItem> list, List<SelectableGuestItem> list2, String str2, String str3) {
            this.selectedEntitlement = str;
            this.selectedGuestItems = list;
            this.unselectedGuestItems = list2;
            this.partySelectButton = str2;
            this.partySelectTitle = str3;
        }

        public String getPartySelectButton() {
            return this.partySelectButton;
        }

        public String getPartySelectTitle() {
            return this.partySelectTitle;
        }

        public String getSelectedEntitlement() {
            return this.selectedEntitlement;
        }

        public List<SelectableGuestItem> getSelectedGuestItems() {
            return this.selectedGuestItems;
        }

        public List<SelectableGuestItem> getUnselectedGuestItems() {
            return this.unselectedGuestItems;
        }
    }

    public static class PartySelectResponseEvent extends t<PartySelectData> {
    }

    @UIEvent
    PartySelectResponseEvent fetchData();

    ListOfEntitlementsResponse getListOfEntitlementsResponse();

    ModsDataContainer getModsDataContainer();

    String getNumberOfDays();

    List<SelectableGuestItem> getOriginalSelectedGuests();

    PartySelectData getPersistedPartySelectGuestList();

    String getSelectedEntitlement();

    EntitlementData getSelectedEntitlementData();

    String getSelectedTicketName();

    void init(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, int i);

    boolean isFlex();

    void persistPartySelectGuestList(PartySelectData partySelectData);

    void setSelectedEntitlement(String str);
}
