package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredDelegateAdapterFactory_Factory implements tk0.e<RequiredDelegateAdapterFactory> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<OlciAccessibilityUtils> olciAccessibilityUtilsProvider;

    private RequiredDelegateAdapterFactory_Factory(tk0.j<Context> jVar, tk0.j<OlciAccessibilityUtils> jVar2) {
        this.contextProvider = jVar;
        this.olciAccessibilityUtilsProvider = jVar2;
    }

    public static RequiredDelegateAdapterFactory_Factory create(tk0.j<Context> jVar, tk0.j<OlciAccessibilityUtils> jVar2) {
        return new RequiredDelegateAdapterFactory_Factory(jVar, jVar2);
    }

    public static RequiredDelegateAdapterFactory newInstance(Context context, OlciAccessibilityUtils olciAccessibilityUtils) {
        return new RequiredDelegateAdapterFactory(context, olciAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredDelegateAdapterFactory m280get() {
        return newInstance((Context) this.contextProvider.get(), (OlciAccessibilityUtils) this.olciAccessibilityUtilsProvider.get());
    }
}
