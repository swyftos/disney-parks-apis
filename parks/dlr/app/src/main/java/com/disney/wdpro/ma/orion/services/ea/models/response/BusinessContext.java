package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/BusinessContext;", "", "destinationId", "", "storeId", "salesFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getStoreId", "getSalesFlow", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BusinessContext {

    @Nullable
    private final String destinationId;

    @Nullable
    private final String salesFlow;

    @Nullable
    private final String storeId;

    public BusinessContext(@Nullable String str, @Nullable String str2, @Nullable String str3) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @NotNull
    public final BusinessContext copy(@Nullable String destinationId, @Nullable String storeId, @Nullable String salesFlow) {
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

    @Nullable
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final String getSalesFlow() {
        return this.salesFlow;
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        String str = this.destinationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.storeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.salesFlow;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BusinessContext(destinationId=" + this.destinationId + ", storeId=" + this.storeId + ", salesFlow=" + this.salesFlow + ")";
    }
}
