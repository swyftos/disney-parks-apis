package hk0;

import com.snap.tracing.annotation.TraceMethod;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yh {
    public static final ah a = new ah();

    @TraceMethod
    @Deprecated(message = "Don't use this directly, instead use Traces.kt, Traces.java or CheckedTracing.java")
    @JvmStatic
    public static void a(String str) {
        a.d(str);
    }
}
