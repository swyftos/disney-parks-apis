package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomClearEditTextBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4969i1 extends AbstractC4960h1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f53490A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f53491B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53492z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53491B = sparseIntArray;
        sparseIntArray.put(R$id.edit_text, 1);
        sparseIntArray.put(R$id.button_clear, 2);
    }

    public C4969i1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f53490A, f53491B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53492z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53492z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53492z = 1L;
        }
        y();
    }

    private C4969i1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[2], (ConstraintLayout) objArr[0], (EditText) objArr[1]);
        this.f53492z = -1L;
        this.f53454x.setTag(null);
        B(view);
        r();
    }
}
