package s70;

import dl0.e;
import dl0.i;
import dl0.j;
import js.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class w implements e<s> {
    private final j<ep.w> finderDBProvider;
    private final t module;

    private w(t tVar, j<ep.w> jVar) {
        this.module = tVar;
        this.finderDBProvider = jVar;
    }

    public static w a(t tVar, j<ep.w> jVar) {
        return new w(tVar, jVar);
    }

    public static s c(t tVar, ep.w wVar) {
        return (s) i.e(tVar.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c(this.module, (ep.w) this.finderDBProvider.get());
    }
}
