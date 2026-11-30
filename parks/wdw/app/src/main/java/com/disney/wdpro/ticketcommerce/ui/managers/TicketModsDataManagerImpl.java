package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.body.ModificationsProductsRequestData;
import java.text.SimpleDateFormat;
import java.util.HashSet;

/* JADX INFO: loaded from: classes28.dex */
public class TicketModsDataManagerImpl extends TicketCommerceDataManagerImpl implements TicketCommerceDataManager {
    protected CouchbaseResourceManager couchbaseResourceManager;
    protected DisneyThemePark disneyThemePark;
    protected ImportantDetailsInteractor importantDetailsInteractor;
    protected TicketModsScriptletApiClient ticketModsScriptletApiClient;

    public TicketModsDataManagerImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, TicketModsScriptletApiClient ticketModsScriptletApiClient, ImportantDetailsInteractor importantDetailsInteractor, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar);
        this.ticketModsScriptletApiClient = ticketModsScriptletApiClient;
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.importantDetailsInteractor = importantDetailsInteractor;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    public ModificationsProductsRequestData getModificationRequest(EligibleProduct eligibleProduct, String str, String str2, HashSet<String> hashSet) {
        return new ModificationsProductsRequestData(this.disneyThemePark.getDisneyMobileStoreId(), new SimpleDateFormat("yyyy-MM-dd").format(eligibleProduct.getValidityStartDate()), eligibleProduct.getEntitlementMap(), str, str2, hashSet);
    }
}
