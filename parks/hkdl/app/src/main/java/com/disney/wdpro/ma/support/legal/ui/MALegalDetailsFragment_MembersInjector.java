package com.disney.wdpro.ma.support.legal.ui;

import cl0.f;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MALegalDetailsFragment_MembersInjector implements bl0.b<MALegalDetailsFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<MAViewModelFactory<MALegalDetailsViewModel>> viewModelFactoryProvider;

    private MALegalDetailsFragment_MembersInjector(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2) {
        this.androidInjectorProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static bl0.b<MALegalDetailsFragment> create(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2) {
        return new MALegalDetailsFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectViewModelFactory(MALegalDetailsFragment mALegalDetailsFragment, MAViewModelFactory<MALegalDetailsViewModel> mAViewModelFactory) {
        mALegalDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MALegalDetailsFragment mALegalDetailsFragment) {
        dagger.android.support.f.a(mALegalDetailsFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(mALegalDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
