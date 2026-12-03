package D8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.Q, reason: from toString */
/* JADX INFO: compiled from: WinningEntryRequestDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"LD8/Q;", "", "LR7/h;", "winningEntryRequest", "<init>", "(LR7/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LR7/h;", "()LR7/h;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class WinningEntryRequestDetail {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private R7.h winningEntryRequest;

    /* JADX WARN: Illegal instructions before constructor call */
    public WinningEntryRequestDetail() {
        R7.h hVar = null;
        this(hVar, 1, hVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final R7.h getWinningEntryRequest() {
        return this.winningEntryRequest;
    }

    public final void b(R7.h hVar) {
        this.winningEntryRequest = hVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WinningEntryRequestDetail) && C1346t.a(this.winningEntryRequest, ((WinningEntryRequestDetail) other).winningEntryRequest);
    }

    public int hashCode() {
        R7.h hVar = this.winningEntryRequest;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public String toString() {
        return "WinningEntryRequestDetail(winningEntryRequest=" + this.winningEntryRequest + ")";
    }

    public WinningEntryRequestDetail(R7.h hVar) {
        this.winningEntryRequest = hVar;
    }

    public /* synthetic */ WinningEntryRequestDetail(R7.h hVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : hVar);
    }
}
