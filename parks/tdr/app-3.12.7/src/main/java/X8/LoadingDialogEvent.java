package X8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: X8.r, reason: from toString */
/* JADX INFO: compiled from: LoadingDialogEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"LX8/r;", "", "Lv8/t;", "progress", "Lv8/v;", "displayType", "", "tag", "<init>", "(Lv8/t;Lv8/v;Ljava/lang/String;)V", "a", "()Lv8/t;", "b", "()Lv8/v;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv8/t;", "getProgress", "setProgress", "(Lv8/t;)V", "Lv8/v;", "getDisplayType", "setDisplayType", "(Lv8/v;)V", "c", "Ljava/lang/String;", "getTag", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LoadingDialogEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private p283v8.t progress;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private p283v8.v displayType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String tag;

    public LoadingDialogEvent(p283v8.t progress, p283v8.v displayType, String tag) {
        C4448t.f(progress, "progress");
        C4448t.f(displayType, "displayType");
        C4448t.f(tag, "tag");
        this.progress = progress;
        this.displayType = displayType;
        this.tag = tag;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p283v8.t getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final p283v8.v getDisplayType() {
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
        return this.progress == loadingDialogEvent.progress && this.displayType == loadingDialogEvent.displayType && C4448t.a(this.tag, loadingDialogEvent.tag);
    }

    public int hashCode() {
        return (((this.progress.hashCode() * 31) + this.displayType.hashCode()) * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "LoadingDialogEvent(progress=" + this.progress + ", displayType=" + this.displayType + ", tag=" + this.tag + ")";
    }
}
