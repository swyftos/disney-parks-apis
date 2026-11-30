package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.facilityui.model.Property;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityLocationRule_Factory implements Factory {
    private final Provider<List<Property>> propertyListProvider;

    public FacilityLocationRule_Factory(Provider<List<Property>> provider) {
        this.propertyListProvider = provider;
    }

    public static FacilityLocationRule_Factory create(Provider<List<Property>> provider) {
        return new FacilityLocationRule_Factory(provider);
    }

    public static FacilityLocationRule newFacilityLocationRule(List<Property> list) {
        return new FacilityLocationRule(list);
    }

    public static FacilityLocationRule provideInstance(Provider<List<Property>> provider) {
        return new FacilityLocationRule(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityLocationRule get() {
        return provideInstance(this.propertyListProvider);
    }
}
