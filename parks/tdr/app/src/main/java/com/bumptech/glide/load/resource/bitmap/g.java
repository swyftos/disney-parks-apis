package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g implements p116x3.j<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f15927a;

    public g(m mVar) {
        this.f15927a = mVar;
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Bitmap> a(ByteBuffer byteBuffer, int i5, int i6, p116x3.h hVar) throws IOException {
        return this.f15927a.g(byteBuffer, i5, i6, hVar);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, p116x3.h hVar) {
        return this.f15927a.q(byteBuffer);
    }
}
