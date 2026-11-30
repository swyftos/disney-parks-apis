package td;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a extends Exception {
    private final EnumC0097a a;

    /* JADX INFO: renamed from: td.a$a, reason: collision with other inner class name */
    enum EnumC0097a {
        MAX_DEPTH_REACHED,
        UNSUPPORTED_TYPE,
        UNKNOWN
    }

    a(EnumC0097a enumC0097a) {
        this(enumC0097a.toString(), enumC0097a);
    }

    EnumC0097a a() {
        return this.a;
    }

    private a(String str, EnumC0097a enumC0097a) {
        super(str);
        this.a = enumC0097a;
    }
}
