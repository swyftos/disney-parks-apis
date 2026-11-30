package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.model.TodayPlanResponse;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.exception.ExceptionHandler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/MyPlanManagerImpl;", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/facility/model/FacilityEnvironment;)V", "getHttpApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getEnvironment", "()Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "templateListPath", "", "cellTodayPlanService", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager$ToDayPlanEvent;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanManagerImpl implements MyPlanManager {
    private final FacilityEnvironment environment;
    private final OAuthApiClient httpApiClient;
    private final String templateListPath;

    @Inject
    public MyPlanManagerImpl(OAuthApiClient httpApiClient, FacilityEnvironment environment) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.httpApiClient = httpApiClient;
        this.environment = environment;
        this.templateListPath = "/myplan-vas/plan-today-facilities";
    }

    @Override // com.disney.wdpro.facilityui.manager.MyPlanManager
    public MyPlanManager.ToDayPlanEvent cellTodayPlanService() {
        MyPlanManager.ToDayPlanEvent toDayPlanEvent = new MyPlanManager.ToDayPlanEvent();
        try {
            toDayPlanEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.templateListPath, TodayPlanResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return toDayPlanEvent;
        } catch (Exception e) {
            toDayPlanEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return toDayPlanEvent;
        }
    }

    public final FacilityEnvironment getEnvironment() {
        return this.environment;
    }

    public final OAuthApiClient getHttpApiClient() {
        return this.httpApiClient;
    }
}
