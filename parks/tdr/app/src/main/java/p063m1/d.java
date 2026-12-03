package p063m1;

import N0.C0574a;
import p023e1.InterfaceC1162q;
import p023e1.z;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18224b;

    public d(InterfaceC1162q interfaceC1162q, long j5) {
        super(interfaceC1162q);
        C0574a.a(interfaceC1162q.getPosition() >= j5);
        this.f18224b = j5;
    }

    @Override // p023e1.z, p023e1.InterfaceC1162q
    public long b() {
        return super.b() - this.f18224b;
    }

    @Override // p023e1.z, p023e1.InterfaceC1162q
    public long getPosition() {
        return super.getPosition() - this.f18224b;
    }

    @Override // p023e1.z, p023e1.InterfaceC1162q
    public long j() {
        return super.j() - this.f18224b;
    }
}
