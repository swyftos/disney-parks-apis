package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.o;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;

/* JADX INFO: loaded from: classes22.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final jm0.j<g> oppOrderUtilsWrapperProvider;
    private final jm0.j<OppTimeFormatter> oppTimeFormatterProvider;
    private final jm0.j<o> parkLibLocalizationUtilsProvider;

    private f(jm0.j<Context> jVar, jm0.j<OppTimeFormatter> jVar2, jm0.j<g> jVar3, jm0.j<o> jVar4, jm0.j<OppDataStorageManager> jVar5) {
        this.contextProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.oppOrderUtilsWrapperProvider = jVar3;
        this.parkLibLocalizationUtilsProvider = jVar4;
        this.oppDataStorageManagerProvider = jVar5;
    }

    public static f a(jm0.j<Context> jVar, jm0.j<OppTimeFormatter> jVar2, jm0.j<g> jVar3, jm0.j<o> jVar4, jm0.j<OppDataStorageManager> jVar5) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static e c(Context context, OppTimeFormatter oppTimeFormatter, g gVar, o oVar, OppDataStorageManager oppDataStorageManager) {
        return new e(context, oppTimeFormatter, gVar, oVar, oppDataStorageManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (g) this.oppOrderUtilsWrapperProvider.get(), (o) this.parkLibLocalizationUtilsProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get());
    }
}
