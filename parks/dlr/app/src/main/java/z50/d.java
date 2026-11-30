package z50;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<i> refUnifyMessagingConfigProvider;

    private d(tk0.j<Context> jVar, tk0.j<i> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        this.contextProvider = jVar;
        this.refUnifyMessagingConfigProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static d a(tk0.j<Context> jVar, tk0.j<i> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(Context context, i iVar, com.disney.wdpro.analytics.k kVar) {
        return new c(context, iVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (i) this.refUnifyMessagingConfigProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
