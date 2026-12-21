package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatConversationsListViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u0002H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatConversationsListViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "chatInboxRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "minorPermissionsSettings", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "contactRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatConversationsListViewModelFactory implements ViewModelProvider.Factory {
    private final AcceptanceServiceManager acceptanceServiceManager;
    private final ChatInboxRepository chatInboxRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ChildPermissionManager childPermissionManager;
    private final ContactRepository contactRepository;
    private final DeskSelectionRepository deskSelectionRepository;
    private final MinorPermissionsSettings minorPermissionsSettings;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    @Inject
    public ChatConversationsListViewModelFactory(ChatInboxRepository chatInboxRepository, ShipConnectivityLiveData shipConnectivityLiveData, WorkgroupQueueRepository workgroupQueueRepository, DeskSelectionRepository deskSelectionRepository, ChatMetricsAnalytics chatMetricsAnalytics, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, ContactRepository contactRepository) {
        Intrinsics.checkNotNullParameter(chatInboxRepository, "chatInboxRepository");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(minorPermissionsSettings, "minorPermissionsSettings");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        this.chatInboxRepository = chatInboxRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionManager = childPermissionManager;
        this.minorPermissionsSettings = minorPermissionsSettings;
        this.contactRepository = contactRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ChatConversationsListViewModel.class)) {
            return new ChatConversationsListViewModel(this.chatInboxRepository, this.shipConnectivityLiveData, this.workgroupQueueRepository, this.deskSelectionRepository, this.chatMetricsAnalytics, this.acceptanceServiceManager, this.childPermissionManager, this.minorPermissionsSettings, this.contactRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
