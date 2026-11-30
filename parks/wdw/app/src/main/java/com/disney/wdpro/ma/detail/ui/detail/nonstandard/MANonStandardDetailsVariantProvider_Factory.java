package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

/* JADX INFO: loaded from: classes8.dex */
public final class MANonStandardDetailsVariantProvider_Factory implements jm0.e<MANonStandardDetailsVariantProvider> {
    private final jm0.j<MANonStandardPassDetailsViewTypeFactory> viewTypesFactoryProvider;

    private MANonStandardDetailsVariantProvider_Factory(jm0.j<MANonStandardPassDetailsViewTypeFactory> jVar) {
        this.viewTypesFactoryProvider = jVar;
    }

    public static MANonStandardDetailsVariantProvider_Factory create(jm0.j<MANonStandardPassDetailsViewTypeFactory> jVar) {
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
