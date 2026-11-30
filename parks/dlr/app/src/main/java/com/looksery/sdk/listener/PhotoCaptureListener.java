package com.looksery.sdk.listener;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface PhotoCaptureListener {
    void onPhotoCaptured(Bitmap bitmap);

    void onPhotoFailed();
}
