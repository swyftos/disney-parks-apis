package com.disney.wdpro.facilityui.manager;

import android.text.TextUtils;
import com.disney.wdpro.facility.business.AssembleUpsellDecoder;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.model.FacilityAddCollectResult;
import com.disney.wdpro.facilityui.model.FacilityCollectStatusResponse;
import com.disney.wdpro.facilityui.model.UpsellResult;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AssembleUpsellManagerImpl implements AssembleUpsellManager {
    private static final String COLLECT_TYPE_KEY = "type";
    private static final String DUMMY_TYPE = "dummyType";
    private static final String FACILITY_COLLECT_ID = "id";
    private static final String FACILITY_ID = "facilityId";
    private static final String FINDER_DETAIL = "/resource-assembler-platform/v2/facility/detail";
    private static final String FINDER_DETAIL_ADD_COLLECT_API = "/favourite-service/favourite/";
    private static final String FINDER_DETAIL_COLLECT_STATUS_API = "/favourite-service/favourite/check";
    private static final String FINDER_DETAIL_DELETE_COLLECT_API = "/favourite-service/favourite/delete";
    private static final String POI_ID = "poiId";
    private static final String USER_ID_KEY = "swid";
    private static final String facilityCollectType = "facility";
    private AssembleUpsellDecoder assembleUpsellDecoder;
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpApiClient;

    @Inject
    public AssembleUpsellManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment facilityEnvironment, AssembleUpsellDecoder assembleUpsellDecoder) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.assembleUpsellDecoder = (AssembleUpsellDecoder) Preconditions.checkNotNull(assembleUpsellDecoder);
    }

    private <T> ResponseEvent buildResponseEvent(ResponseEvent responseEvent, HttpApiClient.RequestBuilder requestBuilder) {
        try {
            responseEvent.setResult(requestBuilder.execute());
            return responseEvent;
        } catch (IOException e) {
            responseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return responseEvent;
        }
    }

    private <T> HttpApiClient.RequestBuilder builderHttpApiClientBuilder(OAuthApiClient.RequestBuilder requestBuilder, Object obj) {
        return requestBuilder.withGuestAuthentication().withBody(obj).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
    }

    private HashMap getCollectRequestBody(String str, String str2) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("id", str2);
        mapNewHashMap.put("swid", str);
        mapNewHashMap.put("type", "facility");
        return mapNewHashMap;
    }

    @Override // com.disney.wdpro.facilityui.manager.AssembleUpsellManager
    public AssembleUpsellManager.FacilityCollectCallResponseEvent callAddCollect(String str, String str2) {
        return (AssembleUpsellManager.FacilityCollectCallResponseEvent) buildResponseEvent(new AssembleUpsellManager.FacilityCollectCallResponseEvent(), builderHttpApiClientBuilder(this.httpApiClient.put(this.environment.getServiceBaseUrl() + FINDER_DETAIL_ADD_COLLECT_API, FacilityAddCollectResult.class), getCollectRequestBody(str, str2)));
    }

    @Override // com.disney.wdpro.facilityui.manager.AssembleUpsellManager
    public AssembleUpsellManager.FacilityCollectCallResponseEvent callCancelCollect(String str, String str2) {
        return (AssembleUpsellManager.FacilityCollectCallResponseEvent) buildResponseEvent(new AssembleUpsellManager.FacilityCollectCallResponseEvent(), builderHttpApiClientBuilder(this.httpApiClient.post(this.environment.getServiceBaseUrl() + FINDER_DETAIL_DELETE_COLLECT_API, FacilityAddCollectResult.class), getCollectRequestBody(str, str2)));
    }

    @Override // com.disney.wdpro.facilityui.manager.AssembleUpsellManager
    public AssembleUpsellManager.FacilityCollectStatusEvent callCollectStatus(String str, String str2) {
        return (AssembleUpsellManager.FacilityCollectStatusEvent) buildResponseEvent(new AssembleUpsellManager.FacilityCollectStatusEvent(), builderHttpApiClientBuilder(this.httpApiClient.post(this.environment.getServiceBaseUrl() + FINDER_DETAIL_COLLECT_STATUS_API, FacilityCollectStatusResponse.class), getCollectRequestBody(str, str2)));
    }

    @Override // com.disney.wdpro.facilityui.manager.AssembleUpsellManager
    public AssembleUpsellManager.AssembleUpSellInfoEvent loadAssembleUpsell(String str, String str2, String str3) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("facilityId", str);
        mapNewHashMap.put(DUMMY_TYPE, str3);
        if (!TextUtils.isEmpty(str2)) {
            mapNewHashMap.put(POI_ID, str2);
        }
        AssembleUpsellManager.AssembleUpSellInfoEvent assembleUpSellInfoEvent = new AssembleUpsellManager.AssembleUpSellInfoEvent();
        try {
            assembleUpSellInfoEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + FINDER_DETAIL, UpsellResult.class).withPublicAuthentication().withBody(mapNewHashMap).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
        } catch (IOException e) {
            assembleUpSellInfoEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
        }
        if (assembleUpSellInfoEvent.getPayload() != null && assembleUpSellInfoEvent.getPayload().getData() != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new Gson().toJson(assembleUpSellInfoEvent.getPayload().getData()).getBytes());
            try {
                this.assembleUpsellDecoder.inputDate(str, str3);
                this.assembleUpsellDecoder.decode(byteArrayInputStream, null);
            } catch (IOException e2) {
                ExceptionHandler.normal(e2).handleException();
            }
        }
        return assembleUpSellInfoEvent;
    }
}
