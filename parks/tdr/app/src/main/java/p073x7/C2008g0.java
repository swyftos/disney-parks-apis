package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityOtherInformationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2008g0 extends AbstractC1999f0 {
    private static final ViewDataBinding.i H = null;
    private static final SparseIntArray I;
    private final NestedScrollView F;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.debug_view_group, 3);
        sparseIntArray.put(R$id.legal_restrictions_and_terms_of_use_text, 4);
        sparseIntArray.put(R$id.copyright_text, 5);
        sparseIntArray.put(R$id.oss_license_text, 6);
        sparseIntArray.put(R$id.debug_border, 7);
        sparseIntArray.put(R$id.debug_setting_text, 8);
        sparseIntArray.put(R$id.app_version_text, 9);
    }

    public C2008g0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, H, I));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.F, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.G = 1L;
        }
        y();
    }

    private C2008g0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[9], (ConstraintLayout) objArr[0], (TextView) objArr[5], (View) objArr[7], (TextView) objArr[8], (Group) objArr[3], (TextView) objArr[4], (TextView) objArr[6], (OlcToolbar) objArr[2]);
        this.G = -1L;
        this.x.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.F = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
