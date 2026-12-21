package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import p311xa.N;

/* JADX INFO: renamed from: t7.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSnapphotoDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5025o3 extends AbstractC5016n3 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final ViewDataBinding.i f53832L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final SparseIntArray f53833M;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f53834K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53833M = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.stand_by_time_layout, 3);
        sparseIntArray.put(R$id.text_snap_photo_status, 4);
        sparseIntArray.put(R$id.stand_by_time, 5);
        sparseIntArray.put(R$id.text_operating_status, 6);
        sparseIntArray.put(R$id.layout_guide_time, 7);
        sparseIntArray.put(R$id.menu_button_container, 8);
        sparseIntArray.put(R$id.button_map, 9);
        sparseIntArray.put(R$id.overview_layout, 10);
        sparseIntArray.put(R$id.text_overview, 11);
        sparseIntArray.put(R$id.layout_announcement, 12);
        sparseIntArray.put(R$id.notes_text, 13);
    }

    public C5025o3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 14, f53832L, f53833M));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53834K;
            this.f53834K = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53787y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53834K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53834K = 1L;
        }
        y();
    }

    private C5025o3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (Button) objArr[9], (ScrollView) objArr[0], (LinearLayout) objArr[12], (LinearLayout) objArr[7], (LinearLayout) objArr[8], (TextView) objArr[13], (LinearLayout) objArr[10], (TextView) objArr[5], (LinearLayout) objArr[3], (TextView) objArr[6], (TextView) objArr[11], (TextView) objArr[4], (FacilityDetailTopView) objArr[2]);
        this.f53834K = -1L;
        this.f53785w.setTag(null);
        this.f53787y.setTag(null);
        C(viewArr);
        r();
    }
}
