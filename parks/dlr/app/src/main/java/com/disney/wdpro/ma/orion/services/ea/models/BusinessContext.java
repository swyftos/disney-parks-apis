package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/BusinessContext;", "", "destinationId", "", "storeId", "salesFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getStoreId", "getSalesFlow", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BusinessContext {

    @NotNull
    private final String destinationId;

    @NotNull
    private final String salesFlow;

    @NotNull
    private final String storeId;

    public BusinessContext(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "destinationId");
        Intrinsics.checkNotNullParameter(str2, "storeId");
        Intrinsics.checkNotNullParameter(str3, "salesFlow");
        this.destinationId = str;
        this.storeId = str2;
        this.salesFlow = str3;
    }

    public static /* synthetic */ BusinessContext copy$default(BusinessContext businessContext, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = businessContext.destinationId;
        }
        if ((i & 2) != 0) {
            str2 = businessContext.storeId;
        }
        if ((i & 4) != 0) {
            str3 = businessContext.salesFlow;
        }
        return businessContext.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @NotNull
    public final BusinessContext copy(@NotNull String destinationId, @NotNull String storeId, @NotNull String salesFlow) {
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(salesFlow, "salesFlow");
        return new BusinessContext(destinationId, storeId, salesFlow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessContext)) {
            return false;
        }
        BusinessContext businessContext = (BusinessContext) other;
        return Intrinsics.areEqual(this.destinationId, businessContext.destinationId) && Intrinsics.areEqual(this.storeId, businessContext.storeId) && Intrinsics.areEqual(this.salesFlow, businessContext.salesFlow);
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        return (((this.destinationId.hashCode() * 31) + this.storeId.hashCode()) * 31) + this.salesFlow.hashCode();
    }

    @NotNull
    public String toString() {
        return "BusinessContext(destinationId=" + this.destinationId + ", storeId=" + this.storeId + ", salesFlow=" + this.salesFlow + ")";
    }
}
