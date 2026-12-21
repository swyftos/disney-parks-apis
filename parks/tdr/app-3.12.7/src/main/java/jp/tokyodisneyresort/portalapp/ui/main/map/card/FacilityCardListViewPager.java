package jp.tokyodisneyresort.portalapp.ui.main.map.card;

import L7.N;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p232r9.i;

/* JADX INFO: compiled from: FacilityCardListViewPager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010)\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00100\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001d¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/card/FacilityCardListViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "firstItem", "Lza/G;", "setFirstSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "item", "", "smoothScroll", "R", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Z)V", "Lr9/i;", "C0", "Lr9/i;", "pagerAdapter", "", "value", "D0", "Ljava/util/List;", "getAllClusterItems", "()Ljava/util/List;", "setAllClusterItems", "(Ljava/util/List;)V", "allClusterItems", "E0", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "selectedItem", "Lf8/a;", "F0", "Lf8/a;", "getOpenState", "()Lf8/a;", "setOpenState", "(Lf8/a;)V", "openState", "G0", "Z", "getParkFilterEnabled", "()Z", "setParkFilterEnabled", "(Z)V", "parkFilterEnabled", "getClusterItems", "setClusterItems", "clusterItems", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityCardListViewPager extends ViewPager {

    /* JADX INFO: renamed from: C0, reason: collision with root package name and from kotlin metadata */
    private final i pagerAdapter;

    /* JADX INFO: renamed from: D0, reason: collision with root package name and from kotlin metadata */
    private List<TdrClusterItem> allClusterItems;

    /* JADX INFO: renamed from: E0, reason: collision with root package name and from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: F0, reason: collision with root package name and from kotlin metadata */
    private OpenState openState;

    /* JADX INFO: renamed from: G0, reason: collision with root package name and from kotlin metadata */
    private boolean parkFilterEnabled;

    /* JADX INFO: compiled from: FacilityCardListViewPager.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/card/FacilityCardListViewPager$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TdrClusterItem f44696b;

        a(TdrClusterItem mVar) {
            this.f44696b = mVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FacilityCardListViewPager.this.M(FacilityCardListViewPager.this.getAllClusterItems().indexOf(this.f44696b), false);
            FacilityCardListViewPager.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityCardListViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        i iVar = new i(context);
        this.pagerAdapter = iVar;
        this.allClusterItems = C4423q.k();
        this.openState = new OpenState(false, false, false, false, false, false, false, 127, null);
        setAdapter(iVar);
    }

    public static /* synthetic */ void S(FacilityCardListViewPager facilityCardListViewPager, TdrClusterItem mVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        facilityCardListViewPager.R(mVar, z10);
    }

    public final void R(TdrClusterItem item, boolean smoothScroll) {
        if (C4448t.a(item, this.selectedItem)) {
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

    public final OpenState getOpenState() {
        return this.openState;
    }

    public final boolean getParkFilterEnabled() {
        return this.parkFilterEnabled;
    }

    public final void setAllClusterItems(List<TdrClusterItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.allClusterItems, value)) {
            return;
        }
        this.allClusterItems = value;
        if (!this.parkFilterEnabled) {
            setClusterItems(value);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            N nJ = ((TdrClusterItem) obj).getParkType();
            TdrClusterItem mVar = this.selectedItem;
            if (nJ == (mVar != null ? mVar.getParkType() : null)) {
                arrayList.add(obj);
            }
        }
        setClusterItems(arrayList);
    }

    public final void setClusterItems(List<TdrClusterItem> value) {
        C4448t.f(value, "value");
        this.pagerAdapter.u(value);
        TdrClusterItem mVar = this.selectedItem;
        if (mVar != null) {
            M(value.indexOf(mVar), false);
        }
    }

    public final void setFirstSelectedItem(TdrClusterItem firstItem) {
        if (C4448t.a(firstItem, this.selectedItem)) {
            return;
        }
        this.selectedItem = firstItem;
        if (firstItem != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(firstItem));
        }
    }

    public final void setOpenState(OpenState value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.openState, value)) {
            return;
        }
        this.openState = value;
        this.pagerAdapter.v(value);
    }

    public final void setParkFilterEnabled(boolean z10) {
        this.parkFilterEnabled = z10;
    }
}
