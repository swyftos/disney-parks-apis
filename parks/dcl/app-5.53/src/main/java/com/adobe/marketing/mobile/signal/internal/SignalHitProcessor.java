package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitProcessingResult;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: SignalHitProcessor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHitProcessor;", "Lcom/adobe/marketing/mobile/services/HitProcessing;", "()V", "networkService", "Lcom/adobe/marketing/mobile/services/Networking;", "(Lcom/adobe/marketing/mobile/services/Networking;)V", "buildNetworkRequest", "Lcom/adobe/marketing/mobile/services/NetworkRequest;", "entity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "processHit", "", "processingResult", "Lcom/adobe/marketing/mobile/services/HitProcessingResult;", "retryInterval", "", "Companion", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nSignalHitProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignalHitProcessor.kt\ncom/adobe/marketing/mobile/signal/internal/SignalHitProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
public final class SignalHitProcessor implements HitProcessing {
    private static final String CLASS_NAME = "SignalHitProcessor";
    private static final int HIT_QUEUE_RETRY_TIME_SECONDS = 30;
    private final Networking networkService;

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public int retryInterval(DataEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return HIT_QUEUE_RETRY_TIME_SECONDS;
    }

    public SignalHitProcessor() {
        Networking networkService = ServiceProvider.getInstance().getNetworkService();
        Intrinsics.checkNotNullExpressionValue(networkService, "getInstance().networkService");
        this.networkService = networkService;
    }

    public SignalHitProcessor(Networking networking) {
        Intrinsics.checkNotNullParameter(networking, "networkService");
        this.networkService = networking;
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public void processHit(DataEntity entity, final HitProcessingResult processingResult) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(processingResult, "processingResult");
        final NetworkRequest networkRequestBuildNetworkRequest = buildNetworkRequest(entity);
        if (networkRequestBuildNetworkRequest == null) {
            Log.warning("Signal", CLASS_NAME, "Drop this data entity as it's not able to convert it to a valid Signal request: " + entity.getData(), new Object[0]);
            processingResult.complete(true);
            return;
        }
        this.networkService.connectAsync(networkRequestBuildNetworkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.signal.internal.SignalHitProcessor$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                SignalHitProcessor.processHit$lambda$2(processingResult, networkRequestBuildNetworkRequest, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processHit$lambda$2(HitProcessingResult hitProcessingResult, NetworkRequest networkRequest, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(hitProcessingResult, "$processingResult");
        Intrinsics.checkNotNullParameter(networkRequest, "$request");
        if (httpConnecting == null) {
            Log.debug("Signal", CLASS_NAME, "Network request returned null connection. Will retry request later.", new Object[0]);
            hitProcessingResult.complete(false);
            return;
        }
        int responseCode = httpConnecting.getResponseCode();
        SignalConstants signalConstants = SignalConstants.INSTANCE;
        if (ArraysKt.contains(signalConstants.getHTTP_SUCCESS_CODES(), responseCode)) {
            Log.debug("Signal", CLASS_NAME, "Signal request (" + networkRequest.getUrl() + ") successfully sent.", new Object[0]);
            hitProcessingResult.complete(true);
        } else if (ArraysKt.contains(signalConstants.getRECOVERABLE_ERROR_CODES(), responseCode)) {
            Log.debug("Signal", CLASS_NAME, "Signal request failed with recoverable error (" + responseCode + ").Will retry sending the request (" + networkRequest.getUrl() + ") later.", new Object[0]);
            hitProcessingResult.complete(false);
        } else {
            Log.warning("Signal", CLASS_NAME, "Signal request (" + networkRequest.getUrl() + ") failed with unrecoverable error (" + responseCode + ").", new Object[0]);
            hitProcessingResult.complete(true);
        }
        Unit unit = Unit.INSTANCE;
        httpConnecting.close();
    }

    private final NetworkRequest buildNetworkRequest(DataEntity entity) {
        Map mapMapOf;
        SignalHit signalHitFrom$signal_phoneRelease = SignalHit.INSTANCE.from$signal_phoneRelease(entity);
        if (signalHitFrom$signal_phoneRelease.getUrl().length() == 0) {
            Log.warning("Signal", CLASS_NAME, "Failed to build Signal request (URL is null).", new Object[0]);
            return null;
        }
        int iTimeout$signal_phoneRelease = signalHitFrom$signal_phoneRelease.timeout$signal_phoneRelease(0);
        if (iTimeout$signal_phoneRelease <= 0) {
            iTimeout$signal_phoneRelease = 2;
        }
        int i = iTimeout$signal_phoneRelease;
        String body = signalHitFrom$signal_phoneRelease.getBody();
        HttpMethod httpMethod = body.length() == 0 ? HttpMethod.GET : HttpMethod.POST;
        String contentType = signalHitFrom$signal_phoneRelease.getContentType();
        if (contentType.length() == 0) {
            mapMapOf = MapsKt.emptyMap();
        } else {
            mapMapOf = MapsKt.mapOf(TuplesKt.to("Content-Type", contentType));
        }
        Map map = mapMapOf;
        String url = signalHitFrom$signal_phoneRelease.getUrl();
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return new NetworkRequest(url, httpMethod, bytes, map, i, i);
    }
}
