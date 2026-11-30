package com.disney.wdpro.shdr.push_lib.manager;

import android.content.Context;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PushManagerImpl implements PushManager {
    private Context context;
    private PushEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    private class ValidatePushRequestBody {
        String deviceId;
        String jpushRegistrationId;
        String platform;

        public ValidatePushRequestBody(String str, String str2, String str3) {
            this.jpushRegistrationId = str;
            this.platform = str2;
            this.deviceId = str3;
        }
    }

    @Inject
    public PushManagerImpl(Context context, OAuthApiClient oAuthApiClient, PushEnvironment pushEnvironment) {
        this.context = context;
        this.oAuthApiClient = oAuthApiClient;
        this.environment = pushEnvironment;
    }

    @Override // com.disney.wdpro.shdr.push_lib.manager.PushManager
    public void syncDeviceInfo() {
        try {
            String string = SharedPreferenceUtility.getString(this.context, JPushConstant.REG_ID, "");
            String string2 = SharedPreferenceUtility.getString(this.context, JPushConstant.DEVICE_ID, "");
            String string3 = SharedPreferenceUtility.getString(this.context, JPushConstant.LOCALE, "");
            this.oAuthApiClient.post(this.environment.getNotificationServiceBaseUrl(), Void.class).withPublicAuthentication().appendEncodedPath("guest/device/launch").setJsonContentType().withHeader(HttpHeaders.ACCEPT_LANGUAGE, string3).withBody(new ValidatePushRequestBody(string, "Android", string2)).acceptsJson().execute();
        } catch (IOException unused) {
        }
    }
}
