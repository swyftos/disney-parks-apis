package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements p291w3.j<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f25406a = new d();

    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<Bitmap> a(ByteBuffer byteBuffer, int i10, int i11, p291w3.h hVar) throws IOException {
        return this.f25406a.a(ImageDecoder.createSource(byteBuffer), i10, i11, hVar);
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, p291w3.h hVar) throws IOException {
        return true;
    }
}
