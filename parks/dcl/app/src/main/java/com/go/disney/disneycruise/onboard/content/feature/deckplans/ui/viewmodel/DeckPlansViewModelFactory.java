package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansScope;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDeckPlansScope
public class DeckPlansViewModelFactory implements ViewModelProvider.Factory {
    private final DeckPlansRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DeckPlansViewModelFactory(DeckPlansRepository repository) {
        this.repository = repository;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (DeckPlansViewModel.class.isAssignableFrom(modelClass)) {
            return new DeckPlansViewModel(this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
