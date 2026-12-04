package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class z implements p116x3.j<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f15993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.b f15994b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f15995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final R3.d f15996b;

        a(w wVar, R3.d dVar) {
            this.f15995a = wVar;
            this.f15996b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.m.b
        public void a(A3.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f15996b.a();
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
            this.f15995a.c();
        }
    }

    public z(m mVar, A3.b bVar) {
        this.f15993a = mVar;
        this.f15994b = bVar;
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Bitmap> a(InputStream inputStream, int i5, int i6, p116x3.h hVar) throws IOException {
        boolean z4;
        w wVar;
        if (inputStream instanceof w) {
            wVar = (w) inputStream;
            z4 = false;
        } else {
            z4 = true;
            wVar = new w(inputStream, this.f15994b);
        }
        R3.d dVarC = R3.d.c(wVar);
        try {
            return this.f15993a.f(new R3.i(dVarC), i5, i6, hVar, new a(wVar, dVarC));
        } finally {
            dVarC.h();
            if (z4) {
                wVar.h();
            }
        }
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, p116x3.h hVar) {
        return this.f15993a.p(inputStream);
    }
}
