package com.salesforce.android.smi.network.data.domain.conversation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversationContextParamMap;", "Lcom/salesforce/android/smi/network/data/domain/conversation/ConversationContextParamMap;", "sessionId", "", "sessionStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getSessionStatus", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CoreConversationContextParamMap implements ConversationContextParamMap {
    private final String sessionId;
    private final String sessionStatus;

    public CoreConversationContextParamMap(String str, String str2) {
        this.sessionId = str;
        this.sessionStatus = str2;
    }

    public static /* synthetic */ CoreConversationContextParamMap copy$default(CoreConversationContextParamMap coreConversationContextParamMap, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = coreConversationContextParamMap.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = coreConversationContextParamMap.sessionStatus;
        }
        return coreConversationContextParamMap.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionStatus() {
        return this.sessionStatus;
    }

    public final CoreConversationContextParamMap copy(String sessionId, String sessionStatus) {
        return new CoreConversationContextParamMap(sessionId, sessionStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreConversationContextParamMap)) {
            return false;
        }
        CoreConversationContextParamMap coreConversationContextParamMap = (CoreConversationContextParamMap) other;
        return Intrinsics.areEqual(this.sessionId, coreConversationContextParamMap.sessionId) && Intrinsics.areEqual(this.sessionStatus, coreConversationContextParamMap.sessionStatus);
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.ConversationContextParamMap
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversation.ConversationContextParamMap
    public String getSessionStatus() {
        return this.sessionStatus;
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sessionStatus;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CoreConversationContextParamMap(sessionId=" + this.sessionId + ", sessionStatus=" + this.sessionStatus + ")";
    }
}
