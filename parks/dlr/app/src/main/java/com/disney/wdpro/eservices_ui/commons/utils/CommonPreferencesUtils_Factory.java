package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommonPreferencesUtils_Factory implements e<CommonPreferencesUtils> {
    private final j<Context> contextProvider;

    private CommonPreferencesUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static CommonPreferencesUtils_Factory create(j<Context> jVar) {
        return new CommonPreferencesUtils_Factory(jVar);
    }

    public static CommonPreferencesUtils newInstance(Context context) {
        return new CommonPreferencesUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonPreferencesUtils m45get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
