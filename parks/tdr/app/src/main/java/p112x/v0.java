package p112x;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class v0 {
    v0() {
    }

    public static v0 a(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        return new C1446g(size, map, size2, map2, size3, map3, map4);
    }

    public abstract Size b();

    public Size c(int i5) {
        return d().get(Integer.valueOf(i5));
    }

    public abstract Map<Integer, Size> d();

    public abstract Size e();

    public abstract Size f();

    public Size g(int i5) {
        return h().get(Integer.valueOf(i5));
    }

    public abstract Map<Integer, Size> h();

    public Size i(int i5) {
        return j().get(Integer.valueOf(i5));
    }

    public abstract Map<Integer, Size> j();

    public Size k(int i5) {
        return l().get(Integer.valueOf(i5));
    }

    public abstract Map<Integer, Size> l();
}
