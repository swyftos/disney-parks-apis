package xv;

import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v5 implements dl0.e<Retrofit> {
    private final e5 module;
    private final dl0.j<HKDLRetrofitManager> retrofitManagerProvider;

    private v5(e5 e5Var, dl0.j<HKDLRetrofitManager> jVar) {
        this.module = e5Var;
        this.retrofitManagerProvider = jVar;
    }

    public static v5 a(e5 e5Var, dl0.j<HKDLRetrofitManager> jVar) {
        return new v5(e5Var, jVar);
    }

    public static Retrofit c(e5 e5Var, HKDLRetrofitManager hKDLRetrofitManager) {
        return (Retrofit) dl0.i.e(e5Var.q(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.module, (HKDLRetrofitManager) this.retrofitManagerProvider.get());
    }
}
