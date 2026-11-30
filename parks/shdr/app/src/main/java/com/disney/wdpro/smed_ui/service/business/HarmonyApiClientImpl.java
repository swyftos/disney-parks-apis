package com.disney.wdpro.smed_ui.service.business;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.smed_ui.model.SmedEnvironment;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.CustomizeText;
import com.disney.wdpro.smed_ui.service.model.ImportantInformation;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import com.disney.wdpro.smed_ui.service.model.RunLuckyDrawResponse;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.SmedFunction;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HarmonyApiClientImpl implements HarmonyApiClient {
    private ACPUtils acpUtils;
    private SmedEnvironment environment;
    private OAuthApiClient oAuthApiClient;
    private Time time;

    @Inject
    public HarmonyApiClientImpl(SmedEnvironment smedEnvironment, OAuthApiClient oAuthApiClient, Time time, ACPUtils aCPUtils) {
        this.environment = smedEnvironment;
        this.oAuthApiClient = oAuthApiClient;
        this.time = time;
        this.acpUtils = aCPUtils;
    }

    private String getServiceHost() {
        return HarmonyConstantsKt.getSmedServiceHost(this.acpUtils.getSmedServiceHost());
    }

    private void setBaseUrl(HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder) {
        httpApiClientHolder.baseUrl = this.environment.getSmedServiceBaseUrl();
    }

    @Override // com.disney.wdpro.smed_ui.service.business.HarmonyApiClient
    public LuckyDrawHistoryResponse getLuckyDrawHistory(String str, String str2, String str3) throws IOException {
        Preconditions.checkNotNull(str, "The swId cannot be null");
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 1;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        setBaseUrl(httpApiClientHolder);
        httpApiClientHolder.path = getServiceHost() + SmedFunction.GET_HISTORY.getPath() + str + SmedFunction.HISTORY_SUFFIX.getPath();
        httpApiClientHolder.responseClass = LuckyDrawHistoryResponse.class;
        httpApiClientHolder.paramName = str2;
        httpApiClientHolder.paramValue = str3;
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        GsonBuilder builder = gsonDecoder.getBuilder();
        builder.registerTypeAdapter(ImportantInformation.class, new ImportantInformation.ImportantInformationDeserializer());
        builder.registerTypeAdapter(CustomizeText.class, new CustomizeText.CustomizeTextDeserializer());
        httpApiClientHolder.decoder = gsonDecoder;
        return (LuckyDrawHistoryResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    @Override // com.disney.wdpro.smed_ui.service.business.HarmonyApiClient
    public LuckyDrawResultResponse getLuckyDrawResult(String str, String str2) throws IOException {
        Preconditions.checkNotNull(str2, "The swId cannot be null");
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 1;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        setBaseUrl(httpApiClientHolder);
        httpApiClientHolder.path = getServiceHost() + SmedFunction.GET_LUCKY_DRAW_RESULT.getPath() + str2;
        httpApiClientHolder.responseClass = LuckyDrawResultResponse.class;
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        GsonBuilder builder = gsonDecoder.getBuilder();
        builder.registerTypeAdapter(ImportantInformation.class, new ImportantInformation.ImportantInformationDeserializer());
        builder.registerTypeAdapter(CustomizeText.class, new CustomizeText.CustomizeTextDeserializer());
        httpApiClientHolder.decoder = gsonDecoder;
        return (LuckyDrawResultResponse) new HttpApiClientImpl(httpApiClientHolder).execute();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Request, java.util.HashMap] */
    @Override // com.disney.wdpro.smed_ui.service.business.HarmonyApiClient
    public HarmonyManager.RunLuckyDrawEvent runLuckyDraw(String str, List list) throws IOException {
        Preconditions.checkNotNull(str, "The swId cannot be null");
        Preconditions.checkNotNull(list, "The vids cannot be null");
        HarmonyManager.RunLuckyDrawEvent runLuckyDrawEvent = new HarmonyManager.RunLuckyDrawEvent();
        ?? NewHashMap = Maps.newHashMap();
        NewHashMap.put("swid", str);
        NewHashMap.put(HarmonyConstantsKt.KEY_REQUEST_VIDS, list);
        HttpApiClientImpl.HttpApiClientHolder httpApiClientHolder = new HttpApiClientImpl.HttpApiClientHolder();
        httpApiClientHolder.method = 2;
        httpApiClientHolder.oAuthApiClient = this.oAuthApiClient;
        setBaseUrl(httpApiClientHolder);
        httpApiClientHolder.path = getServiceHost() + SmedFunction.RUN_LUCKY_DRAW.getPath();
        httpApiClientHolder.request = NewHashMap;
        httpApiClientHolder.responseClass = RunLuckyDrawResponse.class;
        runLuckyDrawEvent.setResult((RunLuckyDrawResponse) new HttpApiClientImpl(httpApiClientHolder).execute());
        return runLuckyDrawEvent;
    }
}
