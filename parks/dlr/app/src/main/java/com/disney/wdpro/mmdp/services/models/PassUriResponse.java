package com.disney.wdpro.mmdp.services.models;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/PassUriResponse;", "", "passUri", "", "<init>", "(Ljava/lang/String;)V", "getPassUri", "()Ljava/lang/String;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassUriResponse {

    @NotNull
    private final String passUri;

    public PassUriResponse(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "passUri");
        this.passUri = str;
    }

    public static /* synthetic */ PassUriResponse copy$default(PassUriResponse passUriResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passUriResponse.passUri;
        }
        return passUriResponse.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPassUri() {
        return this.passUri;
    }

    @NotNull
    public final PassUriResponse copy(@NotNull String passUri) {
        Intrinsics.checkNotNullParameter(passUri, "passUri");
        return new PassUriResponse(passUri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PassUriResponse) && Intrinsics.areEqual(this.passUri, ((PassUriResponse) other).passUri);
    }

    @NotNull
    public final String getPassUri() {
        return this.passUri;
    }

    public int hashCode() {
        return this.passUri.hashCode();
    }

    @NotNull
    public String toString() {
        return "PassUriResponse(passUri=" + this.passUri + ")";
    }
}
