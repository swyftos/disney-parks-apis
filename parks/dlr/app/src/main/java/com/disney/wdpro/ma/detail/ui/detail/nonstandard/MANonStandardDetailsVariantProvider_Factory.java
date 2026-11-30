package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsVariantProvider_Factory implements tk0.e<MANonStandardDetailsVariantProvider> {
    private final tk0.j<MANonStandardPassDetailsViewTypeFactory> viewTypesFactoryProvider;

    private MANonStandardDetailsVariantProvider_Factory(tk0.j<MANonStandardPassDetailsViewTypeFactory> jVar) {
        this.viewTypesFactoryProvider = jVar;
    }

    public static MANonStandardDetailsVariantProvider_Factory create(tk0.j<MANonStandardPassDetailsViewTypeFactory> jVar) {
        return new MANonStandardDetailsVariantProvider_Factory(jVar);
    }

    public static MANonStandardDetailsVariantProvider newInstance(MANonStandardPassDetailsViewTypeFactory mANonStandardPassDetailsViewTypeFactory) {
        return new MANonStandardDetailsVariantProvider(mANonStandardPassDetailsViewTypeFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardDetailsVariantProvider m110get() {
        return newInstance((MANonStandardPassDetailsViewTypeFactory) this.viewTypesFactoryProvider.get());
    }
}
