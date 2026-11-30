package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EditPlanNameDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public EditPlanNameDialogFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2, Provider<ACPUtils> provider3, Provider<MyPlanSharedViewModel> provider4) {
        this.eventBusProvider = provider;
        this.viewModelFactoryProvider = provider2;
        this.acpUtilsProvider = provider3;
        this.sharedViewModelProvider = provider4;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2, Provider<ACPUtils> provider3, Provider<MyPlanSharedViewModel> provider4) {
        return new EditPlanNameDialogFragment_MembersInjector(provider, provider2, provider3, provider4);
    }

    public static void injectAcpUtils(EditPlanNameDialogFragment editPlanNameDialogFragment, ACPUtils aCPUtils) {
        editPlanNameDialogFragment.acpUtils = aCPUtils;
    }

    public static void injectEventBus(EditPlanNameDialogFragment editPlanNameDialogFragment, StickyEventBus stickyEventBus) {
        editPlanNameDialogFragment.eventBus = stickyEventBus;
    }

    public static void injectSharedViewModel(EditPlanNameDialogFragment editPlanNameDialogFragment, MyPlanSharedViewModel myPlanSharedViewModel) {
        editPlanNameDialogFragment.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(EditPlanNameDialogFragment editPlanNameDialogFragment, ViewModelProvider.Factory factory) {
        editPlanNameDialogFragment.viewModelFactory = factory;
    }

    public void injectMembers(EditPlanNameDialogFragment editPlanNameDialogFragment) {
        injectEventBus(editPlanNameDialogFragment, this.eventBusProvider.get());
        injectViewModelFactory(editPlanNameDialogFragment, this.viewModelFactoryProvider.get());
        injectAcpUtils(editPlanNameDialogFragment, this.acpUtilsProvider.get());
        injectSharedViewModel(editPlanNameDialogFragment, this.sharedViewModelProvider.get());
    }
}
