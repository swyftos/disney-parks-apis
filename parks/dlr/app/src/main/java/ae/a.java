package ae;

/* JADX INFO: loaded from: classes24.dex */
public class a extends Exception {
    private final EnumC0001a a;

    /* JADX INFO: renamed from: ae.a$a, reason: collision with other inner class name */
    enum EnumC0001a {
        MAX_DEPTH_REACHED,
        UNSUPPORTED_TYPE,
        UNKNOWN
    }

    a(EnumC0001a enumC0001a) {
        this(enumC0001a.toString(), enumC0001a);
    }

    EnumC0001a a() {
        return this.a;
    }

    private a(String str, EnumC0001a enumC0001a) {
        super(str);
        this.a = enumC0001a;
    }
}
