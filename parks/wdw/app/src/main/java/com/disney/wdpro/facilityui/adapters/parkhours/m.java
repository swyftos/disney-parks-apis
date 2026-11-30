package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<x> timeProvider;

    public static l b(com.disney.wdpro.analytics.k kVar, Context context, x xVar, com.disney.wdpro.commons.i18n.a aVar) {
        return new l(kVar, context, xVar, aVar);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l get() {
        l lVarB = b((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
        n.a(lVarB, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return lVarB;
    }
}
