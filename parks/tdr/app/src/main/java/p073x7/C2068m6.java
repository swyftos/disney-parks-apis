package p073x7;

import android.util.SparseIntArray;
import android.view.View;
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

/* JADX INFO: renamed from: x7.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectDurationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2068m6 extends AbstractC2059l6 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private final ConstraintLayout C;
    private final ScrollView D;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.facility_icon, 4);
        sparseIntArray.put(R$id.facility_name, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.radio_group_selection, 7);
    }

    public C2068m6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.D, true);
            M.g(this.y, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private C2068m6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (RecyclerView) objArr[7], (View) objArr[6], (OlcToolbar) objArr[3]);
        this.E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.D = scrollView;
        scrollView.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
