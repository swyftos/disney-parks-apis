package com.adobe.marketing.mobile;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class AdobeError implements Serializable {
    public static final AdobeError c = new AdobeError("general.unexpected", 0);
    public static final AdobeError d = new AdobeError("general.callback.timeout", 1);
    public static final AdobeError e = new AdobeError("general.callback.null", 2);
    public static final AdobeError f = new AdobeError("general.server.error", 4);
    public static final AdobeError g = new AdobeError("general.network.error", 5);
    public static final AdobeError h = new AdobeError("general.request.invalid", 6);
    public static final AdobeError i = new AdobeError("general.response.invalid", 7);
    public static final AdobeError j = new AdobeError("general.database.error", 8);
    public static final AdobeError k = new AdobeError("general.extension.not.initialized", 11);
    private static final long serialVersionUID = 1;
    private final String a;
    private final int b;

    protected AdobeError(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public String a() {
        return this.a;
    }
}
