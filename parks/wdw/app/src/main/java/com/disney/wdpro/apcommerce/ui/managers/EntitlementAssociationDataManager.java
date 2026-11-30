package com.disney.wdpro.apcommerce.ui.managers;

import android.os.Bundle;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.exceptions.ApRequiredJsonKeyNotFoundException;
import com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.tms.EntitlementRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AssignedGuest;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes33.dex */
public abstract class EntitlementAssociationDataManager extends EvasBaseDataManager {
    private static final String LIST_OF_ENTITLEMENTS_RESPONSE = "listOfEntitlementsResponse";
    protected String selectedVisualIdForAssociation;
    protected SortedMap<String, String> selectedVisualIdToBaseProductInstanceIdMap;
    protected NavigableMap<String, String> selectedVisualIdToProductInstanceIdMap;

    protected EntitlementAssociationDataManager(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar) {
        super(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, avatarApiClient, authenticationManager, profileManager, xVar, remoteConfiguration, jVar);
    }

    private ListOfEntitlementsResponse getBundleResponse() {
        return this.bundle.getSerializable(LIST_OF_ENTITLEMENTS_RESPONSE);
    }

    private ListOfEntitlementsResponse getNetworkResponse(FetchDataAccessor.FetchConfig fetchConfig) throws JsonParseException, IOException {
        EntitlementRequestData.Builder builderSellableOnDate = EntitlementRequestData.builder().ownerId(this.authenticationManager.getUserSwid()).storeId(this.apCommerceConfiguration.getThemePark().getDisneyMobileStoreId()).contextId(this.apCommerceConfiguration.getThemePark().getContextId()).destination(this.apCommerceConfiguration.getThemePark().getDisneyThemeParkKey()).useEnv2(this.apCommerceConfiguration.useEnv2()).sellableOnDate(this.sellableOnDate);
        if (fetchConfig != null) {
            fetchConfig.configure(builderSellableOnDate);
        }
        return this.ticketsAndPassesTmsApiClient.getListOfEntitlementsResponse(builderSellableOnDate.build());
    }

    private void parseBaseResponse(ListOfEntitlementsResponse listOfEntitlementsResponse, ResponseEvent responseEvent) throws ApRequiredJsonKeyNotFoundException {
        handleDataErrors(listOfEntitlementsResponse);
        parseResponse(listOfEntitlementsResponse, responseEvent);
    }

