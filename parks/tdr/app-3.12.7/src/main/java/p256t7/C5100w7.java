package p256t7;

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

/* JADX INFO: renamed from: t7.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyOnlinePhotoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5100w7 extends AbstractC5091v7 {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final ViewDataBinding.i f54298I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final SparseIntArray f54299J;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f54300H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54299J = sparseIntArray;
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

    public C5100w7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, f54298I, f54299J));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54300H = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54300H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54300H = 1L;
        }
        y();
    }

    private C5100w7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Barrier) objArr[7], (Button) objArr[4], (Button) objArr[6], (ConstraintLayout) objArr[0], (Guideline) objArr[2], (Guideline) objArr[1], (ImageView) objArr[9], (TextView) objArr[3], (NewBadgeView) objArr[10], (CardView) objArr[8], (View) objArr[5]);
        this.f54300H = -1L;
        this.f54249z.setTag(null);
        B(view);
        r();
    }
}
