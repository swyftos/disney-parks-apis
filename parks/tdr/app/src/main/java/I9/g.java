package I9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OnlineCheckInGuidePagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR6\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LI9/g;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "view", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "value", "Ljava/util/List;", "t", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "guides", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends OnlineCheckinGuide> guides;

    public g(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.guides = C1321q.k();
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        return this.guides.size();
    }

    public Object h(ViewGroup container, int position) {
        C1346t.f(container, "container");
        ConstraintLayout constraintLayoutA = l.INSTANCE.a(this.context, this.guides.get(position).e9());
        container.addView(constraintLayoutA);
        return constraintLayoutA;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final List<OnlineCheckinGuide> t() {
        return this.guides;
    }

    public final void u(List<? extends OnlineCheckinGuide> value) {
        C1346t.f(value, "value");
        this.guides = value;
        j();
    }
}
