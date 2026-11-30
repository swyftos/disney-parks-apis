package j4;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface p<T> extends Cloneable {

    public interface a extends p<Float> {
        float H(float f6);
    }

    T K(float f6);

    void U1(v<T> vVar);

    p clone();

    List<n<T>> q();
}
