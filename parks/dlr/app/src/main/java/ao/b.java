package ao;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class b implements tk0.e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;

    private b(j<k> jVar, j<Context> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static b a(j<k> jVar, j<Context> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(k kVar, Context context) {
        return new a(kVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
