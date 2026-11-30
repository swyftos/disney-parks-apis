package com.disney.wdpro.mmdp.services.models.get_passes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/get_passes/PassCredentialsResponse;", "", "passes", "", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;", "<init>", "(Ljava/util/List;)V", "getPasses", "()Ljava/util/List;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassCredentialsResponse {

    @NotNull
    private final List<PassInfo> passes;

    public PassCredentialsResponse(@NotNull List<PassInfo> list) {
        Intrinsics.checkNotNullParameter(list, "passes");
        this.passes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassCredentialsResponse copy$default(PassCredentialsResponse passCredentialsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = passCredentialsResponse.passes;
        }
        return passCredentialsResponse.copy(list);
    }

    @NotNull
    public final List<PassInfo> component1() {
        return this.passes;
    }

    @NotNull
    public final PassCredentialsResponse copy(@NotNull List<PassInfo> passes) {
        Intrinsics.checkNotNullParameter(passes, "passes");
        return new PassCredentialsResponse(passes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PassCredentialsResponse) && Intrinsics.areEqual(this.passes, ((PassCredentialsResponse) other).passes);
    }

    @NotNull
    public final List<PassInfo> getPasses() {
        return this.passes;
    }

    public int hashCode() {
        return this.passes.hashCode();
    }

    @NotNull
    public String toString() {
        return "PassCredentialsResponse(passes=" + this.passes + ")";
    }
}
