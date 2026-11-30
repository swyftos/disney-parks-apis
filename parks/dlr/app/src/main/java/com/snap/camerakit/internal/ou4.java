package com.snap.camerakit.internal;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou4 {
    public final rk4 a;

    public ou4(rk4 rk4Var) {
        this.a = rk4Var;
    }

    public final Object a(InputStream inputStream, Type type) {
        vc0.j(inputStream, "json");
        vc0.j(type, "typeOfT");
        try {
            return this.a.b(new InputStreamReader(inputStream, hn0.a), type);
        } catch (sr5 | NumberFormatException | StackOverflowError unused) {
            return null;
        }
    }

    public final String b(Object obj) {
        try {
            return this.a.c(obj);
        } catch (sr5 | NumberFormatException | StackOverflowError unused) {
            return null;
        }
    }
}
