package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/EligibilityV2;", "", "geniePlusEligibility", "", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "<init>", "(Ljava/util/Map;)V", "getGeniePlusEligibility", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibilityV2 {

    @Nullable
    private final Map<String, GeniePlusEligibility> geniePlusEligibility;

    public EligibilityV2(@Nullable Map<String, GeniePlusEligibility> map) {
        this.geniePlusEligibility = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EligibilityV2 copy$default(EligibilityV2 eligibilityV2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = eligibilityV2.geniePlusEligibility;
        }
        return eligibilityV2.copy(map);
    }

    @Nullable
    public final Map<String, GeniePlusEligibility> component1() {
        return this.geniePlusEligibility;
    }

    @NotNull
    public final EligibilityV2 copy(@Nullable Map<String, GeniePlusEligibility> geniePlusEligibility) {
        return new EligibilityV2(geniePlusEligibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EligibilityV2) && Intrinsics.areEqual(this.geniePlusEligibility, ((EligibilityV2) other).geniePlusEligibility);
    }

    @Nullable
    public final Map<String, GeniePlusEligibility> getGeniePlusEligibility() {
        return this.geniePlusEligibility;
    }

    public int hashCode() {
        Map<String, GeniePlusEligibility> map = this.geniePlusEligibility;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "EligibilityV2(geniePlusEligibility=" + this.geniePlusEligibility + ")";
    }
}
