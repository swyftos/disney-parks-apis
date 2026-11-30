package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.api.lexvas.AffiliationIdsRequestData;
import com.disney.wdpro.secommerce.api.lexvas.AffiliationsIdsResponseEvent;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class SpecialEventsInteractorImpl extends SpecialEventsBaseInteractor implements SpecialEventsInteractor {

    public class BrickItemComparators implements Comparator<BrickItem> {
        public BrickItemComparators() {
        }

        @Override // java.util.Comparator
        public int compare(BrickItem brickItem, BrickItem brickItem2) {
            int iCompare = Boolean.compare(brickItem2.isSellable(), brickItem.isSellable());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Boolean.compare(brickItem2.isSoldOut(), brickItem.isSoldOut());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Boolean.compare(brickItem2.isComingSoon(), brickItem.isComingSoon());
            return iCompare3 != 0 ? iCompare3 : brickItem.getEventEndDate().compareTo(brickItem2.getEventEndDate());
        }
    }

    @Inject
    public SpecialEventsInteractorImpl(SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventsApiClient specialEventsApiClient, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, AuthenticationManager authenticationManager, x xVar, ProfileManager profileManager, SpecialEventCommerceDataManager specialEventCommerceDataManager, ItineraryApiClient itineraryApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        super(specialEventCommerceResourceProvider, specialEventsApiClient, specialEventCommerceConfiguration, profileManager, authenticationManager, xVar, specialEventCommerceDataManager, itineraryApiClient, remoteConfiguration, aVar, globalResourceManager, cBCommerceSpecialEventsManager);
        this.specialEventsApiClient = specialEventsApiClient;
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor
    public AffiliationsIdsResponseEvent fetchAllowedAffiliationsList() {
        AffiliationsIdsResponseEvent affiliationsIdsResponseEvent = new AffiliationsIdsResponseEvent();
        try {
            affiliationsIdsResponseEvent.setResult(this.specialEventsApiClient.getAllowedAffiliationIds(AffiliationIdsRequestData.builder().storeId(this.specialEventCommerceConfiguration.getThemePark().getDisneyMobileStoreId()).destination(this.specialEventCommerceConfiguration.getThemePark().getDisneyStoreId()).category(AnalyticsContextData.SE_EVENTS_LIST).marketable(true).sellableOnDate(this.specialEventCommerceConfiguration.getTicketSalesSellableDate() != null ? DateTimeUtil.getFormattedCalendar(this.specialEventCommerceConfiguration.getTicketSalesSellableDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale) : null).build()));
            return affiliationsIdsResponseEvent;
        } catch (Exception e) {
            e.getMessage();
            affiliationsIdsResponseEvent.setException(e);
            return affiliationsIdsResponseEvent;
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor
    public SpecialEventsResponseEvent fetchData(String str, AffiliationIdsResponse affiliationIdsResponse) {
        return fetchSpecialEventsSynchronously(str, affiliationIdsResponse);
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor
    public BrickItemComparators getBrickItemComparator() {
        return new BrickItemComparators();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor
    public List<String> getUserAffiliationList() {
        return this.specialEventCommerceDataManager.getUserAffiliationList();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }
}
