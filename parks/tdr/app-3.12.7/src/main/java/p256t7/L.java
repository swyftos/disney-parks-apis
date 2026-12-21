package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: ActivityLoginBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class L extends K {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f52327G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f52328H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final NestedScrollView f52329E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f52330F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52328H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.disney_account_image, 3);
        sparseIntArray.put(R$id.id_edit_layout, 4);
        sparseIntArray.put(R$id.password_edit_layout, 5);
        sparseIntArray.put(R$id.login_button, 6);
        sparseIntArray.put(R$id.guideline_start, 7);
        sparseIntArray.put(R$id.guideline_end, 8);
    }

    public L(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f52327G, f52328H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52330F;
            this.f52330F = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52329E, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52330F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52330F = 1L;
        }
        y();
    }

    private L(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[3], (Guideline) objArr[8], (Guideline) objArr[7], (UserIdEditLayout) objArr[4], (Button) objArr[6], (UserPasswordEditLayout) objArr[5], (OlcToolbar) objArr[2]);
        this.f52330F = -1L;
        this.f52292w.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f52329E = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
