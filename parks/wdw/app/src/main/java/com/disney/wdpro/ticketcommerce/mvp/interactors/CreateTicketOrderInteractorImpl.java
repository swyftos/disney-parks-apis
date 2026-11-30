package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.ModsBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketCommerceDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.MobilePolicyUtil;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CreateTicketOrderInteractorImpl extends TicketCommerceDataManagerImpl implements CreateTicketOrderInteractor {
    public static final String EXISTING_MOD_EVENT = "event67";
    public static final String MOD_DAYS_DECREASE_EVENT = "TicketDayDecrease";
    public static final String MOD_DAYS_INCREASE_EVENT = "TicketDayIncrease";
    public static final String POSITIVE_REVENUE_MOD_EVENT = "event68";
    private static final String PRICE_DECREASE = "PriceDecrease";
    private static final String PRICE_INCREASE = "PriceIncrease";
    private static final String USER_ID_TYPE = "swid";
    private AuthenticationManager authenticationManager;
    private CommerceHybridConfiguration commerceHybridConfiguration;
    private ProfileManager profileManager;
    private DisneyThemePark themePark;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private String userId;

    @Inject
    public CreateTicketOrderInteractorImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CommerceHybridConfiguration commerceHybridConfiguration) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar);
        this.themePark = ticketCommerceConfiguration.getThemePark();
        if (authenticationManager.isUserAuthenticated()) {
            this.userId = authenticationManager.getUserSwid();
        }
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    private TicketOrderItem buildTicketOrderItem(EligibleProduct eligibleProduct, List<AgeGroupCount> list, Map.Entry<String, List<String>> entry, boolean z) {
        String name = eligibleProduct.getName();
        Date validityStartDate = eligibleProduct.getValidityStartDate();
        BigDecimal total = eligibleProduct.getModificationPricing().getTotal();
        Date validityEndDate = eligibleProduct.getValidityEndDate();
        List<String> value = entry.getValue();
        TicketOrderItem.Builder builder = new TicketOrderItem.Builder(entry.getKey(), "ProductTypeId", name, value.size(), eligibleProduct.isFlex(), "Ticket", y.e(eligibleProduct.getAffiliationKey()));
        AgeGroup ageGroupFromVisualIds = getAgeGroupFromVisualIds(list, value);
        BigDecimal subtotal = eligibleProduct.getModificationPricing().getSubtotal();
        TreeMap<String, BigDecimal> treeMapFindSkuAndSubtotalByAgeGroup = findSkuAndSubtotalByAgeGroup(this.ticketModsUpgradesDataManager.getPricingPerSku(), ageGroupFromVisualIds.getName());
        String sku = eligibleProduct.getSku();
        if (treeMapFindSkuAndSubtotalByAgeGroup != null) {
            sku = treeMapFindSkuAndSubtotalByAgeGroup.firstKey();
            BigDecimal value2 = treeMapFindSkuAndSubtotalByAgeGroup.firstEntry().getValue();
            BigDecimal bigDecimal = BigDecimal.ZERO;
            if (!value2.equals(bigDecimal)) {
                BigDecimal value3 = treeMapFindSkuAndSubtotalByAgeGroup.firstEntry().getValue();
                builder.withPerItemSubtotal(value3.divide(BigDecimal.valueOf(value.size()), 2, RoundingMode.HALF_UP));
                builder.withSubtotal(value3);
            } else if (z) {
                builder.withSubtotal(subtotal);
            } else {
                builder.withSubtotal(bigDecimal);
            }
        } else if (z) {
            builder.withSubtotal(subtotal);
        } else {
            builder.withSubtotal(BigDecimal.ZERO);
        }
        builder.withProductSKU(sku);
        builder.withAgeGroup(ageGroupFromVisualIds.getName());
        builder.withValidityDates(validityStartDate, validityEndDate, eligibleProduct.getNumberOfDays());
        builder.withDaysRemaining(this.ticketModsUpgradesDataManager.getCurrentDaysRemaining());
        builder.withVisualIds(value);
        builder.withTax(eligibleProduct.getModificationPricing().getTax());
        builder.withTotal(total);
        if (eligibleProduct.getImportantDetailsList() != null) {
            for (ImportantDetails importantDetails : eligibleProduct.getImportantDetailsList()) {
                builder.addPolicy(importantDetails.getId(), new PolicyItem(importantDetails.getTitle(), importantDetails.getDescription(), MobilePolicyUtil.buildLinks(importantDetails.getDescriptionLinkContentList())));
            }
        }
        builder.withSaleType(TicketOrderItem.SaleType.PRIMARY);
        return builder.build();
    }

    private TreeMap<String, BigDecimal> findSkuAndSubtotalByAgeGroup(List<PricingPerSku> list, String str) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return null;
        }
        TreeMap<String, BigDecimal> treeMapZ = t1.z();
        for (PricingPerSku pricingPerSku : list) {
            String sku = pricingPerSku.getSku();
            if (str.equalsIgnoreCase(pricingPerSku.getAgeGroup()) && pricingPerSku.getPricing() != null) {
                treeMapZ.put(sku, pricingPerSku.getPricing().getSubtotal() != null ? pricingPerSku.getPricing().getSubtotal() : BigDecimal.ZERO);
                return treeMapZ;
            }
        }
        return null;
    }

    private AgeGroup getAgeGroupFromVisualIds(List<AgeGroupCount> list, List<String> list2) {
        s.t(list2, "Visual Ids cannot be null");
        AgeGroup ageGroup = AgeGroup.ADULT;
        String str = list2.get(0);
        for (AgeGroupCount ageGroupCount : list) {
            if (ageGroupCount.getVisualIds().contains(str)) {
                return ageGroupCount.getAgeGroup();
            }
        }
        return ageGroup;
    }

    private TicketOrder.Analytics getAnalyticsUnifiedCheckout(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, Date date, Date date2) {
        ArrayList arrayListI;
        boolean zIsUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        List<String> modTypeChangesList = AnalyticsContextData.getModTypeChangesList(zIsUpgradable, eligibleProduct, eligibleProduct2, this.ticketModsUpgradesDataManager.addChangeGuest(), true);
        String str = zIsUpgradable ? "upgradeAddDays:" : "modAddDays:";
        int numDaysBetween = CalendarUtils.getNumDaysBetween(date, date2);
        if (numDaysBetween == 0 || numDaysBetween <= 0) {
            arrayListI = null;
        } else {
            arrayListI = q1.i();
            arrayListI.add(str + Math.abs(numDaysBetween));
        }
        return new TicketOrder.Analytics(String.join(",", modTypeChangesList), arrayListI);
    }

    private Map<String, List<String>> getVisualIdsGroupedByProductInstance(Map<String, String> map) {
        HashMap mapT = t1.t();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (!mapT.containsKey(value)) {
                ArrayList arrayListI = q1.i();
                arrayListI.add(entry.getKey());
                mapT.put(value, arrayListI);
            } else if (!((List) mapT.get(value)).contains(entry.getKey())) {
                ((List) mapT.get(value)).add(entry.getKey());
            }
        }
        return mapT;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list) {
        ArrayList arrayListI = q1.i();
        String destinationId = this.themePark.getDestinationId();
        String disneyMobileStoreId = this.themePark.getDisneyMobileStoreId();
        String contextId = this.themePark.getContextId();
        BigDecimal total = eligibleProduct2.getModificationPricing().getTotal();
        Iterator<Map.Entry<String, List<String>>> it = getVisualIdsGroupedByProductInstance(eligibleProduct2.getEntitlementMap()).entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            arrayListI.add(buildTicketOrderItem(eligibleProduct2, list, it.next(), z));
            z = false;
        }
        String str = this.userId;
        return new ModsBody(destinationId, disneyMobileStoreId, contextId, str, total, USER_ID_TYPE, str, arrayListI, getAnalyticsExtras(eligibleProduct, eligibleProduct2), "yyyy-MM-dd", eligibleProduct.getName());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z) {
        boolean zIsUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        ArrayList arrayListI = q1.i();
        String disneyStoreId = this.themePark.getDisneyStoreId();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String str = zIsUpgradable ? "UPGRADE" : "MOD";
        TicketOrder.PaymentSessionInfo paymentSessionInfo = this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.PaymentSessionInfo(this.profile.getEmail()) : null;
        Date validityStartDate = eligibleProduct2.getValidityStartDate();
        Date validityEndDate = eligibleProduct2.getValidityEndDate();
        int i = 1;
        for (Map.Entry<String, List<String>> entry : getVisualIdsGroupedByProductInstance(eligibleProduct2.getEntitlementMap()).entrySet()) {
            ArrayList arrayListI2 = q1.i();
            boolean z2 = zIsUpgradable;
            String str2 = disneyStoreId;
            arrayListI2.add(new TicketOrder.Item.PartyMix(getAgeGroupFromVisualIds(list, entry.getValue()).getName().toUpperCase(), entry.getValue().size(), entry.getValue(), z ? Integer.valueOf(i) : null));
            i++;
            String str3 = validityStartDate != null ? simpleDateFormat.format(validityStartDate) : null;
            String str4 = validityEndDate != null ? simpleDateFormat.format(validityEndDate) : null;
            arrayListI.add(new TicketOrder.Item("TICKET", new TicketOrder.Item.ProductId(entry.getKey()), entry.getValue().size(), arrayListI2, this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.Item.Configuration(str3, str4, eligibleProduct2.getAffiliationKey(), "theme-park", eligibleProduct2.getName(), Integer.valueOf(eligibleProduct2.getNumberOfDays()), Boolean.valueOf(eligibleProduct2.isFlex())) : new TicketOrder.Item.Configuration(str3, str4, eligibleProduct2.getAffiliationKey())));
            zIsUpgradable = z2;
            disneyStoreId = str2;
            paymentSessionInfo = paymentSessionInfo;
        }
        return new TicketOrder(disneyStoreId, "/cart", true, arrayListI, paymentSessionInfo, this.commerceHybridConfiguration.getBypassPayment(), this.commerceHybridConfiguration.getUseMock(), str, getAnalyticsUnifiedCheckout(eligibleProduct, eligibleProduct2, validityStartDate, eligibleProduct.getValidityStartDate()), true, !zIsUpgradable ? "trip/my-vacation/modify-tickets/change-guests" : null, z ? new TicketOrder.PriceChangeResolutionDetails(new TicketOrder.PriceChangeResolutionAction[]{new TicketOrder.PriceChangeResolutionAction("redirect", "mods-start-over")}, (TicketOrder.PriceChangeResolutionAction[]) null) : null, (TicketOrder.BusinessContext) null, z ? new TicketOrder.OrderConfiguration((TicketOrder.Basket) null, (TicketOrder.GpBasket) null, new TicketOrder.TotalCost(eligibleProduct2.getModificationPricing().getSubtotal().toString(), eligibleProduct2.getModificationPricing().getTax().toString(), eligibleProduct2.getModificationPricing().getTotal().toString())) : null);
    }

    public Map<String, String> getAnalyticsExtras(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        HashMap mapT = t1.t();
        String strValueOf = String.valueOf(CalendarUtils.getCalendarWindow(eligibleProduct2.getValidityStartDate(), new Date(System.currentTimeMillis() + ((long) this.themePark.getTimeZone().getOffset(System.currentTimeMillis())))));
        String strValueOf2 = String.valueOf(CalendarUtils.getCalendarWindow(eligibleProduct2.getValidityStartDate(), eligibleProduct.getValidityStartDate()));
        mapT.put("cal.date", new SimpleDateFormat("yyyy-MM-dd").format(eligibleProduct2.getValidityStartDate()));
        mapT.put("cal.window", strValueOf);
        mapT.put(AnalyticsContextData.CALENDAR_WINDOW_MOD, strValueOf2);
        mapT.put(AnalyticsContextData.MOD_TYPE, AnalyticsContextData.getModTypeChanges(this.ticketModsUpgradesDataManager.isUpgradable(), eligibleProduct, eligibleProduct2, this.ticketModsUpgradesDataManager.addChangeGuest()));
        if (!eligibleProduct2.equals(eligibleProduct)) {
            mapT.put(EXISTING_MOD_EVENT, "");
        }
        if (eligibleProduct2.getModificationPricing().getTotal().compareTo(BigDecimal.ZERO) > 0) {
            mapT.put(POSITIVE_REVENUE_MOD_EVENT, "");
        }
        int numDaysBetween = CalendarUtils.getNumDaysBetween(eligibleProduct2.getValidityStartDate(), eligibleProduct.getValidityStartDate());
        if (numDaysBetween != 0 && numDaysBetween > 0) {
            mapT.put(MOD_DAYS_INCREASE_EVENT, Integer.toString(Math.abs(numDaysBetween)));
        } else if (numDaysBetween != 0 && numDaysBetween < 0) {
            mapT.put(MOD_DAYS_DECREASE_EVENT, Integer.toString(Math.abs(numDaysBetween)));
        }
        BigDecimal bigDecimalSubtract = eligibleProduct2.getModificationPricing().getSubtotal().subtract(eligibleProduct.getModificationPricing().getSubtotal());
        if (bigDecimalSubtract.floatValue() > 0.0f) {
            mapT.put(PRICE_INCREASE, eligibleProduct2.getModificationPricing().getSubtotal().toString());
            return mapT;
        }
        if (bigDecimalSubtract.floatValue() < 0.0f) {
            mapT.put(PRICE_DECREASE, eligibleProduct2.getModificationPricing().getSubtotal().toString());
        }
        return mapT;
    }
}
