package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory implements Factory<FavoritesRepository> {
    private final Provider<FavoritesApiClient> favoritesApiClientProvider;
    private final Provider<FavoritesPreferences> favoritesPreferencesProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory(DclOnBoardCommonsModule module, Provider<FavoritesApiClient> favoritesApiClientProvider, Provider<FavoritesPreferences> favoritesPreferencesProvider) {
        this.module = module;
        this.favoritesApiClientProvider = favoritesApiClientProvider;
        this.favoritesPreferencesProvider = favoritesPreferencesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FavoritesRepository m1382get() {
        return provideFavoritesRepository(this.module, (FavoritesApiClient) this.favoritesApiClientProvider.get(), (FavoritesPreferences) this.favoritesPreferencesProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory create(DclOnBoardCommonsModule module, Provider<FavoritesApiClient> favoritesApiClientProvider, Provider<FavoritesPreferences> favoritesPreferencesProvider) {
        return new DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory(module, favoritesApiClientProvider, favoritesPreferencesProvider);
    }

    public static FavoritesRepository provideFavoritesRepository(DclOnBoardCommonsModule instance, FavoritesApiClient favoritesApiClient, FavoritesPreferences favoritesPreferences) {
        return (FavoritesRepository) Preconditions.checkNotNullFromProvides(instance.provideFavoritesRepository(favoritesApiClient, favoritesPreferences));
    }
}
