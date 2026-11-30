package pc0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a<T> {
    private final Class<T> a;
    private final T b;

    public Class<T> a() {
        return this.a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.b);
    }
}
