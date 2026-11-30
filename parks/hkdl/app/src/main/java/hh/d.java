package hh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import ug.l;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class d implements l<c> {
    @Override // ug.l
    public ug.c b(ug.i iVar) {
        return ug.c.SOURCE;
    }

    @Override // ug.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(v<c> vVar, File file, ug.i iVar) throws Throwable {
        try {
            ph.a.f(vVar.get().c(), file);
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
