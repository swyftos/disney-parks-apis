package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSelectDurationTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1993e3 extends AbstractC1984d3 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.radio_button, 1);
        sparseIntArray.put(R$id.disable_radio_image, 2);
        sparseIntArray.put(R$id.guideline_horizontal, 3);
        sparseIntArray.put(R$id.select_duration_time_text, 4);
        sparseIntArray.put(R$id.reception_status_text, 5);
        sparseIntArray.put(R$id.border, 6);
    }

    public C1993e3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, E, F));
    }

    protected void h() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.D = 1L;
        }
        y();
    }

    private C1993e3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[6], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (Guideline) objArr[3], (RadioButton) objArr[1], (TextView) objArr[5], (TextView) objArr[4]);
        this.D = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
