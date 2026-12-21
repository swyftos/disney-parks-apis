package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDaoFactory implements Factory<DisneyUnchartedAdventureLearnMoreDao> {
    private final Provider<DisneyUnchartedAdventureLearnMoreDatabase> disneyUnchartedAdventureLearnMoreDatabaseProvider;
    private final DisneyUnchartedAdventureLearnMoreModule module;

    private DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDaoFactory(DisneyUnchartedAdventureLearnMoreModule module, Provider<DisneyUnchartedAdventureLearnMoreDatabase> disneyUnchartedAdventureLearnMoreDatabaseProvider) {
        this.module = module;
        this.disneyUnchartedAdventureLearnMoreDatabaseProvider = disneyUnchartedAdventureLearnMoreDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedAdventureLearnMoreDao get() {
        return provideDisneyUnchartedAdventureLearnMoreDao(this.module, this.disneyUnchartedAdventureLearnMoreDatabaseProvider.get());
    }

    public static DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDaoFactory create(DisneyUnchartedAdventureLearnMoreModule module, Provider<DisneyUnchartedAdventureLearnMoreDatabase> disneyUnchartedAdventureLearnMoreDatabaseProvider) {
        return new DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDaoFactory(module, disneyUnchartedAdventureLearnMoreDatabaseProvider);
    }

    public static DisneyUnchartedAdventureLearnMoreDao provideDisneyUnchartedAdventureLearnMoreDao(DisneyUnchartedAdventureLearnMoreModule instance, DisneyUnchartedAdventureLearnMoreDatabase disneyUnchartedAdventureLearnMoreDatabase) {
        return (DisneyUnchartedAdventureLearnMoreDao) Preconditions.checkNotNullFromProvides(instance.provideDisneyUnchartedAdventureLearnMoreDao(disneyUnchartedAdventureLearnMoreDatabase));
    }
}
