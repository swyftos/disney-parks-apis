package N4;

/* JADX INFO: renamed from: N4.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0679x3 {
    private Long a;
    private EnumC0686y3 b;
    private EnumC0644s3 c;
    private Integer d;
    private Integer e;
    private Integer f;
    private Integer g;

    public final C0679x3 b(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C0679x3 c(Integer num) {
        this.d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C0679x3 d(EnumC0644s3 enumC0644s3) {
        this.c = enumC0644s3;
        return this;
    }

    public final C0679x3 e(Integer num) {
        this.f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C0679x3 f(EnumC0686y3 enumC0686y3) {
        this.b = enumC0686y3;
        return this;
    }

    public final C0679x3 g(Integer num) {
        this.e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C0679x3 h(Integer num) {
        this.g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A3 j() {
        return new A3(this, null);
    }
}
