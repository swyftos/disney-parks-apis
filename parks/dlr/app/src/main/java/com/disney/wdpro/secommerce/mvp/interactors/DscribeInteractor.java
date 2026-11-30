package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface DscribeInteractor {

    public static class DscribeResponseEvent extends t<DscribeResponse> {
    }

    void buildImportantDetails();

    void buildImportantDetails(DscribeResponse dscribeResponse);

    @UIEvent
    DscribeResponseEvent fetchData(String str);

    boolean isDscribePolicyMissing(String str);
}
