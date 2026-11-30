package com.disney.wdpro.photopasslib.di;

import android.content.SharedPreferences;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesUnlockManagerFactory implements e<ARPlusUnlockLensManager> {
    private final j<Gson> gsonProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<SharedPreferences> preferencesProvider;

    private PhotoPassLibraryDaggerModule_ProvidesUnlockManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.preferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesUnlockManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesUnlockManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static ARPlusUnlockLensManager providesUnlockManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, SharedPreferences sharedPreferences, Gson gson) {
        return (ARPlusUnlockLensManager) i.e(photoPassLibraryDaggerModule.providesUnlockManager(sharedPreferences, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusUnlockLensManager m212get() {
        return providesUnlockManager(this.module, (SharedPreferences) this.preferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
