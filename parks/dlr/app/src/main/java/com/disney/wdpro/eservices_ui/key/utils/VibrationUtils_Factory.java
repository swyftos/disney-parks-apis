package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class VibrationUtils_Factory implements e<VibrationUtils> {
    private final j<Context> contextProvider;

    private VibrationUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static VibrationUtils_Factory create(j<Context> jVar) {
        return new VibrationUtils_Factory(jVar);
    }

    public static VibrationUtils newInstance(Context context) {
        return new VibrationUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VibrationUtils m97get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
