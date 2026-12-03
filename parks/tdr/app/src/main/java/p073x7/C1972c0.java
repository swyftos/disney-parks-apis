package p073x7;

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

/* JADX INFO: renamed from: x7.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNicknameChangeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1972c0 extends AbstractC1963b0 {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.character_count, 2);
        sparseIntArray.put(R$id.edit_text, 3);
        sparseIntArray.put(R$id.warning, 4);
        sparseIntArray.put(R$id.save_button, 5);
    }

    public C1972c0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, D, E));
    }

    protected void h() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.C = 1L;
        }
        y();
    }

    private C1972c0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (ConstraintLayout) objArr[0], (ClearEditTextView) objArr[3], (Button) objArr[5], (OlcToolbar) objArr[1], (TextView) objArr[4]);
        this.C = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
