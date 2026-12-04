package jp.tokyodisneyresort.portalapp.ui.main.map.card;

import O7.N;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p054s9.i;

/* JADX INFO: compiled from: FacilityCardListViewPager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010)\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00100\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001d¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/card/FacilityCardListViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "firstItem", "Lza/G;", "setFirstSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "item", "", "smoothScroll", "R", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Z)V", "Ls9/i;", "C0", "Ls9/i;", "pagerAdapter", "", "value", "D0", "Ljava/util/List;", "getAllClusterItems", "()Ljava/util/List;", "setAllClusterItems", "(Ljava/util/List;)V", "allClusterItems", "E0", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "selectedItem", "Lg8/a;", "F0", "Lg8/a;", "getOpenState", "()Lg8/a;", "setOpenState", "(Lg8/a;)V", "openState", "G0", "Z", "getParkFilterEnabled", "()Z", "setParkFilterEnabled", "(Z)V", "parkFilterEnabled", "getClusterItems", "setClusterItems", "clusterItems", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FacilityCardListViewPager extends ViewPager {

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    private final i pagerAdapter;

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    private List<TdrClusterItem> allClusterItems;

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    private boolean parkFilterEnabled;

    /* JADX INFO: compiled from: FacilityCardListViewPager.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/card/FacilityCardListViewPager$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ TdrClusterItem b;

        a(TdrClusterItem tdrClusterItem) {
            this.b = tdrClusterItem;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FacilityCardListViewPager.this.M(FacilityCardListViewPager.this.getAllClusterItems().indexOf(this.b), false);
            FacilityCardListViewPager.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityCardListViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        i iVar = new i(context);
        this.pagerAdapter = iVar;
        this.allClusterItems = C1321q.k();
        this.openState = new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null);
        setAdapter(iVar);
    }

    public static /* synthetic */ void S(FacilityCardListViewPager facilityCardListViewPager, TdrClusterItem tdrClusterItem, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        facilityCardListViewPager.R(tdrClusterItem, z);
    }

    public final void R(TdrClusterItem item, boolean smoothScroll) {
        if (C1346t.a(item, this.selectedItem)) {
            return;
        }
        this.selectedItem = item;
        if (item != null) {
            int iIndexOf = getClusterItems().indexOf(item);
            if (iIndexOf < 0 && this.parkFilterEnabled) {
                List<TdrClusterItem> list = this.allClusterItems;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((TdrClusterItem) obj).getParkType() == item.getParkType()) {
                        arrayList.add(obj);
                    }
                }
                setClusterItems(arrayList);
                iIndexOf = getClusterItems().indexOf(item);
            }
            M(iIndexOf, smoothScroll);
        }
    }

    public final List<TdrClusterItem> getAllClusterItems() {
        return this.allClusterItems;
    }

    public final List<TdrClusterItem> getClusterItems() {
        return this.pagerAdapter.t();
    }

    public final g8.a getOpenState() {
        return this.openState;
    }

    public final boolean getParkFilterEnabled() {
        return this.parkFilterEnabled;
    }

    public final void setAllClusterItems(List<TdrClusterItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.allClusterItems, value)) {
            return;
        }
        this.allClusterItems = value;
        if (!this.parkFilterEnabled) {
            setClusterItems(value);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            N parkType = ((TdrClusterItem) obj).getParkType();
            TdrClusterItem tdrClusterItem = this.selectedItem;
            if (parkType == (tdrClusterItem != null ? tdrClusterItem.getParkType() : null)) {
                arrayList.add(obj);
            }
        }
        setClusterItems(arrayList);
    }

    public final void setClusterItems(List<TdrClusterItem> value) {
        C1346t.f(value, "value");
        this.pagerAdapter.u(value);
        TdrClusterItem tdrClusterItem = this.selectedItem;
        if (tdrClusterItem != null) {
            M(value.indexOf(tdrClusterItem), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFirstSelectedItem(TdrClusterItem firstItem) {
        if (C1346t.a(firstItem, this.selectedItem)) {
            return;
        }
        this.selectedItem = firstItem;
        if (firstItem != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(firstItem));
        }
    }

    public final void setOpenState(g8.a value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        this.pagerAdapter.v(value);
    }

    public final void setParkFilterEnabled(boolean z) {
        this.parkFilterEnabled = z;
    }
}
