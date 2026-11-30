package hk0;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wb implements com.snap.camerakit.a.a {
    public final int b;
    public final /* synthetic */ ad d;
    public final int a = 44100;
    public final int c = 1024;

    public wb(x9 x9Var, ad adVar) {
        this.d = adVar;
        this.b = x9Var.a();
    }

    public static final void b(com.snap.camerakit.a.a.a aVar) {
    }

    public static final void c(ad this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b = new Consumer() { // from class: hk0.vb
            public final void accept(Object obj) {
                wb.b((com.snap.camerakit.a.a.a) obj);
            }
        };
    }

    public final Closeable a(Consumer onFrameAvailable) {
        Intrinsics.checkNotNullParameter(onFrameAvailable, "onFrameAvailable");
        this.d.b = onFrameAvailable;
        final ad adVar = this.d;
        return new Closeable() { // from class: hk0.ub
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                wb.c(adVar);
            }
        };
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public final int f() {
        return this.c;
    }
}
