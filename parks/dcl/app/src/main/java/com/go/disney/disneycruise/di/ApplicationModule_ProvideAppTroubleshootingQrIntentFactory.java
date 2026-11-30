package com.go.disney.disneycruise.di;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationModule_ProvideAppTroubleshootingQrIntentFactory implements Factory<Intent> {
    public static Intent provideAppTroubleshootingQrIntent(ApplicationModule applicationModule) {
        return (Intent) Preconditions.checkNotNullFromProvides(applicationModule.provideAppTroubleshootingQrIntent());
    }
}
