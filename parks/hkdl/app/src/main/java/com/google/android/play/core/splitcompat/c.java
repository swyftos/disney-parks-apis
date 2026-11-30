package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.res.AssetManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import fb0.z;
import java.io.File;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public final class c {
    private final g a;

    public c(g gVar) {
        this.a = gVar;
    }

    public static final int b(AssetManager assetManager, File file) {
        int iIntValue = ((Integer) z.d(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
        LogInstrumentation.d("SplitCompat", "addAssetPath completed with " + iIntValue);
        return iIntValue;
    }

    public final synchronized void a(Context context, Set set) {
        AssetManager assets = context.getAssets();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b(assets, (File) it.next());
        }
    }
}
