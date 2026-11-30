package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.o;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final tk0.j<h> oppOrderUtilsWrapperProvider;
    private final tk0.j<OppTimeFormatter> oppTimeFormatterProvider;
    private final tk0.j<o> parkLibLocalizationUtilsProvider;

    private g(tk0.j<Context> jVar, tk0.j<OppTimeFormatter> jVar2, tk0.j<h> jVar3, tk0.j<o> jVar4, tk0.j<OppDataStorageManager> jVar5) {
        this.contextProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.oppOrderUtilsWrapperProvider = jVar3;
        this.parkLibLocalizationUtilsProvider = jVar4;
        this.oppDataStorageManagerProvider = jVar5;
    }

    public static g a(tk0.j<Context> jVar, tk0.j<OppTimeFormatter> jVar2, tk0.j<h> jVar3, tk0.j<o> jVar4, tk0.j<OppDataStorageManager> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(Context context, OppTimeFormatter oppTimeFormatter, h hVar, o oVar, OppDataStorageManager oppDataStorageManager) {
        return new f(context, oppTimeFormatter, hVar, oVar, oppDataStorageManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((Context) this.contextProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (h) this.oppOrderUtilsWrapperProvider.get(), (o) this.parkLibLocalizationUtilsProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get());
    }
}
