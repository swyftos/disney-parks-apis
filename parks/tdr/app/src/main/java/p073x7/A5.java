package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendMapView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.OnlineCheckInFloorNumberView;
import ya.M;

/* JADX INFO: compiled from: FragmentMinimumAttendBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class A5 extends AbstractC2183z5 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.guideline_minimum_attend_map_end, 2);
        sparseIntArray.put(R$id.layout_hotel_map, 3);
        sparseIntArray.put(R$id.image_no, 4);
        sparseIntArray.put(R$id.toolbar, 5);
        sparseIntArray.put(R$id.room_floor, 6);
        sparseIntArray.put(R$id.bottom_sheet_layout, 7);
    }

    public A5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.C, true);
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

    private A5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CoordinatorLayout) objArr[7], (CoordinatorLayout) objArr[0], (Guideline) objArr[2], (ImageView) objArr[4], (MinimumAttendMapView) objArr[3], (OnlineCheckInFloorNumberView) objArr[6], (RecyclerView) objArr[1], (OlcToolbar) objArr[5]);
        this.E = -1L;
        this.x.setTag(null);
        this.C.setTag(null);
        B(view);
        r();
    }
}
