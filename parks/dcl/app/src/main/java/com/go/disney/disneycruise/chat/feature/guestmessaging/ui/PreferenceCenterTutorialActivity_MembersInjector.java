package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class PreferenceCenterTutorialActivity_MembersInjector implements MembersInjector<PreferenceCenterTutorialActivity> {
    public static void injectAnalytics(PreferenceCenterTutorialActivity instance, PreferenceCenterAnalytics analytics) {
        instance.analytics = analytics;
    }
}
