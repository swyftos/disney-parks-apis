package kv;

import jm0.i;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements jm0.e<tv.a> {
    private final a module;

    private d(a aVar) {
        this.module = aVar;
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static tv.a c(a aVar) {
        return (tv.a) i.e(aVar.getScreenHeader());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tv.a get() {
        return c(this.module);
    }
}
