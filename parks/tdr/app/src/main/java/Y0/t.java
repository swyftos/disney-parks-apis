package Y0;

import K0.E;

/* JADX INFO: compiled from: TimelineWithUpdatedMediaItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t extends androidx.media3.exoplayer.source.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K0.u f5323f;

    public t(E e5, K0.u uVar) {
        super(e5);
        this.f5323f = uVar;
    }

    @Override // androidx.media3.exoplayer.source.m, K0.E
    public E.c o(int i5, E.c cVar, long j5) {
        super.o(i5, cVar, j5);
        K0.u uVar = this.f5323f;
        cVar.f1595c = uVar;
        K0.u.h hVar = uVar.f1979b;
        cVar.f1594b = hVar != null ? hVar.f2078h : null;
        return cVar;
    }
}
