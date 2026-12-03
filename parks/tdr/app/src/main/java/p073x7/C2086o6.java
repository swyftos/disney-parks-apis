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

/* JADX INFO: renamed from: x7.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessTicketConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2086o6 extends AbstractC2077n6 {
    private static final ViewDataBinding.i J = null;
    private static final SparseIntArray K;
    private final ConstraintLayout G;
    private final ScrollView H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.caution_text, 4);
        sparseIntArray.put(R$id.unavailable_tickets_title, 5);
        sparseIntArray.put(R$id.unavailable_tickets_border, 6);
        sparseIntArray.put(R$id.unavailable_tickets_container, 7);
        sparseIntArray.put(R$id.available_tickets_title, 8);
        sparseIntArray.put(R$id.available_tickets_border, 9);
        sparseIntArray.put(R$id.available_tickets_container, 10);
        sparseIntArray.put(R$id.available_tickets, 11);
    }

    public C2086o6(e eVar, View view) {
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
            M.g(this.B, true);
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

    private C2086o6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[11], (View) objArr[9], (LinearLayout) objArr[10], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[2], (OlcToolbar) objArr[3], (View) objArr[6], (LinearLayout) objArr[7], (TextView) objArr[5]);
        this.I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.H = scrollView;
        scrollView.setTag(null);
        this.B.setTag(null);
        B(view);
        r();
    }
}
