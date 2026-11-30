package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanSetReminderFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanSharedViewModel> myPlanSharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanSetReminderFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2, Provider<ACPUtils> provider3, Provider<MyPlanSharedViewModel> provider4) {
        this.eventBusProvider = provider;
        this.viewModelFactoryProvider = provider2;
        this.acpUtilsProvider = provider3;
        this.myPlanSharedViewModelProvider = provider4;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2, Provider<ACPUtils> provider3, Provider<MyPlanSharedViewModel> provider4) {
        return new MyPlanSetReminderFragment_MembersInjector(provider, provider2, provider3, provider4);
    }

    public static void injectAcpUtils(MyPlanSetReminderFragment myPlanSetReminderFragment, ACPUtils aCPUtils) {
        myPlanSetReminderFragment.acpUtils = aCPUtils;
    }

    public static void injectEventBus(MyPlanSetReminderFragment myPlanSetReminderFragment, StickyEventBus stickyEventBus) {
        myPlanSetReminderFragment.eventBus = stickyEventBus;
    }

    public static void injectMyPlanSharedViewModel(MyPlanSetReminderFragment myPlanSetReminderFragment, MyPlanSharedViewModel myPlanSharedViewModel) {
        myPlanSetReminderFragment.myPlanSharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(MyPlanSetReminderFragment myPlanSetReminderFragment, ViewModelProvider.Factory factory) {
        myPlanSetReminderFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanSetReminderFragment myPlanSetReminderFragment) {
        injectEventBus(myPlanSetReminderFragment, this.eventBusProvider.get());
        injectViewModelFactory(myPlanSetReminderFragment, this.viewModelFactoryProvider.get());
        injectAcpUtils(myPlanSetReminderFragment, this.acpUtilsProvider.get());
        injectMyPlanSharedViewModel(myPlanSetReminderFragment, this.myPlanSharedViewModelProvider.get());
    }
}
