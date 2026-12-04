package K9;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: K9.I, reason: from toString */
/* JADX INFO: compiled from: SmartKeyFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LK9/I;", "", "", "message", "", "isRetry", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "b", "Z", "()Z", "d", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class UnLockError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private String message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean isRetry;

    /* JADX WARN: Multi-variable type inference failed */
    public UnLockError() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    public final void c(String str) {
        C1346t.f(str, "<set-?>");
        this.message = str;
    }

    public final void d(boolean z) {
        this.isRetry = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnLockError)) {
            return false;
        }
        UnLockError unLockError = (UnLockError) other;
        return C1346t.a(this.message, unLockError.message) && this.isRetry == unLockError.isRetry;
    }

    public int hashCode() {
        return (this.message.hashCode() * 31) + Boolean.hashCode(this.isRetry);
    }

    public String toString() {
        return "UnLockError(message=" + this.message + ", isRetry=" + this.isRetry + ")";
    }

    public UnLockError(String message, boolean z) {
        C1346t.f(message, "message");
        this.message = message;
        this.isRetry = z;
    }

    public /* synthetic */ UnLockError(String str, boolean z, int i, C1338k c1338k) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z);
    }
}
