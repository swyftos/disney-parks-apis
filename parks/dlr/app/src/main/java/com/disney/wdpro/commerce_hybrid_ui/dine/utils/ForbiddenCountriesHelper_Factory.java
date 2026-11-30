package com.disney.wdpro.commerce_hybrid_ui.dine.utils;

import android.content.Context;
import java.util.Locale;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ForbiddenCountriesHelper_Factory implements e<ForbiddenCountriesHelper> {
    private final j<Context> contextProvider;
    private final j<Locale> originalDeviceLocaleProvider;

    private ForbiddenCountriesHelper_Factory(j<Context> jVar, j<Locale> jVar2) {
        this.contextProvider = jVar;
        this.originalDeviceLocaleProvider = jVar2;
    }

    public static ForbiddenCountriesHelper_Factory create(j<Context> jVar, j<Locale> jVar2) {
        return new ForbiddenCountriesHelper_Factory(jVar, jVar2);
    }

    public static ForbiddenCountriesHelper newInstance(Context context, Locale locale) {
        return new ForbiddenCountriesHelper(context, locale);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ForbiddenCountriesHelper m37get() {
        return newInstance((Context) this.contextProvider.get(), (Locale) this.originalDeviceLocaleProvider.get());
    }
}
