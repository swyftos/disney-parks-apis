package com.go.disney.disneycruise.chat.di.modules;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideEditNicknameIntentFactory implements Factory<Intent> {
    public static Intent provideEditNicknameIntent(ChatModule instance) {
        return (Intent) Preconditions.checkNotNullFromProvides(instance.provideEditNicknameIntent());
    }
}
