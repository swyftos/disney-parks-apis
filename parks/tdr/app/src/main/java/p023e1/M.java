package p023e1;

/* JADX INFO: compiled from: SingleSampleSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17010b;

    public M(long j5) {
        this(j5, 0L);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        return new J.a(new K(j5, this.f17010b));
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p023e1.J
    public long m() {
        return this.f17009a;
    }

    public M(long j5, long j6) {
        this.f17009a = j5;
        this.f17010b = j6;
    }
}
