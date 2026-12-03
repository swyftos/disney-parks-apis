package L;

/* JADX INFO: compiled from: ClientVersion.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f2673b = new b("1.4.0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f2674a;

    public b(String str) {
        this.f2674a = e.n(str);
    }

    public static b a() {
        return f2673b;
    }

    public static boolean c(e eVar) {
        return a().f2674a.a(eVar.k(), eVar.l()) >= 0;
    }

    public e b() {
        return this.f2674a;
    }

    public String d() {
        return this.f2674a.toString();
    }
}
