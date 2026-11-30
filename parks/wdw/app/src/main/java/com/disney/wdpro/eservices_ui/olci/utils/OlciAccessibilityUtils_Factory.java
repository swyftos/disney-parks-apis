package com.disney.wdpro.eservices_ui.olci.utils;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class OlciAccessibilityUtils_Factory implements e<OlciAccessibilityUtils> {
    private final j<Context> contextProvider;

    private OlciAccessibilityUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OlciAccessibilityUtils_Factory create(j<Context> jVar) {
        return new OlciAccessibilityUtils_Factory(jVar);
    }

    public static OlciAccessibilityUtils newInstance(Context context) {
        return new OlciAccessibilityUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciAccessibilityUtils m258get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
