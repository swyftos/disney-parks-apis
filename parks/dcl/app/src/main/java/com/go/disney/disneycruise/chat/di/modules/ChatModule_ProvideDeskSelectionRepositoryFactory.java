package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideDeskSelectionRepositoryFactory implements Factory<DeskSelectionRepository> {
    private final Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider;
    private final ChatModule module;

    private ChatModule_ProvideDeskSelectionRepositoryFactory(ChatModule module, Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider) {
        this.module = module;
        this.deskSelectionRepositoryImplProvider = deskSelectionRepositoryImplProvider;
    }

    @Override // javax.inject.Provider
    public DeskSelectionRepository get() {
        return provideDeskSelectionRepository(this.module, this.deskSelectionRepositoryImplProvider.get());
    }

    public static ChatModule_ProvideDeskSelectionRepositoryFactory create(ChatModule module, Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider) {
        return new ChatModule_ProvideDeskSelectionRepositoryFactory(module, deskSelectionRepositoryImplProvider);
    }

    public static DeskSelectionRepository provideDeskSelectionRepository(ChatModule instance, DeskSelectionRepositoryImpl deskSelectionRepositoryImpl) {
        return (DeskSelectionRepository) Preconditions.checkNotNullFromProvides(instance.provideDeskSelectionRepository(deskSelectionRepositoryImpl));
    }
}
