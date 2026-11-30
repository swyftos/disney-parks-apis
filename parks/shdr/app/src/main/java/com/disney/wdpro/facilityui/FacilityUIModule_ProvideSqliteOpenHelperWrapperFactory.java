package com.disney.wdpro.facilityui;

import com.disney.wdpro.database.DisneyAndroidSqliteOpenHelper;
import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideSqliteOpenHelperWrapperFactory implements Factory {
    private final Provider<DisneyAndroidSqliteOpenHelper> helperProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideSqliteOpenHelperWrapperFactory(FacilityUIModule facilityUIModule, Provider<DisneyAndroidSqliteOpenHelper> provider) {
        this.module = facilityUIModule;
        this.helperProvider = provider;
    }

    public static FacilityUIModule_ProvideSqliteOpenHelperWrapperFactory create(FacilityUIModule facilityUIModule, Provider<DisneyAndroidSqliteOpenHelper> provider) {
        return new FacilityUIModule_ProvideSqliteOpenHelperWrapperFactory(facilityUIModule, provider);
    }

    public static DisneySqliteOpenHelperWrapper provideInstance(FacilityUIModule facilityUIModule, Provider<DisneyAndroidSqliteOpenHelper> provider) {
        return proxyProvideSqliteOpenHelperWrapper(facilityUIModule, provider.get());
    }

    public static DisneySqliteOpenHelperWrapper proxyProvideSqliteOpenHelperWrapper(FacilityUIModule facilityUIModule, DisneyAndroidSqliteOpenHelper disneyAndroidSqliteOpenHelper) {
        return (DisneySqliteOpenHelperWrapper) Preconditions.checkNotNull(facilityUIModule.provideSqliteOpenHelperWrapper(disneyAndroidSqliteOpenHelper), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DisneySqliteOpenHelperWrapper get() {
        return provideInstance(this.module, this.helperProvider);
    }
}
