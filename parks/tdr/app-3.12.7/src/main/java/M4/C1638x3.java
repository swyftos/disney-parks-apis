package M4;

/* JADX INFO: renamed from: M4.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1638x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f8682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC1645y3 f8683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumC1603s3 f8684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f8685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f8686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f8687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f8688g;

    public final C1638x3 b(Long l10) {
        this.f8682a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C1638x3 c(Integer num) {
        this.f8685d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C1638x3 d(EnumC1603s3 enumC1603s3) {
        this.f8684c = enumC1603s3;
        return this;
    }

    public final C1638x3 e(Integer num) {
        this.f8687f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C1638x3 f(EnumC1645y3 enumC1645y3) {
        this.f8683b = enumC1645y3;
        return this;
    }

    public final C1638x3 g(Integer num) {
        this.f8686e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C1638x3 h(Integer num) {
        this.f8688g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A3 j() {
        return new A3(this, null);
    }
}
