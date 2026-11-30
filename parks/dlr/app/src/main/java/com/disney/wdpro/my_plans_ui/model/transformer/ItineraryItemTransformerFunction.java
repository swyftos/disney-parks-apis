package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class ItineraryItemTransformerFunction implements k<ItineraryItem, UIItineraryItem> {
    private final int cardType;
    private final Map<Class, ItineraryItemTransformer> transformerMap;

    public ItineraryItemTransformerFunction(int i, Map<Class, ItineraryItemTransformer> map) {
        this.cardType = i;
        this.transformerMap = map;
    }

    public UIItineraryItem apply(ItineraryItem itineraryItem) {
        ItineraryItemTransformer itineraryItemTransformer = this.transformerMap.get(itineraryItem.getClass());
        if (itineraryItemTransformer == null) {
            return null;
        }
        return itineraryItemTransformer.transform(itineraryItem, this.cardType);
    }
}
