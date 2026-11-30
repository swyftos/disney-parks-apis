package cd;

/* JADX INFO: loaded from: classes24.dex */
public class a {
    private final String a;
    private final EnumC0016a b;

    /* JADX INFO: renamed from: cd.a$a, reason: collision with other inner class name */
    public enum EnumC0016a {
        INVALID_SOURCE,
        ZIP_EXTRACTION_FAILED,
        CANNOT_CREATE_TEMP_DIR,
        CANNOT_STORE_IN_TEMP_DIR,
        NOT_MODIFIED,
        NO_DATA,
        SUCCESS
    }

    public a(String str, EnumC0016a enumC0016a) {
        this.a = str;
        this.b = enumC0016a;
    }

    public String a() {
        return this.a;
    }

    public EnumC0016a b() {
        return this.b;
    }
}
