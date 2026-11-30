package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facilityui.model.FacilityAddCollectResult;
import com.disney.wdpro.facilityui.model.FacilityCollectStatusResponse;
import com.disney.wdpro.facilityui.model.UpsellResult;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface AssembleUpsellManager {

    public static class AssembleUpSellInfoEvent extends ResponseEvent<UpsellResult> {
    }

    public static class FacilityCollectCallResponseEvent extends ResponseEvent<FacilityAddCollectResult> {
    }

    public static class FacilityCollectStatusEvent extends ResponseEvent<FacilityCollectStatusResponse> {
    }

    @UIEvent
    FacilityCollectCallResponseEvent callAddCollect(String str, String str2);

    @UIEvent
    FacilityCollectCallResponseEvent callCancelCollect(String str, String str2);

    @UIEvent
    FacilityCollectStatusEvent callCollectStatus(String str, String str2);

    @UIEvent
    AssembleUpSellInfoEvent loadAssembleUpsell(String str, String str2, String str3);
}
