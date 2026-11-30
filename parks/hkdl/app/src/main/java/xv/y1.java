package xv;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y1 implements dl0.e<MADetailCouchbaseChannel> {
    private final x1 module;

    private y1(x1 x1Var) {
        this.module = x1Var;
    }

    public static y1 a(x1 x1Var) {
        return new y1(x1Var);
    }

    public static MADetailCouchbaseChannel c(x1 x1Var) {
        return (MADetailCouchbaseChannel) dl0.i.e(x1Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailCouchbaseChannel get() {
        return c(this.module);
    }
}
