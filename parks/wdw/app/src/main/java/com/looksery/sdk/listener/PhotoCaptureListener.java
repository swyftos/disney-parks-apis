package com.looksery.sdk.listener;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public interface PhotoCaptureListener {
    void onPhotoCaptured(Bitmap bitmap);

    void onPhotoFailed();
}
