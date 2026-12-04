package com.braze.images;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {
    public static File a(Context context, String str) {
        t.f(context, "context");
        t.f(str, "uniqueName");
        return new File(context.getCacheDir().getPath() + File.separator + str);
    }
}
