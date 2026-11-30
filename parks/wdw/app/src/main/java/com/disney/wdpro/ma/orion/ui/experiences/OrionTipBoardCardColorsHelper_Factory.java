package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionTipBoardCardColorsHelper_Factory implements jm0.e<OrionTipBoardCardColorsHelper> {
    private final jm0.j<Context> contextProvider;

    private OrionTipBoardCardColorsHelper_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OrionTipBoardCardColorsHelper_Factory create(jm0.j<Context> jVar) {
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
