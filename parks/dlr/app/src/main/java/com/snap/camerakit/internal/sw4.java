package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sw4 {
    public final tg5 a;

    public sw4(tg5 tg5Var) {
        this.a = tg5Var;
    }

    public final vm4 a(String str) throws IOException {
        y56 y56VarA;
        try {
            String strA = t65.a(str);
            y56VarA = this.a.a();
            try {
                pp3 pp3VarU = ((wz3) y56VarA.a).u(strA);
                if (pp3VarU != null) {
                    return new vm4(y56VarA, pp3VarU, strA);
                }
                String str2 = rq5.a;
                ((Closeable) y56VarA.b).close();
                return null;
            } catch (IOException e) {
                e = e;
                fu0.a.d("DiskLruCacheBlobStore", e, "Failed to open Reader for key [" + str + ']', new Object[0]);
                if (y56VarA != null) {
                    String str3 = rq5.a;
                    ((Closeable) y56VarA.b).close();
                }
            }
        } catch (IOException e2) {
            e = e2;
            y56VarA = null;
        }
    }

    public final na4 b(String str) throws IOException {
        y56 y56VarA;
        try {
            String strA = t65.a(str);
            y56VarA = this.a.a();
            try {
                t43 t43VarQ = ((wz3) y56VarA.a).q(strA);
                if (t43VarQ != null) {
                    return new na4(y56VarA, t43VarQ, strA);
                }
                String str2 = rq5.a;
                ((Closeable) y56VarA.b).close();
                return null;
            } catch (IOException e) {
                e = e;
                fu0.a.d("DiskLruCacheBlobStore", e, "Failed to open Writer for key [" + str + ']', new Object[0]);
                if (y56VarA != null) {
                    String str3 = rq5.a;
                    ((Closeable) y56VarA.b).close();
                }
            }
        } catch (IOException e2) {
            e = e2;
            y56VarA = null;
        }
    }
}
