package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rj2 {
    public static final boolean a(String str) {
        vc0.j(str, "method");
        return (str.equals(HybridContentServer.WebRequestMethodType.GET) || str.equals(HybridContentServer.WebRequestMethodType.HEAD)) ? false : true;
    }
}
