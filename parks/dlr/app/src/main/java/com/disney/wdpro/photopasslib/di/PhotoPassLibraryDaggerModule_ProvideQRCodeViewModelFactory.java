package com.disney.wdpro.photopasslib.di;

import android.content.SharedPreferences;
import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideQRCodeViewModelFactory implements e<r1> {
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<PhotoPassLinkManager> linkManagerProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PhotoPassLibraryDaggerModule_ProvideQRCodeViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassLinkManager> jVar, j<SharedPreferences> jVar2, j<CoroutineContext> jVar3) {
        this.module = photoPassLibraryDaggerModule;
        this.linkManagerProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
        this.coroutineContextProvider = jVar3;
    }

    public static PhotoPassLibraryDaggerModule_ProvideQRCodeViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassLinkManager> jVar, j<SharedPreferences> jVar2, j<CoroutineContext> jVar3) {
        return new PhotoPassLibraryDaggerModule_ProvideQRCodeViewModelFactory(photoPassLibraryDaggerModule, jVar, jVar2, jVar3);
    }

    public static r1 provideQRCodeViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotoPassLinkManager photoPassLinkManager, SharedPreferences sharedPreferences, CoroutineContext coroutineContext) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideQRCodeViewModel(photoPassLinkManager, sharedPreferences, coroutineContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m171get() {
        return provideQRCodeViewModel(this.module, (PhotoPassLinkManager) this.linkManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}
