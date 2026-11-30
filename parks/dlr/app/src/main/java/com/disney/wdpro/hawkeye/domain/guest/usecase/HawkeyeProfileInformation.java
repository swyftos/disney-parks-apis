package com.disney.wdpro.hawkeye.domain.guest.usecase;

import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.usecase.l, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;", StringUtils.EMPTY, StringUtils.EMPTY, "swid", "Lcom/disney/wdpro/service/model/Profile;", "userProfile", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/Profile;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/service/model/Profile;", "b", "()Lcom/disney/wdpro/service/model/Profile;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeProfileInformation {

    @NotNull
    private final String swid;

    @NotNull
    private final Profile userProfile;

    public HawkeyeProfileInformation(@NotNull String str, @NotNull Profile profile) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(profile, "userProfile");
        this.swid = str;
        this.userProfile = profile;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Profile getUserProfile() {
        return this.userProfile;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeProfileInformation)) {
            return false;
        }
        HawkeyeProfileInformation hawkeyeProfileInformation = (HawkeyeProfileInformation) other;
        return Intrinsics.areEqual(this.swid, hawkeyeProfileInformation.swid) && Intrinsics.areEqual(this.userProfile, hawkeyeProfileInformation.userProfile);
    }

    public int hashCode() {
        return (this.swid.hashCode() * 31) + this.userProfile.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeProfileInformation(swid=" + this.swid + ", userProfile=" + this.userProfile + ")";
    }
}
