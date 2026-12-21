package com.go.disney.disneycruise.chat.data.database.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkgroupQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/database/entities/WorkgroupQueue;", "", "", "workgroupId", "", "position", "", "rejoined", "<init>", "(Ljava/lang/String;IZ)V", "Ljava/lang/String;", "getWorkgroupId", "()Ljava/lang/String;", "setWorkgroupId", "(Ljava/lang/String;)V", "I", "getPosition", "()I", "setPosition", "(I)V", "Z", "getRejoined", "()Z", "setRejoined", "(Z)V", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class WorkgroupQueue {
    private int position;
    private boolean rejoined;
    private String workgroupId;

    public WorkgroupQueue(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "workgroupId");
        this.workgroupId = str;
        this.position = i;
        this.rejoined = z;
    }

    public final String getWorkgroupId() {
        return this.workgroupId;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getRejoined() {
        return this.rejoined;
    }
}
