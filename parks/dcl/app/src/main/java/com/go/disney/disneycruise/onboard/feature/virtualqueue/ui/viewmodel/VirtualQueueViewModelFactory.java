package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: VirtualQueueViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u0002H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "virtualQueueFeatureSettings", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "virtualQueueAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "virtualQueueCardIntroAnimationCache", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualQueueViewModelFactory implements ViewModelProvider.Factory {
    private final DclRouter dclRouter;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ResourceProvider resourceProvider;
    private final VirtualQueueAnalytics virtualQueueAnalytics;
    private final VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache;
    private final VirtualQueueFeatureSettings virtualQueueFeatureSettings;
    private final VirtualQueueRepository virtualQueueRepository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public VirtualQueueViewModelFactory(ResourceProvider resourceProvider, VirtualQueueFeatureSettings virtualQueueFeatureSettings, RefreshSchedulerLiveData refreshSchedulerLiveData, VirtualQueueRepository virtualQueueRepository, DclRouter dclRouter, VirtualQueueAnalytics virtualQueueAnalytics, VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(virtualQueueFeatureSettings, "virtualQueueFeatureSettings");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueCardIntroAnimationCache, "virtualQueueCardIntroAnimationCache");
        this.resourceProvider = resourceProvider;
        this.virtualQueueFeatureSettings = virtualQueueFeatureSettings;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.virtualQueueRepository = virtualQueueRepository;
        this.dclRouter = dclRouter;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
        this.virtualQueueCardIntroAnimationCache = virtualQueueCardIntroAnimationCache;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(VirtualQueueViewModel.class)) {
            return new VirtualQueueViewModel(this.resourceProvider, this.virtualQueueFeatureSettings, this.refreshSchedulerLiveData, this.virtualQueueRepository, this.dclRouter, this.virtualQueueAnalytics, this.virtualQueueCardIntroAnimationCache);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
