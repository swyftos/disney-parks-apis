package com.newrelic.agent.android.instrumentation.okhttp3;

import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.g;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class NewRelicWebSocketListener extends WebSocketListener {
    public void onClosed(WebSocket webSocket, int i, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_CLOSE);
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_CLOSING);
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_FAILED_CONNECTION);
    }

    public void onMessage(WebSocket webSocket, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_MESSAGE_RECEIVED);
    }

    public void onOpen(WebSocket webSocket, Response response) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_OPEN);
    }

    public void onMessage(WebSocket webSocket, g gVar) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBSOCKET_MESSAGE_RECEIVED);
    }
}