    public void deselectAll() {
        this.selectedVisualIdToProductInstanceIdMap.clear();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor
    public ResponseEvent fetchData(FetchDataAccessor.FetchConfig fetchConfig) throws JsonParseException {
        ListOfEntitlementsResponse networkResponse;
        onPreFetchData();
        ResponseEvent newResponseEvent = getNewResponseEvent();
        if (!this.updateFetchedData) {
            return recreateResponse();
        }
        clearCachedData();
        Bundle bundle = this.bundle;
        if (bundle == null || !(bundle.getSerializable(LIST_OF_ENTITLEMENTS_RESPONSE) instanceof ListOfEntitlementsResponse) || fetchConfig == null || !fetchConfig.shouldUseCacheData()) {
            networkResponse = null;
        } else {
            networkResponse = getBundleResponse();
            this.bundle.clear();
        }
        if (networkResponse == null) {
            try {
                networkResponse = getNetworkResponse(fetchConfig);
            } catch (IOException | JsonParseException e) {
                newResponseEvent.setException(e);
                this.updateFetchedData = true;
                return newResponseEvent;
            }
        }
        try {
            parseBaseResponse(networkResponse, newResponseEvent);
            this.updateFetchedData = false;
            return newResponseEvent;
        } catch (ApRequiredJsonKeyNotFoundException e2) {
            newResponseEvent.setException(e2);
            this.updateFetchedData = true;
            return newResponseEvent;
        }
    }

    protected Guest.Builder getGuestName(EntitlementData entitlementData) {
        if (!entitlementData.getAssignedGuest().d()) {
            return new Guest.Builder("", "");
        }
        AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
        return new Guest.Builder((String) assignedGuest.getFirstName().g((String) this.profile.getName().getFirstName().g("")), (String) assignedGuest.getLastName().g((String) this.profile.getName().getLastName().g("")));
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected List<String> getSelectedProductInstanceIdList() {
        return q1.j(this.selectedVisualIdToProductInstanceIdMap.values());
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public SelectedTicketProducts getSelectedTicketProducts(ProductCategoryType productCategoryType) {
        Map<String, Price> cumulativePricing = getCumulativePricing();
        WebStoreId webStoreIdFindById = WebStoreId.findById(this.apCommerceConfiguration.getThemePark().getDisneyMobileStoreId());
        DestinationId destinationId = new DestinationId(this.apCommerceConfiguration.getThemePark().getDestinationId());
        SelectedTicketProducts.Builder builder = new SelectedTicketProducts.Builder();
        ArrayList arrayListI = q1.i();
        HashSet hashSetG = w2.g();
        Map<String, List<String>> mapT = t1.t();
        String str = "total_price";
        builder.setCombinedTotal(cumulativePricing.get("total_price")).setCombinedSubtotal(cumulativePricing.get("subtotal_price")).setCombinedTax(cumulativePricing.get("tax_price")).setTotalMonthlyPrice(cumulativePricing.get("monthly_price")).setTotalDownForMonthlyOption(cumulativePricing.get("down_payment")).setSessionId(this.sessionId).setWebStoreId(webStoreIdFindById).setDestinationId(destinationId).setDtiStoreId(this.apCommerceConfiguration.getThemePark().getContextId()).setSellableOnDate(this.sellableOnDate).setProductCategoryType(productCategoryType);
        Iterator<Map.Entry<String, String>> it = this.selectedVisualIdToProductInstanceIdMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            ProductInstance productInstance = this.productInstanceMap.get(value);
            DisplayNames displayNamesMakeDisplayNames = makeDisplayNames(productInstance);
            Map<String, Price> perItemPriceMap = getPerItemPriceMap(key, value);
            Price price = perItemPriceMap.get("subtotal_price");
            Price price2 = perItemPriceMap.get("tax_price");
            Price price3 = perItemPriceMap.get(str);
            Iterator<Map.Entry<String, String>> it2 = it;
            Price price4 = perItemPriceMap.get("monthly_price");
            arrayListI.add(new SelectedTicketProducts.SelectedTicketProduct.Builder().setTicketDisplayNames(displayNamesMakeDisplayNames).setTicketPricing(new Pricing(price.getValue(), price2.getValue(), price3.getValue(), new BigDecimal(BigInteger.ZERO), productInstance.getPricing().d() ? ((com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing) productInstance.getPricing().c()).getCurrency() : Price.SupportedCurrency.USD.getCurrency().getCurrencyCode(), true)).setProductInstanceId(productInstance.getId()).setEntitlementId(key).setMonthlyPrice(price4).setDownPayment(perItemPriceMap.get("down_payment")).setCategoryId(getCategoryId()).build());
            Iterable<String> iterable = (List) productInstance.getPolicyIds().g(q1.i());
            mapT.put(((DisplayNames.TicketTitle) displayNamesMakeDisplayNames.getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT), getPolicyIdsFromGroup(iterable, "Terms of Use"));
            hashSetG.addAll(getPolicyIdsFromGroup(getPolicyIdsWithoutReservationRestriction(iterable), "Guest Policy"));
            it = it2;
            str = str;
        }
        builder.addPolicyWithLocation(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS, getPolicyStringWithHeaders(mapT));
        builder.addPolicyWithLocation(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS, getPolicyString(hashSetG));
        Iterator it3 = arrayListI.iterator();
        while (it3.hasNext()) {
            builder.addSelectedTicketProduct((SelectedTicketProducts.SelectedTicketProduct) it3.next());
        }
        return builder.build();
    }

    protected abstract void handleDataErrors(ListOfEntitlementsResponse listOfEntitlementsResponse);

    protected Guest makeGuest(EntitlementData entitlementData) {
        Guest.Builder guestName = getGuestName(entitlementData);
        guestName.setConnectedGuest(entitlementData.getPrimaryGuest().d() && !this.authenticationManager.getUserSwid().equals(entitlementData.getPrimaryGuest().h()));
        if (entitlementData.getAssignedGuest().d()) {
            AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
            if (((String) assignedGuest.getProfileId().g("")).equals(this.authenticationManager.getUserSwid())) {
                guestName.setLoggedInUser(true);
                if (this.profile.getAvatar() != null) {
                    guestName.withAvatarUrl(this.profile.getAvatar().getImageAvatar());
                }
            } else if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW) {
                Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClient.retrieveAvatarByIdSync(((String) assignedGuest.getAvatarId().g("")) + ";entityType=Avatar");
                String imageAvatar = avatarRetrieveAvatarByIdSync != null ? avatarRetrieveAvatarByIdSync.getImageAvatar() : "";
                guestName.addProfileInformation((String) assignedGuest.getProfileIdentifierType().g(""), (String) assignedGuest.getProfileId().g(""));
                guestName.withAvatarUrl(imageAvatar);
            }
        }
        return guestName.build();
    }

    protected void onPreFetchData() {
    }

    protected abstract void parseResponse(ListOfEntitlementsResponse listOfEntitlementsResponse, ResponseEvent responseEvent) throws ApRequiredJsonKeyNotFoundException;

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected boolean productMapContains(String str) {
        return false;
    }
}
