package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import ya.M;

/* JADX INFO: compiled from: LayoutContentConflictBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C6 extends B6 {
    private static final ViewDataBinding.i J = null;
    private static final SparseIntArray K;
    private final ScrollView H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.confirm_conflict_text, 1);
        sparseIntArray.put(R$id.selected_attraction_text, 2);
        sparseIntArray.put(R$id.title_divider, 3);
        sparseIntArray.put(R$id.attraction_image, 4);
        sparseIntArray.put(R$id.attraction_name, 5);
        sparseIntArray.put(R$id.use_bold_time_text_view, 6);
        sparseIntArray.put(R$id.use_time_caption, 7);
        sparseIntArray.put(R$id.use_time_divider, 8);
        sparseIntArray.put(R$id.reservation_of_near_text, 9);
        sparseIntArray.put(R$id.reservation_list_divider, 10);
        sparseIntArray.put(R$id.reservation_list_container, 11);
    }

    public C6(e eVar, View view) {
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

    private C6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (TextView) objArr[1], (LinearLayout) objArr[11], (View) objArr[10], (TextView) objArr[9], (TextView) objArr[2], (View) objArr[3], (BoldTimeTextView) objArr[6], (TextView) objArr[7], (View) objArr[8]);
        this.I = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.H = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
