package p261u;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface c0 extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public static a f(Size size, Rect rect, InterfaceC5677z interfaceC5677z, int i10, boolean z10) {
            return new C5133e(size, rect, interfaceC5677z, i10, z10);
        }

        public abstract InterfaceC5677z a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class b {
        b() {
        }

        public static b c(int i10, c0 c0Var) {
            return new C5134f(i10, c0Var);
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

    Surface m(Executor executor, p146l0.a<b> aVar);

    void o0(float[] fArr, float[] fArr2);

    default void s(float[] fArr, float[] fArr2, boolean z10) {
    }
}
