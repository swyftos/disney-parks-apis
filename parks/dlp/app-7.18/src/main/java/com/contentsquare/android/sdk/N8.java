package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.ScreenViewTracker;
import com.contentsquare.android.core.communication.error.ErrorAnalysisInterface;
import com.contentsquare.android.core.communication.error.analysis.NetworkEvent;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nWebViewSessionReplayEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewSessionReplayEventProcessor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewSessionReplayEventProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class N8 {

    @NotNull
    public final E1 a;

    @NotNull
    public final Function0<ErrorAnalysisInterface> b;

    @NotNull
    public final Function0<C5> c;

    @NotNull
    public final C0353x1 d;

    @NotNull
    public final ScreenViewTracker e;

    @NotNull
    public final Logger f;

    /* JADX WARN: Multi-variable type inference failed */
    public N8(@NotNull E1 e1, @NotNull Function0<? extends ErrorAnalysisInterface> function0, @NotNull Function0<C5> function1, @NotNull C0353x1 c0353x1, @NotNull ScreenViewTracker screenViewTracker) {
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(function0, "errorAnalysisModuleProvider");
        Intrinsics.checkNotNullParameter(function1, "sessionReplayProvider");
        Intrinsics.checkNotNullParameter(c0353x1, "eventLimiter");
        Intrinsics.checkNotNullParameter(screenViewTracker, "screenViewTracker");
        this.a = e1;
        this.b = function0;
        this.c = function1;
        this.d = c0353x1;
        this.e = screenViewTracker;
        this.f = new Logger("WebViewSessionReplayEventProcessor");
    }

    public final void a(@NotNull JSONObject jSONObject) {
        boolean zA;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        int i = jSONObject.getInt(LiveUpdateRequest.TYPE);
        if (this.d.a(i)) {
            return;
        }
        if (i == SessionRecordingV1.Event.EventCase.JS_ERROR.getNumber()) {
            zA = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_JS_ERRORS);
            if (zA) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                E1 e1 = this.a;
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "dataObject");
                A2 a2 = new A2(F8.b(e1, jSONObject2, this.e));
                C5 c5 = (C5) this.c.invoke();
                if (c5 != null) {
                    C2 c2 = new C2(a2);
                    Intrinsics.checkNotNullParameter(c2, DatabaseConstants.EVENT_FIELD);
                    c5.b.a(c2);
                }
            }
        } else if (i == SessionRecordingV1.Event.EventCase.CUSTOM_ERROR.getNumber()) {
            zA = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_CUSTOM_ERRORS);
            if (zA) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                E1 e2 = this.a;
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "dataObject");
                T0 t0 = new T0(F8.a(e2, jSONObject3, this.e));
                C5 c6 = (C5) this.c.invoke();
                if (c6 != null) {
                    V0 v0 = new V0(t0);
                    Intrinsics.checkNotNullParameter(v0, DatabaseConstants.EVENT_FIELD);
                    c6.c.a(v0);
                }
            }
        } else if (i == SessionRecordingV1.Event.EventCase.NETWORK_REQUEST_METRIC.getNumber()) {
            boolean zA2 = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_API_ERRORS);
            JSONObject jSONObject4 = jSONObject.getJSONObject("data");
            Intrinsics.checkNotNullExpressionValue(jSONObject4, "dataObject");
            NetworkEvent networkEventA = F8.a(jSONObject4);
            ErrorAnalysisInterface errorAnalysisInterface = (ErrorAnalysisInterface) this.b.invoke();
            if (errorAnalysisInterface == null || !zA2) {
                this.f.e("Unable to send API Error - Error Analysis Module is not available");
                zA = false;
            } else {
                if (networkEventA != null) {
                    errorAnalysisInterface.sendNetworkEvent(networkEventA);
                }
                zA = true;
            }
        } else {
            zA = false;
        }
        if (zA) {
            C0353x1 c0353x1 = this.d;
            c0353x1.getClass();
            if (C0353x1.c.contains(Integer.valueOf(i))) {
                LinkedHashMap linkedHashMap = c0353x1.b;
                Integer numValueOf = Integer.valueOf(i);
                Integer num = (Integer) c0353x1.b.get(Integer.valueOf(i));
                linkedHashMap.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
    }
}
