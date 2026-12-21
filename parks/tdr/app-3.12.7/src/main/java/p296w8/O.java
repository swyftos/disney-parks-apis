package p296w8;

import O7.e;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class O implements d<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<e> f58435a;

    public O(b<e> bVar) {
        this.f58435a = bVar;
    }

    public static O a(b<e> bVar) {
        return new O(bVar);
    }

    public static N c(e eVar) {
        return new N(eVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public N get() {
        return c(this.f58435a.get());
    }
}
