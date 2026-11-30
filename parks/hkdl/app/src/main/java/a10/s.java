package a10;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s implements dl0.e<r> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;

    private s(dl0.j<Context> jVar, dl0.j<AuthenticationManager> jVar2) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static s a(dl0.j<Context> jVar, dl0.j<AuthenticationManager> jVar2) {
        return new s(jVar, jVar2);
    }

    public static r c(Context context, AuthenticationManager authenticationManager) {
        return new r(context, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
