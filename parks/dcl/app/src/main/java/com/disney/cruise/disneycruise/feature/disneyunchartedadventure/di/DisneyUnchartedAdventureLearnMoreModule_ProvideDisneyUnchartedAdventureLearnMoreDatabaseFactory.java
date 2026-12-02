package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import android.app.Application;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDatabaseFactory implements Factory<DisneyUnchartedAdventureLearnMoreDatabase> {
    private final Provider<Application> applicationProvider;
    private final DisneyUnchartedAdventureLearnMoreModule module;

    private DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDatabaseFactory(DisneyUnchartedAdventureLearnMoreModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedAdventureLearnMoreDatabase get() {
        return provideDisneyUnchartedAdventureLearnMoreDatabase(this.module, this.applicationProvider.get());
    }

    public static DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDatabaseFactory create(DisneyUnchartedAdventureLearnMoreModule module, Provider<Application> applicationProvider) {
        return new DisneyUnchartedAdventureLearnMoreModule_ProvideDisneyUnchartedAdventureLearnMoreDatabaseFactory(module, applicationProvider);
    }

    public static DisneyUnchartedAdventureLearnMoreDatabase provideDisneyUnchartedAdventureLearnMoreDatabase(DisneyUnchartedAdventureLearnMoreModule instance, Application application) {
        return (DisneyUnchartedAdventureLearnMoreDatabase) Preconditions.checkNotNullFromProvides(instance.provideDisneyUnchartedAdventureLearnMoreDatabase(application));
    }
}
