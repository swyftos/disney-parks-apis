package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    public static i b(Context context) {
        return new i(context);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i get() {
        i iVarB = b((Context) this.contextProvider.get());
        k.a(iVarB, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return iVarB;
    }
}
