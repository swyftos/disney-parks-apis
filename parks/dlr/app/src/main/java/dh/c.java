package dh;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class c implements xg.d<ByteBuffer> {
    @Override // xg.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, File file, xg.h hVar) throws Throwable {
        try {
            sh.a.f(byteBuffer, file);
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
