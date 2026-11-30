package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "", "useProgressIndicators", "", "useHumanAgentAvatar", "<init>", "(ZZ)V", "getUseProgressIndicators", "()Z", "getUseHumanAgentAvatar", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AgentConfiguration {
    private final boolean useHumanAgentAvatar;
    private final boolean useProgressIndicators;

    /* JADX WARN: Illegal instructions before constructor call */
    public AgentConfiguration() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ AgentConfiguration copy$default(AgentConfiguration agentConfiguration, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = agentConfiguration.useProgressIndicators;
        }
        if ((i & 2) != 0) {
            z2 = agentConfiguration.useHumanAgentAvatar;
        }
        return agentConfiguration.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUseProgressIndicators() {
        return this.useProgressIndicators;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUseHumanAgentAvatar() {
        return this.useHumanAgentAvatar;
    }

    @NotNull
    public final AgentConfiguration copy(boolean useProgressIndicators, boolean useHumanAgentAvatar) {
        return new AgentConfiguration(useProgressIndicators, useHumanAgentAvatar);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentConfiguration)) {
            return false;
        }
        AgentConfiguration agentConfiguration = (AgentConfiguration) other;
        return this.useProgressIndicators == agentConfiguration.useProgressIndicators && this.useHumanAgentAvatar == agentConfiguration.useHumanAgentAvatar;
    }

    public final boolean getUseHumanAgentAvatar() {
        return this.useHumanAgentAvatar;
    }

    public final boolean getUseProgressIndicators() {
        return this.useProgressIndicators;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.useProgressIndicators) * 31) + Boolean.hashCode(this.useHumanAgentAvatar);
    }

    @NotNull
    public String toString() {
        return "AgentConfiguration(useProgressIndicators=" + this.useProgressIndicators + ", useHumanAgentAvatar=" + this.useHumanAgentAvatar + ")";
    }

    public AgentConfiguration(boolean z, boolean z2) {
        this.useProgressIndicators = z;
        this.useHumanAgentAvatar = z2;
    }

    public /* synthetic */ AgentConfiguration(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
    }
}
