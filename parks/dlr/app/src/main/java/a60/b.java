package a60;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;

    private b(j<Context> jVar, j<k> jVar2) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<k> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, k kVar) {
        return new a(context, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
