package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.google.android.flexbox.FlexboxLayout;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2170y1 extends AbstractC2161x1 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.radio_button, 1);
        sparseIntArray.put(R$id.disable_radio_image, 2);
        sparseIntArray.put(R$id.curtain_time_text, 3);
        sparseIntArray.put(R$id.stage_area_names, 4);
        sparseIntArray.put(R$id.status_text, 5);
        sparseIntArray.put(R$id.announce_text, 6);
    }

    public C2170y1(e eVar, View view) {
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

    private C2170y1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[6], (ConstraintLayout) objArr[0], (TextView) objArr[3], (ImageView) objArr[2], (RadioButton) objArr[1], (FlexboxLayout) objArr[4], (TextView) objArr[5]);
        this.D = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
