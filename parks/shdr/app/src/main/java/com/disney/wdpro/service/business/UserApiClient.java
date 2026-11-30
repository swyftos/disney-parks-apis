package com.disney.wdpro.service.business;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.disney.wdpro.service.model.ValidatePushRequestBody;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface UserApiClient extends CacheContextModifier<UserApiClient> {
    void bindDeviceWithProfile(ValidatePushRequestBody validatePushRequestBody, String str, String str2, String str3, String str4, String str5, String str6);

    UserBaseInfoResponse getUserBaseInfo() throws IOException;
}
