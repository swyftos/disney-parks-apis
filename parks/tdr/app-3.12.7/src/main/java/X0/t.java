package X0;

import J0.E;

/* JADX INFO: compiled from: TimelineWithUpdatedMediaItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t extends androidx.media3.exoplayer.source.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J0.u f13080f;

    public t(E e10, J0.u uVar) {
        super(e10);
        this.f13080f = uVar;
    }

    @Override // androidx.media3.exoplayer.source.m, J0.E
    public E.c o(int i10, E.c cVar, long j10) {
        super.o(i10, cVar, j10);
        J0.u uVar = this.f13080f;
        cVar.f3150c = uVar;
        J0.u.h hVar = uVar.f3534b;
        cVar.f3149b = hVar != null ? hVar.f3633h : null;
        return cVar;
    }
}
