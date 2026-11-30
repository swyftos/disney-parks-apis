package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.network.FEETService;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.io.IOException;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: FEETSender.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/telemetry/FEETSender;", "Lcom/disney/id/android/telemetry/Sender;", "<init>", "()V", "feetService", "Lcom/disney/id/android/network/FEETService;", "getFeetService$IdentitySDK_release", "()Lcom/disney/id/android/network/FEETService;", "setFeetService$IdentitySDK_release", "(Lcom/disney/id/android/network/FEETService;)V", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "setGson$IdentitySDK_release", "(Lcom/google/gson/Gson;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "send", "Lcom/disney/id/android/telemetry/Sender$SenderResponse;", "event", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FEETSender implements Sender {
    private static final String TAG = "FEETSender";

    @Inject
    public FEETService feetService;

    @Inject
    public Gson gson;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    public FEETSender() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public final FEETService getFeetService$IdentitySDK_release() {
        FEETService fEETService = this.feetService;
        if (fEETService != null) {
            return fEETService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feetService");
        return null;
    }

    public final void setFeetService$IdentitySDK_release(FEETService fEETService) {
        Intrinsics.checkNotNullParameter(fEETService, "<set-?>");
        this.feetService = fEETService;
    }

    public final Gson getGson$IdentitySDK_release() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final void setGson$IdentitySDK_release(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    @Override // com.disney.id.android.telemetry.Sender
    public Object send(TelemetryEvent telemetryEvent, Continuation<? super Sender.SenderResponse> continuation) {
        Gson gson$IdentitySDK_release = getGson$IdentitySDK_release();
        TelemetryEventMap telemetryEventMap = telemetryEvent.toTelemetryEventMap();
        String json = !(gson$IdentitySDK_release instanceof Gson) ? gson$IdentitySDK_release.toJson(telemetryEventMap) : GsonInstrumentation.toJson(gson$IdentitySDK_release, telemetryEventMap);
        Gson gson$IdentitySDK_release2 = getGson$IdentitySDK_release();
        Map<String, String> map = (Map) (!(gson$IdentitySDK_release2 instanceof Gson) ? gson$IdentitySDK_release2.fromJson(json, cls) : GsonInstrumentation.fromJson(gson$IdentitySDK_release2, json, cls));
        FEETService feetService$IdentitySDK_release = getFeetService$IdentitySDK_release();
        Intrinsics.checkNotNull(map);
        try {
            Response responseExecute = feetService$IdentitySDK_release.sendEvent(map).execute();
            if (responseExecute.isSuccessful()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Event sent // " + telemetryEvent.getActionName(), null, null, 12, null);
                return Sender.SenderResponse.Success.INSTANCE;
            }
            ResponseBody responseBodyErrorBody = responseExecute.errorBody();
            String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Event send failed // " + telemetryEvent.getActionName() + ", ERROR: " + strString, null, null, 12, null);
            return new Sender.SenderResponse.Failure(responseExecute.code(), strString);
        } catch (IOException e) {
            String message = e.getMessage();
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Event send failed // " + telemetryEvent.getActionName() + ", ERROR: " + message, null, null, 12, null);
            return new Sender.SenderResponse.Failure(-1, message);
        }
    }
}
