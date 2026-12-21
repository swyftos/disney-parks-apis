package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityOtherInformationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4950g0 extends AbstractC4941f0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final ViewDataBinding.i f53411H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final SparseIntArray f53412I;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final NestedScrollView f53413F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f53414G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53412I = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.debug_view_group, 3);
        sparseIntArray.put(R$id.legal_restrictions_and_terms_of_use_text, 4);
        sparseIntArray.put(R$id.copyright_text, 5);
        sparseIntArray.put(R$id.oss_license_text, 6);
        sparseIntArray.put(R$id.debug_border, 7);
        sparseIntArray.put(R$id.debug_setting_text, 8);
        sparseIntArray.put(R$id.app_version_text, 9);
    }

    public C4950g0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 10, f53411H, f53412I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53414G;
            this.f53414G = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53413F, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53414G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53414G = 1L;
        }
        y();
    }

    private C4950g0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[9], (ConstraintLayout) objArr[0], (TextView) objArr[5], (View) objArr[7], (TextView) objArr[8], (Group) objArr[3], (TextView) objArr[4], (TextView) objArr[6], (OlcToolbar) objArr[2]);
        this.f53414G = -1L;
        this.f53361x.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f53413F = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
