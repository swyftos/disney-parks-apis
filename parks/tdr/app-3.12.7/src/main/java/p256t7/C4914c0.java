package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNicknameChangeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4914c0 extends AbstractC4905b0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f53209D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f53210E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f53211C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53210E = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.character_count, 2);
        sparseIntArray.put(R$id.edit_text, 3);
        sparseIntArray.put(R$id.warning, 4);
        sparseIntArray.put(R$id.save_button, 5);
    }

    public C4914c0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f53209D, f53210E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53211C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53211C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53211C = 1L;
        }
        y();
    }

    private C4914c0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (ConstraintLayout) objArr[0], (ClearEditTextView) objArr[3], (Button) objArr[5], (OlcToolbar) objArr[1], (TextView) objArr[4]);
        this.f53211C = -1L;
        this.f53162x.setTag(null);
        B(view);
        r();
    }
}
