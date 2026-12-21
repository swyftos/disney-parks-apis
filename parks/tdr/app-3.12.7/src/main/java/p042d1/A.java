package p042d1;

/* JADX INFO: compiled from: ForwardingSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class A implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f32466a;

    public A(J j10) {
        this.f32466a = j10;
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        return this.f32466a.d(j10);
    }

    @Override // p042d1.J
    public boolean g() {
        return this.f32466a.g();
    }

    @Override // p042d1.J
    public long m() {
        return this.f32466a.m();
    }
}
