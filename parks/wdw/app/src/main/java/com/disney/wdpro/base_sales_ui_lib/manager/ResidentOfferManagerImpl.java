package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.base_sales_ui_lib.model.Feature;
import com.disney.wdpro.base_sales_ui_lib.model.Offer;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.assemblerapi.model.ProductInstanceKey;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.ProductInstance;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketProductServiceResponse;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import com.google.common.collect.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes34.dex */
public class ResidentOfferManagerImpl implements ResidentOfferManager {
    protected static final String ANALYTICS_NA = "NA";
    protected static final Collection<AgeGroup> DEFAULT_AGE_GROUPS = Arrays.asList(AgeGroup.ADULT, AgeGroup.CHILD);
    private static final String EMPTY_STRING = "";
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private AuthenticationManager authenticationManager;
    private com.disney.wdpro.profile_ui.manager.ProfileManager profileManager;
    private final RemoteConfiguration remoteConfiguration;
    private Calendar selectedDate;
    private Offer selectedOffer;
    private ArrayList<String> userAffiliationIdList;
    private Set<Offer> residentOfferSet = w2.p(Offer.getComparator());
    private HashSet<String> affiliationFilteringList = new HashSet<>();
    private Collection<AgeGroup> ageGroups = DEFAULT_AGE_GROUPS;

