package com.disney.shdr.geo_location.service;

import android.content.Context;
import com.baidu.platform.comapi.map.MapController;
import com.disney.shdr.geo_location.model.POIList;
import com.disney.shdr.geo_location.model.POISendRequest;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.net.HttpHeaders;
import com.google.gson.JsonParseException;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class POIApiClientImp implements POIApiClient {
    private Context context;
    private OAuthApiClient httpApiClient;

    @Inject
    public POIApiClientImp(Context context, OAuthApiClient oAuthApiClient) {
        this.context = context;
        this.httpApiClient = oAuthApiClient;
    }

    @Override // com.disney.shdr.geo_location.service.POIApiClient
    public POIList downloadPOIList(String str) throws JsonParseException, IOException {
        return (POIList) this.httpApiClient.get(str, POIList.class).withPublicAuthentication().appendEncodedPath("lbs/pois").withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.shdr.geo_location.service.POIApiClient
    public void enterPOIGeoFence(String str, String str2, String str3) throws JsonParseException, IOException {
        this.httpApiClient.post(str, Void.class).withPublicAuthentication().appendEncodedPath("lbs/poi/send").setJsonContentType().withHeader(HttpHeaders.ACCEPT_LANGUAGE, this.context.getSharedPreferences(MapController.DEFAULT_LAYER_TAG, 0).getString(JPushConstant.LOCALE, "")).withBody(new POISendRequest(str2, str3)).acceptsJson().execute();
    }
}
