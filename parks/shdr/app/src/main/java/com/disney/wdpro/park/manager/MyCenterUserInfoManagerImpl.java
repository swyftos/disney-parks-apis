package com.disney.wdpro.park.manager;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.model.TokenModel;
import com.disney.wdpro.park.model.UpdatePushStatusRequest;
import com.disney.wdpro.park.model.UpdatePushStatusResponse;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.service.model.GuestError;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MyCenterUserInfoManagerImpl implements MyCenterUserInfoManager {
    private static final String CHANGE_PREFERENCE = "api/v1/ext/account-operation/change-preference";
    private AuthenticationManager authenticationManager;
    private OAuthApiClient oAuthApiClient;
    private Settings<?> settings;

    @Inject
    public MyCenterUserInfoManagerImpl(Settings<?> settings, AuthenticationManager authenticationManager, OAuthApiClient oAuthApiClient) {
        this.authenticationManager = authenticationManager;
        this.oAuthApiClient = oAuthApiClient;
        this.settings = settings;
    }

    @Override // com.disney.wdpro.park.manager.MyCenterUserInfoManager
    public MyCenterUserInfoManager.MyCenterTokenEvent fetchUserTokens() {
        String userSwid = this.authenticationManager.getUserSwid();
        MyCenterUserInfoManager.MyCenterTokenEvent myCenterTokenEvent = new MyCenterUserInfoManager.MyCenterTokenEvent();
        try {
            myCenterTokenEvent.setResult(new TokenModel(this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", userSwid, false), this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest.refresh", userSwid, false)));
            return myCenterTokenEvent;
        } catch (AuthenticatorException e) {
            e.printStackTrace();
            myCenterTokenEvent.setResult(false);
            return myCenterTokenEvent;
        }
    }

    @Override // com.disney.wdpro.park.manager.MyCenterUserInfoManager
    public MyCenterUserInfoManager.UpdatePushStatusEvent updatePushStatus(UpdatePushStatusRequest updatePushStatusRequest) {
        MyCenterUserInfoManager.UpdatePushStatusEvent updatePushStatusEvent = new MyCenterUserInfoManager.UpdatePushStatusEvent();
        try {
            updatePushStatusEvent.setResult((UpdatePushStatusResponse) this.oAuthApiClient.post(this.settings.getEnvironment().getProfileServiceBaseUrl(), UpdatePushStatusResponse.class).withGuestAuthentication().appendEncodedPath(CHANGE_PREFERENCE).withErrorPayload(GuestError.class).withBody(updatePushStatusRequest).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload());
            return updatePushStatusEvent;
        } catch (Exception e) {
            updatePushStatusEvent.setResult(false);
            e.printStackTrace();
            return updatePushStatusEvent;
        }
    }
}
