package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectChildSeatBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2050k6 extends AbstractC2041j6 {
    private static final ViewDataBinding.i K = null;
    private static final SparseIntArray L;
    private final ConstraintLayout H;
    private final ScrollView I;
    private long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.caution_title, 4);
        sparseIntArray.put(R$id.caution_text, 5);
        sparseIntArray.put(R$id.radio_group_selection, 6);
        sparseIntArray.put(R$id.additional_seat_group, 7);
        sparseIntArray.put(R$id.text_additional_seat_description, 8);
        sparseIntArray.put(R$id.text_additional_seat_num, 9);
        sparseIntArray.put(R$id.minus_toggle_image, 10);
        sparseIntArray.put(R$id.text_additional_seat_sum, 11);
        sparseIntArray.put(R$id.plus_toggle_image, 12);
    }

    public C2050k6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 13, K, L));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.J;
            this.J = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.I, true);
            M.g(this.A, true);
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

    private C2050k6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (ImageView) objArr[10], (TextView) objArr[2], (ImageView) objArr[12], (RadioGroup) objArr[6], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[11], (OlcToolbar) objArr[3]);
        this.J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.I = scrollView;
        scrollView.setTag(null);
        this.A.setTag(null);
        B(view);
        r();
    }
}
