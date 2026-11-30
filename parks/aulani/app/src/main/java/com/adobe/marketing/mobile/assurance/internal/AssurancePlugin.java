package com.adobe.marketing.mobile.assurance.internal;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface AssurancePlugin {
    String getControlType();

    String getVendor();

    void onEventReceived(AssuranceEvent assuranceEvent);

    void onRegistered(AssuranceSession assuranceSession);

    void onSessionConnected();

    void onSessionDisconnected(int i);

    void onSessionTerminated();
}
