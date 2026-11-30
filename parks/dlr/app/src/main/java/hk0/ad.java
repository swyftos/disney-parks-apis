package hk0;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ad implements va {
    public final com.snap.camerakit.a a;
    public volatile Consumer b;
    public Closeable c;

    public ad(com.snap.camerakit.a audioProcessor) {
        Intrinsics.checkNotNullParameter(audioProcessor, "audioProcessor");
        this.a = audioProcessor;
        this.b = new Consumer() { // from class: hk0.yc
            public final void accept(Object obj) {
                ad.b((com.snap.camerakit.a.a.a) obj);
            }
        };
        this.c = new Closeable() { // from class: hk0.zc
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                ad.a();
            }
        };
    }

    public static final void a() {
    }

    public static final void b(com.snap.camerakit.a.a.a aVar) {
    }

    public static final void d(com.snap.camerakit.a.a.a aVar) {
    }

    public final void c() throws IOException {
        this.c.close();
        this.b = new Consumer() { // from class: hk0.xc
            public final void accept(Object obj) {
                ad.d((com.snap.camerakit.a.a.a) obj);
            }
        };
    }
}
