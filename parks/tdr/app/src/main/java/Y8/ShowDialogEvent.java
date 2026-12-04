package Y8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Y8.E, reason: from toString */
/* JADX INFO: compiled from: ShowDialogEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"LY8/E;", "", "Landroidx/fragment/app/o;", "dialog", "", "tag", "<init>", "(Landroidx/fragment/app/o;Ljava/lang/String;)V", "a", "()Landroidx/fragment/app/o;", "b", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/fragment/app/o;", "getDialog", "Ljava/lang/String;", "getTag", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class ShowDialogEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final androidx.fragment.app.o dialog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String tag;

    public ShowDialogEvent(androidx.fragment.app.o dialog, String tag) {
        C1346t.f(dialog, "dialog");
        C1346t.f(tag, "tag");
        this.dialog = dialog;
        this.tag = tag;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.fragment.app.o getDialog() {
        return this.dialog;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowDialogEvent)) {
            return false;
        }
        ShowDialogEvent showDialogEvent = (ShowDialogEvent) other;
        return C1346t.a(this.dialog, showDialogEvent.dialog) && C1346t.a(this.tag, showDialogEvent.tag);
    }

    public int hashCode() {
        return (this.dialog.hashCode() * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "ShowDialogEvent(dialog=" + this.dialog + ", tag=" + this.tag + ")";
    }
}
