package com.disney.wdpro.ref_unify_messaging.model;

import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public class b extends a {
    public static final String EXTRA_CONTENT = "content";
    public static final String EXTRA_DEEPLINK_URL = "deeplink-url";
    public static final String EXTRA_FEATURE = "feature";
    private static final String EXTRA_IMAGE_URL = "imageURL";
    private static final String EXTRA_LIGHTS = "lights";
    private static final String EXTRA_MESSAGE = "alert";
    private static final String EXTRA_SOUND = "sound";
    public static final String EXTRA_SWID = "swid";
    private static final String EXTRA_TITLE = "title";
    private static final String EXTRA_VIBRATE = "vibrate";
    private final String content;
    private final String deeplinkUrl;
    private final String feature;
    private final String swid;

    public b(Bundle bundle) {
        this.title = bundle.getString(EXTRA_TITLE);
        this.message = bundle.getString(EXTRA_MESSAGE);
        this.feature = bundle.getString(EXTRA_FEATURE);
        this.content = bundle.getString(EXTRA_CONTENT);
        this.imageURL = bundle.getString(EXTRA_IMAGE_URL);
        this.swid = bundle.getString(EXTRA_SWID);
        this.deeplinkUrl = bundle.getString(EXTRA_DEEPLINK_URL);
        this.sound = c(bundle, EXTRA_SOUND);
        this.lights = c(bundle, EXTRA_LIGHTS);
        this.vibrate = c(bundle, EXTRA_VIBRATE);
    }

    private boolean c(Bundle bundle, String str) {
        Object obj = bundle.get(str);
        if (obj != null) {
            return Boolean.valueOf(obj.toString()).booleanValue();
        }
        return false;
    }

    public String d() {
        return this.content;
    }

    public String e() {
        return this.deeplinkUrl;
    }

    public b(String str, String str2, String str3, Bundle bundle) {
        this.title = str;
        this.message = str2;
        this.feature = bundle.getString(EXTRA_FEATURE);
        this.content = bundle.getString(EXTRA_CONTENT);
        this.imageURL = str3;
        this.swid = bundle.getString(EXTRA_SWID);
        this.deeplinkUrl = bundle.getString(EXTRA_DEEPLINK_URL);
        this.sound = c(bundle, EXTRA_SOUND);
        this.lights = c(bundle, EXTRA_LIGHTS);
        this.vibrate = c(bundle, EXTRA_VIBRATE);
    }
}
