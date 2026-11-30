package com.disney.wdpro.park.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.park.model.TokenModel;
import com.disney.wdpro.park.model.UpdatePushStatusRequest;
import com.disney.wdpro.park.model.UpdatePushStatusResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MyCenterUserInfoManager {

    public static class MyCenterTokenEvent extends ResponseEvent<TokenModel> {
    }

    public static class UpdatePushStatusEvent extends ResponseEvent<UpdatePushStatusResponse> {
    }

    @UIEvent
    MyCenterTokenEvent fetchUserTokens();

    @UIEvent
    UpdatePushStatusEvent updatePushStatus(UpdatePushStatusRequest updatePushStatusRequest);
}
