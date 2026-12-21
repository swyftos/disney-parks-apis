package p290w2;

import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p173n2.d;
import p173n2.e;
import p173n2.k;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f57945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f57946b;

    public h(g gVar, f fVar) {
        this.f57945a = gVar;
        this.f57946b = fVar;
    }

    private d a(String str, String str2) {
        Pair<c, InputStream> pairA;
        if (str2 == null || (pairA = this.f57945a.a(str)) == null) {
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
        p329z2.d.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d dVarA = this.f57946b.a(str);
                if (!dVarA.Z()) {
                    k<d> kVar = new k<>(new IllegalArgumentException(dVarA.C0()));
                    try {
                        dVarA.close();
                        return kVar;
                    } catch (IOException e10) {
                        p329z2.d.d("LottieFetchResult close failed ", e10);
                        return kVar;
                    }
                }
                k<d> kVarD = d(str, dVarA.O(), dVarA.L(), str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                sb2.append(kVarD.b() != null);
                p329z2.d.a(sb2.toString());
                try {
                    dVarA.close();
                    return kVarD;
                } catch (IOException e11) {
                    p329z2.d.d("LottieFetchResult close failed ", e11);
                    return kVarD;
                }
            } catch (Exception e12) {
                k<d> kVar2 = new k<>(e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        p329z2.d.d("LottieFetchResult close failed ", e13);
                    }
                }
                return kVar2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e14) {
                    p329z2.d.d("LottieFetchResult close failed ", e14);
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
            p329z2.d.a("Handling zip response.");
            cVar = c.ZIP;
            kVarF = f(str, inputStream, str3);
        } else {
            p329z2.d.a("Received json response.");
            cVar = c.JSON;
            kVarF = e(str, inputStream, str3);
        }
        if (str3 != null && kVarF.b() != null) {
            this.f57945a.e(str, cVar);
        }
        return kVarF;
    }

    private k<d> e(String str, InputStream inputStream, String str2) throws IOException {
        return str2 == null ? e.i(inputStream, null) : e.i(new FileInputStream(new File(this.f57945a.f(str, inputStream, c.JSON).getAbsolutePath())), str);
    }

    private k<d> f(String str, InputStream inputStream, String str2) throws IOException {
        return str2 == null ? e.s(new ZipInputStream(inputStream), null) : e.s(new ZipInputStream(new FileInputStream(this.f57945a.f(str, inputStream, c.ZIP))), str);
    }

    public k<d> c(String str, String str2) {
        d dVarA = a(str, str2);
        if (dVarA != null) {
            return new k<>(dVarA);
        }
        p329z2.d.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(str, str2);
    }
}
