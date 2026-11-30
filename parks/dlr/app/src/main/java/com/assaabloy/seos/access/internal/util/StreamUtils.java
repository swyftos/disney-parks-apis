package com.assaabloy.seos.access.internal.util;

import java.io.Closeable;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class StreamUtils {
    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void close(ASN1OutputStream aSN1OutputStream) {
        if (aSN1OutputStream != null) {
            try {
                aSN1OutputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
