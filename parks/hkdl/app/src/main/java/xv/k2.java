package xv;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k2 implements dl0.e<List<com.disney.wdpro.httpclient.w>> {
    private final c2 module;

    private k2(c2 c2Var) {
        this.module = c2Var;
    }

    public static k2 a(c2 c2Var) {
        return new k2(c2Var);
    }

    public static List<com.disney.wdpro.httpclient.w> c(c2 c2Var) {
        return (List) dl0.i.e(c2Var.h());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.httpclient.w> get() {
        return c(this.module);
    }
}
