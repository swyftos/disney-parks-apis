package G7;

import O7.UserProfile;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.O, reason: from toString */
/* JADX INFO: compiled from: UserResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"LG7/O;", "", "LO7/L0;", "userProfile", "<init>", "(LO7/L0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/L0;", "()LO7/L0;", "setUserProfile", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserResponseV3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("userProfile")
    private UserProfile userProfile;

    /* JADX WARN: Illegal instructions before constructor call */
    public UserResponseV3() {
        UserProfile userProfile = null;
        this(userProfile, 1, userProfile);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final UserProfile getUserProfile() {
        return this.userProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserResponseV3) && kotlin.jvm.internal.t.a(this.userProfile, ((UserResponseV3) other).userProfile);
    }

    public int hashCode() {
        UserProfile userProfile = this.userProfile;
        if (userProfile == null) {
            return 0;
        }
        return userProfile.hashCode();
    }

    public String toString() {
        return "UserResponseV3(userProfile=" + this.userProfile + ")";
    }

    public UserResponseV3(UserProfile userProfile) {
        this.userProfile = userProfile;
    }

    public /* synthetic */ UserResponseV3(UserProfile userProfile, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : userProfile);
    }
}
