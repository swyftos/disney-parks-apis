package vc;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a {
    private final String a;
    private final EnumC0103a b;

    /* JADX INFO: renamed from: vc.a$a, reason: collision with other inner class name */
    public enum EnumC0103a {
        INVALID_SOURCE,
        ZIP_EXTRACTION_FAILED,
        CANNOT_CREATE_TEMP_DIR,
        CANNOT_STORE_IN_TEMP_DIR,
        NOT_MODIFIED,
        NO_DATA,
        SUCCESS
    }

    public a(String str, EnumC0103a enumC0103a) {
        this.a = str;
        this.b = enumC0103a;
    }

    public String a() {
        return this.a;
    }

    public EnumC0103a b() {
        return this.b;
    }
}
