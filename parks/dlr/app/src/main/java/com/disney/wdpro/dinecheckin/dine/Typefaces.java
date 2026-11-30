package com.disney.wdpro.dinecheckin.dine;

import android.content.Context;
import android.graphics.Typeface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Instrumented
public final class Typefaces {
    private static final String TAG = "Typefaces";
    private static final HashMap<String, Typeface> cache = new HashMap<>();

    private Typefaces() {
    }

    public static Typeface get(Context context, String str) {
        Typeface typeface;
        HashMap<String, Typeface> map = cache;
        synchronized (map) {
            if (!map.containsKey(str)) {
                try {
                    map.put(str, Typeface.createFromAsset(context.getAssets(), str));
                } catch (Exception e) {
                    LogInstrumentation.e(TAG, "Could not get typeface '" + str + "' because " + e.getMessage());
                    return null;
                }
            }
            typeface = map.get(str);
        }
        return typeface;
    }
}
