package lv;

import jm0.e;

/* JADX INFO: loaded from: classes37.dex */
public final class c implements e<Integer> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static int c(a aVar) {
        return aVar.b();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c(this.module));
    }
}
