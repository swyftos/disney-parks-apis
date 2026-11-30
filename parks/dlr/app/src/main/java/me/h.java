package me;

import android.content.Context;
import android.util.Pair;
import be.f0;
import be.j;
import be.v;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class h {
    private final g a;
    private final f b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public h(g gVar, f fVar) {
        this.a = gVar;
        this.b = fVar;
    }

    private j a(Context context, String str, String str2) {
        g gVar;
        Pair<c, InputStream> pairB;
        f0<j> f0VarN;
        if (str2 == null || (gVar = this.a) == null || (pairB = gVar.b(str)) == null) {
            return null;
        }
        c cVar = (c) pairB.first;
        InputStream inputStream = (InputStream) pairB.second;
        int i = a.a[cVar.ordinal()];
        if (i == 1) {
            f0VarN = v.N(context, new ZipInputStream(inputStream), str2);
        } else if (i != 2) {
            f0VarN = v.w(inputStream, str2);
        } else {
            try {
                f0VarN = v.w(new GZIPInputStream(inputStream), str2);
            } catch (IOException e) {
                f0VarN = new f0<>(e);
            }
        }
        if (f0VarN.b() != null) {
            return f0VarN.b();
        }
        return null;
    }

    private f0<j> b(Context context, String str, String str2) {
        f0<j> f0Var;
        pe.e.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d dVarA = this.b.a(str);
                if (dVarA.isSuccessful()) {
                    f0Var = e(context, str, dVarA.h1(), dVarA.d1(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(f0Var.b() != null);
                    pe.e.a(sb2.toString());
                } else {
                    f0Var = new f0<>(new IllegalArgumentException(dVarA.e0()));
                }
                try {
                    dVarA.close();
                    return f0Var;
                } catch (IOException e) {
                    pe.e.d("LottieFetchResult close failed ", e);
                    return f0Var;
                }
            } catch (Exception e2) {
                f0<j> f0Var2 = new f0<>(e2);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e3) {
                        pe.e.d("LottieFetchResult close failed ", e3);
                    }
                }
                return f0Var2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e4) {
                pe.e.d("LottieFetchResult close failed ", e4);
                throw th;
            }
        }
    }

    private f0<j> d(String str, InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.a) == null) ? v.w(new GZIPInputStream(inputStream), null) : v.w(new GZIPInputStream(new FileInputStream(gVar.h(str, inputStream, c.GZIP))), str);
    }

    private f0<j> e(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        f0<j> f0VarG;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            pe.e.a("Handling zip response.");
            c cVar2 = c.ZIP;
            f0VarG = g(context, str, inputStream, str3);
            cVar = cVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            pe.e.a("Handling gzip response.");
            cVar = c.GZIP;
            f0VarG = d(str, inputStream, str3);
        } else {
            pe.e.a("Received json response.");
            cVar = c.JSON;
            f0VarG = f(str, inputStream, str3);
        }
        if (str3 != null && f0VarG.b() != null && (gVar = this.a) != null) {
            gVar.g(str, cVar);
        }
        return f0VarG;
    }

    private f0<j> f(String str, InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.a) == null) ? v.w(inputStream, null) : v.w(new FileInputStream(gVar.h(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    private f0<j> g(Context context, String str, InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.a) == null) ? v.N(context, new ZipInputStream(inputStream), null) : v.N(context, new ZipInputStream(new FileInputStream(gVar.h(str, inputStream, c.ZIP))), str);
    }

    public f0<j> c(Context context, String str, String str2) {
        j jVarA = a(context, str, str2);
        if (jVarA != null) {
            return new f0<>(jVarA);
        }
        pe.e.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}
