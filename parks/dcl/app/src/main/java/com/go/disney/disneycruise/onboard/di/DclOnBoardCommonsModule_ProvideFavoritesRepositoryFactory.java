package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory implements Factory<FavoritesRepository> {
    private final Provider<FavoritesApiClient> favoritesApiClientProvider;
    private final Provider<FavoritesPreferences> favoritesPreferencesProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory(DclOnBoardCommonsModule module, Provider<FavoritesApiClient> favoritesApiClientProvider, Provider<FavoritesPreferences> favoritesPreferencesProvider) {
        this.module = module;
        this.favoritesApiClientProvider = favoritesApiClientProvider;
        this.favoritesPreferencesProvider = favoritesPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public FavoritesRepository get() {
        return provideFavoritesRepository(this.module, this.favoritesApiClientProvider.get(), this.favoritesPreferencesProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory create(DclOnBoardCommonsModule module, Provider<FavoritesApiClient> favoritesApiClientProvider, Provider<FavoritesPreferences> favoritesPreferencesProvider) {
        return new DclOnBoardCommonsModule_ProvideFavoritesRepositoryFactory(module, favoritesApiClientProvider, favoritesPreferencesProvider);
    }

    public static FavoritesRepository provideFavoritesRepository(DclOnBoardCommonsModule instance, FavoritesApiClient favoritesApiClient, FavoritesPreferences favoritesPreferences) {
        return (FavoritesRepository) Preconditions.checkNotNullFromProvides(instance.provideFavoritesRepository(favoritesApiClient, favoritesPreferences));
    }
}
