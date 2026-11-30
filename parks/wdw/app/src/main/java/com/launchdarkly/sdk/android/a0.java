package com.launchdarkly.sdk.android;

import java.net.URI;

/* JADX INFO: loaded from: classes3.dex */
final class a0 extends vf0.u {
    a0() {
    }

    @Override // vf0.u
    public wf0.a a() {
        URI uri = this.a;
        return (uri == null && this.b == null && this.c == null) ? new wf0.a(s1.a, s1.b, s1.c) : new wf0.a(uri, this.b, this.c);
    }
}
