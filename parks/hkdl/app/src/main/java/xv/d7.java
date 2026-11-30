package xv;

import android.content.Context;
import com.disney.hkdlar.HKDLARConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d7 implements dl0.e<c7> {
    private final dl0.j<HKDLARConfiguration> arConfigurationProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;

    private d7(dl0.j<Context> jVar, dl0.j<HKDLARConfiguration> jVar2, dl0.j<AuthenticationManager> jVar3) {
        this.contextProvider = jVar;
        this.arConfigurationProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static d7 a(dl0.j<Context> jVar, dl0.j<HKDLARConfiguration> jVar2, dl0.j<AuthenticationManager> jVar3) {
        return new d7(jVar, jVar2, jVar3);
    }

    public static c7 c(Context context, HKDLARConfiguration hKDLARConfiguration, AuthenticationManager authenticationManager) {
        return new c7(context, hKDLARConfiguration, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c7 get() {
        return c((Context) this.contextProvider.get(), (HKDLARConfiguration) this.arConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
