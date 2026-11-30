package com.disney.wdpro.support.bottombar;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import jm0.e;
import jm0.i;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements e<o> {
    private final j<AnalyticsConfiguration> configProvider;
    private final j<Context> contextProvider;
    private final j<a> disneyLocaleProvider;
    private final j<l0> ioDispatcherProvider;

    private b(j<Context> jVar, j<AnalyticsConfiguration> jVar2, j<a> jVar3, j<l0> jVar4) {
        this.contextProvider = jVar;
        this.configProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
    }

    public static b a(j<Context> jVar, j<AnalyticsConfiguration> jVar2, j<a> jVar3, j<l0> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static o c(Context context, AnalyticsConfiguration analyticsConfiguration, a aVar, l0 l0Var) {
        return (o) i.e(a.INSTANCE.a(context, analyticsConfiguration, aVar, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get(), (AnalyticsConfiguration) this.configProvider.get(), (a) this.disneyLocaleProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
