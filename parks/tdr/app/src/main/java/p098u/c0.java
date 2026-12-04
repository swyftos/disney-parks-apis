package p098u;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface c0 extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public static a f(Size size, Rect rect, InterfaceC1464z interfaceC1464z, int i5, boolean z4) {
            return new C1384e(size, rect, interfaceC1464z, i5, z4);
        }

        public abstract InterfaceC1464z a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class b {
        b() {
        }

        public static b c(int i5, c0 c0Var) {
            return new C1385f(i5, c0Var);
        }

        public abstract int a();

        public abstract c0 b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    Size d();

    default int e() {
        return 34;
    }

    void l0(float[] fArr, float[] fArr2);

    Surface t0(Executor executor, p062m0.a<b> aVar);

    default void r(float[] fArr, float[] fArr2, boolean z4) {
    }
}
