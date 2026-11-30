package com.disney.wdpro.photopasslib.di;

import android.content.SharedPreferences;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesPhotopassDocIdFactory implements e<String> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PhotoPassLibraryDaggerModule_ProvidesPhotopassDocIdFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<SharedPreferences> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.sharedPreferencesProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesPhotopassDocIdFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<SharedPreferences> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesPhotopassDocIdFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static String providesPhotopassDocId(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, SharedPreferences sharedPreferences) {
        return (String) i.e(photoPassLibraryDaggerModule.providesPhotopassDocId(sharedPreferences));
    }

    public String get() {
        return providesPhotopassDocId(this.module, (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
