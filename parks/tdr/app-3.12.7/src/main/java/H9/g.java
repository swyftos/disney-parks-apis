package H9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnlineCheckInGuidePagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR6\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LH9/g;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "view", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "value", "Ljava/util/List;", "t", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "guides", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends OnlineCheckinGuide> guides;

    public g(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.guides = C4423q.k();
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup container, int position, Object view) {
        C4448t.f(container, "container");
        C4448t.f(view, "view");
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return this.guides.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        l lVarA = l.INSTANCE.a(this.context, this.guides.get(position).i9());
        container.addView(lVarA);
        return lVarA;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final List<OnlineCheckinGuide> t() {
        return this.guides;
    }

    public final void u(List<? extends OnlineCheckinGuide> value) {
        C4448t.f(value, "value");
        this.guides = value;
        j();
    }
}
