package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h5 implements dl0.e<AuthenticationDataProvider> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;
    private final e5 module;

    private h5(e5 e5Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        this.module = e5Var;
        this.contextProvider = jVar;
        this.hkdlProfileConfigurationProvider = jVar2;
    }

    public static h5 a(e5 e5Var, dl0.j<Context> jVar, dl0.j<HKDLProfileConfiguration> jVar2) {
        return new h5(e5Var, jVar, jVar2);
    }

    public static AuthenticationDataProvider c(e5 e5Var, Context context, HKDLProfileConfiguration hKDLProfileConfiguration) {
        return (AuthenticationDataProvider) dl0.i.e(e5Var.c(context, hKDLProfileConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthenticationDataProvider get() {
        return c(this.module, (Context) this.contextProvider.get(), (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
