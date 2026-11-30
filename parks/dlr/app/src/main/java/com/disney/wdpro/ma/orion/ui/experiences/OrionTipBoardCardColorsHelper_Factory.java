package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipBoardCardColorsHelper_Factory implements tk0.e<OrionTipBoardCardColorsHelper> {
    private final tk0.j<Context> contextProvider;

    private OrionTipBoardCardColorsHelper_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OrionTipBoardCardColorsHelper_Factory create(tk0.j<Context> jVar) {
        return new OrionTipBoardCardColorsHelper_Factory(jVar);
    }

    public static OrionTipBoardCardColorsHelper newInstance(Context context) {
        return new OrionTipBoardCardColorsHelper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardCardColorsHelper m235get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
