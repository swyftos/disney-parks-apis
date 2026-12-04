package p115x2;

import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p072o2.d;
import p072o2.e;
import p072o2.k;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f21369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f21370b;

    public h(g gVar, f fVar) {
        this.f21369a = gVar;
        this.f21370b = fVar;
    }

    private d a(String str, String str2) {
        Pair<c, InputStream> pairA;
        if (str2 == null || (pairA = this.f21369a.a(str)) == null) {
            return null;
        }
        c cVar = (c) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        k<d> kVarS = cVar == c.ZIP ? e.s(new ZipInputStream(inputStream), str) : e.i(inputStream, str);
        if (kVarS.b() != null) {
            return kVarS.b();
        }
        return null;
    }

    private k<d> b(String str, String str2) {
        A2.d.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d dVarA = this.f21370b.a(str);
                if (!dVarA.W()) {
                    k<d> kVar = new k<>(new IllegalArgumentException(dVarA.y0()));
                    try {
                        dVarA.close();
                        return kVar;
                    } catch (IOException e5) {
                        A2.d.d("LottieFetchResult close failed ", e5);
                        return kVar;
                    }
                }
                k<d> kVarD = d(str, dVarA.L(), dVarA.H(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(kVarD.b() != null);
                A2.d.a(sb.toString());
                try {
                    dVarA.close();
                    return kVarD;
                } catch (IOException e6) {
                    A2.d.d("LottieFetchResult close failed ", e6);
                    return kVarD;
                }
            } catch (Exception e7) {
                k<d> kVar2 = new k<>(e7);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e8) {
                        A2.d.d("LottieFetchResult close failed ", e8);
                    }
                }
                return kVar2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e9) {
                    A2.d.d("LottieFetchResult close failed ", e9);
                }
            }
            throw th;
        }
    }

    private k<d> d(String str, InputStream inputStream, String str2, String str3) throws IOException {
        c cVar;
        k<d> kVarF;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str.split("\\?")[0].endsWith(".lottie")) {
            A2.d.a("Handling zip response.");
            cVar = c.ZIP;
            kVarF = f(str, inputStream, str3);
        } else {
            A2.d.a("Received json response.");
            cVar = c.JSON;
            kVarF = e(str, inputStream, str3);
        }
        if (str3 != null && kVarF.b() != null) {
            this.f21369a.e(str, cVar);
        }
        return kVarF;
    }

    private k<d> e(String str, InputStream inputStream, String str2) throws IOException {
        return str2 == null ? e.i(inputStream, null) : e.i(new FileInputStream(new File(this.f21369a.f(str, inputStream, c.JSON).getAbsolutePath())), str);
    }

    private k<d> f(String str, InputStream inputStream, String str2) throws IOException {
        return str2 == null ? e.s(new ZipInputStream(inputStream), null) : e.s(new ZipInputStream(new FileInputStream(this.f21369a.f(str, inputStream, c.ZIP))), str);
    }

    public k<d> c(String str, String str2) {
        d dVarA = a(str, str2);
        if (dVarA != null) {
            return new k<>(dVarA);
        }
        A2.d.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(str, str2);
    }
}
