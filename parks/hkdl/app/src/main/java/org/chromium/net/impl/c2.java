package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c2 extends org.chromium.net.v {
    private final org.chromium.net.v a;

    @Override // org.chromium.net.v
    public Executor a() {
        return this.a.a();
    }

    @Override // org.chromium.net.v
    public void b(int i, long j, int i2) {
        this.a.b(i, j, i2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c2)) {
            return false;
        }
        return this.a.equals(((c2) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
