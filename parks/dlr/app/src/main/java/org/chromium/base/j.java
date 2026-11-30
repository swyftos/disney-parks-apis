package org.chromium.base;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class j implements JavaHandlerThread.d {
    j() {
    }

    public static JavaHandlerThread.d c() {
        return new j();
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void a(long j, long j2) {
        dl0.a.o(j, j2);
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void b(long j) {
        dl0.a.p(j);
    }
}
