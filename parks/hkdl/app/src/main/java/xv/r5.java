package xv;

import com.disney.hkdlprofile.network.ProfileApiService;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r5 implements dl0.e<ProfileApiService> {
    private final e5 module;
    private final dl0.j<Retrofit> retrofitProvider;

    private r5(e5 e5Var, dl0.j<Retrofit> jVar) {
        this.module = e5Var;
        this.retrofitProvider = jVar;
    }

    public static r5 a(e5 e5Var, dl0.j<Retrofit> jVar) {
        return new r5(e5Var, jVar);
    }

    public static ProfileApiService c(e5 e5Var, Retrofit retrofit) {
        return (ProfileApiService) dl0.i.e(e5Var.m(retrofit));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileApiService get() {
        return c(this.module, (Retrofit) this.retrofitProvider.get());
    }
}
