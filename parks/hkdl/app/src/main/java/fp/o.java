package fp;

import android.content.Context;
import javax.inject.Provider;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<Context> appContextProvider;
    private final dl0.j<l0> dispatcherProvider;
    private final dl0.j<com.disney.wdpro.dash.userEvent.h> userEventManagerProvider;
    private final dl0.j<com.disney.wdpro.dash.userEvent.l> userEventTimestampFormatterProvider;

    private o(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.dash.userEvent.h> jVar2, dl0.j<com.disney.wdpro.dash.userEvent.l> jVar3, dl0.j<l0> jVar4) {
        this.appContextProvider = jVar;
        this.userEventManagerProvider = jVar2;
        this.userEventTimestampFormatterProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static o a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.dash.userEvent.h> jVar2, dl0.j<com.disney.wdpro.dash.userEvent.l> jVar3, dl0.j<l0> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static n c(Context context, Provider<com.disney.wdpro.dash.userEvent.h> provider, com.disney.wdpro.dash.userEvent.l lVar, l0 l0Var) {
        return new n(context, provider, lVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.appContextProvider.get(), this.userEventManagerProvider, (com.disney.wdpro.dash.userEvent.l) this.userEventTimestampFormatterProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
