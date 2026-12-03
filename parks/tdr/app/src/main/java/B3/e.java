package B3;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f246c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p107v3.a f248e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f247d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f244a = new j();

    @Deprecated
    protected e(File file, long j5) {
        this.f245b = file;
        this.f246c = j5;
    }

    public static a c(File file, long j5) {
        return new e(file, j5);
    }

    private synchronized p107v3.a d() throws IOException {
        try {
            if (this.f248e == null) {
                this.f248e = p107v3.a.w0(this.f245b, 1, 1, this.f246c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f248e;
    }

    private synchronized void e() {
        this.f248e = null;
    }

    @Override // B3.a
    public File a(p116x3.e eVar) {
        String strB = this.f244a.b(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + eVar);
        }
        try {
            v3.a.e eVarJ0 = d().j0(strB);
            if (eVarJ0 != null) {
                return eVarJ0.a(0);
            }
            return null;
        } catch (IOException e5) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e5);
            return null;
        }
    }

    @Override // B3.a
    public void b(p116x3.e eVar, a.b bVar) {
        String strB = this.f244a.b(eVar);
        this.f247d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + eVar);
            }
            try {
                p107v3.a aVarD = d();
                if (aVarD.j0(strB) != null) {
                    this.f247d.b(strB);
                    return;
                }
                v3.a.c cVarY = aVarD.Y(strB);
                if (cVarY == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarY.f(0))) {
                        cVarY.e();
                    }
                    cVarY.b();
                    this.f247d.b(strB);
                } catch (Throwable th) {
                    cVarY.b();
                    throw th;
                }
            } catch (IOException e5) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e5);
                }
            }
        } catch (Throwable th2) {
            this.f247d.b(strB);
            throw th2;
        }
    }

    @Override // B3.a
    public synchronized void clear() {
        try {
            try {
                d().T();
            } catch (IOException e5) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e5);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
