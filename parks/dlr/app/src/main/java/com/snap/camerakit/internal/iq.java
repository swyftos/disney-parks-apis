package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iq implements zm4 {
    public static final Logger a = Logger.getLogger(jz5.class.getName());
    public static final yn3 b;

    static {
        yn3 yn3Var = new yn3(by0.b("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n"));
        yn3Var.c = "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n";
        b = yn3Var;
    }

    public static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        Locale locale = Locale.US;
        throw new IOException("PROTOCOL_ERROR padding " + ((int) s) + " > remaining length " + i);
    }

    public static void b(String str, Object[] objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
