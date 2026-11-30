package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: VirtualQueueDebarkationTicketViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "virtualQueueAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualQueueDebarkationTicketViewModelFactory implements ViewModelProvider.Factory {
    private final VirtualQueueAnalytics virtualQueueAnalytics;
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
    public VirtualQueueDebarkationTicketViewModelFactory(VirtualQueueRepository virtualQueueRepository, VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        this.virtualQueueRepository = virtualQueueRepository;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(VirtualQueueDebarkationTicketViewModel.class)) {
            return new VirtualQueueDebarkationTicketViewModel(this.virtualQueueRepository, this.virtualQueueAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
