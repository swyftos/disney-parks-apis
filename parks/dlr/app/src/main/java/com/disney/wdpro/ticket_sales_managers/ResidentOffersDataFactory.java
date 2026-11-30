package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.base_sales_ui_lib.model.Feature;
import com.disney.wdpro.base_sales_ui_lib.model.Offer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.FeatureDto;
import com.disney.wdpro.ticket_sales_base_lib.business.product.OfferDto;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductAffiliationDto;
import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ResidentOffersDataFactory {
    public static final String EMPTY_STRING = "";

    @Inject
    public ResidentOffersDataFactory() {
    }

    private List<Feature> buildFeatureList(List<String> list, Map<String, FeatureDto> map) {
        ArrayList arrayListI = n1.i();
        if (map != null) {
            for (String str : list) {
                if (map.containsKey(str)) {
                    FeatureDto featureDto = map.get(str);
                    arrayListI.add(new Feature(str, featureDto.getDescription(), getFeatureMobileDescriptionBody(featureDto.getDescriptions()), featureDto.getSubType()));
                }
            }
        }
        return arrayListI;
    }

    private Offer buildOffer(String str, OfferDto offerDto, Map<String, FeatureDto> map, String str2) {
        return new Offer(offerDto.getDisplayName(), str, offerDto.getPriorityOrder(), offerDto.getAvailableNumDays(), buildTicketDaysList(offerDto.getTicketDaysDtoList()), buildOfferProductType(offerDto.getProductTypeDtoMap(), map), offerDto.getOfferDetails(), offerDto.isSpecialOffer(), offerDto.getDiscountGroupId(), str2);
    }

    private Set<Offer.ProductType> buildOfferProductType(Map<String, OfferDto.ProductTypeDto> map, Map<String, FeatureDto> map2) {
        HashSet hashSetG = t2.g();
        if (map != null) {
            Iterator<Map.Entry<String, OfferDto.ProductTypeDto>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                hashSetG.add(buildProductType(it.next().getValue(), map2));
            }
        }
        return hashSetG;
    }

    private Offer.ProductType buildProductType(OfferDto.ProductTypeDto productTypeDto, Map<String, FeatureDto> map) {
        return new Offer.ProductType(productTypeDto.getId(), buildFeatureList(productTypeDto.getFeatureIds(), map));
    }

    private Offer.TicketDay.StartingFromPrice buildStartingFromPrice(OfferDto.TicketDayDto.StartingFromPriceDto startingFromPriceDto) {
        return new Offer.TicketDay.StartingFromPrice(startingFromPriceDto.getSubtotal(), startingFromPriceDto.getTax(), startingFromPriceDto.getTotal(), startingFromPriceDto.getCurrency(), startingFromPriceDto.getPricePerDay());
    }

    private Offer.TicketDay buildTicketDays(OfferDto.TicketDayDto ticketDayDto) {
        return new Offer.TicketDay(ticketDayDto.getDay(), ticketDayDto.isTiered(), buildStartingFromPrice(ticketDayDto.getStartingFromPriceDto()), ticketDayDto.getCalendarId(), ticketDayDto.getPolicyIds());
    }

    private List<Offer.TicketDay> buildTicketDaysList(List<OfferDto.TicketDayDto> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<OfferDto.TicketDayDto> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(buildTicketDays(it.next()));
            }
        }
        return arrayList;
    }

    private String getFeatureMobileDescriptionBody(Map<String, FeatureDto.DescriptionDto> map) {
        for (Map.Entry<String, FeatureDto.DescriptionDto> entry : map.entrySet()) {
            FeatureDto.DescriptionDto value = entry.getValue();
            if (CouchbaseResourceConstants.DESCRIPTION.equals(entry.getKey()) && value != null && "mobileDescription".equals(value.getType())) {
                return y.e(value.getText());
            }
        }
        return "";
    }

    private Map<String, String> mapOfferIdAffiliationId(Map<String, ProductAffiliationDto> map) {
        HashMap mapT = q1.t();
        for (Map.Entry<String, ProductAffiliationDto> entry : map.entrySet()) {
            Iterator it = entry.getValue().getOfferIds().iterator();
            while (it.hasNext()) {
                mapT.put((String) it.next(), entry.getKey());
            }
        }
        return mapT;
    }

    public List<Offer> buildOfferList(Map<String, OfferDto> map, Map<String, FeatureDto> map2, Map<String, ProductAffiliationDto> map3) {
        Map<String, String> mapMapOfferIdAffiliationId = mapOfferIdAffiliationId(map3);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, OfferDto> entry : map.entrySet()) {
            if (mapMapOfferIdAffiliationId.containsKey(entry.getKey())) {
                arrayList.add(buildOffer(entry.getKey(), entry.getValue(), map2, mapMapOfferIdAffiliationId.get(entry.getKey())));
            }
        }
        return arrayList;
    }
}
