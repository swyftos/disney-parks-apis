package xv;

import android.content.Context;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f5 implements dl0.e<AffiliationsCache> {
    private final dl0.j<Context> contextProvider;
    private final e5 module;

    private f5(e5 e5Var, dl0.j<Context> jVar) {
        this.module = e5Var;
        this.contextProvider = jVar;
    }

    public static f5 a(e5 e5Var, dl0.j<Context> jVar) {
        return new f5(e5Var, jVar);
    }

    public static AffiliationsCache c(e5 e5Var, Context context) {
        return (AffiliationsCache) dl0.i.e(e5Var.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AffiliationsCache get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
