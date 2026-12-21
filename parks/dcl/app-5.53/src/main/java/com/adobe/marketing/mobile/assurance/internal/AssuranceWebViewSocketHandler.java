package com.adobe.marketing.mobile.assurance.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
interface AssuranceWebViewSocketHandler {
    void onSocketConnected(AssuranceWebViewSocket assuranceWebViewSocket);

    void onSocketDataReceived(AssuranceWebViewSocket assuranceWebViewSocket, String str);

    void onSocketDisconnected(AssuranceWebViewSocket assuranceWebViewSocket, String str, int i, boolean z);

    void onSocketError(AssuranceWebViewSocket assuranceWebViewSocket);

    void onSocketStateChange(AssuranceWebViewSocket assuranceWebViewSocket, AssuranceWebViewSocket.SocketReadyState socketReadyState);
}
