package com.disney.wdpro.photopasslib.di;

import android.content.SharedPreferences;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesARDataCacheManagerFactory implements e<ARDataCacheManager> {
    private final j<Gson> gsonProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PhotoPassLibraryDaggerModule_ProvidesARDataCacheManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Gson> jVar, j<SharedPreferences> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.gsonProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesARDataCacheManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Gson> jVar, j<SharedPreferences> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesARDataCacheManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static ARDataCacheManager providesARDataCacheManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Gson gson, SharedPreferences sharedPreferences) {
        return (ARDataCacheManager) i.e(photoPassLibraryDaggerModule.providesARDataCacheManager(gson, sharedPreferences));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARDataCacheManager m174get() {
        return providesARDataCacheManager(this.module, (Gson) this.gsonProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
