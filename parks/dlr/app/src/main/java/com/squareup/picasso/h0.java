package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface h0 {
    void onBitmapFailed(Exception exc, Drawable drawable);

    void onBitmapLoaded(Bitmap bitmap, v.e eVar);

    void onPrepareLoad(Drawable drawable);
}
