package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobService;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueDebarkationTicketFragment;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModelFactory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardVirtualQueueComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardVirtualQueueModule.class})
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/di/DclOnBoardVirtualQueueComponent;", "", "provideVirtualQueueFeatureSettings", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;", "provideRemoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "provideVirtualQueueViewModelFactory", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueViewModelFactory;", "provideVirtualQueueLearnMoreViewModelFactory", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModelFactory;", "provideVirtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "provideNavigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "provideDclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "inject", "", "virtualQueueJobService", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/jobscheduler/VirtualQueueJobService;", "virtualQueueDebarkationTicketFragment", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment;", "virtualQueueLearnMoreFragment", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclOnBoardVirtualQueueComponent {
    void inject(VirtualQueueJobService virtualQueueJobService);

    void inject(VirtualQueueDebarkationTicketFragment virtualQueueDebarkationTicketFragment);

    void inject(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment);

    DclRouter provideDclRouter();

    Navigator.NavigationListener provideNavigationListener();

    RemoteConfig provideRemoteConfig();

    VirtualQueueFeatureSettings provideVirtualQueueFeatureSettings();

    VirtualQueueLearnMoreViewModelFactory provideVirtualQueueLearnMoreViewModelFactory();

    VirtualQueueRepository provideVirtualQueueRepository();

    VirtualQueueViewModelFactory provideVirtualQueueViewModelFactory();
}
