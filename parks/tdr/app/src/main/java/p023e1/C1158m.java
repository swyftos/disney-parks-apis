package p023e1;

import K0.InterfaceC0402i;
import K0.r;
import N0.v;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: e1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiscardingTrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1158m implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17144a = new byte[4096];

    @Override // p023e1.O
    public void c(v vVar, int i5, int i6) {
        vVar.V(i5);
    }

    @Override // p023e1.O
    public int d(InterfaceC0402i interfaceC0402i, int i5, boolean z4, int i6) throws IOException {
        int iC = interfaceC0402i.c(this.f17144a, 0, Math.min(this.f17144a.length, i5));
        if (iC != -1) {
            return iC;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p023e1.O
    public void a(r rVar) {
    }

    @Override // p023e1.O
    public void b(long j5, int i5, int i6, int i7, O.a aVar) {
    }
}
