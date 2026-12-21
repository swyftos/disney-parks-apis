package p300x;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class v0 {
    v0() {
    }

    public static v0 a(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        return new C5659g(size, map, size2, map2, size3, map3, map4);
    }

    public abstract Size b();

    public Size c(int i10) {
        return d().get(Integer.valueOf(i10));
    }

    public abstract Map<Integer, Size> d();

    public abstract Size e();

    public abstract Size f();

    public Size g(int i10) {
        return h().get(Integer.valueOf(i10));
    }

    public abstract Map<Integer, Size> h();

    public Size i(int i10) {
        return j().get(Integer.valueOf(i10));
    }

    public abstract Map<Integer, Size> j();

    public Size k(int i10) {
        return l().get(Integer.valueOf(i10));
    }

    public abstract Map<Integer, Size> l();
}
