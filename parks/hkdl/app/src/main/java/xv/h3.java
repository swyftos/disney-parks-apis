package xv;

import android.content.Context;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h3 implements dl0.e<HKDLConfigInfoRepository> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c2 module;

    private h3(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.m> jVar2) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.dbManagerProvider = jVar2;
    }

    public static h3 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.m> jVar2) {
        return new h3(c2Var, jVar, jVar2);
    }

    public static HKDLConfigInfoRepository c(c2 c2Var, Context context, ln0.m mVar) {
        return (HKDLConfigInfoRepository) dl0.i.e(c2Var.E(context, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLConfigInfoRepository get() {
        return c(this.module, (Context) this.contextProvider.get(), (ln0.m) this.dbManagerProvider.get());
    }
}
