package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class TranslationUseCase_Factory implements dl0.e<TranslationUseCase> {
    private final j<Context> applicationContextProvider;

    private TranslationUseCase_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static TranslationUseCase_Factory create(j<Context> jVar) {
        return new TranslationUseCase_Factory(jVar);
    }

    public static TranslationUseCase newInstance(Context context) {
        return new TranslationUseCase(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TranslationUseCase m122get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
