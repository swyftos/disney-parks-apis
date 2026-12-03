package O9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Collection;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.H1;

/* JADX INFO: renamed from: O9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilitySuspensionDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LO9/j;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspension", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;)V", "Lza/G;", "setSuspensionInfo", "(Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;)V", "Lx7/H1;", "a", "Lx7/H1;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0394j extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final H1 binding;

    /* JADX INFO: renamed from: O9.j$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((SuspensionAnnotaion) t).N9()), Long.valueOf(((SuspensionAnnotaion) t2).N9()));
        }
    }

    public /* synthetic */ C0394j(Context context, AttributeSet attributeSet, int i, C1338k c1338k) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(SuspensionAnnotaion suspensionAnnotaion) {
        return suspensionAnnotaion.Zm();
    }

    private final void setSuspensionInfo(Suspension suspension) {
        this.binding.x.setText(suspension.getName());
        Collection collectionZm = suspension.Zm();
        if (collectionZm.isEmpty()) {
            collectionZm = null;
        }
        if (collectionZm != null) {
            TextView textView = this.binding.w;
            C1346t.c(textView);
            textView.setVisibility(0);
            textView.setText(C1321q.v0(C1321q.T0(collectionZm, new a()), "\n", null, null, 0, null, new Ka.l() { // from class: O9.i
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0394j.b((SuspensionAnnotaion) obj);
                }
            }, 30, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0394j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        H1 h1D = H1.D(LayoutInflater.from(context), this, true);
        C1346t.e(h1D, "inflate(...)");
        this.binding = h1D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0394j(Context context, Suspension suspension) {
        this(context, null, 2, 0 == true ? 1 : 0);
        C1346t.f(context, "context");
        C1346t.f(suspension, "suspension");
        setSuspensionInfo(suspension);
    }
}
