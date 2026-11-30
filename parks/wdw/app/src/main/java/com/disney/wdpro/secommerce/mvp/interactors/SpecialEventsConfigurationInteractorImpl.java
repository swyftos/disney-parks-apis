package com.disney.wdpro.secommerce.mvp.interactors;

import android.text.TextUtils;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.SpecialEventTicketBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.mvp.models.EventDateInfo;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicketPricing;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.EventDateItem;
import com.disney.wdpro.secommerce.ui.model.PricePerAgeGroup;
import com.disney.wdpro.secommerce.ui.model.SpecialEventPartyMixItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.Category;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class SpecialEventsConfigurationInteractorImpl extends SpecialEventsBaseInteractor implements SpecialEventsConfigurationInteractor {
    private CommerceHybridConfiguration commerceHybridConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractorImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$secommerce$mvp$models$AgeGroup;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$secommerce$mvp$models$AgeGroup = iArr;
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$secommerce$mvp$models$AgeGroup[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$secommerce$mvp$models$AgeGroup[AgeGroup.ALL_AGES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr2;
            try {
                iArr2[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class EventDateItemComparator implements Comparator<EventDateItem> {
        public EventDateItemComparator() {
        }

        @Override // java.util.Comparator
        public int compare(EventDateItem eventDateItem, EventDateItem eventDateItem2) {
            return eventDateItem.getStartDate().compareTo(eventDateItem2.getStartDate());
        }
    }

    @Inject
    public SpecialEventsConfigurationInteractorImpl(SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventsApiClient specialEventsApiClient, AuthenticationManager authenticationManager, x xVar, ProfileManager profileManager, SpecialEventCommerceDataManager specialEventCommerceDataManager, CommerceHybridConfiguration commerceHybridConfiguration, ItineraryApiClient itineraryApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        super(specialEventCommerceResourceProvider, specialEventsApiClient, specialEventCommerceConfiguration, profileManager, authenticationManager, xVar, specialEventCommerceDataManager, itineraryApiClient, remoteConfiguration, aVar, globalResourceManager, cBCommerceSpecialEventsManager);
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTicketPricingDetailsByAgeGroup$1(StringBuilder sb, Map.Entry entry) {
        String brickString;
        if (sb.length() != 0) {
            sb.append(", ");
        }
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$secommerce$mvp$models$AgeGroup[((AgeGroup) entry.getKey()).ordinal()];
        if (i == 1) {
            brickString = this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ADULT_AGE_LABEL);
        } else if (i != 2) {
            brickString = i != 3 ? SpecialEventCommerceConstants.AGE_GROUP_UNDEFINED : this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ALL_AGES_LABEL);
        } else {
            brickString = this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL);
        }
        sb.append(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.AGE_GROUP_ITEM_PRICE).replace("[ageGroup]", brickString).replace("[price]", ((EventDateInfo) entry.getValue()).getPricing().getSubtotal().toString()));
    }

    private Map<String, String> setupAnalyticsExtras(Date date, boolean z) {
        HashMap mapT = t1.t();
        mapT.put("affiliations", TextUtils.join(",", this.specialEventCommerceDataManager.getUserAffiliationContextData()));
        mapT.put(AnalyticsContextData.CALENDAR_DATE, new SimpleDateFormat("yyyy-MM-dd").format(date));
        mapT.put(AnalyticsContextData.CALENDAR_WINDOW, String.valueOf(DateTimeUtil.getDateDifference(new Date(), date)));
        if (z) {
            mapT.put(AnalyticsContextData.ANALYTICS_CHAT_OPTION, MMCPriceCheckBaseAnalytics.ANALYTICS_VALUE_1);
            mapT.put("link.category", "SpecialEvents");
        }
        return mapT;
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public void clearProduct() {
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout(Date date, List<SpecialEventPartyMixItem> list, Category category, boolean z) {
        ArrayList arrayListI = q1.i();
        DisneyThemePark themePark = this.specialEventCommerceConfiguration.getThemePark();
        String destinationId = themePark.getDestinationId();
        String disneyMobileStoreId = themePark.getDisneyMobileStoreId();
        String contextId = themePark.getContextId();
        BrickItem selectedBrickItem = this.specialEventCommerceDataManager.getSelectedBrickItem();
        String eventID = selectedBrickItem.getEventID();
        String eventName = selectedBrickItem.getEventName();
        for (SpecialEventPartyMixItem specialEventPartyMixItem : list) {
            String productInstanceId = specialEventPartyMixItem.getProductInstanceId();
            String productSKU = specialEventPartyMixItem.getProductSKU();
            SpecialEventTicketPricing productPricing = specialEventPartyMixItem.getProductPricing();
            String str = destinationId;
            TicketOrderItem.Builder builder = new TicketOrderItem.Builder(productInstanceId, eventID, eventName, specialEventPartyMixItem.getValue(), false, "ticket", "");
            BigDecimal subtotal = productPricing.getSubtotal();
            BigDecimal tax = productPricing.getTax();
            BigDecimal total = productPricing.getTotal();
            builder.withProductNameAlt(specialEventPartyMixItem.getProductInstanceName());
            builder.withProductSKU(productSKU);
            builder.withAgeGroup(specialEventPartyMixItem.getAgeGroup());
            builder.withValidityDates(date, date, DateTimeUtil.getDaysCountBetween(date, date));
            builder.withPerItemSubtotal(subtotal);
            builder.withSubtotal(subtotal.multiply(new BigDecimal(specialEventPartyMixItem.getValue())));
            builder.withTax(tax);
            builder.withTotal(total);
            builder.withCategoryId(category.getId());
            String eventID2 = this.specialEventCommerceDataManager.getSelectedBrickItem().getEventID();
            if (this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(eventID2) != null) {
                for (Map.Entry<String, PolicyItem> entry : this.specialEventCommerceDataManager.getImportantDetailsItemsMapByEventId().get(eventID2).entrySet()) {
                    PolicyItem value = entry.getValue();
                    builder.addPolicy(entry.getKey(), new PolicyItem(value.getPolicyTitle(), value.getPolicyBody(), q1.i()));
                }
            }
            builder.withSaleType(TicketOrderItem.SaleType.PRIMARY);
            arrayListI.add(builder.build());
            destinationId = str;
        }
        Map<String, String> map = setupAnalyticsExtras(date, z);
        return new SpecialEventTicketBody(this.authenticationManager.getUserSwid(), destinationId, disneyMobileStoreId, contextId, arrayListI, map, "yyyy-MM-dd");
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(Date date, List<SpecialEventPartyMixItem> list, Category category) {
        TicketOrder.PaymentSessionInfo paymentSessionInfo;
        if (this.profile == null) {
            try {
                this.profile = this.profileManager.getAggregatedProfile();
            } catch (Exception e) {
                e.getMessage();
            }
        }
        String disneyStoreId = this.specialEventCommerceConfiguration.getThemePark().getDisneyStoreId();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        ArrayList arrayListI = q1.i();
        for (SpecialEventPartyMixItem specialEventPartyMixItem : list) {
            ArrayList arrayListI2 = q1.i();
            String productInstanceId = specialEventPartyMixItem.getProductInstanceId();
            TicketOrder.Item.Configuration configuration = this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.Item.Configuration(simpleDateFormat.format(date), simpleDateFormat.format(date), (String) null, "special-event", specialEventPartyMixItem.getProductInstanceName()) : new TicketOrder.Item.Configuration(simpleDateFormat.format(date), simpleDateFormat.format(date));
            arrayListI2.add(new TicketOrder.Item.PartyMix(specialEventPartyMixItem.getAgeGroup().toUpperCase(), specialEventPartyMixItem.getValue()));
            arrayListI.add(new TicketOrder.Item("TICKET", new TicketOrder.Item.ProductId(productInstanceId), specialEventPartyMixItem.getValue(), arrayListI2, configuration));
        }
        if (this.commerceHybridConfiguration.getUseMock().booleanValue()) {
            Profile profile = this.profile;
            paymentSessionInfo = new TicketOrder.PaymentSessionInfo(profile != null ? profile.getEmail() : null);
        } else {
            paymentSessionInfo = null;
        }
        return new TicketOrder(disneyStoreId, "/cart", true, arrayListI, paymentSessionInfo, this.commerceHybridConfiguration.getBypassPayment(), this.commerceHybridConfiguration.getUseMock(), (String) null, (TicketOrder.Analytics) null, true, "admission/tickets/theme-parks");
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public EventDateItemComparator getEventDateItemComparator() {
        return new EventDateItemComparator();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public Map<String, List<PricePerAgeGroup>> getLowestPriceByAffiliation() {
        return this.specialEventCommerceDataManager.getSelectedBrickItem().getLowestPricesByAffiliationMap();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public int getPartyMixMaxValue(int i) {
        if (i != 0) {
            return i;
        }
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.specialEventCommerceConfiguration.getThemePark().ordinal()] != 1 ? 20 : 15;
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public String getSelectedAffiliation() {
        return this.specialEventCommerceDataManager.getSelectedAffiliation();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public String getTicketPricingDetailsByAgeGroup(Map<AgeGroup, EventDateInfo> map) {
        final StringBuilder sb = new StringBuilder();
        map.entrySet().stream().sorted(Comparator.comparing(new Function() { // from class: com.disney.wdpro.secommerce.mvp.interactors.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((AgeGroup) ((Map.Entry) obj).getKey()).getName();
            }
        })).forEach(new Consumer() { // from class: com.disney.wdpro.secommerce.mvp.interactors.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$getTicketPricingDetailsByAgeGroup$1(sb, (Map.Entry) obj);
            }
        });
        return String.format(SpecialEventCommerceConstants.SINGLE_DATE_DETAILS_FORMAT, sb);
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public List<String> getUserAffiliationList() {
        return this.specialEventCommerceDataManager.getUserAffiliationList();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsBaseInteractor, com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public String getUserDefaultAffiliation() {
        return this.specialEventCommerceDataManager.getUserDefaultAffiliation();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor
    public void updateSelectedAffiliation(String str) {
        this.specialEventCommerceDataManager.updateSelectedAffiliation(str);
    }
}
