package p042d1;

/* JADX INFO: compiled from: SingleSampleSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32517b;

    public M(long j10) {
        this(j10, 0L);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        return new J.a(new K(j10, this.f32517b));
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p042d1.J
    public long m() {
        return this.f32516a;
    }

    public M(long j10, long j11) {
        this.f32516a = j10;
        this.f32517b = j11;
    }
}