    @Inject
    public ResidentOfferManagerImpl(com.disney.wdpro.profile_ui.manager.ProfileManager profileManager, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    public static /* synthetic */ Iterable a(Offer offer) {
        Objects.requireNonNull(offer);
        return offer.getProductTypeIds();
    }

    public static /* synthetic */ boolean b(Offer.TicketDay ticketDay) {
        return (ticketDay == null || ticketDay.getStartingFromPrice() == null || y.b(ticketDay.getStartingFromPrice().getCurrency())) ? false : true;
    }

    private boolean containsBlockOutDates(Offer offer) {
        return getBlockOutDatesFeature(offer).d();
    }

    public static /* synthetic */ TicketDay f(Offer.TicketDay ticketDay) {
        return new TicketDay(Boolean.valueOf(ticketDay.isTiered()), Integer.valueOf(ticketDay.getDay()), Price.priceFromCurrencyCode(ticketDay.getStartingFromPrice().getCurrency(), ticketDay.getStartingFromPrice().getSubtotal()), ticketDay.getCalendarId(), ticketDay.getPolicyIds());
    }

    private Offer findOfferById(final String str) {
        return (Offer) g0.q(this.residentOfferSet).p(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.d
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return ((Offer) obj).getOfferId().equals(str);
            }
        }).h();
    }

    private g0<Feature> getAllFeaturesFromOffer(Offer offer) {
        return g0.q(offer.getProductTypeList()).z(new k() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.g
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return ((Offer.ProductType) obj).getFeatureList();
            }
        });
    }

    private p<Feature> getBlockOutDatesFeature(Offer offer) {
        return p.b(getAllFeaturesFromOffer(offer).p(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.h
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return Feature.SUB_TYPE_BLOCKOUT_DATES.equals(((Feature) obj).getSubType());
            }
        }).h());
    }

    private p<Offer> getOfferByProductId(final String str) {
        return p.b((Offer) g0.q(this.residentOfferSet).p(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.b
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return ((Offer) obj).getProductTypeIds().contains(str);
            }
        }).h());
    }

    public static /* synthetic */ boolean i(String str, Offer offer) {
        Objects.requireNonNull(offer);
        return offer.getDiscountGroupId().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getResidentOfferListFromAffiliations$2(Offer offer) {
        return this.affiliationFilteringList.contains(offer.getAffiliationId());
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean areThereBlockOutDates(SelectedTicketProducts selectedTicketProducts) {
        p<Offer> offerByProductId = getOfferByProductId(selectedTicketProducts.getProductId());
        if (offerByProductId.d()) {
            return containsBlockOutDates(offerByProductId.c());
        }
        return false;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void clearSelectedOffer() {
        this.selectedOffer = null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean fetchAffiliations() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (y.b(userSwid)) {
            return false;
        }
        this.profileManager.fetchAffiliations(userSwid);
        return true;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Collection<AgeGroup> getAgeGroups() {
        return this.ageGroups;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public String getBlockOutDatesMessage(SelectedTicketProducts selectedTicketProducts) {
        p<Offer> offerByProductId = getOfferByProductId(selectedTicketProducts.getProductId());
        return offerByProductId.d() ? getBlockOutDatesMessage(offerByProductId.c()) : "";
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Offer getInitialOfferSelected() {
        ArrayList<String> arrayList;
        Offer offer = this.selectedOffer;
        if (offer != null) {
            return offer;
        }
        for (Offer offer2 : this.residentOfferSet) {
            String affiliationId = offer2.getAffiliationId();
            if (!AffiliationType.STD_GST.getId().equals(affiliationId) && (arrayList = this.userAffiliationIdList) != null && arrayList.contains(affiliationId)) {
                return offer2;
            }
        }
        return this.residentOfferSet.iterator().next();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Price getMinDisplayPricePerDay(TicketDay ticketDay, TicketProductServiceResponse ticketProductServiceResponse) {
        ArrayList<AgeGroup> arrayListL = q1.l(AgeGroup.ALL_AGES, AgeGroup.ADULT, AgeGroup.CHILD);
        Map productInstanceMap = ticketProductServiceResponse.getProductInstanceMap();
        for (AgeGroup ageGroup : arrayListL) {
            Iterator<String> it = this.selectedOffer.getProductTypeIds().iterator();
            while (it.hasNext()) {
                ProductInstanceKey productInstanceKey = new ProductInstanceKey(it.next(), this.selectedOffer.getDiscountGroupId(), ageGroup, ticketDay.getNumDay().intValue(), w2.g(), (String) null);
                if (productInstanceMap.containsKey(productInstanceKey)) {
                    return ((ProductInstance) productInstanceMap.get(productInstanceKey)).getSubTotalPricePerDay();
                }
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Offer getOfferById(String str) {
        for (Offer offer : this.residentOfferSet) {
            if (offer.getOfferId().equals(str)) {
                return offer;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public y0<TicketDay> getOfferTicketDayList() {
        return g0.q(this.selectedOffer.getTicketDayList()).k(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.e
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return ResidentOfferManagerImpl.b((Offer.TicketDay) obj);
            }
        }).y(new k() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.f
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return ResidentOfferManagerImpl.f((Offer.TicketDay) obj);
            }
        }).u();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public List<String> getProductAffiliationList() {
        return q1.j(this.affiliationFilteringList);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Set<String> getProductIdSetByDiscountGroup(final String str) {
        return g0.q(this.residentOfferSet).k(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.i
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return ResidentOfferManagerImpl.i(str, (Offer) obj);
            }
        }).z(new k() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.j
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return ResidentOfferManagerImpl.a((Offer) obj);
            }
        }).w();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public List<Offer> getResidentOfferListFromAffiliations() {
        return g0.q(this.residentOfferSet).k(new t() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.c
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return this.a.lambda$getResidentOfferListFromAffiliations$2((Offer) obj);
            }
        }).u();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public String getResidentOffersForAnalytics() {
        return getResidentOfferListFromAffiliations().isEmpty() ? ANALYTICS_NA : g0.q(getResidentOfferListFromAffiliations()).y(new k() { // from class: com.disney.wdpro.base_sales_ui_lib.manager.a
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return ((Offer) obj).getOfferId();
            }
        }).t(l.k(","));
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Calendar getSelectedDate() {
        return this.selectedDate;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public Offer getSelectedOffer() {
        return this.selectedOffer;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public String getUserAffiliationForAnalytics() {
        return !com.disney.wdpro.commons.utils.d.a(this.userAffiliationIdList) ? l.k(",").f(new HashSet(this.userAffiliationIdList)) : AffiliationType.STD_GST.getId();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public List<String> getUserAffiliationIdList() {
        return this.userAffiliationIdList;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void init(List<Offer> list) {
        TreeSet treeSetP = w2.p(Offer.getComparator());
        this.residentOfferSet = treeSetP;
        treeSetP.addAll(list);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void initializeManagerData() {
        this.affiliationFilteringList.clear();
        this.userAffiliationIdList = null;
        clearSelectedOffer();
        useDefaultAgeGroups();
        this.affiliationFilteringList.add(AffiliationType.STD_GST.getId());
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean isFetchingAffiliationsNeeded() {
        return isResidentOffersEnabled() && isUserAuthenticated() && this.userAffiliationIdList == null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean isResidentOffersEnabled() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAllGuestResidentOffersAndroid", String.class), false);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean isSpecialOfferSelected() {
        Offer offer = this.selectedOffer;
        return offer != null && offer.isSpecialOffer();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void setSelectedDate(Calendar calendar) {
        this.selectedDate = calendar;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void setSelectedOffer(String str) {
        Offer offerFindOfferById = findOfferById(str);
        if (offerFindOfferById != null) {
            this.selectedOffer = offerFindOfferById;
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void setUserAffiliationsId(List<Affiliations.Affiliation> list) {
        this.userAffiliationIdList = q1.i();
        for (Affiliations.Affiliation affiliation : list) {
            this.affiliationFilteringList.add(affiliation.getAffiliationType());
            this.userAffiliationIdList.add(affiliation.getAffiliationType());
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean shouldHandleResidentOffer() {
        return isResidentOffersEnabled() && isSpecialOfferSelected();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void updateAgeGroups(TicketProductServiceResponse ticketProductServiceResponse) {
        Map ageGroupsByProductId = ticketProductServiceResponse.getAgeGroupsByProductId();
        HashSet hashSetG = w2.g();
        Iterator<String> it = this.selectedOffer.getProductTypeIds().iterator();
        while (it.hasNext()) {
            hashSetG.addAll((Collection) ageGroupsByProductId.get(it.next()));
        }
        this.ageGroups = hashSetG;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public void useDefaultAgeGroups() {
        this.ageGroups = DEFAULT_AGE_GROUPS;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public boolean areThereBlockOutDates(Offer offer) {
        return containsBlockOutDates(offer);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager
    public String getBlockOutDatesMessage(Offer offer) {
        p<Feature> blockOutDatesFeature = getBlockOutDatesFeature(offer);
        if (blockOutDatesFeature.d()) {
            return blockOutDatesFeature.c().getDescriptionBody();
        }
        return "";
    }
}
