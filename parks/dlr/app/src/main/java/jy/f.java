package jy;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<String> {
    private final e module;

    private f(e eVar) {
        this.module = eVar;
    }

    public static f a(e eVar) {
        return new f(eVar);
    }

    public static String c(e eVar) {
        return (String) i.e(eVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module);
    }
}
