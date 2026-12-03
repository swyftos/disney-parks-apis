package ec;

import Tb.d;
import Tb.g;

/* JADX INFO: compiled from: SerializedSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c<T> extends g<T> {
    private final d<T> e;

    public c(g<? super T> gVar) {
        this(gVar, true);
    }

    @Override // Tb.d
    public void a() {
        this.e.a();
    }

    @Override // Tb.d
    public void e(T t) {
        this.e.e(t);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.e.onError(th);
    }

    public c(g<? super T> gVar, boolean z) {
        super(gVar, z);
        this.e = new b(gVar);
    }
}
