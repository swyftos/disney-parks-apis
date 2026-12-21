package com.go.disney.disneycruise.onboard.feature.virtualqueue.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueErrorModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/model/VirtualQueueErrorModel;", "", "queueName", "", "messageId", "", "withRetry", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "hideErrorBanner", "<init>", "(Ljava/lang/String;IZIZ)V", "getQueueName", "()Ljava/lang/String;", "getMessageId", "()I", "getWithRetry", "()Z", "getErrorCode", "getHideErrorBanner", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualQueueErrorModel {
    private final int errorCode;
    private final boolean hideErrorBanner;
    private final int messageId;
    private final String queueName;
    private final boolean withRetry;

    public VirtualQueueErrorModel() {
        this(null, 0, false, 0, false, 31, null);
    }

    public static /* synthetic */ VirtualQueueErrorModel copy$default(VirtualQueueErrorModel virtualQueueErrorModel, String str, int i, boolean z, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = virtualQueueErrorModel.queueName;
        }
        if ((i3 & 2) != 0) {
            i = virtualQueueErrorModel.messageId;
        }
        if ((i3 & 4) != 0) {
            z = virtualQueueErrorModel.withRetry;
        }
        if ((i3 & 8) != 0) {
            i2 = virtualQueueErrorModel.errorCode;
        }
        if ((i3 & 16) != 0) {
            z2 = virtualQueueErrorModel.hideErrorBanner;
        }
        boolean z3 = z2;
        boolean z4 = z;
        return virtualQueueErrorModel.copy(str, i, z4, i2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueName() {
        return this.queueName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWithRetry() {
        return this.withRetry;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHideErrorBanner() {
        return this.hideErrorBanner;
    }

    public final VirtualQueueErrorModel copy(String queueName, int messageId, boolean withRetry, int errorCode, boolean hideErrorBanner) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        return new VirtualQueueErrorModel(queueName, messageId, withRetry, errorCode, hideErrorBanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueErrorModel)) {
            return false;
        }
        VirtualQueueErrorModel virtualQueueErrorModel = (VirtualQueueErrorModel) other;
        return Intrinsics.areEqual(this.queueName, virtualQueueErrorModel.queueName) && this.messageId == virtualQueueErrorModel.messageId && this.withRetry == virtualQueueErrorModel.withRetry && this.errorCode == virtualQueueErrorModel.errorCode && this.hideErrorBanner == virtualQueueErrorModel.hideErrorBanner;
    }

    public int hashCode() {
        return (((((((this.queueName.hashCode() * 31) + Integer.hashCode(this.messageId)) * 31) + Boolean.hashCode(this.withRetry)) * 31) + Integer.hashCode(this.errorCode)) * 31) + Boolean.hashCode(this.hideErrorBanner);
    }

    public String toString() {
        return "VirtualQueueErrorModel(queueName=" + this.queueName + ", messageId=" + this.messageId + ", withRetry=" + this.withRetry + ", errorCode=" + this.errorCode + ", hideErrorBanner=" + this.hideErrorBanner + ")";
    }

    public VirtualQueueErrorModel(String str, int i, boolean z, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "queueName");
        this.queueName = str;
        this.messageId = i;
        this.withRetry = z;
        this.errorCode = i2;
        this.hideErrorBanner = z2;
    }

    public /* synthetic */ VirtualQueueErrorModel(String str, int i, boolean z, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z2);
    }

    public final String getQueueName() {
        return this.queueName;
    }

    public final int getMessageId() {
        return this.messageId;
    }

    public final boolean getWithRetry() {
        return this.withRetry;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final boolean getHideErrorBanner() {
        return this.hideErrorBanner;
    }
}
