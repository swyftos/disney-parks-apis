package com.disney.wdpro.park.manager;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.model.FavoriteListModel;
import com.disney.wdpro.park.settings.Environment;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.service.model.GuestError;
import com.disney.wdpro.support.exception.ExceptionHandler;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB+\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/manager/MyFavoriteManagerImpl;", "Lcom/disney/wdpro/park/manager/MyFavoriteManager;", "settings", "Lcom/disney/wdpro/park/settings/Settings;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "<init>", "(Lcom/disney/wdpro/park/settings/Settings;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "fetchFavoriteList", "Lcom/disney/wdpro/park/manager/MyFavoriteManager$FavoriteListEvent;", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFavoriteManagerImpl implements MyFavoriteManager {
    private static final String HTTP_CODE_SUCCESS = "success";
    private final AuthenticationManager authenticationManager;
    private final OAuthApiClient oAuthApiClient;
    private final Settings<?> settings;

    @Inject
    public MyFavoriteManagerImpl(Settings<?> settings, AuthenticationManager authenticationManager, OAuthApiClient oAuthApiClient) {
        this.settings = settings;
        this.authenticationManager = authenticationManager;
        this.oAuthApiClient = oAuthApiClient;
    }

    @Override // com.disney.wdpro.park.manager.MyFavoriteManager
    public MyFavoriteManager.FavoriteListEvent fetchFavoriteList() {
        HttpApiClient.RequestBuilder requestBuilderWithGuestAuthentication;
        HttpApiClient.RequestBuilder requestBuilderAppendEncodedPath;
        HttpApiClient.RequestBuilder requestBuilderWithHeader;
        HttpApiClient.RequestBuilder requestBuilderWithErrorPayload;
        HttpApiClient.RequestBuilder requestBuilderAcceptsJson;
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder;
        Environment environment;
        MyFavoriteManager.FavoriteListEvent favoriteListEvent = new MyFavoriteManager.FavoriteListEvent();
        AuthenticationManager authenticationManager = this.authenticationManager;
        Response responseExecute = null;
        String userSwid = authenticationManager != null ? authenticationManager.getUserSwid() : null;
        try {
            OAuthApiClient oAuthApiClient = this.oAuthApiClient;
            if (oAuthApiClient != null) {
                Settings<?> settings = this.settings;
                OAuthApiClient.RequestBuilder requestBuilder = oAuthApiClient.get((settings == null || (environment = settings.getEnvironment()) == null) ? null : environment.getServiceBaseUrl(), FavoriteListModel.class);
                if (requestBuilder != null && (requestBuilderWithGuestAuthentication = requestBuilder.withGuestAuthentication()) != null && (requestBuilderAppendEncodedPath = requestBuilderWithGuestAuthentication.appendEncodedPath("resource-assembler-platform/favorite/myfavorite")) != null && (requestBuilderWithHeader = requestBuilderAppendEncodedPath.withHeader("x-guest-id", userSwid)) != null && (requestBuilderWithErrorPayload = requestBuilderWithHeader.withErrorPayload(GuestError.class)) != null && (requestBuilderAcceptsJson = requestBuilderWithErrorPayload.acceptsJson()) != null && (requestBuilderWithResponseDecoder = requestBuilderAcceptsJson.withResponseDecoder(new Decoder.GsonDecoder())) != null) {
                    responseExecute = requestBuilderWithResponseDecoder.execute();
                }
            }
            favoriteListEvent.setResult(responseExecute);
            return favoriteListEvent;
        } catch (Exception e) {
            favoriteListEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return favoriteListEvent;
        }
    }
}
