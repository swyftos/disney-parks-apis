package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideDeskSelectionRepositoryFactory implements Factory<DeskSelectionRepository> {
    private final Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider;
    private final ChatModule module;

    private ChatModule_ProvideDeskSelectionRepositoryFactory(ChatModule module, Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider) {
        this.module = module;
        this.deskSelectionRepositoryImplProvider = deskSelectionRepositoryImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeskSelectionRepository m701get() {
        return provideDeskSelectionRepository(this.module, (DeskSelectionRepositoryImpl) this.deskSelectionRepositoryImplProvider.get());
    }

    public static ChatModule_ProvideDeskSelectionRepositoryFactory create(ChatModule module, Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider) {
        return new ChatModule_ProvideDeskSelectionRepositoryFactory(module, deskSelectionRepositoryImplProvider);
    }

    public static DeskSelectionRepository provideDeskSelectionRepository(ChatModule instance, DeskSelectionRepositoryImpl deskSelectionRepositoryImpl) {
        return (DeskSelectionRepository) Preconditions.checkNotNullFromProvides(instance.provideDeskSelectionRepository(deskSelectionRepositoryImpl));
    }
}
