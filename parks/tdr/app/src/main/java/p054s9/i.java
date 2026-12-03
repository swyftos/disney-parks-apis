package p054s9;

import P7.e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.a;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FacilityCardListPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR6\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010-\u001a\u00020'2\u0006\u0010 \u001a\u00020'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ls9/i;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "value", "Ljava/util/List;", "t", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "clusterItems", "Lg8/a;", "Lg8/a;", "getOpenState", "()Lg8/a;", "v", "(Lg8/a;)V", "openState", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i extends a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private g8.a openState;

    public i(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.clusterItems = C1321q.k();
        this.openState = new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null);
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        return this.clusterItems.size();
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.ViewGroup, java.lang.Object] */
    public Object h(ViewGroup container, int position) {
        Object obj;
        ?? r2;
        C1346t.f(container, "container");
        AttractionV2 mapItem = this.clusterItems.get(position).getMapItem();
        boolean isSnapPhoto = this.clusterItems.get(position).getIsSnapPhoto();
        if (mapItem instanceof AttractionV2) {
            b bVar = new b(this.context, null, 0, 6, null);
            bVar.H(mapItem, this.openState, isSnapPhoto);
            r2 = bVar;
        } else if (mapItem instanceof Entertainment) {
            g gVar = new g(this.context, null, 0, 6, null);
            gVar.H((Entertainment) mapItem, this.openState);
            r2 = gVar;
        } else if (mapItem instanceof Greeting) {
            m mVar = new m(this.context, null, 0, 6, null);
            mVar.H((Greeting) mapItem, this.openState, isSnapPhoto);
            r2 = mVar;
        } else if (mapItem instanceof Shop) {
            u uVar = new u(this.context, null, 0, 6, null);
            uVar.H((Shop) mapItem, this.openState, isSnapPhoto);
            r2 = uVar;
        } else {
            if (mapItem instanceof Restaurant) {
                q qVar = new q(this.context, null, 0, 6, null);
                qVar.H((Restaurant) mapItem, this.openState);
                obj = qVar;
            } else if (mapItem instanceof ServiceSpot) {
                s sVar = new s(this.context, null, 0, 6, null);
                sVar.setServiceSpot((ServiceSpot) mapItem);
                obj = sVar;
            } else if (mapItem instanceof SnapPhoto) {
                w wVar = new w(this.context, null, 0, 6, null);
                wVar.H((SnapPhoto) mapItem, this.openState);
                obj = wVar;
            } else {
                if (!(mapItem instanceof e)) {
                    throw new IllegalArgumentException("Unknown facilityType: " + this);
                }
                o oVar = new o(this.context, null, 0, 6, null);
                oVar.setReservation((e) mapItem);
                obj = oVar;
            }
            r2 = obj;
        }
        container.addView(r2);
        return r2;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final List<TdrClusterItem> t() {
        return this.clusterItems;
    }

    public final void u(List<TdrClusterItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.clusterItems, value)) {
            return;
        }
        this.clusterItems = value;
        j();
    }

    public final void v(g8.a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        j();
    }
}
