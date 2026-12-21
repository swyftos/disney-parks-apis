package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclHybridWebConfigEnvironments.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/hybrid/plugin/DclHybridWebConfigEnvironments;", "", "hybridWebConfigProd", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "hybridWebConfigStage", "hybridWebConfigLatest", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "getHybridWebConfigProd", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfigStage", "getHybridWebConfigLatest", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DclHybridWebConfigEnvironments {
    public static final int $stable = 8;

    @SerializedName("latest")
    private final HybridWebConfig hybridWebConfigLatest;

    @SerializedName("prod")
    private final HybridWebConfig hybridWebConfigProd;

    @SerializedName("stage")
    private final HybridWebConfig hybridWebConfigStage;

    public DclHybridWebConfigEnvironments() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DclHybridWebConfigEnvironments copy$default(DclHybridWebConfigEnvironments dclHybridWebConfigEnvironments, HybridWebConfig hybridWebConfig, HybridWebConfig hybridWebConfig2, HybridWebConfig hybridWebConfig3, int i, Object obj) {
        if ((i & 1) != 0) {
            hybridWebConfig = dclHybridWebConfigEnvironments.hybridWebConfigProd;
        }
        if ((i & 2) != 0) {
            hybridWebConfig2 = dclHybridWebConfigEnvironments.hybridWebConfigStage;
        }
        if ((i & 4) != 0) {
            hybridWebConfig3 = dclHybridWebConfigEnvironments.hybridWebConfigLatest;
        }
        return dclHybridWebConfigEnvironments.copy(hybridWebConfig, hybridWebConfig2, hybridWebConfig3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HybridWebConfig getHybridWebConfigProd() {
        return this.hybridWebConfigProd;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HybridWebConfig getHybridWebConfigStage() {
        return this.hybridWebConfigStage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HybridWebConfig getHybridWebConfigLatest() {
        return this.hybridWebConfigLatest;
    }

    public final DclHybridWebConfigEnvironments copy(HybridWebConfig hybridWebConfigProd, HybridWebConfig hybridWebConfigStage, HybridWebConfig hybridWebConfigLatest) {
        return new DclHybridWebConfigEnvironments(hybridWebConfigProd, hybridWebConfigStage, hybridWebConfigLatest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DclHybridWebConfigEnvironments)) {
            return false;
        }
        DclHybridWebConfigEnvironments dclHybridWebConfigEnvironments = (DclHybridWebConfigEnvironments) other;
        return Intrinsics.areEqual(this.hybridWebConfigProd, dclHybridWebConfigEnvironments.hybridWebConfigProd) && Intrinsics.areEqual(this.hybridWebConfigStage, dclHybridWebConfigEnvironments.hybridWebConfigStage) && Intrinsics.areEqual(this.hybridWebConfigLatest, dclHybridWebConfigEnvironments.hybridWebConfigLatest);
    }

    public int hashCode() {
        HybridWebConfig hybridWebConfig = this.hybridWebConfigProd;
        int iHashCode = (hybridWebConfig == null ? 0 : hybridWebConfig.hashCode()) * 31;
        HybridWebConfig hybridWebConfig2 = this.hybridWebConfigStage;
        int iHashCode2 = (iHashCode + (hybridWebConfig2 == null ? 0 : hybridWebConfig2.hashCode())) * 31;
        HybridWebConfig hybridWebConfig3 = this.hybridWebConfigLatest;
        return iHashCode2 + (hybridWebConfig3 != null ? hybridWebConfig3.hashCode() : 0);
    }

    public String toString() {
        return "DclHybridWebConfigEnvironments(hybridWebConfigProd=" + this.hybridWebConfigProd + ", hybridWebConfigStage=" + this.hybridWebConfigStage + ", hybridWebConfigLatest=" + this.hybridWebConfigLatest + ")";
    }

    public DclHybridWebConfigEnvironments(HybridWebConfig hybridWebConfig, HybridWebConfig hybridWebConfig2, HybridWebConfig hybridWebConfig3) {
        this.hybridWebConfigProd = hybridWebConfig;
        this.hybridWebConfigStage = hybridWebConfig2;
        this.hybridWebConfigLatest = hybridWebConfig3;
    }

    public /* synthetic */ DclHybridWebConfigEnvironments(HybridWebConfig hybridWebConfig, HybridWebConfig hybridWebConfig2, HybridWebConfig hybridWebConfig3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hybridWebConfig, (i & 2) != 0 ? null : hybridWebConfig2, (i & 4) != 0 ? null : hybridWebConfig3);
    }

    public final HybridWebConfig getHybridWebConfigProd() {
        return this.hybridWebConfigProd;
    }

    public final HybridWebConfig getHybridWebConfigStage() {
        return this.hybridWebConfigStage;
    }

    public final HybridWebConfig getHybridWebConfigLatest() {
        return this.hybridWebConfigLatest;
    }
}
