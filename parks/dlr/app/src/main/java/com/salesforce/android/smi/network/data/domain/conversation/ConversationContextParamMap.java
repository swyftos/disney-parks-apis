package com.salesforce.android.smi.network.data.domain.conversation;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/ConversationContextParamMap;", "", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "sessionStatus", "getSessionStatus", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConversationContextParamMap {
    @Nullable
    String getSessionId();

    @Nullable
    String getSessionStatus();
}
