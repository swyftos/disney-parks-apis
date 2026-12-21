package com.braze.images;

import android.content.Context;
import java.io.File;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {
    public static File a(Context context, String uniqueName) {
        C4448t.f(context, "context");
        C4448t.f(uniqueName, "uniqueName");
        return new File(context.getCacheDir().getPath() + File.separator + uniqueName);
    }
}
