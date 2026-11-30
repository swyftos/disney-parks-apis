package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qy3 implements Serializable {
    public final Pattern a;

    public qy3(String str) {
        Pattern patternCompile = Pattern.compile(str);
        vc0.i(patternCompile, "compile(pattern)");
        this.a = patternCompile;
    }

    public final String toString() {
        String string = this.a.toString();
        vc0.i(string, "nativePattern.toString()");
        return string;
    }
}
