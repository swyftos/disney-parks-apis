package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketModsUpgradesDataManager {
    boolean addChangeGuest();

    Map<String, Affiliation> getAffiliations();

    GroupingResponse.ModsCMSContent getCmsContent();

    int getCurrentDaysRemaining();

    String getCurrentFlexCurrentSelectionForUpgrades();

    EligibleProduct getCurrentSelectedEligibleProduct();

    String getDaysRemainingStickyBarText();

    Map<String, String> getGroupingMap();

    ListOfEntitlementsResponse getListOfEntitlementsResponse();

    int getNumberOfDays();

    int getOriginalDaysRemaining();

    EligibleProduct getOriginalEligibleProduct();

    List<Schedule> getParkHours(Date date, String str);

    List<PricingPerSku> getPricingPerSku();

    String getSelectedEntitlement();

    EntitlementData getSelectedEntitlementData();

    TreeSet<String> getUnavailableDates();

    boolean isApUpgradable();

    boolean isOriginalSelection();

    boolean isPeachEnabled(ModsDataContainer modsDataContainer);

    boolean isReservationRequired();

    boolean isTicketExpired();

    boolean isTicketModifiable();

    boolean isUpgradable();

    void setAddChangeGuest(boolean z);

    void setCmsContent(GroupingResponse.ModsCMSContent modsCMSContent);

    void setCurrentDaysRemaining(int i);

    void setCurrentFlexCurrentSelectionForUpgrades(String str);

    void setCurrentSelectedEligibleProduct(EligibleProduct eligibleProduct);

    void setDaysRemainingStickyBarText(String str);

    void setGroupingMap(Map<String, String> map);

    void setListOfEntitlementsResponse(ListOfEntitlementsResponse listOfEntitlementsResponse);

    void setOriginalEligibleProduct(EligibleProduct eligibleProduct);

    void setPricingPerSku(List<PricingPerSku> list);

    void setSelectedEntitlement(String str);

    void setUnavailableDates(TreeSet<String> treeSet);
}
