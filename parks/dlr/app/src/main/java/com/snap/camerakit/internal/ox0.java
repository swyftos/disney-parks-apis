package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ox0 {
    public static final Charset a = Charset.forName("US-ASCII");
    public static final Charset b;

    static {
        Charset.forName("ISO-8859-1");
        b = Charset.forName(Constants.UTF_8);
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("UTF-16");
    }
}
