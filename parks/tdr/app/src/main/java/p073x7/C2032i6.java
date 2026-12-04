package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectAreaBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2032i6 extends AbstractC2023h6 {
    private static final ViewDataBinding.i J = null;
    private static final SparseIntArray K;
    private final ConstraintLayout G;
    private final ScrollView H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.facility_info_view, 4);
        sparseIntArray.put(R$id.facility_icon, 5);
        sparseIntArray.put(R$id.facility_name, 6);
        sparseIntArray.put(R$id.show_start_date_text, 7);
        sparseIntArray.put(R$id.show_start_date_time, 8);
        sparseIntArray.put(R$id.title_divider, 9);
        sparseIntArray.put(R$id.radio_group_selection, 10);
        sparseIntArray.put(R$id.area_image_view, 11);
    }

    public C2032i6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, J, K));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.H, true);
            M.g(this.A, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.I = 1L;
        }
        y();
    }

    private C2032i6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[11], (FacilityIconView) objArr[5], (ConstraintLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[2], (RecyclerView) objArr[10], (TextView) objArr[7], (TextView) objArr[8], (View) objArr[9], (OlcToolbar) objArr[3]);
        this.I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.H = scrollView;
        scrollView.setTag(null);
        this.A.setTag(null);
        B(view);
        r();
    }
}
