package com.newrelic.agent.android.instrumentation.okhttp3;

import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
