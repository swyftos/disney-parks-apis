package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public interface EligibleProductsInteractor {

    public static class EligibleProductResponseEvent extends t<List<EligibleProduct>> {
    }

    @UIEvent
    EligibleProductResponseEvent fetchData(Date date, Map<String, String> map, boolean z, boolean z2);
}
