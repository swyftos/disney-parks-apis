package zv;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements e<qo.a> {
    private final j<AuthenticationDataProvider> authenticationDataProvider;
    private final j<Context> contextProvider;
    private final j<js.j> experienceRepositoryProvider;
    private final b module;

    private c(b bVar, j<Context> jVar, j<AuthenticationDataProvider> jVar2, j<js.j> jVar3) {
        this.module = bVar;
        this.contextProvider = jVar;
        this.authenticationDataProvider = jVar2;
        this.experienceRepositoryProvider = jVar3;
    }

    public static c a(b bVar, j<Context> jVar, j<AuthenticationDataProvider> jVar2, j<js.j> jVar3) {
        return new c(bVar, jVar, jVar2, jVar3);
    }

    public static qo.a c(b bVar, Context context, AuthenticationDataProvider authenticationDataProvider, js.j jVar) {
        return (qo.a) i.e(bVar.a(context, authenticationDataProvider, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qo.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (js.j) this.experienceRepositoryProvider.get());
    }
}
