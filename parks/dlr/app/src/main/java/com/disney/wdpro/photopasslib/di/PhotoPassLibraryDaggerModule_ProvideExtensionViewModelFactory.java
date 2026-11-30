package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideExtensionViewModelFactory implements e<r1> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<ExtensionViewModel> viewModelProvider;

    private PhotoPassLibraryDaggerModule_ProvideExtensionViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ExtensionViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.viewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideExtensionViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ExtensionViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideExtensionViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideExtensionViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ExtensionViewModel extensionViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideExtensionViewModel(extensionViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m149get() {
        return provideExtensionViewModel(this.module, (ExtensionViewModel) this.viewModelProvider.get());
    }
}
