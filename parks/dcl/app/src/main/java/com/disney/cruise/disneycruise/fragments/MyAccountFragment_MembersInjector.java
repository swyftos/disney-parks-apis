package com.disney.cruise.disneycruise.fragments;

import androidx.lifecycle.ViewModelProvider;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class MyAccountFragment_MembersInjector implements MembersInjector<MyAccountFragment> {
    public static void injectMyAccountViewModelFactory(MyAccountFragment instance, ViewModelProvider.Factory myAccountViewModelFactory) {
        instance.myAccountViewModelFactory = myAccountViewModelFactory;
    }
}
