package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PreferenceCenterAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class PreferenceCenterFragment_MembersInjector implements MembersInjector<PreferenceCenterFragment> {
    public static void injectViewModelFactory(PreferenceCenterFragment instance, PreferenceCenterViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAdapter(PreferenceCenterFragment instance, PreferenceCenterAdapter adapter) {
        instance.adapter = adapter;
    }

    public static void injectAnalytics(PreferenceCenterFragment instance, PreferenceCenterAnalytics analytics) {
        instance.analytics = analytics;
    }
}
