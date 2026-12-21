package A3;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f140c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p265u3.a f142e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f141d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f138a = new j();

    @Deprecated
    protected e(File file, long j10) {
        this.f139b = file;
        this.f140c = j10;
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized p265u3.a d() throws IOException {
        try {
            if (this.f142e == null) {
                this.f142e = p265u3.a.t0(this.f139b, 1, 1, this.f140c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f142e;
    }

    private synchronized void e() {
        this.f142e = null;
    }

    @Override // A3.a
    public void a(p291w3.e eVar, a.b bVar) {
        String strB = this.f138a.b(eVar);
        this.f141d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + eVar);
            }
            try {
                p265u3.a aVarD = d();
                if (aVarD.c0(strB) != null) {
                    this.f141d.b(strB);
                    return;
                }
                u3.a.c cVarW = aVarD.W(strB);
                if (cVarW == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarW.f(0))) {
                        cVarW.e();
                    }
                    cVarW.b();
                    this.f141d.b(strB);
                } catch (Throwable th) {
                    cVarW.b();
                    throw th;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } catch (Throwable th2) {
            this.f141d.b(strB);
            throw th2;
        }
    }

    @Override // A3.a
    public File b(p291w3.e eVar) {
        String strB = this.f138a.b(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + eVar);
        }
        try {
            u3.a.e eVarC0 = d().c0(strB);
            if (eVarC0 != null) {
                return eVarC0.a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // A3.a
    public synchronized void clear() {
        try {
            try {
                d().T();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
