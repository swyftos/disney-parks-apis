package i40;

import android.content.Context;
import com.disney.wdpro.park.k6;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements e<a> {
    private final j<Context> contextProvider;
    private final j<k6> parkWorkerFactoryProvider;

    private b(j<Context> jVar, j<k6> jVar2) {
        this.contextProvider = jVar;
        this.parkWorkerFactoryProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<k6> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, k6 k6Var) {
        return new a(context, k6Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (k6) this.parkWorkerFactoryProvider.get());
    }
}
