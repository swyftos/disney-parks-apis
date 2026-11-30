package f4;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
interface p<T> extends Cloneable {

    public interface a extends p<Float> {
        float B(float f6);
    }

    T F(float f6);

    void W(v<T> vVar);

    p clone();

    List<n<T>> i();
}
