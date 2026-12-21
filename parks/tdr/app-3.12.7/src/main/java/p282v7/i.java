package p282v7;

import androidx.p013lifecycle.I;
import p022b7.d;
import p022b7.g;
import p139k7.b;

/* JADX INFO: compiled from: MainScreenModule_ProvideMainScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i implements d<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f57384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<p283v8.d> f57385b;

    public i(d dVar, b<p283v8.d> bVar) {
        this.f57384a = dVar;
        this.f57385b = bVar;
    }

    public static i a(d dVar, b<p283v8.d> bVar) {
        return new i(dVar, bVar);
    }

    public static I c(d dVar, p283v8.d dVar2) {
        return (I) g.e(dVar.c(dVar2));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public I get() {
        return c(this.f57384a, this.f57385b.get());
    }
}
