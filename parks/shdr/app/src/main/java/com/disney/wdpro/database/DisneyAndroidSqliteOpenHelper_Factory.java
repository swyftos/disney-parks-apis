package com.disney.wdpro.database;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DisneyAndroidSqliteOpenHelper_Factory implements Factory {
    private final Provider<DisneySqliteOpenHelper> sqliteOpenHelperProvider;

    public DisneyAndroidSqliteOpenHelper_Factory(Provider provider) {
        this.sqliteOpenHelperProvider = provider;
    }

    public static DisneyAndroidSqliteOpenHelper_Factory create(Provider provider) {
        return new DisneyAndroidSqliteOpenHelper_Factory(provider);
    }

    public static DisneyAndroidSqliteOpenHelper provideInstance(Provider provider) {
        return new DisneyAndroidSqliteOpenHelper((DisneySqliteOpenHelper) provider.get());
    }

    @Override // javax.inject.Provider
    public DisneyAndroidSqliteOpenHelper get() {
        return provideInstance(this.sqliteOpenHelperProvider);
    }
}
