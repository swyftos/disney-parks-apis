package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.model.StateInfo;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueDebarkationTicketViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModel;", "Landroidx/lifecycle/ViewModel;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "virtualQueueAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;)V", "queueName", "", "getQueueName", "()Ljava/lang/String;", "setQueueName", "(Ljava/lang/String;)V", "virtualQueue", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "getVirtualQueueData", "trackState", "", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueDebarkationTicketViewModel extends ViewModel {
    private String queueName;
    private LiveData<VirtualQueue> virtualQueue;
    private final VirtualQueueAnalytics virtualQueueAnalytics;
    private final VirtualQueueRepository virtualQueueRepository;

    public VirtualQueueDebarkationTicketViewModel(VirtualQueueRepository virtualQueueRepository, VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        this.virtualQueueRepository = virtualQueueRepository;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final String getQueueName() {
        return this.queueName;
    }

    public final void setQueueName(String str) {
        this.queueName = str;
    }

    public final LiveData<VirtualQueue> getVirtualQueueData() {
        String str = this.queueName;
        if (str != null && this.virtualQueue == null) {
            this.virtualQueue = this.virtualQueueRepository.getVirtualQueue(str);
        }
        return this.virtualQueue;
    }

    public final void trackState(VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StateInfo stateInfo = virtualQueue.getStateInfo();
        if (stateInfo != null) {
            linkedHashMap.put("page.detailname", VirtualQueueAnalytics.INSTANCE.getDetailName(stateInfo.getTitle(), stateInfo.getStartTime()));
        }
        linkedHashMap.put("entity.type", AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY);
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        String queueName = virtualQueue.getQueueName();
        if (queueName == null) {
            queueName = "";
        }
        virtualQueueAnalytics.trackState(companion.getTrackState(queueName, AnalyticsConstants.TICKET), linkedHashMap);
    }
}
