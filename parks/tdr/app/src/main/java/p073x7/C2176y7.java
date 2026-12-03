package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.NewBadgeView;

/* JADX INFO: renamed from: x7.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyOnlinePhotoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2176y7 extends AbstractC2167x7 {
    private static final ViewDataBinding.i I = null;
    private static final SparseIntArray J;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R$id.guideline_start, 1);
        sparseIntArray.put(R$id.guideline_end, 2);
        sparseIntArray.put(R$id.my_photo_title, 3);
        sparseIntArray.put(R$id.button_photo_key, 4);
        sparseIntArray.put(R$id.photo_key_border, 5);
        sparseIntArray.put(R$id.button_photo_map, 6);
        sparseIntArray.put(R$id.barrier_photo_buttons, 7);
        sparseIntArray.put(R$id.photo_card, 8);
        sparseIntArray.put(R$id.my_photo_image, 9);
        sparseIntArray.put(R$id.new_badge, 10);
    }

    public C2176y7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, I, J));
    }

    protected void h() {
        synchronized (this) {
            this.H = 0L;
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

    private C2176y7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[7], (Button) objArr[4], (Button) objArr[6], (ConstraintLayout) objArr[0], (Guideline) objArr[2], (Guideline) objArr[1], (ImageView) objArr[9], (TextView) objArr[3], (NewBadgeView) objArr[10], (CardView) objArr[8], (View) objArr[5]);
        this.H = -1L;
        this.z.setTag(null);
        B(view);
        r();
    }
}
