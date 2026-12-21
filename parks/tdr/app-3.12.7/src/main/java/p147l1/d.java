package p147l1;

import M0.C1466a;
import p042d1.InterfaceC3282q;
import p042d1.z;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47346b;

    public d(InterfaceC3282q interfaceC3282q, long j10) {
        super(interfaceC3282q);
        C1466a.a(interfaceC3282q.getPosition() >= j10);
        this.f47346b = j10;
    }

    @Override // p042d1.z, p042d1.InterfaceC3282q
    public long b() {
        return super.b() - this.f47346b;
    }

    @Override // p042d1.z, p042d1.InterfaceC3282q
    public long getPosition() {
        return super.getPosition() - this.f47346b;
    }

    @Override // p042d1.z, p042d1.InterfaceC3282q
    public long j() {
        return super.j() - this.f47346b;
    }
}
