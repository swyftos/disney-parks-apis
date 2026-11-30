package com.baidu.location;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class BDAbstractLocationListener {
    public void onConnectHotSpotMessage(String str, int i6) {
    }

    public void onLocDiagnosticMessage(int i6, int i7, String str) {
    }

    public void onReceiveLocString(String str) {
    }

    public abstract void onReceiveLocation(BDLocation bDLocation);

    public void onReceiveVdrLocation(BDLocation bDLocation) {
    }
}
