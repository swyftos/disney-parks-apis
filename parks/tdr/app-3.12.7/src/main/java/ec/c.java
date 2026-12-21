package ec;

import Tb.d;
import Tb.g;

/* JADX INFO: compiled from: SerializedSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c<T> extends g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d<T> f33223e;

    public c(g<? super T> gVar) {
        this(gVar, true);
    }

    @Override // Tb.d
    public void a() {
        this.f33223e.a();
    }

    @Override // Tb.d
    public void e(T t10) {
        this.f33223e.e(t10);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.f33223e.onError(th);
    }

    public c(g<? super T> gVar, boolean z10) {
        super(gVar, z10);
        this.f33223e = new b(gVar);
    }
}
