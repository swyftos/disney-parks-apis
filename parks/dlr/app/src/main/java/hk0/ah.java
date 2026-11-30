package hk0;

import com.snap.tracing.annotation.TraceMethod;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ah {
    @TraceMethod
    @JvmStatic
    public int a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return -1;
    }

    @TraceMethod
    @JvmStatic
    public void b(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @TraceMethod
    @Deprecated(message = "Don't use this directly, instead use Traces.kt, Traces.java or CheckedTracing.java")
    @JvmStatic
    public void c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @TraceMethod
    @Deprecated(message = "Don't use this directly, instead use Traces.kt, Traces.java or CheckedTracing.java")
    @JvmStatic
    public void d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
