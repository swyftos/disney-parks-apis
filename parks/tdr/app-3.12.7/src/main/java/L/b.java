package L;

/* JADX INFO: compiled from: ClientVersion.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f5079b = new b("1.4.0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f5080a;

    public b(String str) {
        this.f5080a = e.n(str);
    }

    public static b a() {
        return f5079b;
    }

    public static boolean c(e eVar) {
        return a().f5080a.a(eVar.k(), eVar.l()) >= 0;
    }

    public e b() {
        return this.f5080a;
    }

    public String d() {
        return this.f5080a.toString();
    }
}
