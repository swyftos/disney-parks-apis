package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b2 extends org.chromium.net.u {
    private final org.chromium.net.u a;

    @Override // org.chromium.net.u
    public Executor a() {
        return this.a.a();
    }

    @Override // org.chromium.net.u
    public void b(int i, long j, int i2) {
        this.a.b(i, j, i2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b2)) {
            return false;
        }
        return this.a.equals(((b2) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
