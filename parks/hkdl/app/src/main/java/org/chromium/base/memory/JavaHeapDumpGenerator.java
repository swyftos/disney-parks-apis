package org.chromium.base.memory;

import android.os.Debug;
import internal.org.jni_zero.CalledByNative;
import java.io.IOException;
import org.chromium.base.n;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class JavaHeapDumpGenerator {
    private JavaHeapDumpGenerator() {
    }

    @CalledByNative
    public static boolean generateHprof(String str) {
        try {
            Debug.dumpHprofData(str);
            return true;
        } catch (IOException e) {
            n.i("JavaHprofGenerator", "Error writing to file " + str + ". Error: " + e.getMessage());
            return false;
        }
    }
}
