package N3;

/* JADX INFO: compiled from: RequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface f {

    /* JADX INFO: compiled from: RequestCoordinator.java */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f3206a;

        a(boolean z4) {
            this.f3206a = z4;
        }

        boolean b() {
            return this.f3206a;
        }
    }

    boolean a();

    f b();

    boolean c(e eVar);

    void d(e eVar);

    boolean f(e eVar);

    void i(e eVar);

    boolean j(e eVar);
}
