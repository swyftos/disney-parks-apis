package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import jp.tokyodisneyresort.portalapp.ui.common.UserPasswordEditLayout;
import ya.M;

/* JADX INFO: compiled from: ActivityLoginBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class L extends K {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private final NestedScrollView E;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.disney_account_image, 3);
        sparseIntArray.put(R$id.id_edit_layout, 4);
        sparseIntArray.put(R$id.password_edit_layout, 5);
        sparseIntArray.put(R$id.login_button, 6);
        sparseIntArray.put(R$id.guideline_start, 7);
        sparseIntArray.put(R$id.guideline_end, 8);
    }

    public L(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, G, H));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.E, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 1L;
        }
        y();
    }

    private L(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[3], (Guideline) objArr[8], (Guideline) objArr[7], (UserIdEditLayout) objArr[4], (Button) objArr[6], (UserPasswordEditLayout) objArr[5], (OlcToolbar) objArr[2]);
        this.F = -1L;
        this.w.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.E = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
