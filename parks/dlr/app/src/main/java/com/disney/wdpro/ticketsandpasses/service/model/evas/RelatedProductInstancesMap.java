package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class RelatedProductInstancesMap extends HashMap<String, Map<String, String>> implements Serializable {
    private static String RELATED_PRODUCT_INSTANCE = "relatedProductInstances";

    public p<Map<String, String>> getRelatedProductInstances() {
        return p.e(get(RELATED_PRODUCT_INSTANCE));
    }
}
