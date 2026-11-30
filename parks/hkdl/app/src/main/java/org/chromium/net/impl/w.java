package org.chromium.net.impl;

import android.net.http.UrlRequest;
import java.nio.ByteBuffer;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class w extends org.chromium.net.k {
    private final UrlRequest a;
    private final i b;
    private final String c;
    private final Collection<Object> d;
    private final d2 e;

    w(UrlRequest urlRequest, i iVar, String str, Collection<Object> collection, org.chromium.net.f0.a aVar) {
        this.a = urlRequest;
        this.b = iVar;
        this.c = str;
        this.d = collection;
        this.e = aVar == null ? null : new d2(aVar);
    }

    static w e(UrlRequest urlRequest, v vVar, i iVar, String str, Collection<Object> collection, org.chromium.net.f0.a aVar) {
        w wVar = new w(urlRequest, iVar, str, collection, aVar);
        vVar.g(wVar);
        return wVar;
    }

    @Override // org.chromium.net.j0
    public void a() {
        this.a.cancel();
    }

    @Override // org.chromium.net.j0
    public void b() {
        this.a.followRedirect();
    }

    @Override // org.chromium.net.j0
    public void c(ByteBuffer byteBuffer) {
        this.a.read(byteBuffer);
    }

    @Override // org.chromium.net.j0
    public void d() {
        this.a.start();
    }

    void f(int i, x xVar, org.chromium.net.f fVar) {
        p.a(this.b, this.c, this.d, this.e, i, xVar, fVar);
    }
}
