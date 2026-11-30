package com.disney.wdpro.mmdp.services.models.get_passes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.services.models.Identifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/get_passes/GetPassesBody;", "", "identifiers", "", "Lcom/disney/wdpro/mmdp/services/models/Identifier;", "platform", "Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;)V", "getIdentifiers", "()Ljava/util/List;", "getPlatform", "()Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPassesBody {

    @NotNull
    private final List<Identifier> identifiers;

    @NotNull
    private final MmdpPlatform platform;

    public GetPassesBody(@NotNull List<Identifier> list, @NotNull MmdpPlatform mmdpPlatform) {
        Intrinsics.checkNotNullParameter(list, "identifiers");
        Intrinsics.checkNotNullParameter(mmdpPlatform, "platform");
        this.identifiers = list;
        this.platform = mmdpPlatform;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPassesBody copy$default(GetPassesBody getPassesBody, List list, MmdpPlatform mmdpPlatform, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getPassesBody.identifiers;
        }
        if ((i & 2) != 0) {
            mmdpPlatform = getPassesBody.platform;
        }
        return getPassesBody.copy(list, mmdpPlatform);
    }

    @NotNull
    public final List<Identifier> component1() {
        return this.identifiers;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpPlatform getPlatform() {
        return this.platform;
    }

    @NotNull
    public final GetPassesBody copy(@NotNull List<Identifier> identifiers, @NotNull MmdpPlatform platform) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new GetPassesBody(identifiers, platform);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPassesBody)) {
            return false;
        }
        GetPassesBody getPassesBody = (GetPassesBody) other;
        return Intrinsics.areEqual(this.identifiers, getPassesBody.identifiers) && this.platform == getPassesBody.platform;
    }

    @NotNull
    public final List<Identifier> getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    public final MmdpPlatform getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        return (this.identifiers.hashCode() * 31) + this.platform.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPassesBody(identifiers=" + this.identifiers + ", platform=" + this.platform + ")";
    }
}
