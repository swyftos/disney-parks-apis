package com.go.disney.disneycruise.chat.di.modules;

import android.app.Application;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideApiHeaderProviderPreferencesFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideApiHeaderProviderPreferences(ChatModule instance, Application application) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideApiHeaderProviderPreferences(application));
    }
}
