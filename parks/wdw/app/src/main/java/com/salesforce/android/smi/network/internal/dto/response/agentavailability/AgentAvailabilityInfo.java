package com.salesforce.android.smi.network.internal.dto.response.agentavailability;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/agentavailability/AgentAvailabilityInfo;", "", "agentAvailable", "", "<init>", "(Ljava/lang/Boolean;)V", "getAgentAvailable", "()Z", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AgentAvailabilityInfo {
    private final boolean agentAvailable;

    public AgentAvailabilityInfo(@Nullable Boolean bool) {
        this.agentAvailable = bool != null ? bool.booleanValue() : false;
    }

    public final boolean getAgentAvailable() {
        return this.agentAvailable;
    }
}
