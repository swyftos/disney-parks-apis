package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import p311xa.N;

/* JADX INFO: renamed from: t7.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilitySelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5027o5 extends AbstractC5018n5 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final ViewDataBinding.i f53839L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final SparseIntArray f53840M;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final ConstraintLayout f53841I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final ScrollView f53842J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f53843K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53840M = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.empty_view, 3);
        sparseIntArray.put(R$id.refresh_layout, 4);
        sparseIntArray.put(R$id.selected_container, 5);
        sparseIntArray.put(R$id.selected_attraction_text, 6);
        sparseIntArray.put(R$id.selected_attraction, 7);
        sparseIntArray.put(R$id.available_attraction_section, 8);
        sparseIntArray.put(R$id.available_attraction_text, 9);
        sparseIntArray.put(R$id.available_attraction_container, 10);
        sparseIntArray.put(R$id.unavailable_attraction_section, 11);
        sparseIntArray.put(R$id.unavailable_attraction_text, 12);
        sparseIntArray.put(R$id.unavailable_attraction_container, 13);
    }

    public C5027o5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 14, f53839L, f53840M));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53843K;
            this.f53843K = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53842J, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53843K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53843K = 1L;
        }
        y();
    }

    private C5027o5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[10], (LinearLayout) objArr[8], (TextView) objArr[9], (TextView) objArr[3], (SwipeRefreshLayout) objArr[4], (ContentFacilityView) objArr[7], (TextView) objArr[6], (LinearLayout) objArr[5], (OlcToolbar) objArr[2], (LinearLayout) objArr[13], (LinearLayout) objArr[11], (TextView) objArr[12]);
        this.f53843K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53841I = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53842J = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
