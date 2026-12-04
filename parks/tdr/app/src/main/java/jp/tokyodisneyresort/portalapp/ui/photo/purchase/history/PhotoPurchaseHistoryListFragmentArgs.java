package jp.tokyodisneyresort.portalapp.ui.photo.purchase.history;

import O1.f;
import android.os.Bundle;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.a, reason: from toString */
/* JADX INFO: compiled from: PhotoPurchaseHistoryListFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/a;", "LO1/f;", "", "fromOrderComplete", "<init>", "(Z)V", "Landroid/os/Bundle;", "b", "()Landroid/os/Bundle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PhotoPurchaseHistoryListFragmentArgs implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean fromOrderComplete;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PhotoPurchaseHistoryListFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/a$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/a;", "a", "(Landroid/os/Bundle;)Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final PhotoPurchaseHistoryListFragmentArgs a(Bundle bundle) {
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(PhotoPurchaseHistoryListFragmentArgs.class.getClassLoader());
            return new PhotoPurchaseHistoryListFragmentArgs(bundle.containsKey("fromOrderComplete") ? bundle.getBoolean("fromOrderComplete") : false);
        }

        private Companion() {
        }
    }

    public PhotoPurchaseHistoryListFragmentArgs() {
        this(false, 1, null);
    }

    public static final PhotoPurchaseHistoryListFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFromOrderComplete() {
        return this.fromOrderComplete;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("fromOrderComplete", this.fromOrderComplete);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhotoPurchaseHistoryListFragmentArgs) && this.fromOrderComplete == ((PhotoPurchaseHistoryListFragmentArgs) other).fromOrderComplete;
    }

    public int hashCode() {
        return Boolean.hashCode(this.fromOrderComplete);
    }

    public String toString() {
        return "PhotoPurchaseHistoryListFragmentArgs(fromOrderComplete=" + this.fromOrderComplete + ")";
    }

    public PhotoPurchaseHistoryListFragmentArgs(boolean z) {
        this.fromOrderComplete = z;
    }

    public /* synthetic */ PhotoPurchaseHistoryListFragmentArgs(boolean z, int i, C1338k c1338k) {
        this((i & 1) != 0 ? false : z);
    }
}
