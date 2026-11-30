package com.disney.wdpro.eservices_ui.resort.utils;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortAccessibilityUtils_Factory implements e<ResortAccessibilityUtils> {
    private final j<Context> contextProvider;

    private ResortAccessibilityUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ResortAccessibilityUtils_Factory create(j<Context> jVar) {
        return new ResortAccessibilityUtils_Factory(jVar);
    }

    public static ResortAccessibilityUtils newInstance(Context context) {
        return new ResortAccessibilityUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortAccessibilityUtils m400get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
