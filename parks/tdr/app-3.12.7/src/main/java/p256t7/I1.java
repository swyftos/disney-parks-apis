package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class I1 extends H1 {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final ViewDataBinding.i f52196T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final SparseIntArray f52197U;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final ConstraintLayout f52198R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f52199S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52197U = sparseIntArray;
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

    public I1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 22, f52196T, f52197U));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52199S = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52199S != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52199S = 1L;
        }
        y();
    }

    private I1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[9], (TextView) objArr[17], (ImageView) objArr[6], (TextView) objArr[8], (CardView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[3], (Guideline) objArr[15], (Guideline) objArr[20], (Guideline) objArr[19], (ConstraintLayout) objArr[5], (TextView) objArr[16], (LottieAnimationView) objArr[4], (ImageView) objArr[21], (TextView) objArr[7], (TextView) objArr[18], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[14]);
        this.f52199S = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52198R = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
