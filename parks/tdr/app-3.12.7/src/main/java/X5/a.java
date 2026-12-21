package X5;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f13164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f13165b;

    public T a() {
        return this.f13165b;
    }

    public Class<T> b() {
        return this.f13164a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f13164a, this.f13165b);
    }
}
