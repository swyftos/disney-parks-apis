package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rb2 {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            jd0 jd0Var = new jd0(stringWriter);
            jd0Var.e = true;
            mq mqVar = yy3.a;
            e96.c(jd0Var, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
