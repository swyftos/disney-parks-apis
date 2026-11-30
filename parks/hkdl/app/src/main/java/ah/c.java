package ah;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class c implements ug.d<ByteBuffer> {
    @Override // ug.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, File file, ug.i iVar) throws Throwable {
        try {
            ph.a.f(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            LogInstrumentation.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }
}
