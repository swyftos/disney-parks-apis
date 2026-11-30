package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoScope;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDestinationInfoScope
public class DestinationInfoViewModelFactory implements ViewModelProvider.Factory {
    private final DestinationInfoAnalytics analytics;
    private final DestinationInfoRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DestinationInfoViewModelFactory(DestinationInfoRepository repository, DestinationInfoAnalytics analytics) {
        this.repository = repository;
        this.analytics = analytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (DestinationInfoViewModel.class.isAssignableFrom(modelClass)) {
            return new DestinationInfoViewModel(this.repository, this.analytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
