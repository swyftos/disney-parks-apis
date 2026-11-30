package org.chromium.net.impl;

import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class m {
    private static m b;
    private final String a;

    public m(String str) {
        this.a = str;
    }

    public static m a() {
        m mVar = b;
        return mVar != null ? mVar : new m(Build.TYPE);
    }

    public String b() {
        return this.a;
    }
}
