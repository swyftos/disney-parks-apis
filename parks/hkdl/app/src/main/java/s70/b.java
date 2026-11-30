package s70;

import dl0.e;
import dl0.i;
import lm.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<c> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static c c(a aVar) {
        return (c) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.module);
    }
}
