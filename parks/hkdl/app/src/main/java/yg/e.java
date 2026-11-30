package yg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class e implements a {
    private final File b;
    private final long c;
    private pg.a e;
    private final c d = new c();
    private final j a = new j();

    @Deprecated
    protected e(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static a c(File file, long j) {
        return new e(file, j);
    }

    private synchronized pg.a d() throws IOException {
        try {
            if (this.e == null) {
                this.e = pg.a.X(this.b, 1, 1, this.c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.e;
    }

    @Override // yg.a
    public File a(ug.f fVar) throws Throwable {
        String strB = this.a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            LogInstrumentation.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            pg.a.e eVarV = d().V(strB);
            if (eVarV != null) {
                return eVarV.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            LogInstrumentation.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // yg.a
    public void b(ug.f fVar, a.b bVar) {
        String strB = this.a.b(fVar);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                LogInstrumentation.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                pg.a aVarD = d();
                if (aVarD.V(strB) == null) {
                    pg.a.c cVarO = aVarD.O(strB);
                    if (cVarO == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (bVar.a(cVarO.f(0))) {
                            cVarO.e();
                        }
                        cVarO.b();
                    } catch (Throwable th2) {
                        cVarO.b();
                        throw th2;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    LogInstrumentation.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            this.d.b(strB);
        } catch (Throwable th3) {
            this.d.b(strB);
            throw th3;
        }
    }
}
