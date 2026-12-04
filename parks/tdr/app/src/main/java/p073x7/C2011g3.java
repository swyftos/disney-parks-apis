package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomServiceDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2011g3 extends AbstractC2002f3 {
    private static final ViewDataBinding.i K = null;
    private static final SparseIntArray L;
    private long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R$id.view_facility_detail_top, 2);
        sparseIntArray.put(R$id.advance_reservation_layout, 3);
        sparseIntArray.put(R$id.text_advance_reservation, 4);
        sparseIntArray.put(R$id.menu_button_container, 5);
        sparseIntArray.put(R$id.button_map, 6);
        sparseIntArray.put(R$id.button_reservation, 7);
        sparseIntArray.put(R$id.overview_layout, 8);
        sparseIntArray.put(R$id.text_overview, 9);
        sparseIntArray.put(R$id.layout_announcement, 10);
        sparseIntArray.put(R$id.explanation_item, 11);
        sparseIntArray.put(R$id.notes_text, 12);
    }

    public C2011g3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 13, K, L));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.J;
            this.J = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.A, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.J = 1L;
        }
        y();
    }

    private C2011g3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayout) objArr[3], (ImageButton) objArr[1], (Button) objArr[6], (Button) objArr[7], (ScrollView) objArr[0], (LinearLayout) objArr[11], (LinearLayout) objArr[10], (LinearLayout) objArr[5], (TextView) objArr[12], (LinearLayout) objArr[8], (TextView) objArr[4], (TextView) objArr[9], (FacilityDetailTopView) objArr[2]);
        this.J = -1L;
        this.x.setTag(null);
        this.A.setTag(null);
        C(viewArr);
        r();
    }
}
