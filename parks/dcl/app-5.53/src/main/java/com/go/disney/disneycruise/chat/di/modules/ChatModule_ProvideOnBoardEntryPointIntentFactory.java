package com.go.disney.disneycruise.chat.di.modules;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideOnBoardEntryPointIntentFactory implements Factory<Intent> {
    private final ChatModule module;

    private ChatModule_ProvideOnBoardEntryPointIntentFactory(ChatModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Intent m705get() {
        return provideOnBoardEntryPointIntent(this.module);
    }

    public static ChatModule_ProvideOnBoardEntryPointIntentFactory create(ChatModule module) {
        return new ChatModule_ProvideOnBoardEntryPointIntentFactory(module);
    }

    public static Intent provideOnBoardEntryPointIntent(ChatModule instance) {
        return (Intent) Preconditions.checkNotNullFromProvides(instance.provideOnBoardEntryPointIntent());
    }
}
