package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.FeatureDto;
import com.disney.wdpro.ticket_sales_base_lib.business.product.OfferDto;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerDay;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerTicket;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductAffiliationDto;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.assemblerapi.model.ProductInstanceKey;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.ProductInstance;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketAssemblerResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketProductServiceResponse;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.d3;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketProductServiceResponseImpl implements TicketProductServiceResponse {
    private static final boolean GOV_ID_REQUIRED = true;
    private final TicketAssemblerResponse rawResponse;

    public TicketProductServiceResponseImpl(TicketAssemblerResponse ticketAssemblerResponse) {
        this.rawResponse = (TicketAssemblerResponse) s.t(ticketAssemblerResponse, "The payload cannot be null on a success event.");
    }

    private Price addNullablePrices(Price price, Price price2) {
        if (price == null) {
            price = null;
        }
        if (price2 != null) {
            return price != null ? price.add(price2) : price2;
        }
        return price;
    }

    private DisplayNames createDisplayNames(ProductInstance productInstance, ProductInstance productInstance2, ProductInstance productInstance3) {
        DisplayNames.TicketTitle ticketTitle;
        if (productInstance != null) {
            ticketTitle = new DisplayNames.TicketTitle(productInstance.getDisplayNames());
        } else if (productInstance2 != null) {
            ticketTitle = new DisplayNames.TicketTitle(productInstance2.getDisplayNames());
        } else {
            ticketTitle = productInstance3 != null ? new DisplayNames.TicketTitle(productInstance3.getDisplayNames()) : null;
        }
        DisplayNames.AssignTicketAgeGroupLabels.Builder builder = new DisplayNames.AssignTicketAgeGroupLabels.Builder();
        if (productInstance != null) {
            builder.setAgeLabel(AgeGroup.ADULT, productInstance.getDisplayNames().getName("wdproMobileAssignTicketAgeGroupLabel"));
        }
        if (productInstance2 != null) {
            builder.setAgeLabel(AgeGroup.CHILD, productInstance2.getDisplayNames().getName("wdproMobileAssignTicketAgeGroupLabel"));
        }
        return new DisplayNames(ticketTitle, builder.build());
    }

    private Price.SupportedCurrency extractCurrencyCode() {
        String currencyCode = !this.rawResponse.getProductInstanceMap().isEmpty() ? ((ProductInstance) this.rawResponse.getProductInstanceMap().values().iterator().next()).getPricing().getCurrencyCode() : null;
        if (currencyCode == null) {
            d3 d3VarJ = this.rawResponse.getNumberOfSupportedDays().j();
            while (d3VarJ.hasNext()) {
                TicketDay ticketDay = (TicketDay) d3VarJ.next();
                if (ticketDay.getStartingFromPrice().d()) {
                    currencyCode = ((Price) ticketDay.getStartingFromPrice().c()).getCurrency().getCurrencyCode();
                    break;
                }
            }
        }
        s.z(currencyCode != null, "Currency not found");
        Price.SupportedCurrency supportedCurrencyFindByCode = Price.SupportedCurrency.findByCode(currencyCode);
        s.l(supportedCurrencyFindByCode != null, "Currency with code %s not supported", currencyCode);
        return supportedCurrencyFindByCode;
    }

    private PricePerTicket getPricePerTicket(TicketProductParameters ticketProductParameters) {
        ProductInstanceKey key = getKey(ticketProductParameters, ticketProductParameters.getNumAdultTickets(), AgeGroup.ADULT);
        ProductInstanceKey key2 = getKey(ticketProductParameters, ticketProductParameters.getNumChildTickets(), AgeGroup.CHILD);
        ProductInstanceKey key3 = getKey(ticketProductParameters, ticketProductParameters.getNumSeniorTickets(), AgeGroup.SENIOR);
        ProductInstanceKey key4 = getKey(ticketProductParameters, ticketProductParameters.getNumAllAgesTickets(), AgeGroup.ALL_AGES);
        Map productInstanceMap = this.rawResponse.getProductInstanceMap();
        ProductInstance productInstance = (ProductInstance) productInstanceMap.get(key);
        ProductInstance productInstance2 = (ProductInstance) productInstanceMap.get(key2);
        ProductInstance productInstance3 = (ProductInstance) productInstanceMap.get(key3);
        ProductInstance productInstance4 = (ProductInstance) productInstanceMap.get(key4);
        p pVarA = p.a();
        p subtotal = productInstance != null ? productInstance.getPricing().getSubtotal() : pVarA;
        p subtotal2 = productInstance2 != null ? productInstance2.getPricing().getSubtotal() : pVarA;
        p subtotal3 = productInstance3 != null ? productInstance3.getPricing().getSubtotal() : pVarA;
        if (productInstance4 != null) {
            pVarA = productInstance4.getPricing().getSubtotal();
        }
        return new PricePerTicket((Price) subtotal.h(), (Price) subtotal2.h(), (Price) subtotal3.h(), (Price) pVarA.h());
    }

    private ProductCategoryType getProductCategoryType() {
        return this.rawResponse.getProductCategoryType();
    }

    public p<HashMap<String, ProductAffiliationDto>> getAffiliations() {
        return this.rawResponse.getAffiliations();
    }

    public Map<String, Collection<AgeGroup>> getAgeGroupsByProductId() {
        return this.rawResponse.getAgeGroupsByProductId();
    }

    public List<SelectedTicketProducts> getAllSelectedTicketProducts(TicketProductParameters ticketProductParameters) {
        ArrayList arrayList = new ArrayList();
        d3 d3VarJ = this.rawResponse.getDiscountGroupTypes().j();
        while (d3VarJ.hasNext()) {
            ticketProductParameters.setDiscountGroupType((String) d3VarJ.next());
            arrayList.add(getSelectedTicketProducts(ticketProductParameters));
        }
        return arrayList;
    }

    public DestinationId getDestinationId() {
        return this.rawResponse.getDestinationId();
    }

    public String getDtiStoreId() {
        return this.rawResponse.getDtiStoreId();
    }

    public Map<String, FeatureDto> getFeatureDtoMap() {
        return this.rawResponse.getFeatureDtoMap();
    }

    ProductInstanceKey getKey(TicketProductParameters ticketProductParameters, int i, AgeGroup ageGroup) {
        if (i == 0) {
            return null;
        }
        return new ProductInstanceKey(ticketProductParameters.getTicketProductType(), ticketProductParameters.getDiscountGroupType(), ageGroup, ticketProductParameters.getNumberOfDays(), ticketProductParameters.getAddOnOptions(), ticketProductParameters.getTier());
    }

    public v0<TicketDay> getNumberOfSupportedDays() {
        return this.rawResponse.getNumberOfSupportedDays();
    }

    public p<HashMap<String, OfferDto>> getOffers() {
        return this.rawResponse.getOffers();
    }

    public PricePerDay getPricePerDay(TicketProductParameters ticketProductParameters) {
        ProductInstanceKey key = getKey(ticketProductParameters, 1, AgeGroup.ADULT);
        ProductInstanceKey key2 = getKey(ticketProductParameters, 1, AgeGroup.CHILD);
        Map productInstanceMap = this.rawResponse.getProductInstanceMap();
        ProductInstance productInstance = (ProductInstance) productInstanceMap.get(key);
        ProductInstance productInstance2 = (ProductInstance) productInstanceMap.get(key2);
        return new PricePerDay(productInstance != null ? productInstance.getSubTotalPricePerDay() : null, productInstance2 != null ? productInstance2.getSubTotalPricePerDay() : null);
    }

    public Map<String, String> getProductIdByTier(String str) {
        return this.rawResponse.getProductIdByTier(str);
    }

    public Set<String> getProductIdList(String str) {
        return this.rawResponse.getProductIdList(str);
    }

    public Map<ProductInstanceKey, ProductInstance> getProductInstanceMap() {
        return this.rawResponse.getProductInstanceMap();
    }

    protected TicketAssemblerResponse getRawResponse() {
        return this.rawResponse;
    }

    public Calendar getResponseDateTime() {
        return this.rawResponse.getResponseDateTime();
    }

    public SelectedTicketProducts getSelectedTicketProducts(TicketProductParameters ticketProductParameters) {
        ProductInstanceKey key = getKey(ticketProductParameters, ticketProductParameters.getNumAdultTickets(), AgeGroup.ADULT);
        ProductInstanceKey key2 = getKey(ticketProductParameters, ticketProductParameters.getNumChildTickets(), AgeGroup.CHILD);
        ProductInstanceKey key3 = getKey(ticketProductParameters, ticketProductParameters.getNumAllAgesTickets(), AgeGroup.ALL_AGES);
        Map productInstanceMap = this.rawResponse.getProductInstanceMap();
        ProductInstance productInstance = (ProductInstance) productInstanceMap.get(key);
        ProductInstance productInstance2 = (ProductInstance) productInstanceMap.get(key2);
        ProductInstance productInstance3 = (ProductInstance) productInstanceMap.get(key3);
        Price.SupportedCurrency supportedCurrencyExtractCurrencyCode = extractCurrencyCode();
        Pricing pricing = productInstance != null ? productInstance.getPricing() : (Pricing) Pricing.ZERO_VALUES.get(supportedCurrencyExtractCurrencyCode);
        Pricing pricing2 = productInstance2 != null ? productInstance2.getPricing() : (Pricing) Pricing.ZERO_VALUES.get(supportedCurrencyExtractCurrencyCode);
        Pricing pricing3 = productInstance3 != null ? productInstance3.getPricing() : (Pricing) Pricing.ZERO_VALUES.get(supportedCurrencyExtractCurrencyCode);
        Pricing pricingMultiply = pricing.multiply(ticketProductParameters.getNumAdultTickets());
        Pricing pricingMultiply2 = pricing2.multiply(ticketProductParameters.getNumChildTickets());
        Pricing pricingMultiply3 = pricing3.multiply(ticketProductParameters.getNumAllAgesTickets());
        Price priceAdd = pricingMultiply.getTotal().add(pricingMultiply2.getTotal()).add(pricingMultiply3.getTotal());
        Price priceAddNullablePrices = addNullablePrices(addNullablePrices(pricingMultiply.getSubtotal().d() ? (Price) pricingMultiply.getSubtotal().c() : null, pricingMultiply2.getSubtotal().d() ? (Price) pricingMultiply2.getSubtotal().c() : null), pricingMultiply3.getSubtotal().d() ? (Price) pricingMultiply3.getSubtotal().c() : null);
        Price priceAddNullablePrices2 = addNullablePrices(addNullablePrices(pricingMultiply.getTax().d() ? (Price) pricingMultiply.getTax().c() : null, pricingMultiply2.getTax().d() ? (Price) pricingMultiply2.getTax().c() : null), pricingMultiply3.getTax().d() ? (Price) pricingMultiply3.getTax().c() : null);
        DisplayNames displayNamesCreateDisplayNames = createDisplayNames(productInstance, productInstance2, productInstance3);
        p.a();
        SelectedTicketProducts.Builder builder = new SelectedTicketProducts.Builder();
        builder.setAdultProductInstanceId(productInstance != null ? productInstance.getProductInstanceId() : null).setChildProductInstanceId(productInstance2 != null ? productInstance2.getProductInstanceId() : null).setAllAgesProductInstanceId(productInstance3 != null ? productInstance3.getProductInstanceId() : null).setAdultATSCode(productInstance != null ? productInstance.getATSCode() : null).setChildATSCode(productInstance2 != null ? productInstance2.getATSCode() : null).setAllAgesATSCode(productInstance3 != null ? productInstance3.getATSCode() : null).setAdultCategoryId(productInstance != null ? productInstance.getCategoryId() : null).setChildCategoryId(productInstance2 != null ? productInstance2.getCategoryId() : null).setAllAgesCategoryId(productInstance3 != null ? productInstance3.getCategoryId() : null).setAdultCombinedSubtotal((Price) pricingMultiply.getSubtotal().h()).setChildCombinedSubtotal((Price) pricingMultiply2.getSubtotal().h()).setAllAgesCombinedSubtotal((Price) pricingMultiply3.getSubtotal().h()).setNumberOfAdultTickets(ticketProductParameters.getNumAdultTickets()).setNumberOfChildTickets(ticketProductParameters.getNumChildTickets()).setNumberOfSeniorTickets(ticketProductParameters.getNumSeniorTickets()).setNumberOfAllAgesTickets(ticketProductParameters.getNumAllAgesTickets()).setNumberOfSelectedDays(Integer.valueOf(ticketProductParameters.getNumberOfDays())).setPricePerTicket(getPricePerTicket(ticketProductParameters)).setCombinedSubtotal(priceAddNullablePrices).setCombinedTax(priceAddNullablePrices2).setCombinedTotal(priceAdd).setTicketDisplayNames(displayNamesCreateDisplayNames).setOneDayDisplayDate((String) null).setIsGovIdRequired(false).setTwoDayDisplayDate((String) null).setDiscountGroupType(ticketProductParameters.getDiscountGroupType());
        builder.setWebStoreId(getWebStoreId());
        builder.setDtiStoreId(getDtiStoreId());
        builder.setSessionId(getSessionId());
        builder.setDestinationId(getDestinationId());
        builder.setSellableOnDate((Calendar) getSellableOnDate().h());
        builder.setProductCategoryType(getProductCategoryType());
        builder.setResponseDateTime(getResponseDateTime());
        if (productInstance != null) {
            builder.setProductId(productInstance.getProductIdString());
            Iterator it = productInstance.getPolicies().iterator();
            while (it.hasNext()) {
                builder.addPolicy((Policy) it.next());
            }
        }
        if (productInstance2 != null) {
            builder.setProductId(productInstance2.getProductIdString());
            Iterator it2 = productInstance2.getPolicies().iterator();
            while (it2.hasNext()) {
                builder.addPolicy((Policy) it2.next());
            }
        }
        if (productInstance3 != null) {
            builder.setProductId(productInstance3.getProductIdString());
            Iterator it3 = productInstance3.getPolicies().iterator();
            while (it3.hasNext()) {
                builder.addPolicy((Policy) it3.next());
            }
        }
        return builder.build();
    }

    public p<Calendar> getSellableOnDate() {
        return this.rawResponse.getSellableOnDate();
    }

    public String getSessionId() {
        return this.rawResponse.getSessionId();
    }

    public p<TieredTicketCalendarMap> getTieredTicketProductsCalendars() {
        return this.rawResponse.getTieredTicketProductsCalendars();
    }

    public WebStoreId getWebStoreId() {
        return this.rawResponse.getWebStoreId();
    }

    public boolean isTieredTicketsEnabled() {
        return this.rawResponse.isTieredTicketsEnabled();
    }
}
