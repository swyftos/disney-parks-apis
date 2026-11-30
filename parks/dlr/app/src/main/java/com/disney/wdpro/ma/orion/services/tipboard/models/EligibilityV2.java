package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/EligibilityV2;", "", "geniePlusEligibility", "", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/GeniePlusEligibility;", "<init>", "(Ljava/util/Map;)V", "getGeniePlusEligibility", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibilityV2 {

    @NotNull
    private final Map<String, GeniePlusEligibility> geniePlusEligibility;

    public EligibilityV2(@NotNull Map<String, GeniePlusEligibility> map) {
        Intrinsics.checkNotNullParameter(map, "geniePlusEligibility");
        this.geniePlusEligibility = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EligibilityV2 copy$default(EligibilityV2 eligibilityV2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = eligibilityV2.geniePlusEligibility;
        }
        return eligibilityV2.copy(map);
    }

    @NotNull
    public final Map<String, GeniePlusEligibility> component1() {
        return this.geniePlusEligibility;
    }

    @NotNull
    public final EligibilityV2 copy(@NotNull Map<String, GeniePlusEligibility> geniePlusEligibility) {
        Intrinsics.checkNotNullParameter(geniePlusEligibility, "geniePlusEligibility");
        return new EligibilityV2(geniePlusEligibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EligibilityV2) && Intrinsics.areEqual(this.geniePlusEligibility, ((EligibilityV2) other).geniePlusEligibility);
    }

    @NotNull
    public final Map<String, GeniePlusEligibility> getGeniePlusEligibility() {
        return this.geniePlusEligibility;
    }

    public int hashCode() {
        return this.geniePlusEligibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "EligibilityV2(geniePlusEligibility=" + this.geniePlusEligibility + ")";
    }
}
