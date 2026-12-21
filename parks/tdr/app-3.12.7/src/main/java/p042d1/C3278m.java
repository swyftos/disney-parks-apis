package p042d1;

import J0.InterfaceC0890i;
import J0.r;
import M0.v;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: d1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiscardingTrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3278m implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32651a = new byte[4096];

    @Override // p042d1.O
    public void a(v vVar, int i10, int i11) {
        vVar.V(i10);
    }

    @Override // p042d1.O
    public int b(InterfaceC0890i interfaceC0890i, int i10, boolean z10, int i11) throws IOException {
        int iC = interfaceC0890i.c(this.f32651a, 0, Math.min(this.f32651a.length, i10));
        if (iC != -1) {
            return iC;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p042d1.O
    public void f(r rVar) {
    }

    @Override // p042d1.O
    public void c(long j10, int i10, int i11, int i12, O.a aVar) {
    }
}
