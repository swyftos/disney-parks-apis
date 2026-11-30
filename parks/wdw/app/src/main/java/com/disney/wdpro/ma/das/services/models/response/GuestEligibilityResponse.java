package com.disney.wdpro.ma.das.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/GuestEligibilityResponse;", _UrlKt.FRAGMENT_ENCODE_SET, "eligibility", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule;", "<init>", "(Ljava/util/List;)V", "getEligibility", "()Ljava/util/List;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestEligibilityResponse {

    @Nullable
    private final List<EligibilityRule> eligibility;

    public GuestEligibilityResponse(@Nullable List<EligibilityRule> list) {
        this.eligibility = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestEligibilityResponse copy$default(GuestEligibilityResponse guestEligibilityResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guestEligibilityResponse.eligibility;
        }
        return guestEligibilityResponse.copy(list);
    }

    @Nullable
    public final List<EligibilityRule> component1() {
        return this.eligibility;
    }

    @NotNull
    public final GuestEligibilityResponse copy(@Nullable List<EligibilityRule> eligibility) {
        return new GuestEligibilityResponse(eligibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuestEligibilityResponse) && Intrinsics.areEqual(this.eligibility, ((GuestEligibilityResponse) other).eligibility);
    }

    @Nullable
    public final List<EligibilityRule> getEligibility() {
        return this.eligibility;
    }

    public int hashCode() {
        List<EligibilityRule> list = this.eligibility;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestEligibilityResponse(eligibility=" + this.eligibility + ")";
    }
}
