package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PreferenceCenterAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class PreferenceCenterTutorialFragment_MembersInjector implements MembersInjector<PreferenceCenterTutorialFragment> {
    public static void injectViewModelFactory(PreferenceCenterTutorialFragment instance, PreferenceCenterViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAdapter(PreferenceCenterTutorialFragment instance, PreferenceCenterAdapter adapter) {
        instance.adapter = adapter;
    }

    public static void injectAnalytics(PreferenceCenterTutorialFragment instance, PreferenceCenterAnalytics analytics) {
        instance.analytics = analytics;
    }
}
