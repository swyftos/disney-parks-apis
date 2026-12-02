package jp.tokyodisneyresort.portalapp.ui.photo.authorize;

import O1.f;
import android.os.Bundle;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.authorize.a, reason: from toString */
/* JADX INFO: compiled from: AuthorizeWebViewFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u0000 \b2\u00020\u0001:\u0001\u0014B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/a;", "LO1/f;", "", "fromReorder", "fromOrderCompleteCdBuyButton", "<init>", "(ZZ)V", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class AuthorizeWebViewFragmentArgs implements f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean fromReorder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean fromOrderCompleteCdBuyButton;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photo.authorize.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AuthorizeWebViewFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/a$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/a;", "a", "(Landroid/os/Bundle;)Ljp/tokyodisneyresort/portalapp/ui/photo/authorize/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final AuthorizeWebViewFragmentArgs a(Bundle bundle) {
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(AuthorizeWebViewFragmentArgs.class.getClassLoader());
            return new AuthorizeWebViewFragmentArgs(bundle.containsKey("fromReorder") ? bundle.getBoolean("fromReorder") : false, bundle.containsKey("fromOrderCompleteCdBuyButton") ? bundle.getBoolean("fromOrderCompleteCdBuyButton") : false);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthorizeWebViewFragmentArgs() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static final AuthorizeWebViewFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFromOrderCompleteCdBuyButton() {
        return this.fromOrderCompleteCdBuyButton;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getFromReorder() {
        return this.fromReorder;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("fromReorder", this.fromReorder);
        bundle.putBoolean("fromOrderCompleteCdBuyButton", this.fromOrderCompleteCdBuyButton);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizeWebViewFragmentArgs)) {
            return false;
        }
        AuthorizeWebViewFragmentArgs authorizeWebViewFragmentArgs = (AuthorizeWebViewFragmentArgs) other;
        return this.fromReorder == authorizeWebViewFragmentArgs.fromReorder && this.fromOrderCompleteCdBuyButton == authorizeWebViewFragmentArgs.fromOrderCompleteCdBuyButton;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.fromReorder) * 31) + Boolean.hashCode(this.fromOrderCompleteCdBuyButton);
    }

    public String toString() {
        return "AuthorizeWebViewFragmentArgs(fromReorder=" + this.fromReorder + ", fromOrderCompleteCdBuyButton=" + this.fromOrderCompleteCdBuyButton + ")";
    }

    public AuthorizeWebViewFragmentArgs(boolean z, boolean z2) {
        this.fromReorder = z;
        this.fromOrderCompleteCdBuyButton = z2;
    }

    public /* synthetic */ AuthorizeWebViewFragmentArgs(boolean z, boolean z2, int i, C1338k c1338k) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}
