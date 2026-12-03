package Y8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Y8.r, reason: from toString */
/* JADX INFO: compiled from: LoadingDialogEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"LY8/r;", "", "Lw8/s;", "progress", "Lw8/u;", "displayType", "", "tag", "<init>", "(Lw8/s;Lw8/u;Ljava/lang/String;)V", "a", "()Lw8/s;", "b", "()Lw8/u;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lw8/s;", "getProgress", "setProgress", "(Lw8/s;)V", "Lw8/u;", "getDisplayType", "setDisplayType", "(Lw8/u;)V", "c", "Ljava/lang/String;", "getTag", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class LoadingDialogEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private p066w8.s progress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private p066w8.u displayType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String tag;

    public LoadingDialogEvent(p066w8.s progress, p066w8.u displayType, String tag) {
        C1346t.f(progress, "progress");
        C1346t.f(displayType, "displayType");
        C1346t.f(tag, "tag");
        this.progress = progress;
        this.displayType = displayType;
        this.tag = tag;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p066w8.s getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final p066w8.u getDisplayType() {
        return this.displayType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingDialogEvent)) {
            return false;
        }
        LoadingDialogEvent loadingDialogEvent = (LoadingDialogEvent) other;
        return this.progress == loadingDialogEvent.progress && this.displayType == loadingDialogEvent.displayType && C1346t.a(this.tag, loadingDialogEvent.tag);
    }

    public int hashCode() {
        return (((this.progress.hashCode() * 31) + this.displayType.hashCode()) * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "LoadingDialogEvent(progress=" + this.progress + ", displayType=" + this.displayType + ", tag=" + this.tag + ")";
    }
}
