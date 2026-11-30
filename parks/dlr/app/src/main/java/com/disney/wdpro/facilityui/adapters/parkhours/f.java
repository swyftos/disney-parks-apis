package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.y0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.facilityui.model.parkhours.c> navigationProvider;

    public static e b(Context context, com.disney.wdpro.facilityui.model.parkhours.c cVar, com.disney.wdpro.analytics.k kVar, y0 y0Var) {
        return new e(context, cVar, kVar, y0Var);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get() {
        e eVarB = b((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.model.parkhours.c) this.navigationProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (y0) this.facilityConfigProvider.get());
        g.a(eVarB, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return eVarB;
    }
}
