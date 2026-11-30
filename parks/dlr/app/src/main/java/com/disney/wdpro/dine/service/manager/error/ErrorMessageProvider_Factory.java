package com.disney.wdpro.dine.service.manager.error;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ErrorMessageProvider_Factory implements e<ErrorMessageProvider> {
    private final j<Context> contextProvider;

    private ErrorMessageProvider_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static ErrorMessageProvider_Factory create(j<Context> jVar) {
        return new ErrorMessageProvider_Factory(jVar);
    }

    public static ErrorMessageProvider newInstance(Context context) {
        return new ErrorMessageProvider(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorMessageProvider m472get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
