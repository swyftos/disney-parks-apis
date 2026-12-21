package V7;

/* JADX INFO: compiled from: TicketPostProcessingLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U implements p022b7.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<p205p8.C> f12061a;

    public U(p139k7.b<p205p8.C> bVar) {
        this.f12061a = bVar;
    }

    public static U a(p139k7.b<p205p8.C> bVar) {
        return new U(bVar);
    }

    public static T c(p205p8.C c10) {
        return new T(c10);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T get() {
        return c(this.f12061a.get());
    }
}
