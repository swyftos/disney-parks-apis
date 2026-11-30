package com.launchdarkly.sdk.android;

import java.net.URI;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class a0 extends hf0.u {
    a0() {
    }

    @Override // hf0.u
    public if0.a a() {
        URI uri = this.a;
        return (uri == null && this.b == null && this.c == null) ? new if0.a(s1.a, s1.b, s1.c) : new if0.a(uri, this.b, this.c);
    }
}
