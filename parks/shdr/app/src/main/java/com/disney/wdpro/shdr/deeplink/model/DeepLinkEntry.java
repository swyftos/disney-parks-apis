package com.disney.wdpro.shdr.deeplink.model;

import android.app.Activity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DeepLinkEntry {
    private final Class<? extends Activity> activityClass;
    private final String uri;

    public DeepLinkEntry(String str, Class<? extends Activity> cls) {
        this.uri = str;
        this.activityClass = cls;
    }

    public Class<? extends Activity> getActivityClass() {
        return this.activityClass;
    }

    public boolean matches(String str) {
        return str.equalsIgnoreCase(this.uri);
    }
}
