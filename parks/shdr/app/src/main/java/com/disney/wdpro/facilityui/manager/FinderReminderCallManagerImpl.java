package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.model.jpushModel.CreateReminderScheduleResponse;
import com.disney.wdpro.facilityui.model.jpushModel.DeleteReminderScheduleResponse;
import com.disney.wdpro.facilityui.model.jpushModel.JPushCreateReminderScheduleBody;
import com.disney.wdpro.facilityui.model.jpushModel.JPushDeleteReminderScheduleBody;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002J4\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u001aR\u00020\u001c\"\u0004\b\u0000\u0010\u001b2\u0010\u0010\u001d\u001a\f\u0012\u0004\u0012\u0002H\u001b0\u001eR\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H\u0002J6\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001b0\"\"\u0004\b\u0000\u0010\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u001b0\"2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u001aR\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManagerImpl;", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/facility/model/FacilityEnvironment;)V", "getHttpApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getEnvironment", "()Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "createReminderScheduleApi", "", "deleteReminderScheduleApi", "createJPushReminderScheduleApi", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$CreateJPushReminderScheduleEvent;", "createReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody;", "deleteJPushReminderScheduleApi", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$DeleteJPushReminderScheduleEvent;", "deleteReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushDeleteReminderScheduleBody;", "getApi", "url", "builderHttpApiClientBuilder", "Lcom/disney/wdpro/httpclient/HttpApiClient$RequestBuilder;", "T", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "requestBuilder", "Lcom/disney/wdpro/httpclient/OAuthApiClient$RequestBuilder;", "requestBody", "", "buildResponseEvent", "Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "responseEvent", "response", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderReminderCallManagerImpl implements FinderReminderCallManager {
    private final String createReminderScheduleApi;
    private final String deleteReminderScheduleApi;
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpApiClient;

    @Inject
    public FinderReminderCallManagerImpl(OAuthApiClient httpApiClient, FacilityEnvironment environment) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.httpApiClient = httpApiClient;
        this.environment = environment;
        this.createReminderScheduleApi = "/unified-messaging-platform/api/jpush/create";
        this.deleteReminderScheduleApi = "/unified-messaging-platform/api/jpush/delete";
    }

    private final <T> ResponseEvent<T> buildResponseEvent(ResponseEvent<T> responseEvent, HttpApiClient.RequestBuilder response) {
        Response responseExecute;
        if (response != null) {
            try {
                responseExecute = response.execute();
            } catch (IOException e) {
                responseEvent.setResult(false);
                ExceptionHandler.normal(e).handleException();
                return responseEvent;
            }
        } else {
            responseExecute = null;
        }
        responseEvent.setResult(responseExecute);
        return responseEvent;
    }

    private final <T> HttpApiClient.RequestBuilder builderHttpApiClientBuilder(OAuthApiClient.RequestBuilder requestBuilder, Object requestBody) {
        return requestBuilder.withPublicAuthentication().withBody(requestBody).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
    }

    private final String getApi(String url) {
        return this.environment.getServiceBaseUrl() + url;
    }

    @Override // com.disney.wdpro.facilityui.manager.FinderReminderCallManager
    public FinderReminderCallManager.CreateJPushReminderScheduleEvent createJPushReminderScheduleApi(JPushCreateReminderScheduleBody createReminderScheduleBody) {
        Intrinsics.checkNotNullParameter(createReminderScheduleBody, "createReminderScheduleBody");
        OAuthApiClient.RequestBuilder requestBuilderPost = this.httpApiClient.post(getApi(this.createReminderScheduleApi), CreateReminderScheduleResponse.class);
        Intrinsics.checkNotNullExpressionValue(requestBuilderPost, "post(...)");
        ResponseEvent responseEventBuildResponseEvent = buildResponseEvent(new FinderReminderCallManager.CreateJPushReminderScheduleEvent(), builderHttpApiClientBuilder(requestBuilderPost, createReminderScheduleBody));
        Intrinsics.checkNotNull(responseEventBuildResponseEvent, "null cannot be cast to non-null type com.disney.wdpro.facilityui.manager.FinderReminderCallManager.CreateJPushReminderScheduleEvent");
        return (FinderReminderCallManager.CreateJPushReminderScheduleEvent) responseEventBuildResponseEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.FinderReminderCallManager
    public FinderReminderCallManager.DeleteJPushReminderScheduleEvent deleteJPushReminderScheduleApi(JPushDeleteReminderScheduleBody deleteReminderScheduleBody) {
        Intrinsics.checkNotNullParameter(deleteReminderScheduleBody, "deleteReminderScheduleBody");
        OAuthApiClient.RequestBuilder requestBuilderPost = this.httpApiClient.post(getApi(this.deleteReminderScheduleApi), DeleteReminderScheduleResponse.class);
        Intrinsics.checkNotNullExpressionValue(requestBuilderPost, "post(...)");
        ResponseEvent responseEventBuildResponseEvent = buildResponseEvent(new FinderReminderCallManager.DeleteJPushReminderScheduleEvent(), builderHttpApiClientBuilder(requestBuilderPost, deleteReminderScheduleBody));
        Intrinsics.checkNotNull(responseEventBuildResponseEvent, "null cannot be cast to non-null type com.disney.wdpro.facilityui.manager.FinderReminderCallManager.DeleteJPushReminderScheduleEvent");
        return (FinderReminderCallManager.DeleteJPushReminderScheduleEvent) responseEventBuildResponseEvent;
    }

    public final FacilityEnvironment getEnvironment() {
        return this.environment;
    }

    public final OAuthApiClient getHttpApiClient() {
        return this.httpApiClient;
    }
}
