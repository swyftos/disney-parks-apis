package com.google.ar.core;

import android.media.ImageReader;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final /* synthetic */ class q implements ImageReader.OnImageAvailableListener {
    static final /* synthetic */ q a = new q();

    private /* synthetic */ q() {
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final /* synthetic */ void onImageAvailable(ImageReader imageReader) {
        SharedCamera.lambda$setDummyOnImageAvailableListener$0(imageReader);
    }
}
