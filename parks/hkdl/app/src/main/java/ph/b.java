package ph;

import androidx.collection.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {
    private int g;

    public void clear() {
        this.g = 0;
        super/*androidx.collection.l1*/.clear();
    }

    public int hashCode() {
        if (this.g == 0) {
            this.g = super/*androidx.collection.l1*/.hashCode();
        }
        return this.g;
    }

    public void j(l1<? extends K, ? extends V> l1Var) {
        this.g = 0;
        super/*androidx.collection.l1*/.j(l1Var);
    }

    public V k(int i) {
        this.g = 0;
        return (V) super/*androidx.collection.l1*/.k(i);
    }

    public V l(int i, V v) {
        this.g = 0;
        return (V) super/*androidx.collection.l1*/.l(i, v);
    }

    public V put(K k, V v) {
        this.g = 0;
        return (V) super/*androidx.collection.l1*/.put(k, v);
    }
}
