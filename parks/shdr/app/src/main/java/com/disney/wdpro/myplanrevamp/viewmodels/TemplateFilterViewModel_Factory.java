package com.disney.wdpro.myplanrevamp.viewmodels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateFilterViewModel_Factory implements Factory {
    private static final TemplateFilterViewModel_Factory INSTANCE = new TemplateFilterViewModel_Factory();

    public static TemplateFilterViewModel_Factory create() {
        return INSTANCE;
    }

    public static TemplateFilterViewModel newTemplateFilterViewModel() {
        return new TemplateFilterViewModel();
    }

    public static TemplateFilterViewModel provideInstance() {
        return new TemplateFilterViewModel();
    }

    @Override // javax.inject.Provider
    public TemplateFilterViewModel get() {
        return provideInstance();
    }
}
