package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusConsentSheetDialogFragment_MembersInjector implements sk0.b<ARPlusConsentSheetDialogFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<PhotoPassBannerHelper> bannerHelperProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ARPlusConsentSheetDialogFragment_MembersInjector(j<u1.c> jVar, j<k> jVar2, j<PhotoPassBannerHelper> jVar3) {
        this.viewModelFactoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.bannerHelperProvider = jVar3;
    }

    public static sk0.b<ARPlusConsentSheetDialogFragment> create(j<u1.c> jVar, j<k> jVar2, j<PhotoPassBannerHelper> jVar3) {
        return new ARPlusConsentSheetDialogFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectAnalyticsHelper(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, k kVar) {
        aRPlusConsentSheetDialogFragment.analyticsHelper = kVar;
    }

    public static void injectBannerHelper(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        aRPlusConsentSheetDialogFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectViewModelFactory(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, u1.c cVar) {
        aRPlusConsentSheetDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment) {
        injectViewModelFactory(aRPlusConsentSheetDialogFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAnalyticsHelper(aRPlusConsentSheetDialogFragment, (k) this.analyticsHelperProvider.get());
        injectBannerHelper(aRPlusConsentSheetDialogFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
