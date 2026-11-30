package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cc implements q82 {
    public final ArrayList a = new ArrayList(10);

    public final cc a(String str, String str2) {
        vc0.j(str, "key");
        vc0.j(str2, "value");
        if (this.a.size() < 10) {
            this.a.add(str);
            this.a.add(str2);
            return this;
        }
        throw new IllegalStateException("Cannot add [" + str + JwtParser.SEPARATOR_CHAR + str2 + "] as only [5] custom dimensions are supported. Existing dimensions: " + this.a);
    }

    public abstract String b();
}
