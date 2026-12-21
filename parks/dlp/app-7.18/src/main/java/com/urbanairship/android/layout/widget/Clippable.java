package com.urbanairship.android.layout.widget;

import androidx.annotation.Dimension;
import androidx.annotation.MainThread;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface Clippable {
    @MainThread
    void setClipPathBorderRadius(@Dimension float f);

    @RequiresApi(api = 30)
    @MainThread
    void setClipPathBorderRadius(@Dimension float[] fArr);
}
