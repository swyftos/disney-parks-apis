package com.disney.wdpro.myplanrevamp.manager;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.myplanrevamp.MyPlanRevampEnvironment;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.net.HttpHeaders;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClientImpl;", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/myplanrevamp/MyPlanRevampEnvironment;)V", "cancelDspEntitlements", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient$MyPlanCancelDspEvent;", "entitlements", "", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanRevampApiClientImpl implements MyPlanRevampApiClient {
    private final MyPlanRevampEnvironment environment;
    private final OAuthApiClient httpApiClient;

    @Inject
    public MyPlanRevampApiClientImpl(OAuthApiClient httpApiClient, MyPlanRevampEnvironment environment) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.httpApiClient = httpApiClient;
        this.environment = environment;
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClient
    public MyPlanRevampApiClient.MyPlanCancelDspEvent cancelDspEntitlements(List<String> entitlements) {
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        Preconditions.checkNotNull(entitlements, "entitlements cannot be null!", new Object[0]);
        Preconditions.checkState(!entitlements.isEmpty(), "entitlements cannot be empty!", new Object[0]);
        MyPlanRevampApiClient.MyPlanCancelDspEvent myPlanCancelDspEvent = new MyPlanRevampApiClient.MyPlanCancelDspEvent();
        HttpApiClient.RequestBuilder requestBuilderAppendPath = this.httpApiClient.delete(this.environment.getMyPlanRevampCancelDspServiceUrl(), Object.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").appendPath("orchestration");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strJoin = Joiner.on(';').join("entitlement", "entitlement-ids=%s", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
        String str = String.format(strJoin, Arrays.copyOf(new Object[]{Joiner.on(',').join(entitlements)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            requestBuilderAppendPath.appendEncodedPath(str).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute();
            myPlanCancelDspEvent.setResult(true);
            return myPlanCancelDspEvent;
        } catch (Exception e) {
            myPlanCancelDspEvent.setResult(false);
            myPlanCancelDspEvent.setException(e);
            ExceptionHandler.normal(e).handleException();
            return myPlanCancelDspEvent;
        }
    }
}
