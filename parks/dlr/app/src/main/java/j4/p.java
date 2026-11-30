package j4;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
interface p<T> extends Cloneable {

    public interface a extends p<Float> {
        float D(float f6);
    }

    T H(float f6);

    p clone();

    void o0(v<T> vVar);

    List<n<T>> q();
}
