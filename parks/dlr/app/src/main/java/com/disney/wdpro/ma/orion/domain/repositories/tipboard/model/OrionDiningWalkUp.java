package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;", "", "available", "", "preExistingPlan", "waitTime", "", "<init>", "(ZZLjava/lang/String;)V", "getAvailable", "()Z", "getPreExistingPlan", "getWaitTime", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningWalkUp {
    private final boolean available;
    private final boolean preExistingPlan;

    @Nullable
    private final String waitTime;

    public OrionDiningWalkUp(boolean z, boolean z2, @Nullable String str) {
        this.available = z;
        this.preExistingPlan = z2;
        this.waitTime = str;
    }

    public static /* synthetic */ OrionDiningWalkUp copy$default(OrionDiningWalkUp orionDiningWalkUp, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionDiningWalkUp.available;
        }
        if ((i & 2) != 0) {
            z2 = orionDiningWalkUp.preExistingPlan;
        }
        if ((i & 4) != 0) {
            str = orionDiningWalkUp.waitTime;
        }
        return orionDiningWalkUp.copy(z, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @NotNull
    public final OrionDiningWalkUp copy(boolean available, boolean preExistingPlan, @Nullable String waitTime) {
        return new OrionDiningWalkUp(available, preExistingPlan, waitTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningWalkUp)) {
            return false;
        }
        OrionDiningWalkUp orionDiningWalkUp = (OrionDiningWalkUp) other;
        return this.available == orionDiningWalkUp.available && this.preExistingPlan == orionDiningWalkUp.preExistingPlan && Intrinsics.areEqual(this.waitTime, orionDiningWalkUp.waitTime);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.preExistingPlan)) * 31;
        String str = this.waitTime;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionDiningWalkUp(available=" + this.available + ", preExistingPlan=" + this.preExistingPlan + ", waitTime=" + this.waitTime + ")";
    }
}
