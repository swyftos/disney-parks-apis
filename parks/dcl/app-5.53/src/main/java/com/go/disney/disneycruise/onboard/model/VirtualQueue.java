package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.alertmodel.LeaveQueueAlertMessage;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b=\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010L\u001a\u00020\u0014HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\u0098\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020\u00142\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0003J\t\u0010S\u001a\u00020\u0003HÖ\u0001J\t\u0010T\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010\u001b¨\u0006U"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "Ljava/io/Serializable;", AnalyticsConstants.EVENT_ID, "", "queueName", "", "refreshInterval", "state", "maxPartySize", "stateInfo", "Lcom/go/disney/disneycruise/onboard/model/StateInfo;", "positionDetails", "Lcom/go/disney/disneycruise/onboard/model/PositionDetails;", "moreInfo", "Lcom/go/disney/disneycruise/onboard/model/MoreInfo;", "leaveQueueAlertMessage", "Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;", "queueTicket", "Lcom/go/disney/disneycruise/onboard/model/QueueTicket;", "isRequireRefresh", "", "sortOrder", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/go/disney/disneycruise/onboard/model/StateInfo;Lcom/go/disney/disneycruise/onboard/model/PositionDetails;Lcom/go/disney/disneycruise/onboard/model/MoreInfo;Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;Lcom/go/disney/disneycruise/onboard/model/QueueTicket;ZI)V", "getId", "()I", "setId", "(I)V", "getQueueName", "()Ljava/lang/String;", "setQueueName", "(Ljava/lang/String;)V", "getRefreshInterval", "()Ljava/lang/Integer;", "setRefreshInterval", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getState", "setState", "getMaxPartySize", "setMaxPartySize", "getStateInfo", "()Lcom/go/disney/disneycruise/onboard/model/StateInfo;", "setStateInfo", "(Lcom/go/disney/disneycruise/onboard/model/StateInfo;)V", "getPositionDetails", "()Lcom/go/disney/disneycruise/onboard/model/PositionDetails;", "setPositionDetails", "(Lcom/go/disney/disneycruise/onboard/model/PositionDetails;)V", "getMoreInfo", "()Lcom/go/disney/disneycruise/onboard/model/MoreInfo;", "setMoreInfo", "(Lcom/go/disney/disneycruise/onboard/model/MoreInfo;)V", "getLeaveQueueAlertMessage", "()Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;", "setLeaveQueueAlertMessage", "(Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;)V", "getQueueTicket", "()Lcom/go/disney/disneycruise/onboard/model/QueueTicket;", "setQueueTicket", "(Lcom/go/disney/disneycruise/onboard/model/QueueTicket;)V", "()Z", "setRequireRefresh", "(Z)V", "getSortOrder", "setSortOrder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/go/disney/disneycruise/onboard/model/StateInfo;Lcom/go/disney/disneycruise/onboard/model/PositionDetails;Lcom/go/disney/disneycruise/onboard/model/MoreInfo;Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;Lcom/go/disney/disneycruise/onboard/model/QueueTicket;ZI)Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "equals", "other", "", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualQueue implements Serializable {
    private int id;
    private boolean isRequireRefresh;
    private LeaveQueueAlertMessage leaveQueueAlertMessage;
    private Integer maxPartySize;
    private MoreInfo moreInfo;
    private PositionDetails positionDetails;
    private String queueName;
    private QueueTicket queueTicket;
    private Integer refreshInterval;
    private int sortOrder;
    private String state;
    private StateInfo stateInfo;

    public static /* synthetic */ VirtualQueue copy$default(VirtualQueue virtualQueue, int i, String str, Integer num, String str2, Integer num2, StateInfo stateInfo, PositionDetails positionDetails, MoreInfo moreInfo, LeaveQueueAlertMessage leaveQueueAlertMessage, QueueTicket queueTicket, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = virtualQueue.id;
        }
        if ((i3 & 2) != 0) {
            str = virtualQueue.queueName;
        }
        if ((i3 & 4) != 0) {
            num = virtualQueue.refreshInterval;
        }
        if ((i3 & 8) != 0) {
            str2 = virtualQueue.state;
        }
        if ((i3 & 16) != 0) {
            num2 = virtualQueue.maxPartySize;
        }
        if ((i3 & 32) != 0) {
            stateInfo = virtualQueue.stateInfo;
        }
        if ((i3 & 64) != 0) {
            positionDetails = virtualQueue.positionDetails;
        }
        if ((i3 & 128) != 0) {
            moreInfo = virtualQueue.moreInfo;
        }
        if ((i3 & 256) != 0) {
            leaveQueueAlertMessage = virtualQueue.leaveQueueAlertMessage;
        }
        if ((i3 & 512) != 0) {
            queueTicket = virtualQueue.queueTicket;
        }
        if ((i3 & 1024) != 0) {
            z = virtualQueue.isRequireRefresh;
        }
        if ((i3 & 2048) != 0) {
            i2 = virtualQueue.sortOrder;
        }
        boolean z2 = z;
        int i4 = i2;
        LeaveQueueAlertMessage leaveQueueAlertMessage2 = leaveQueueAlertMessage;
        QueueTicket queueTicket2 = queueTicket;
        PositionDetails positionDetails2 = positionDetails;
        MoreInfo moreInfo2 = moreInfo;
        Integer num3 = num2;
        StateInfo stateInfo2 = stateInfo;
        return virtualQueue.copy(i, str, num, str2, num3, stateInfo2, positionDetails2, moreInfo2, leaveQueueAlertMessage2, queueTicket2, z2, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final QueueTicket getQueueTicket() {
        return this.queueTicket;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsRequireRefresh() {
        return this.isRequireRefresh;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQueueName() {
        return this.queueName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRefreshInterval() {
        return this.refreshInterval;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMaxPartySize() {
        return this.maxPartySize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StateInfo getStateInfo() {
        return this.stateInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PositionDetails getPositionDetails() {
        return this.positionDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MoreInfo getMoreInfo() {
        return this.moreInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LeaveQueueAlertMessage getLeaveQueueAlertMessage() {
        return this.leaveQueueAlertMessage;
    }

    public final VirtualQueue copy(int id, String queueName, Integer refreshInterval, String state, Integer maxPartySize, StateInfo stateInfo, PositionDetails positionDetails, MoreInfo moreInfo, LeaveQueueAlertMessage leaveQueueAlertMessage, QueueTicket queueTicket, boolean isRequireRefresh, int sortOrder) {
        return new VirtualQueue(id, queueName, refreshInterval, state, maxPartySize, stateInfo, positionDetails, moreInfo, leaveQueueAlertMessage, queueTicket, isRequireRefresh, sortOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueue)) {
            return false;
        }
        VirtualQueue virtualQueue = (VirtualQueue) other;
        return this.id == virtualQueue.id && Intrinsics.areEqual(this.queueName, virtualQueue.queueName) && Intrinsics.areEqual(this.refreshInterval, virtualQueue.refreshInterval) && Intrinsics.areEqual(this.state, virtualQueue.state) && Intrinsics.areEqual(this.maxPartySize, virtualQueue.maxPartySize) && Intrinsics.areEqual(this.stateInfo, virtualQueue.stateInfo) && Intrinsics.areEqual(this.positionDetails, virtualQueue.positionDetails) && Intrinsics.areEqual(this.moreInfo, virtualQueue.moreInfo) && Intrinsics.areEqual(this.leaveQueueAlertMessage, virtualQueue.leaveQueueAlertMessage) && Intrinsics.areEqual(this.queueTicket, virtualQueue.queueTicket) && this.isRequireRefresh == virtualQueue.isRequireRefresh && this.sortOrder == virtualQueue.sortOrder;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.queueName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.refreshInterval;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.state;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.maxPartySize;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        StateInfo stateInfo = this.stateInfo;
        int iHashCode6 = (iHashCode5 + (stateInfo == null ? 0 : stateInfo.hashCode())) * 31;
        PositionDetails positionDetails = this.positionDetails;
        int iHashCode7 = (iHashCode6 + (positionDetails == null ? 0 : positionDetails.hashCode())) * 31;
        MoreInfo moreInfo = this.moreInfo;
        int iHashCode8 = (iHashCode7 + (moreInfo == null ? 0 : moreInfo.hashCode())) * 31;
        LeaveQueueAlertMessage leaveQueueAlertMessage = this.leaveQueueAlertMessage;
        int iHashCode9 = (iHashCode8 + (leaveQueueAlertMessage == null ? 0 : leaveQueueAlertMessage.hashCode())) * 31;
        QueueTicket queueTicket = this.queueTicket;
        return ((((iHashCode9 + (queueTicket != null ? queueTicket.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRequireRefresh)) * 31) + Integer.hashCode(this.sortOrder);
    }

    public String toString() {
        return "VirtualQueue(id=" + this.id + ", queueName=" + this.queueName + ", refreshInterval=" + this.refreshInterval + ", state=" + this.state + ", maxPartySize=" + this.maxPartySize + ", stateInfo=" + this.stateInfo + ", positionDetails=" + this.positionDetails + ", moreInfo=" + this.moreInfo + ", leaveQueueAlertMessage=" + this.leaveQueueAlertMessage + ", queueTicket=" + this.queueTicket + ", isRequireRefresh=" + this.isRequireRefresh + ", sortOrder=" + this.sortOrder + ")";
    }

    public VirtualQueue(int i, String str, Integer num, String str2, Integer num2, StateInfo stateInfo, PositionDetails positionDetails, MoreInfo moreInfo, LeaveQueueAlertMessage leaveQueueAlertMessage, QueueTicket queueTicket, boolean z, int i2) {
        this.id = i;
        this.queueName = str;
        this.refreshInterval = num;
        this.state = str2;
        this.maxPartySize = num2;
        this.stateInfo = stateInfo;
        this.positionDetails = positionDetails;
        this.moreInfo = moreInfo;
        this.leaveQueueAlertMessage = leaveQueueAlertMessage;
        this.queueTicket = queueTicket;
        this.isRequireRefresh = z;
        this.sortOrder = i2;
    }

    public /* synthetic */ VirtualQueue(int i, String str, Integer num, String str2, Integer num2, StateInfo stateInfo, PositionDetails positionDetails, MoreInfo moreInfo, LeaveQueueAlertMessage leaveQueueAlertMessage, QueueTicket queueTicket, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? null : stateInfo, (i3 & 64) != 0 ? null : positionDetails, (i3 & 128) != 0 ? null : moreInfo, (i3 & 256) != 0 ? null : leaveQueueAlertMessage, (i3 & 512) != 0 ? null : queueTicket, (i3 & 1024) != 0 ? false : z, (i3 & 2048) != 0 ? 0 : i2);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getQueueName() {
        return this.queueName;
    }

    public final void setQueueName(String str) {
        this.queueName = str;
    }

    public final Integer getRefreshInterval() {
        return this.refreshInterval;
    }

    public final void setRefreshInterval(Integer num) {
        this.refreshInterval = num;
    }

    public final String getState() {
        return this.state;
    }

    public final void setState(String str) {
        this.state = str;
    }

    public final Integer getMaxPartySize() {
        return this.maxPartySize;
    }

    public final void setMaxPartySize(Integer num) {
        this.maxPartySize = num;
    }

    public final StateInfo getStateInfo() {
        return this.stateInfo;
    }

    public final void setStateInfo(StateInfo stateInfo) {
        this.stateInfo = stateInfo;
    }

    public final PositionDetails getPositionDetails() {
        return this.positionDetails;
    }

    public final void setPositionDetails(PositionDetails positionDetails) {
        this.positionDetails = positionDetails;
    }

    public final MoreInfo getMoreInfo() {
        return this.moreInfo;
    }

    public final void setMoreInfo(MoreInfo moreInfo) {
        this.moreInfo = moreInfo;
    }

    public final LeaveQueueAlertMessage getLeaveQueueAlertMessage() {
        return this.leaveQueueAlertMessage;
    }

    public final void setLeaveQueueAlertMessage(LeaveQueueAlertMessage leaveQueueAlertMessage) {
        this.leaveQueueAlertMessage = leaveQueueAlertMessage;
    }

    public final QueueTicket getQueueTicket() {
        return this.queueTicket;
    }

    public final void setQueueTicket(QueueTicket queueTicket) {
        this.queueTicket = queueTicket;
    }

    public final boolean isRequireRefresh() {
        return this.isRequireRefresh;
    }

    public final void setRequireRefresh(boolean z) {
        this.isRequireRefresh = z;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final void setSortOrder(int i) {
        this.sortOrder = i;
    }
}
