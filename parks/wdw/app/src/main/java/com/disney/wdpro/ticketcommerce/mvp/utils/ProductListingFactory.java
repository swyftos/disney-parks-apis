package com.disney.wdpro.ticketcommerce.mvp.utils;

import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.ticketcommerce.mvp.models.AffiliationProductRelationship;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.BlockoutDate;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductKey;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductUpsellPrice;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketModel;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.UpsellPrice;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.AgeRange;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Descriptions;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.DiscountGroup;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.PriceGroup;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Product;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.TicketDay;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.ProductType;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ProductListingFactory {
    private static final String BACK_OF_BRICK_SUB_TYPE = "backOfBrick";
    private static final String BLOCKOUT_DATES_DESCRIPTION = "description";
    private static final String BLOCKOUT_DATES_SUB_TYPE = "blockoutDates";
    private static final String BRICK_BODY = "brickBody";
    private static final String BRICK_TITLE = "brickTitle";
    private static final String CALENDAR_DESCRIPTION_MULTI_DAY = "pro_mobile.ticket-sales.config.calendar.shortDescription";
    private static final String CALENDAR_DESCRIPTION_SINGLE_DAY = "pro_mobile.ticket-sales.config.calendar.shortDescription.1day";
    private static final String CALENDAR_LINK = "pro_mobile.ticket-sales.config.calendar.link";
    private static final String CALENDAR_LINK_TEXT = "pro_mobile.ticket-sales.config.calendar.linkText";
    private static final String CALENDAR_TITLE_MULTI_DAY = "pro_mobile.ticket-sales.config.calendar.title";
    private static final String CALENDAR_TITLE_SINGLE_DAY = "pro_mobile.ticket-sales.config.calendar.title.1day";
    private static final String DEFAULT_AGE_GROUP_PRICING = "adult";
    private static final String LINK = "link";
    private static final String LINK_TEXT = "linkText";
    private static final int TOP_PRIORITY_ORDER = -1;

    private BlockoutDate buildBlockoutDate(List<String> list, List<String> list2, ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        String blockoutDatesBackOfBrickDescription;
        String str;
        String text;
        String text2;
        String blockoutDatesDescription = getBlockoutDatesDescription(findFeatureBySubType(list, listOfSellableTicketsResponse, BLOCKOUT_DATES_SUB_TYPE));
        Feature featureFindFeatureBySubType = findFeatureBySubType(list2, listOfSellableTicketsResponse, BACK_OF_BRICK_SUB_TYPE);
        String text3 = "";
        if (featureFindFeatureBySubType == null || !featureFindFeatureBySubType.getDescriptions().d()) {
            blockoutDatesBackOfBrickDescription = "";
            str = blockoutDatesBackOfBrickDescription;
            text = str;
            text2 = text;
        } else {
            Map map = (Map) featureFindFeatureBySubType.getDescriptions().c();
            String text4 = map.containsKey(BRICK_TITLE) ? ((Description) map.get(BRICK_TITLE)).getText() : "";
            text = map.containsKey(BRICK_BODY) ? ((Description) map.get(BRICK_BODY)).getText() : "";
            text2 = map.containsKey(LINK_TEXT) ? ((Description) map.get(LINK_TEXT)).getText() : "";
            text3 = map.containsKey("link") ? ((Description) map.get("link")).getText() : "";
            blockoutDatesBackOfBrickDescription = getBlockoutDatesBackOfBrickDescription(text3, listOfSellableTicketsResponse);
            str = text3;
            text3 = text4;
        }
        return BlockoutDate.newBuilder().withDescription(blockoutDatesDescription).withBackOfBrickTitle(text3).withBackOfBrickBody(text).withBackOfBrickDescription(blockoutDatesBackOfBrickDescription).withLinkText(text2).withLink(str).build();
    }

    private void buildCalendarLabels(SellableProduct.Builder builder, String str, ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        ProductType productType;
        Map productTypes = listOfSellableTicketsResponse.getProductTypes();
        if (y.b(str) || d.b(productTypes) || !productTypes.containsKey(str) || (productType = (ProductType) productTypes.get(str)) == null || productType.getDescriptions() == null) {
            return;
        }
        builder.setCalendarTitleSingleDay(getDescriptionText(productType.getDescriptions(), CALENDAR_TITLE_SINGLE_DAY));
        builder.setCalendarTitleMultiDay(getDescriptionText(productType.getDescriptions(), CALENDAR_TITLE_MULTI_DAY));
        builder.setCalendarDescriptionSingleDay(getDescriptionText(productType.getDescriptions(), CALENDAR_DESCRIPTION_SINGLE_DAY));
        builder.setCalendarDescriptionMultiDay(getDescriptionText(productType.getDescriptions(), CALENDAR_DESCRIPTION_MULTI_DAY));
        builder.setCalendarLinkText(getDescriptionText(productType.getDescriptions(), CALENDAR_LINK_TEXT));
        builder.setCalendarLink(getDescriptionText(productType.getDescriptions(), CALENDAR_LINK));
    }

    private List<DayInformation> buildDayInformationList(List<TicketDay> list, String str) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            for (TicketDay ticketDay : list) {
                DayInformation.Builder builder = new DayInformation.Builder();
                builder.setDayNumber(ticketDay.getNumDays());
                builder.setProductInstanceId(ticketDay.getProductInstanceId());
                builder.setProductName(ticketDay.getNames().getWdproMobileName() != null ? ticketDay.getNames().getWdproMobileName().getText() : ticketDay.getNames().getStandardName() != null ? ticketDay.getNames().getStandardName().getText() : "");
                builder.setProductPricing(buildProductPricing(ticketDay.getStartingFromPrice()));
                builder.setDefault(str.equals("adult"));
                builder.setLowestPriceMonths(ticketDay.getPriceDates());
                builder.setPolicyIds(ticketDay.getPolicyIds());
                arrayListI.add(builder.build());
            }
        }
        return arrayListI;
    }

    private List<String> buildFeatureIdsByProductInstance(Product product) {
        TicketDay ticketDay;
        ArrayList arrayList = new ArrayList();
        return (d.b(product.getTicketDays()) || (ticketDay = (TicketDay) ((List) product.getTicketDays().values().iterator().next()).get(0)) == null || d.a(ticketDay.getFeatureIds())) ? arrayList : ticketDay.getFeatureIds();
    }

    private List<String> buildFeatureIdsByProductType(String str, ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        ArrayList arrayList = new ArrayList();
        Map productTypes = listOfSellableTicketsResponse.getProductTypes();
        if (y.b(str) || d.b(productTypes) || !productTypes.containsKey(str)) {
            return arrayList;
        }
        ProductType productType = (ProductType) productTypes.get(str);
        return productType.getFeatureIds().d() ? (List) productType.getFeatureIds().c() : arrayList;
    }

    private List<ProductInformation> buildProductInformationList(Product product, ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        ArrayList arrayListI = q1.i();
        Map supportedAgeRanges = listOfSellableTicketsResponse.getSupportedAgeRanges();
        for (Map.Entry entry : product.getStartingFromPrices().entrySet()) {
            ProductInformation.Builder builder = new ProductInformation.Builder();
            PriceGroup priceGroup = (PriceGroup) entry.getValue();
            if (supportedAgeRanges != null && supportedAgeRanges.containsKey(entry.getKey())) {
                builder.setAgeGroup(AgeGroup.fromString((String) entry.getKey()));
                builder.setStartAge(((AgeRange) supportedAgeRanges.get(entry.getKey())).getStartAge());
            }
            builder.setStartingPrice(buildProductPricing(priceGroup.getPricing()));
            if (priceGroup.getUpsellPricing().d()) {
                builder.setUpsellPrice(new ProductUpsellPrice(new BigDecimal(((UpsellPrice) priceGroup.getUpsellPricing().c()).getDifference()), ((UpsellPrice) priceGroup.getUpsellPricing().c()).getDifferenceDescription()));
            }
            builder.setDayInformationList(buildDayInformationList((List) product.getTicketDays().get(entry.getKey()), (String) entry.getKey()));
            builder.setTicketDays(product.getTicketDays());
            arrayListI.add(builder.build());
        }
        return arrayListI;
    }

    private ProductKey buildProductKey(Product product) {
        ProductKey.Builder builder = new ProductKey.Builder();
        builder.setDiscountGroup(product.getProductKey().getDiscountGroup());
        builder.setProductType(product.getProductKey().getProductType());
        if (product.getProductKey().getAddOn().d()) {
            builder.setAddOn((String) product.getProductKey().getAddOn().c());
        }
        return builder.build();
    }

    private ProductPricing buildProductPricing(Pricing pricing) {
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(pricing.getCurrency());
        builder.setSubtotal(new BigDecimal(pricing.getSubtotal()));
        builder.setTax(new BigDecimal(pricing.getTax()));
        builder.setTotal(new BigDecimal(pricing.getTotal()));
        if (pricing.getPricePerDay().d()) {
            builder.setPricePerDay(new BigDecimal((String) pricing.getPricePerDay().c()));
        }
        if (pricing.getPartySelectMap().d()) {
            builder.setPartySelectMap((Map) pricing.getPartySelectMap().c());
        }
        return builder.build();
    }

    private SellableProduct buildSellableProduct(ListOfSellableTicketsResponse listOfSellableTicketsResponse, Product product, String str, String str2, String str3, String str4) {
        SellableProduct.Builder builder = new SellableProduct.Builder();
        builder.setProductTypeId(str);
        builder.setProductTicketDaysText(product.getStartingFromNumDays());
        builder.setIsVariablePricing(product.getIsVariablePricing());
        builder.setIsSpecialOffer(product.isSpecialOffer());
        if (product.getDescriptions().getBackOfBrickBody().d()) {
            builder.setProductBackDescription(((Descriptions.Description) product.getDescriptions().getBackOfBrickBody().c()).getText());
        }
        if (product.getDescriptions().getListBody().d()) {
            builder.setProductListBenefits(((Descriptions.Description) product.getDescriptions().getListBody().c()).getText());
        }
        builder.setAffiliationName(str2);
        builder.setProductInformationList(buildProductInformationList(product, listOfSellableTicketsResponse));
        builder.setAffiliationKey(str3);
        builder.setAffiliationSubtitle(str4);
        builder.setProductKey(buildProductKey(product));
        List<String> listBuildFeatureIdsByProductType = buildFeatureIdsByProductType(product.getProductKey().getProductType(), listOfSellableTicketsResponse);
        List<String> listBuildFeatureIdsByProductInstance = buildFeatureIdsByProductInstance(product);
        builder.setProductTypeFeatureIds(listBuildFeatureIdsByProductType);
        builder.setProductInstanceFeatureIds(listBuildFeatureIdsByProductInstance);
        builder.setBlockoutDate(buildBlockoutDate(listBuildFeatureIdsByProductType, listBuildFeatureIdsByProductInstance, listOfSellableTicketsResponse));
        buildCalendarLabels(builder, str, listOfSellableTicketsResponse);
        return builder.build();
    }

    private Feature findFeatureBySubType(List<String> list, ListOfSellableTicketsResponse listOfSellableTicketsResponse, String str) {
        if (d.b(listOfSellableTicketsResponse.getFeatures())) {
            return null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Feature feature = (Feature) listOfSellableTicketsResponse.getFeatures().get(it.next());
            if (feature != null && str.equals(feature.getSubType())) {
                return feature;
            }
        }
        return null;
    }

    private String getBlockoutDatesBackOfBrickDescription(String str, ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        return (d.b(listOfSellableTicketsResponse.getFeatures()) || y.b(str) || !listOfSellableTicketsResponse.getFeatures().containsKey(str)) ? "" : getBlockoutDatesDescription((Feature) listOfSellableTicketsResponse.getFeatures().get(str));
    }

    private String getBlockoutDatesDescription(Feature feature) {
        return (feature == null || !feature.getDescriptions().d() || ((Map) feature.getDescriptions().c()).isEmpty() || !((Map) feature.getDescriptions().c()).containsKey("description")) ? "" : ((Description) ((Map) feature.getDescriptions().c()).get("description")).getText();
    }

    private String getDescriptionText(Map<String, Description> map, String str) {
        for (Description description : map.values()) {
            if (str.equals(description.getKey())) {
                return description.getText();
            }
        }
        return null;
    }

    private boolean isZeroNumDaysReturned(Map<String, List<TicketDay>> map) {
        Iterator<Map.Entry<String, List<TicketDay>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<TicketDay> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                if (it2.next().getNumDays() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public TicketModel buildTicketsModel(ListOfSellableTicketsResponse listOfSellableTicketsResponse) {
        ArrayList arrayListI = q1.i();
        boolean z = false;
        for (Map.Entry entry : listOfSellableTicketsResponse.getDiscountGroups().entrySet()) {
            ArrayList arrayListI2 = q1.i();
            if (((DiscountGroup) entry.getValue()).getProducts() != null) {
                for (Map.Entry entry2 : ((DiscountGroup) entry.getValue()).getProducts().entrySet()) {
                    if (d.b(((Product) entry2.getValue()).getTicketDays()) || isZeroNumDaysReturned(((Product) entry2.getValue()).getTicketDays())) {
                        z = true;
                    } else {
                        arrayListI2.add(buildSellableProduct(listOfSellableTicketsResponse, (Product) entry2.getValue(), (String) entry2.getKey(), ((DiscountGroup) entry.getValue()).getName(), y.b(((DiscountGroup) entry.getValue()).getDiscountGroup()) ? (String) entry.getKey() : ((DiscountGroup) entry.getValue()).getDiscountGroup(), ((DiscountGroup) entry.getValue()).getSubtitle()));
                    }
                }
            }
            AffiliationProductRelationship.Builder builder = new AffiliationProductRelationship.Builder();
            builder.setPriority(((DiscountGroup) entry.getValue()).getPriority());
            if (((String) entry.getKey()).equalsIgnoreCase(Affiliations.Affiliation.AffiliationType.FL_RESIDENT.getValue())) {
                if (((DiscountGroup) entry.getValue()).getPriority() == 0) {
                    builder.setPriority(-1);
                }
                if (d.a(arrayListI2)) {
                    z = true;
                }
            }
            builder.setAffiliation((String) entry.getKey());
            builder.setSellableProducts(arrayListI2);
            builder.setSubtitle(((DiscountGroup) entry.getValue()).getSubtitle());
            arrayListI.add(builder.build());
        }
        Collections.sort(arrayListI);
        if (d.a(arrayListI)) {
            z = true;
        }
        return new TicketModel(z, arrayListI);
    }
}
