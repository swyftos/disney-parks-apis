package Y8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Y8.J, reason: from toString */
/* JADX INFO: compiled from: UpdateBottomSheetEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"LY8/J;", "", "Lta/h;", "tab", "", "state", "<init>", "(Lta/h;J)V", "a", "()Lta/h;", "b", "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lta/h;", "getTab", "J", "getState", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class UpdateBottomSheetEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final p058ta.h tab;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long state;

    public UpdateBottomSheetEvent(p058ta.h tab, long j) {
        C1346t.f(tab, "tab");
        this.tab = tab;
        this.state = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p058ta.h getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateBottomSheetEvent)) {
            return false;
        }
        UpdateBottomSheetEvent updateBottomSheetEvent = (UpdateBottomSheetEvent) other;
        return this.tab == updateBottomSheetEvent.tab && this.state == updateBottomSheetEvent.state;
    }

    public int hashCode() {
        return (this.tab.hashCode() * 31) + Long.hashCode(this.state);
    }

    public String toString() {
        return "UpdateBottomSheetEvent(tab=" + this.tab + ", state=" + this.state + ")";
    }
}
