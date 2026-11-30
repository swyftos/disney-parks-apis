package com.disney.wdpro.guestphotolib.services;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.guestphotolib.model.DirtyWordCheck;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestPhotoApiClientImpl implements GuestPhotoApiClient {
    private static final String NICKNAME = "nickname";
    private static final String PARAM_CHECK = "check";
    private static final String PARAM_CLIENT = "v4/clients";
    private static final String PARAM_DEFAULT = "default";
    private static final String PARAM_DIRTY_WORDS = "dirty-words";
    private static final String PARAM_TEXT = "text";
    private final GuestPhotoEnvironment environment;
    private final OAuthApiClient oAuthApiClient;

    @Inject
    public GuestPhotoApiClientImpl(OAuthApiClient oAuthApiClient, GuestPhotoEnvironment guestPhotoEnvironment) {
        this.oAuthApiClient = oAuthApiClient;
        this.environment = guestPhotoEnvironment;
    }

    @Override // com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient
    public DirtyWordCheck checkForNickName(String str) throws IOException {
        Response responseExecute;
        Preconditions.checkArgument(!Strings.isNullOrEmpty(str));
        DirtyWordCheck dirtyWordCheck = null;
        try {
            responseExecute = this.oAuthApiClient.get(this.environment.getProfileServiceBaseUrl(), DirtyWordCheck.class).withGuestAuthentication().appendEncodedPath(PARAM_CLIENT).appendPath(this.environment.getAuthzClientId()).appendPath(PARAM_DIRTY_WORDS).appendPath("default").appendPath("check").withParam("text", str).setJsonContentType().acceptsJson().execute();
            try {
                dirtyWordCheck = (DirtyWordCheck) responseExecute.getPayload();
            } catch (Exception e) {
                e = e;
                ExceptionHandler.normal(e).handleException();
            }
        } catch (Exception e2) {
            e = e2;
            responseExecute = null;
        }
        if (dirtyWordCheck != null) {
            return dirtyWordCheck;
        }
        throw new IOException(String.format("HTTP response has status %s but body is empty", Integer.valueOf(responseExecute.getStatusCode())));
    }

    @Override // com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient
    public void cleanGuestImageCache() {
        String.format("Cache region: %s cleaned", "guest_image");
    }

    @Override // com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient
    public GuestImageModel getGuestImage(String str) throws Exception {
        return (GuestImageModel) this.oAuthApiClient.get(this.environment.getTicketManagementServiceImageUrl(), GuestImageModel.class).withGuestAuthentication().appendPath("guestImageExternal").withParam(FacialPassConstants.KEY_REQUEST_VISUAL_ID, str).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient
    public Response updateNickName(String str, String str2) throws IOException {
        Preconditions.checkNotNull(str, "vid cannot be null!");
        Preconditions.checkNotNull(str2, "editName cannot be null!");
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        String str3 = String.format("ticket-management-service/v2/entitlements/%s/nickname", str);
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(NICKNAME, str2);
        return this.oAuthApiClient.post(this.environment.getServiceBaseUrl(), Void.class).withGuestAuthentication().appendEncodedPath(str3).withBody(mapNewHashMap).withResponseDecoder(gsonDecoder).acceptsJson().setJsonContentType().execute();
    }
}
