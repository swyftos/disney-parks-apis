package com.disney.wdpro.facilityui.fragments.parkhours.adapters;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import java.util.Map;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class c implements e<b> {
    private final j<Map<Integer, com.disney.wdpro.commons.adapter.c>> adaptersProvider;
    private final j<Context> contextProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<l> glueTextUtilProvider;
    private final j<x> timeProvider;

    public static b b(Map<Integer, com.disney.wdpro.commons.adapter.c> map, Context context, x xVar, com.disney.wdpro.commons.i18n.a aVar) {
        return new b(map, context, xVar, aVar);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b get() {
        b bVarB = b((Map) this.adaptersProvider.get(), (Context) this.contextProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
        d.a(bVarB, (l) this.glueTextUtilProvider.get());
        return bVarB;
    }
}
