package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.business.b;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class TicketModsUpgradesDataManagerImpl implements TicketModsUpgradesDataManager {
    protected boolean addChangeGuest;
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    protected GroupingResponse.ModsCMSContent cmsContent;
    protected int currentDaysRemaining;
    protected String currentFlexCurrentSelectionForUpgrades;
    protected EligibleProduct currentSelectedEligibleProduct;
    protected String daysRemainingStickyBarText;
    protected Map<String, String> groupingMap;
    protected ListOfEntitlementsResponse listOfEntitlementsResponse;
    protected ModsDataContainer modsDataContainer;
    protected EligibleProduct originalEligibleProduct;
    protected ParkHoursScheduleRepository parkHoursScheduleRepository;
    protected List<PricingPerSku> pricingPerSku;
    protected RemoteConfiguration remoteConfiguration;
    protected String selectedEntitlement;
    protected TreeSet<String> unavailableDates;

    @Inject
    public TicketModsUpgradesDataManagerImpl(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ParkHoursScheduleRepository parkHoursScheduleRepository) {
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.parkHoursScheduleRepository = parkHoursScheduleRepository;
    }

    public static /* synthetic */ boolean a(String str, Schedule schedule) {
        return (schedule.getType() == Schedule.ScheduleType.OPERATING && schedule.getFacilityId().split(TicketCommerceConstants.PRODUCT_STRING_JOINER_SEMI_COLON)[0].equals(str)) ? false : true;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean addChangeGuest() {
        return this.addChangeGuest;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public Map<String, Affiliation> getAffiliations() {
        Map<String, Affiliation> affiliations;
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        return (listOfEntitlementsResponse == null || (affiliations = listOfEntitlementsResponse.getAffiliations()) == null) ? Collections.EMPTY_MAP : affiliations;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public GroupingResponse.ModsCMSContent getCmsContent() {
        return this.cmsContent;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public int getCurrentDaysRemaining() {
        int i = this.currentDaysRemaining;
        return i == 0 ? getOriginalDaysRemaining() : i;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public String getCurrentFlexCurrentSelectionForUpgrades() {
        return this.currentFlexCurrentSelectionForUpgrades;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public EligibleProduct getCurrentSelectedEligibleProduct() {
        EligibleProduct eligibleProduct = this.currentSelectedEligibleProduct;
        return eligibleProduct == null ? this.originalEligibleProduct : eligibleProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public String getDaysRemainingStickyBarText() {
        return this.daysRemainingStickyBarText;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public Map<String, String> getGroupingMap() {
        return this.groupingMap;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public ListOfEntitlementsResponse getListOfEntitlementsResponse() {
        return this.listOfEntitlementsResponse;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public int getNumberOfDays() {
        return getCurrentSelectedEligibleProduct().getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public int getOriginalDaysRemaining() {
        EntitlementData selectedEntitlementData = getSelectedEntitlementData();
        if (selectedEntitlementData == null || y.b(selectedEntitlementData.getDaysRemaining())) {
            return 0;
        }
        return Integer.valueOf(selectedEntitlementData.getDaysRemaining()).intValue();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public EligibleProduct getOriginalEligibleProduct() {
        return this.originalEligibleProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public List<Schedule> getParkHours(Date date, final String str) {
        if (date == null) {
            return null;
        }
        ArrayList arrayListJ = q1.j(this.parkHoursScheduleRepository.findParkHours(date));
        if (arrayListJ != null) {
            arrayListJ.removeIf(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.ui.managers.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return TicketModsUpgradesDataManagerImpl.a(str, (Schedule) obj);
                }
            });
            arrayListJ.sort(Comparator.comparingLong(new b()));
        }
        return arrayListJ;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public List<PricingPerSku> getPricingPerSku() {
        return this.pricingPerSku;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public String getSelectedEntitlement() {
        return this.selectedEntitlement;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public EntitlementData getSelectedEntitlementData() {
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        if (listOfEntitlementsResponse == null) {
            return null;
        }
        for (EntitlementData entitlementData : listOfEntitlementsResponse.getEntitlements()) {
            if (entitlementData.getVisualId().equalsIgnoreCase(this.selectedEntitlement)) {
                return entitlementData;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public TreeSet<String> getUnavailableDates() {
        return this.unavailableDates;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isApUpgradable() {
        if (getSelectedEntitlementData() == null) {
            return false;
        }
        return getSelectedEntitlementData().isUpgradable();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isOriginalSelection() {
        return this.originalEligibleProduct.equals(this.currentSelectedEligibleProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isPeachEnabled(ModsDataContainer modsDataContainer) {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPeachAndroid", String.class), false) && modsDataContainer.isPeachEnabled();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isReservationRequired() {
        ProductInstance productInstance;
        EntitlementData selectedEntitlementData = getSelectedEntitlementData();
        if (selectedEntitlementData == null) {
            return false;
        }
        Map productInstances = this.listOfEntitlementsResponse.getProductInstances();
        String productInstanceId = selectedEntitlementData.getProductInstanceId();
        if (productInstances != null && (productInstance = (ProductInstance) productInstances.get(productInstanceId)) != null && productInstance.getFeatureIds().d()) {
            Iterator it = ((List) productInstance.getFeatureIds().c()).iterator();
            while (it.hasNext()) {
                if (TicketCommerceConstants.RESERVATION_REQUIRED_FEATURE.equalsIgnoreCase((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isTicketExpired() {
        if (getSelectedEntitlementData() == null) {
            return false;
        }
        return EntitlementData.Status.EXPIRED.equals(getSelectedEntitlementData().getStatus());
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isTicketModifiable() {
        if (getSelectedEntitlementData() == null) {
            return false;
        }
        return getSelectedEntitlementData().isModifiable();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public boolean isUpgradable() {
        EntitlementData selectedEntitlementData = getSelectedEntitlementData();
        if (selectedEntitlementData == null) {
            return false;
        }
        return selectedEntitlementData.isTicketUpgradeable();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setAddChangeGuest(boolean z) {
        this.addChangeGuest = z;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setCmsContent(GroupingResponse.ModsCMSContent modsCMSContent) {
        this.cmsContent = modsCMSContent;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setCurrentDaysRemaining(int i) {
        this.currentDaysRemaining = i;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setCurrentFlexCurrentSelectionForUpgrades(String str) {
        this.currentFlexCurrentSelectionForUpgrades = str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setCurrentSelectedEligibleProduct(EligibleProduct eligibleProduct) {
        this.currentSelectedEligibleProduct = eligibleProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setDaysRemainingStickyBarText(String str) {
        this.daysRemainingStickyBarText = str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setGroupingMap(Map<String, String> map) {
        this.groupingMap = map;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setListOfEntitlementsResponse(ListOfEntitlementsResponse listOfEntitlementsResponse) {
        this.listOfEntitlementsResponse = listOfEntitlementsResponse;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setOriginalEligibleProduct(EligibleProduct eligibleProduct) {
        this.originalEligibleProduct = eligibleProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setPricingPerSku(List<PricingPerSku> list) {
        this.pricingPerSku = list;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setSelectedEntitlement(String str) {
        this.selectedEntitlement = str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager
    public void setUnavailableDates(TreeSet<String> treeSet) {
        this.unavailableDates = treeSet;
    }
}
