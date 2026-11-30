package com.disney.wdpro.photopasslib.di;

import android.content.Context;
import android.content.SharedPreferences;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideSharedPreferencesFactory implements e<SharedPreferences> {
    private final j<Context> contextProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideSharedPreferencesFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.contextProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideSharedPreferencesFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideSharedPreferencesFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static SharedPreferences provideSharedPreferences(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context) {
        return (SharedPreferences) i.e(photoPassLibraryDaggerModule.provideSharedPreferences(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m173get() {
        return provideSharedPreferences(this.module, (Context) this.contextProvider.get());
    }
}
