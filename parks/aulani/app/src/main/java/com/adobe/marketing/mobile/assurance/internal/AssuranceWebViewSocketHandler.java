package com.adobe.marketing.mobile.assurance.internal;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface AssuranceWebViewSocketHandler {
    void onSocketConnected(AssuranceWebViewSocket assuranceWebViewSocket);

    void onSocketDataReceived(AssuranceWebViewSocket assuranceWebViewSocket, String str);

    void onSocketDisconnected(AssuranceWebViewSocket assuranceWebViewSocket, String str, int i, boolean z);

    void onSocketError(AssuranceWebViewSocket assuranceWebViewSocket);

    void onSocketStateChange(AssuranceWebViewSocket assuranceWebViewSocket, AssuranceWebViewSocket.SocketReadyState socketReadyState);
}
