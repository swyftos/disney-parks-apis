package xv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<MADispatchers> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static MADispatchers c(a aVar) {
        return (MADispatchers) jm0.i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADispatchers get() {
        return c(this.module);
    }
}
