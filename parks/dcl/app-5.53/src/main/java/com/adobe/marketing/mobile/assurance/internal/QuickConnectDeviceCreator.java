package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: QuickConnectDeviceCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0016R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/QuickConnectDeviceCreator;", "Ljava/lang/Runnable;", "orgId", "", "clientId", AssuranceConstants.QuickConnect.KEY_DEVICE_NAME, "callback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Lcom/adobe/marketing/mobile/assurance/internal/Response;", "Lcom/adobe/marketing/mobile/services/HttpConnecting;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "buildRequest", "Lcom/adobe/marketing/mobile/services/NetworkRequest;", "getCallback", "makeRequest", "", "networkRequest", "run", "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class QuickConnectDeviceCreator implements Runnable {
    private static final String LOG_SOURCE = "QuickConnectDeviceCreator";
    private final AdobeCallback<Response<HttpConnecting, AssuranceConstants.AssuranceConnectionError>> callback;
    private final String clientId;
    private final String deviceName;
    private final String orgId;

    public QuickConnectDeviceCreator(String str, String str2, String str3, AdobeCallback<Response<HttpConnecting, AssuranceConstants.AssuranceConnectionError>> adobeCallback) {
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(str2, "clientId");
        Intrinsics.checkNotNullParameter(str3, AssuranceConstants.QuickConnect.KEY_DEVICE_NAME);
        Intrinsics.checkNotNullParameter(adobeCallback, "callback");
        this.orgId = str;
        this.clientId = str2;
        this.deviceName = str3;
        this.callback = adobeCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkRequest networkRequestBuildRequest;
        try {
            networkRequestBuildRequest = buildRequest();
        } catch (Exception e) {
            Log.trace("Assurance", LOG_SOURCE, "Exception attempting to build request. " + e.getMessage(), new Object[0]);
            networkRequestBuildRequest = null;
        }
        if (networkRequestBuildRequest == null) {
            this.callback.call(new Response.Failure(AssuranceConstants.AssuranceConnectionError.CREATE_DEVICE_REQUEST_MALFORMED));
        } else {
            makeRequest(networkRequestBuildRequest);
        }
    }

    private final NetworkRequest buildRequest() {
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION), TuplesKt.to("Content-Type", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION)});
        String string = JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("orgId", this.orgId), TuplesKt.to(AssuranceConstants.QuickConnect.KEY_DEVICE_NAME, this.deviceName), TuplesKt.to("clientId", this.clientId)})));
        Intrinsics.checkNotNullExpressionValue(string, "jsonBody.toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        HttpMethod httpMethod = HttpMethod.POST;
        AssuranceConstants.QuickConnect quickConnect = AssuranceConstants.QuickConnect.INSTANCE;
        return new NetworkRequest("https://device.griffon.adobe.com/device/create", httpMethod, bytes, mapMapOf, quickConnect.getCONNECTION_TIMEOUT_MS(), quickConnect.getREAD_TIMEOUT_MS());
    }

    private final void makeRequest(NetworkRequest networkRequest) {
        ServiceProvider.getInstance().getNetworkService().connectAsync(networkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.QuickConnectDeviceCreator$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                QuickConnectDeviceCreator.makeRequest$lambda$0(this.f$0, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeRequest$lambda$0(QuickConnectDeviceCreator quickConnectDeviceCreator, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(quickConnectDeviceCreator, "this$0");
        if (httpConnecting == null) {
            quickConnectDeviceCreator.callback.call(new Response.Failure(AssuranceConstants.AssuranceConnectionError.UNEXPECTED_ERROR));
            return;
        }
        int responseCode = httpConnecting.getResponseCode();
        if (responseCode == 201 || 200 == responseCode) {
            Log.debug("Assurance", "Assurance", "Registration request succeeded: %s", Integer.valueOf(responseCode));
            quickConnectDeviceCreator.callback.call(new Response.Success(httpConnecting));
        } else {
            Log.trace("Assurance", LOG_SOURCE, "Device registration failed with code : " + responseCode + " and message: " + httpConnecting.getResponseMessage() + '.', new Object[0]);
            quickConnectDeviceCreator.callback.call(new Response.Failure(AssuranceConstants.AssuranceConnectionError.CREATE_DEVICE_REQUEST_FAILED));
        }
        httpConnecting.close();
    }

    public final AdobeCallback<Response<HttpConnecting, AssuranceConstants.AssuranceConnectionError>> getCallback() {
        return this.callback;
    }
}
