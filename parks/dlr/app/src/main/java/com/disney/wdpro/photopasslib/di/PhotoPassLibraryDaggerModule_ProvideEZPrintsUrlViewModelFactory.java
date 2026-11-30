package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ezprint.ui.EZPrintsUrlViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideEZPrintsUrlViewModelFactory implements e<r1> {
    private final j<EZPrintsUrlViewModel> ezPrintsUrlViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideEZPrintsUrlViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EZPrintsUrlViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.ezPrintsUrlViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideEZPrintsUrlViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EZPrintsUrlViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideEZPrintsUrlViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideEZPrintsUrlViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, EZPrintsUrlViewModel eZPrintsUrlViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideEZPrintsUrlViewModel(eZPrintsUrlViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m147get() {
        return provideEZPrintsUrlViewModel(this.module, (EZPrintsUrlViewModel) this.ezPrintsUrlViewModelProvider.get());
    }
}
