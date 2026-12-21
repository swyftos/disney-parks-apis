package M3;

/* JADX INFO: compiled from: RequestCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface f {

    /* JADX INFO: compiled from: RequestCoordinator.java */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f7553a;

        a(boolean z10) {
            this.f7553a = z10;
        }

        boolean b() {
            return this.f7553a;
        }
    }

    boolean a();

    f b();

    void c(e eVar);

    void e(e eVar);

    boolean g(e eVar);

    boolean i(e eVar);

    boolean j(e eVar);
}
