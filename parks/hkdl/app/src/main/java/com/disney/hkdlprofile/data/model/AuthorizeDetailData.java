package com.disney.hkdlprofile.data.model;

import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlprofile/data/model/AuthorizeDetailData;", "", "identityProfile", "Lcom/disney/hkdlprofile/data/model/IdentityProfile;", "<init>", "(Lcom/disney/hkdlprofile/data/model/IdentityProfile;)V", "getIdentityProfile", "()Lcom/disney/hkdlprofile/data/model/IdentityProfile;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AuthorizeDetailData {

    @SerializedName(ProfileUseCase.JWT_PAYLOAD_KEY_IDP)
    private final IdentityProfile identityProfile;

    public AuthorizeDetailData(IdentityProfile identityProfile) {
        Intrinsics.checkNotNullParameter(identityProfile, "identityProfile");
        this.identityProfile = identityProfile;
    }

    public static /* synthetic */ AuthorizeDetailData copy$default(AuthorizeDetailData authorizeDetailData, IdentityProfile identityProfile, int i, Object obj) {
        if ((i & 1) != 0) {
            identityProfile = authorizeDetailData.identityProfile;
        }
        return authorizeDetailData.copy(identityProfile);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentityProfile getIdentityProfile() {
        return this.identityProfile;
    }

    public final AuthorizeDetailData copy(IdentityProfile identityProfile) {
        Intrinsics.checkNotNullParameter(identityProfile, "identityProfile");
        return new AuthorizeDetailData(identityProfile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuthorizeDetailData) && Intrinsics.areEqual(this.identityProfile, ((AuthorizeDetailData) other).identityProfile);
    }

    public final IdentityProfile getIdentityProfile() {
        return this.identityProfile;
    }

    public int hashCode() {
        return this.identityProfile.hashCode();
    }

    public String toString() {
        return "AuthorizeDetailData(identityProfile=" + this.identityProfile + ")";
    }
}
