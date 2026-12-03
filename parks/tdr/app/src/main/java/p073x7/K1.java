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
import com.airbnb.lottie.LottieAnimationView;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomFastPassInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class K1 extends J1 {
    private static final ViewDataBinding.i T = null;
    private static final SparseIntArray U;
    private final ConstraintLayout R;
    private long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.fast_pass_back_image, 2);
        sparseIntArray.put(R$id.fast_pass_overlay_image, 3);
        sparseIntArray.put(R$id.premier_access_icon_image, 4);
        sparseIntArray.put(R$id.multi_assign_container, 5);
        sparseIntArray.put(R$id.assigned_pass_image, 6);
        sparseIntArray.put(R$id.service_name, 7);
        sparseIntArray.put(R$id.attraction_name_or_title, 8);
        sparseIntArray.put(R$id.admission_information_view, 9);
        sparseIntArray.put(R$id.use_date_or_time_title, 10);
        sparseIntArray.put(R$id.use_date_or_time_range, 11);
        sparseIntArray.put(R$id.view_area_title, 12);
        sparseIntArray.put(R$id.view_area_label, 13);
        sparseIntArray.put(R$id.view_seat_label, 14);
        sparseIntArray.put(R$id.guideline_center_vertical, 15);
        sparseIntArray.put(R$id.nickname, 16);
        sparseIntArray.put(R$id.age_and_ticket_type, 17);
        sparseIntArray.put(R$id.ticket_number, 18);
        sparseIntArray.put(R$id.guideline_start, 19);
        sparseIntArray.put(R$id.guideline_end, 20);
        sparseIntArray.put(R$id.qr_image, 21);
    }

    public K1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 22, T, U));
    }

    protected void h() {
        synchronized (this) {
            this.S = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.S != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.S = 1L;
        }
        y();
    }

    private K1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[9], (TextView) objArr[17], (ImageView) objArr[6], (TextView) objArr[8], (CardView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[3], (Guideline) objArr[15], (Guideline) objArr[20], (Guideline) objArr[19], (ConstraintLayout) objArr[5], (TextView) objArr[16], (LottieAnimationView) objArr[4], (ImageView) objArr[21], (TextView) objArr[7], (TextView) objArr[18], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[14]);
        this.S = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
