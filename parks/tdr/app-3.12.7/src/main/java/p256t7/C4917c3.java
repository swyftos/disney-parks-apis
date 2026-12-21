package p256t7;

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

/* JADX INFO: renamed from: t7.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSelectDurationTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4917c3 extends AbstractC4908b3 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53219E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53220F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53221D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53220F = sparseIntArray;
        sparseIntArray.put(R$id.radio_button, 1);
        sparseIntArray.put(R$id.disable_radio_image, 2);
        sparseIntArray.put(R$id.guideline_horizontal, 3);
        sparseIntArray.put(R$id.select_duration_time_text, 4);
        sparseIntArray.put(R$id.reception_status_text, 5);
        sparseIntArray.put(R$id.border, 6);
    }

    public C4917c3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53219E, f53220F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53221D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53221D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53221D = 1L;
        }
        y();
    }

    private C4917c3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[6], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (Guideline) objArr[3], (RadioButton) objArr[1], (TextView) objArr[5], (TextView) objArr[4]);
        this.f53221D = -1L;
        this.f53177x.setTag(null);
        B(view);
        r();
    }
}
