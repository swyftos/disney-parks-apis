package M4;

/* JADX INFO: renamed from: M4.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0423r6 {
    private Long a;
    private Long b;
    private Long c;
    private Long d;
    private Long e;
    private Long f;

    public final C0423r6 a(Long l) {
        this.c = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0423r6 b(Long l) {
        this.d = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0423r6 c(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0423r6 d(Long l) {
        this.e = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0423r6 e(Long l) {
        this.b = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0423r6 f(Long l) {
        this.f = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0445t6 g() {
        return new C0445t6(this, null);
    }
}
