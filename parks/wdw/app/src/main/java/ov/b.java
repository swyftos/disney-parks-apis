package ov;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements e<MADispatchers> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static MADispatchers c(a aVar) {
        return (MADispatchers) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADispatchers get() {
        return c(this.module);
    }
}
