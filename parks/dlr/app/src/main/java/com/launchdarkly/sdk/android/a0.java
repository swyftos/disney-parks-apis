package com.launchdarkly.sdk.android;

import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class a0 extends ne0.u {
    a0() {
    }

    @Override // ne0.u
    public oe0.a a() {
        URI uri = this.a;
        return (uri == null && this.b == null && this.c == null) ? new oe0.a(s1.a, s1.b, s1.c) : new oe0.a(uri, this.b, this.c);
    }
}
