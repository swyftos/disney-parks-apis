package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1977c5 extends AbstractC1968b5 {
    private static final ViewDataBinding.i I = null;
    private static final SparseIntArray J;
    private final ConstraintLayout F;
    private final ScrollView G;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.caution_text, 3);
        sparseIntArray.put(R$id.unavaialble_tickets_title, 4);
        sparseIntArray.put(R$id.unavailable_tickets_border, 5);
        sparseIntArray.put(R$id.unavailable_tickets_container, 6);
        sparseIntArray.put(R$id.avaialble_tickets_title, 7);
        sparseIntArray.put(R$id.available_tickets_border, 8);
        sparseIntArray.put(R$id.available_tickets_container, 9);
        sparseIntArray.put(R$id.available_tickets, 10);
    }

    public C1977c5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, I, J));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.G, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.H = 1L;
        }
        y();
    }

    private C1977c5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[7], (Group) objArr[10], (View) objArr[8], (LinearLayout) objArr[9], (TextView) objArr[3], (OlcToolbar) objArr[2], (TextView) objArr[4], (View) objArr[5], (LinearLayout) objArr[6]);
        this.H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.G = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
