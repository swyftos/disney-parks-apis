package p066w8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: w8.t, reason: from toString */
/* JADX INFO: compiled from: RequestStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lw8/t;", "", "Lw8/s;", "progress", "Lw8/u;", "displayType", "<init>", "(Lw8/s;Lw8/u;)V", "a", "()Lw8/s;", "b", "()Lw8/u;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lw8/s;", "d", "setProgress", "(Lw8/s;)V", "Lw8/u;", "c", "setDisplayType", "(Lw8/u;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class RequestStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private s progress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private u displayType;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestStatus() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final s getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final u getDisplayType() {
        return this.displayType;
    }

    public final u c() {
        return this.displayType;
    }

    public final s d() {
        return this.progress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestStatus)) {
            return false;
        }
        RequestStatus requestStatus = (RequestStatus) other;
        return this.progress == requestStatus.progress && this.displayType == requestStatus.displayType;
    }

    public int hashCode() {
        return (this.progress.hashCode() * 31) + this.displayType.hashCode();
    }

    public String toString() {
        return "RequestStatus(progress=" + this.progress + ", displayType=" + this.displayType + ")";
    }

    public RequestStatus(s progress, u displayType) {
        C1346t.f(progress, "progress");
        C1346t.f(displayType, "displayType");
        this.progress = progress;
        this.displayType = displayType;
    }

    public /* synthetic */ RequestStatus(s sVar, u uVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? s.STILL : sVar, (i & 2) != 0 ? u.NONE : uVar);
    }
}
