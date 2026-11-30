package v40;

import android.content.Context;
import com.disney.wdpro.park.j6;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements e<a> {
    private final j<Context> contextProvider;
    private final j<j6> parkWorkerFactoryProvider;

    private b(j<Context> jVar, j<j6> jVar2) {
        this.contextProvider = jVar;
        this.parkWorkerFactoryProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<j6> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, j6 j6Var) {
        return new a(context, j6Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (j6) this.parkWorkerFactoryProvider.get());
    }
}
