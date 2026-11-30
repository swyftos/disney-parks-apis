package h50;

import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: h50.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lh50/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "a", "()Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "Lh50/f;", "vaultError", "Lh50/f;", "getVaultError", "()Lh50/f;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetProfileByQRCodeResponse {

    @NotNull
    private final QRCodeProfile profile;

    @Nullable
    private final VaultError vaultError;

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final QRCodeProfile getProfile() {
        return this.profile;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProfileByQRCodeResponse)) {
            return false;
        }
        GetProfileByQRCodeResponse getProfileByQRCodeResponse = (GetProfileByQRCodeResponse) other;
        return Intrinsics.areEqual(this.profile, getProfileByQRCodeResponse.profile) && Intrinsics.areEqual(this.vaultError, getProfileByQRCodeResponse.vaultError);
    }

    public int hashCode() {
        int iHashCode = this.profile.hashCode() * 31;
        VaultError vaultError = this.vaultError;
        return iHashCode + (vaultError == null ? 0 : vaultError.hashCode());
    }

    @NotNull
    public String toString() {
        return "GetProfileByQRCodeResponse(profile=" + this.profile + ", vaultError=" + this.vaultError + ")";
    }
}
