package kh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import xg.k;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class d implements k<c> {
    @Override // xg.k
    public xg.c a(xg.h hVar) {
        return xg.c.SOURCE;
    }

    @Override // xg.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(v<c> vVar, File file, xg.h hVar) throws Throwable {
        try {
            sh.a.f(vVar.get().c(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            LogInstrumentation.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }
}
