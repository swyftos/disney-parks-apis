package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectDurationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4992k6 extends AbstractC4983j6 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53634F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53635G;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ConstraintLayout f53636C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ScrollView f53637D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53638E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53635G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.facility_icon, 4);
        sparseIntArray.put(R$id.facility_name, 5);
        sparseIntArray.put(R$id.title_divider, 6);
        sparseIntArray.put(R$id.radio_group_selection, 7);
    }

    public C4992k6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53634F, f53635G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53638E;
            this.f53638E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53637D, true);
            N.g(this.f53553y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53638E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53638E = 1L;
        }
        y();
    }

    private C4992k6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (RecyclerView) objArr[7], (View) objArr[6], (OlcToolbar) objArr[3]);
        this.f53638E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53636C = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53637D = scrollView;
        scrollView.setTag(null);
        this.f53553y.setTag(null);
        B(view);
        r();
    }
}
