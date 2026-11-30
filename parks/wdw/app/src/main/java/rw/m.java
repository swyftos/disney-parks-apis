package rw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<MADispatchers> {
    private final l module;

    private m(l lVar) {
        this.module = lVar;
    }

    public static m a(l lVar) {
        return new m(lVar);
    }

    public static MADispatchers c(l lVar) {
        return (MADispatchers) jm0.i.e(lVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADispatchers get() {
        return c(this.module);
    }
}
