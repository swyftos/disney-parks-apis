package org.chromium.net;

import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class p {
    private final NetworkCapabilities a;
    private final long b = -1;
    private final long c = -1;

    p(NetworkCapabilities networkCapabilities) {
        this.a = networkCapabilities;
    }

    public boolean a(int i) {
        NetworkCapabilities networkCapabilities = this.a;
        if (networkCapabilities != null) {
            return networkCapabilities.hasCapability(i);
        }
        if (i < 0 || i >= 64) {
            return false;
        }
        return ((1 << i) & this.b) != 0;
    }

    public boolean b(int i) {
        NetworkCapabilities networkCapabilities = this.a;
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(i);
        }
        return i >= 0 && i < 64 && (this.c & ((long) (1 << i))) != 0;
    }
}
