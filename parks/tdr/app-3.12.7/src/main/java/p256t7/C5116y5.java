package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMinimumAttendBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5116y5 extends AbstractC5107x5 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f54397F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f54398G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f54399E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54398G = sparseIntArray;
        sparseIntArray.put(R$id.guideline_minimum_attend_map_end, 2);
        sparseIntArray.put(R$id.layout_hotel_map, 3);
        sparseIntArray.put(R$id.image_no, 4);
        sparseIntArray.put(R$id.toolbar, 5);
        sparseIntArray.put(R$id.room_floor, 6);
        sparseIntArray.put(R$id.bottom_sheet_layout, 7);
    }

    public C5116y5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f54397F, f54398G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54399E;
            this.f54399E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f54339C, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54399E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54399E = 1L;
        }
        y();
    }

    private C5116y5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CoordinatorLayout) objArr[7], (CoordinatorLayout) objArr[0], (Guideline) objArr[2], (ImageView) objArr[4], (MinimumAttendMapView) objArr[3], (OnlineCheckInFloorNumberView) objArr[6], (RecyclerView) objArr[1], (OlcToolbar) objArr[5]);
        this.f54399E = -1L;
        this.f54342x.setTag(null);
        this.f54339C.setTag(null);
        B(view);
        r();
    }
}
