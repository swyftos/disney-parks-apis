package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facilityui.model.FacetCategory;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityFacetDelegateAdapter_Factory implements Factory {
    private final Provider<FacetCategory.FacetCategoryTypes> categoryProvider;
    private final Provider<Context> contextProvider;

    public FacilityFacetDelegateAdapter_Factory(Provider<Context> provider, Provider<FacetCategory.FacetCategoryTypes> provider2) {
        this.contextProvider = provider;
        this.categoryProvider = provider2;
    }

    public static FacilityFacetDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacetCategory.FacetCategoryTypes> provider2) {
        return new FacilityFacetDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityFacetDelegateAdapter newFacilityFacetDelegateAdapter(Context context, FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return new FacilityFacetDelegateAdapter(context, facetCategoryTypes);
    }

    public static FacilityFacetDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacetCategory.FacetCategoryTypes> provider2) {
        return new FacilityFacetDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityFacetDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.categoryProvider);
    }
}
