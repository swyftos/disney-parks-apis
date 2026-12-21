package com.newrelic.agent.android.instrumentation.okhttp3;

import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class NewRelicWebSocketListener extends WebSocketListener {
    public void onOpen(WebSocket webSocket, Response response) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_OPEN);
    }

    public void onMessage(WebSocket webSocket, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_MESSAGE_RECEIVED);
    }

    public void onMessage(WebSocket webSocket, ByteString byteString) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_MESSAGE_RECEIVED);
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_CLOSING);
    }

    public void onClosed(WebSocket webSocket, int i, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_CLOSE);
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_FAILED_CONNECTION);
    }
}
