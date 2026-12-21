package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import p311xa.N;

/* JADX INFO: compiled from: LayoutContentConflictBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A6 extends AbstractC5125z6 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final ViewDataBinding.i f51924J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final SparseIntArray f51925K;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ScrollView f51926H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f51927I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51925K = sparseIntArray;
        sparseIntArray.put(R$id.confirm_conflict_text, 1);
        sparseIntArray.put(R$id.selected_attraction_text, 2);
        sparseIntArray.put(R$id.title_divider, 3);
        sparseIntArray.put(R$id.attraction_image, 4);
        sparseIntArray.put(R$id.attraction_name, 5);
        sparseIntArray.put(R$id.use_bold_time_text_view, 6);
        sparseIntArray.put(R$id.use_time_caption, 7);
        sparseIntArray.put(R$id.use_time_divider, 8);
        sparseIntArray.put(R$id.reservation_of_near_text, 9);
        sparseIntArray.put(R$id.reservation_list_divider, 10);
        sparseIntArray.put(R$id.reservation_list_container, 11);
    }

    public A6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, f51924J, f51925K));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51927I;
            this.f51927I = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f51926H, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51927I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51927I = 1L;
        }
        y();
    }

    private A6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[4], (TextView) objArr[5], (TextView) objArr[1], (LinearLayout) objArr[11], (View) objArr[10], (TextView) objArr[9], (TextView) objArr[2], (View) objArr[3], (BoldTimeTextView) objArr[6], (TextView) objArr[7], (View) objArr[8]);
        this.f51927I = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f51926H = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
