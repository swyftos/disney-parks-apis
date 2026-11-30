package bh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class e implements a {
    private final File b;
    private final long c;
    private ug.a e;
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

    private synchronized ug.a d() throws IOException {
        try {
            if (this.e == null) {
                this.e = ug.a.i0(this.b, 1, 1, this.c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.e;
    }

    @Override // bh.a
    public File a(xg.f fVar) {
        String strB = this.a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            LogInstrumentation.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + fVar);
        }
        try {
            ug.a.e eVarB0 = d().b0(strB);
            if (eVarB0 != null) {
                return eVarB0.a(0);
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

    @Override // bh.a
    public void b(xg.f fVar, a.b bVar) {
        String strB = this.a.b(fVar);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                LogInstrumentation.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + fVar);
            }
            try {
                ug.a aVarD = d();
                if (aVarD.b0(strB) == null) {
                    ug.a.c cVarU = aVarD.U(strB);
                    if (cVarU == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (bVar.a(cVarU.f(0))) {
                            cVarU.e();
                        }
                        cVarU.b();
                    } catch (Throwable th2) {
                        cVarU.b();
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
