package org.chromium.net.impl;

import android.net.http.UploadDataSink;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class r extends org.chromium.net.i0 {
    private final UploadDataSink a;

    r(UploadDataSink uploadDataSink) {
        this.a = uploadDataSink;
    }

    @Override // org.chromium.net.i0
    public void a(boolean z) {
        this.a.onReadSucceeded(z);
    }

    @Override // org.chromium.net.i0
    public void b(Exception exc) {
        this.a.onRewindError(exc);
    }

    @Override // org.chromium.net.i0
    public void c() {
        this.a.onRewindSucceeded();
    }
}
