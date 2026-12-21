package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterstitialQueueViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "workgroupManager", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "chatAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatNewRelicAnalytics", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "getWorkgroupManager", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "getShipConnectivityLiveData", "()Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "getDeskSelectionRepository", "()Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "getChatAnalytics", "()Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "getChatNewRelicAnalytics", "()Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class InterstitialQueueViewModelFactory implements ViewModelProvider.Factory {
    private final ChatAnalytics chatAnalytics;
    private final ChatMetricsAnalytics chatNewRelicAnalytics;
    private final DeskSelectionRepository deskSelectionRepository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final WorkgroupManager workgroupManager;

    @Inject
    public InterstitialQueueViewModelFactory(WorkgroupManager workgroupManager, ShipConnectivityLiveData shipConnectivityLiveData, DeskSelectionRepository deskSelectionRepository, ChatAnalytics chatAnalytics, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(workgroupManager, "workgroupManager");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatNewRelicAnalytics");
        this.workgroupManager = workgroupManager;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatAnalytics = chatAnalytics;
        this.chatNewRelicAnalytics = chatMetricsAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (InterstitialQueueViewModel.class.isAssignableFrom(modelClass)) {
            return new InterstitialQueueViewModel(this.workgroupManager, this.shipConnectivityLiveData, this.deskSelectionRepository, this.chatAnalytics, this.chatNewRelicAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
