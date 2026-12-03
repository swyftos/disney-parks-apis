package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTicketInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2152w1 extends AbstractC2143v1 {
    private static final ViewDataBinding.i J = null;
    private static final SparseIntArray K;
    private final ConstraintLayout H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.show_back_image, 2);
        sparseIntArray.put(R$id.show_overlay_image, 3);
        sparseIntArray.put(R$id.ticket_number, 4);
        sparseIntArray.put(R$id.age_and_ticket_type, 5);
        sparseIntArray.put(R$id.open_curtain_time, 6);
        sparseIntArray.put(R$id.show_name, 7);
        sparseIntArray.put(R$id.nickname, 8);
        sparseIntArray.put(R$id.guideline_start, 9);
        sparseIntArray.put(R$id.guideline_end, 10);
        sparseIntArray.put(R$id.qr_image, 11);
    }

    public C2152w1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, J, K));
    }

    protected void h() {
        synchronized (this) {
            this.I = 0L;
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

    private C2152w1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[5], (CardView) objArr[1], (Guideline) objArr[10], (Guideline) objArr[9], (TextView) objArr[8], (TextView) objArr[6], (ImageView) objArr[11], (ImageView) objArr[2], (TextView) objArr[7], (ImageView) objArr[3], (TextView) objArr[4]);
        this.I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
