package com.github.penfeizhou.animation.loader;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class ResourceStreamLoader extends StreamLoader {
    private final Context mContext;
    private final int mResId;

    public ResourceStreamLoader(Context context, int i) {
        this.mContext = context.getApplicationContext();
        this.mResId = i;
    }

    @Override // com.github.penfeizhou.animation.loader.StreamLoader
    protected InputStream getInputStream() throws IOException {
        return this.mContext.getResources().openRawResource(this.mResId);
    }
}
