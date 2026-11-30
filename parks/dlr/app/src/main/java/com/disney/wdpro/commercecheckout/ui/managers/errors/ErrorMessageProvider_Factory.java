package com.disney.wdpro.commercecheckout.ui.managers.errors;

import android.content.Context;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ErrorMessageProvider_Factory implements e<ErrorMessageProvider> {
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<Context> contextProvider;

    private ErrorMessageProvider_Factory(j<Context> jVar, j<CheckoutResourceManager> jVar2) {
        this.contextProvider = jVar;
        this.checkoutResourceManagerProvider = jVar2;
    }

    public static ErrorMessageProvider_Factory create(j<Context> jVar, j<CheckoutResourceManager> jVar2) {
        return new ErrorMessageProvider_Factory(jVar, jVar2);
    }

    public static ErrorMessageProvider newInstance(Context context, CheckoutResourceManager checkoutResourceManager) {
        return new ErrorMessageProvider(context, checkoutResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorMessageProvider m45get() {
        return newInstance((Context) this.contextProvider.get(), (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
    }
}
