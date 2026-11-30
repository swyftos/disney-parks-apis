package com.disney.wdpro.dlr.fastpass_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNetworkReachabilityManager;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClientImpl;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel;
import com.disney.wdpro.facilityui.model.DLRFacilityType;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.models.FastPassParks;
import com.google.common.collect.ImmutableList;
import com.squareup.otto.Bus;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassUIModule {
    @Singleton
    List<DLRFacilityType> provideAllDLRFacilityTypes() {
        return ImmutableList.copyOf(DLRFacilityType.values());
    }

    @Singleton
    protected DLRFastPassApiClient provideFastPassApiClient(ProxyFactory proxyFactory, DLRFastPassApiClientImpl dLRFastPassApiClientImpl) {
        return (DLRFastPassApiClient) proxyFactory.createProxy(dLRFastPassApiClientImpl);
    }

    @ViewModelKey(SHDRChooseAnExperienceViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideSHDRChooseAnExperienceViewModel(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
        return sHDRChooseAnExperienceViewModel;
    }

    @ViewModelKey(SHDRCreatePartyViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideSHDRCreatePartyViewModel(SHDRCreatePartyViewModel sHDRCreatePartyViewModel) {
        return sHDRCreatePartyViewModel;
    }

    @ViewModelKey(SHDRDspSharedViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideSHDRDspSharedViewModel(SHDRDspSharedViewModel sHDRDspSharedViewModel) {
        return sHDRDspSharedViewModel;
    }

    @ViewModelKey(SHDRExperienceDetailViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideSHDRExperienceDetailViewModel(SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel) {
        return sHDRExperienceDetailViewModel;
    }

    @ViewModelKey(SHDRReviewAndConfirmViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public ViewModel provideSHDRReviewAndConfirmViewModel(SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel) {
        return sHDRReviewAndConfirmViewModel;
    }

    @Singleton
    DLRFastPassFeatureToggle providesDLRFeatureToggle(Time time, List<FastPassParks> list) {
        return new DLRFastPassFeatureToggle(time, list);
    }

    @Singleton
    DLRFastPassNetworkReachabilityManager providesNetworkReachabilityHandler(Bus bus, ReachabilityMonitor reachabilityMonitor) {
        return new DLRFastPassNetworkReachabilityManager(bus, reachabilityMonitor);
    }
}
