package t50;

import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.qr_core.scan.data.Profile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: t50.c, reason: from toString */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lt50/c;", "", "Lt50/b;", "linkAccount", "Lcom/disney/wdpro/qr_core/scan/data/Profile;", ProfileBaseFragment.PROFILE_ARG, "<init>", "(Lt50/b;Lcom/disney/wdpro/qr_core/scan/data/Profile;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lt50/b;", "a", "()Lt50/b;", "Lcom/disney/wdpro/qr_core/scan/data/Profile;", "getProfile", "()Lcom/disney/wdpro/qr_core/scan/data/Profile;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LinkAccountByQRCodeRequest {

    @NotNull
    private final LinkAccount linkAccount;

    @Nullable
    private final Profile profile;

    public LinkAccountByQRCodeRequest(@NotNull LinkAccount linkAccount, @Nullable Profile profile) {
        Intrinsics.checkNotNullParameter(linkAccount, "linkAccount");
        this.linkAccount = linkAccount;
        this.profile = profile;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final LinkAccount getLinkAccount() {
        return this.linkAccount;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkAccountByQRCodeRequest)) {
            return false;
        }
        LinkAccountByQRCodeRequest linkAccountByQRCodeRequest = (LinkAccountByQRCodeRequest) other;
        return Intrinsics.areEqual(this.linkAccount, linkAccountByQRCodeRequest.linkAccount) && Intrinsics.areEqual(this.profile, linkAccountByQRCodeRequest.profile);
    }

    public int hashCode() {
        int iHashCode = this.linkAccount.hashCode() * 31;
        Profile profile = this.profile;
        return iHashCode + (profile == null ? 0 : profile.hashCode());
    }

    @NotNull
    public String toString() {
        return "LinkAccountByQRCodeRequest(linkAccount=" + this.linkAccount + ", profile=" + this.profile + ")";
    }

    public /* synthetic */ LinkAccountByQRCodeRequest(LinkAccount linkAccount, Profile profile, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkAccount, (i & 2) != 0 ? null : profile);
    }
}
