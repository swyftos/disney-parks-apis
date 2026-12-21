package p256t7;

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

/* JADX INFO: renamed from: t7.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5094w1 extends AbstractC5085v1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f54277E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f54278F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f54279D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54278F = sparseIntArray;
        sparseIntArray.put(R$id.radio_button, 1);
        sparseIntArray.put(R$id.disable_radio_image, 2);
        sparseIntArray.put(R$id.curtain_time_text, 3);
        sparseIntArray.put(R$id.stage_area_names, 4);
        sparseIntArray.put(R$id.status_text, 5);
        sparseIntArray.put(R$id.announce_text, 6);
    }

    public C5094w1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f54277E, f54278F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54279D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54279D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54279D = 1L;
        }
        y();
    }

    private C5094w1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[6], (ConstraintLayout) objArr[0], (TextView) objArr[3], (ImageView) objArr[2], (RadioButton) objArr[1], (FlexboxLayout) objArr[4], (TextView) objArr[5]);
        this.f54279D = -1L;
        this.f54185x.setTag(null);
        B(view);
        r();
    }
}
