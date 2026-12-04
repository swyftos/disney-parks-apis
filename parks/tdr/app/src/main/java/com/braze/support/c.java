package com.braze.support;

import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f15361a = new c();

    public static final com.braze.enums.e a(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return com.braze.enums.e.NONE;
        }
        int iMin = Math.min(networkCapabilities.getLinkDownstreamBandwidthKbps(), networkCapabilities.getLinkUpstreamBandwidthKbps());
        if (iMin > 14000) {
            return com.braze.enums.e.GREAT;
        }
        return iMin > 4000 ? com.braze.enums.e.GOOD : com.braze.enums.e.BAD;
    }
}
