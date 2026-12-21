package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class z implements p291w3.j<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f25471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.b f25472b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f25473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Q3.d f25474b;

        a(w wVar, Q3.d dVar) {
            this.f25473a = wVar;
            this.f25474b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.m.b
        public void a(p330z3.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f25474b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.m.b
        public void b() {
            this.f25473a.c();
        }
    }

    public z(m mVar, p330z3.b bVar) {
        this.f25471a = mVar;
        this.f25472b = bVar;
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<Bitmap> a(InputStream inputStream, int i10, int i11, p291w3.h hVar) throws IOException {
        boolean z10;
        w wVar;
        if (inputStream instanceof w) {
            wVar = (w) inputStream;
            z10 = false;
        } else {
            z10 = true;
            wVar = new w(inputStream, this.f25472b);
        }
        Q3.d dVarC = Q3.d.c(wVar);
        try {
            return this.f25471a.f(new Q3.i(dVarC), i10, i11, hVar, new a(wVar, dVarC));
        } finally {
            dVarC.h();
            if (z10) {
                wVar.h();
            }
        }
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, p291w3.h hVar) {
        return this.f25471a.p(inputStream);
    }
}
