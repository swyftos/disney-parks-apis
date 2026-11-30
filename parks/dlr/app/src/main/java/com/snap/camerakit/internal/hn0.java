package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class hn0 {
    public static final Charset a;
    public static final Charset b;

    static {
        Charset charsetForName = Charset.forName(Constants.UTF_8);
        vc0.i(charsetForName, "forName(\"UTF-8\")");
        a = charsetForName;
        vc0.i(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        vc0.i(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        vc0.i(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        vc0.i(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        Charset charsetForName2 = Charset.forName("ISO-8859-1");
        vc0.i(charsetForName2, "forName(\"ISO-8859-1\")");
        b = charsetForName2;
    }
}
