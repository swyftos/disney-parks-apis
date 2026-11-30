package org.chromium.net.impl;

import android.net.http.HttpException;
import android.net.http.UrlRequest;
import android.net.http.UrlResponseInfo;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class v implements UrlRequest.Callback {
    private final org.chromium.net.j0.b a;
    private w b;

    public v(org.chromium.net.j0.b bVar) {
        Objects.requireNonNull(bVar, "Callback is required.");
        this.a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws Exception {
        this.a.c(this.b, x.f(urlResponseInfo), byteBuffer);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object e(UrlResponseInfo urlResponseInfo, String str) throws Exception {
        this.a.d(this.b, x.f(urlResponseInfo), str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object f(UrlResponseInfo urlResponseInfo) throws Exception {
        this.a.e(this.b, x.f(urlResponseInfo));
        return null;
    }

    void g(w wVar) {
        this.b = wVar;
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        x xVarF = x.f(urlResponseInfo);
        try {
            this.a.a(this.b, xVarF);
        } finally {
            this.b.f(2, xVarF, null);
        }
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, HttpException httpException) {
        x xVarF = x.f(urlResponseInfo);
        org.chromium.net.f fVarD = q0.d(httpException);
        try {
            this.a.b(this.b, xVarF, fVarD);
        } finally {
            this.b.f(1, xVarF, fVarD);
        }
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onReadCompleted(UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo, final ByteBuffer byteBuffer) throws Exception {
        q0.a(new q0.a() { // from class: org.chromium.net.impl.t
            @Override // org.chromium.net.impl.q0.a
            public final Object run() {
                return this.a.d(urlResponseInfo, byteBuffer);
            }
        }, Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onRedirectReceived(UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo, final String str) throws Exception {
        q0.a(new q0.a() { // from class: org.chromium.net.impl.u
            @Override // org.chromium.net.impl.q0.a
            public final Object run() {
                return this.a.e(urlResponseInfo, str);
            }
        }, Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onResponseStarted(UrlRequest urlRequest, final UrlResponseInfo urlResponseInfo) throws Exception {
        q0.a(new q0.a() { // from class: org.chromium.net.impl.s
            @Override // org.chromium.net.impl.q0.a
            public final Object run() {
                return this.a.f(urlResponseInfo);
            }
        }, Exception.class);
    }

    @Override // android.net.http.UrlRequest.Callback
    public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        x xVarF = x.f(urlResponseInfo);
        try {
            this.a.f(this.b, xVarF);
        } finally {
            this.b.f(0, xVarF, null);
        }
    }
}
