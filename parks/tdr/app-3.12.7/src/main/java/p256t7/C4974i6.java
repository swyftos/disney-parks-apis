package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectChildSeatBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4974i6 extends AbstractC4965h6 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final ViewDataBinding.i f53508K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final SparseIntArray f53509L;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ConstraintLayout f53510H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final ScrollView f53511I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f53512J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53509L = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.caution_title, 4);
        sparseIntArray.put(R$id.caution_text, 5);
        sparseIntArray.put(R$id.radio_group_selection, 6);
        sparseIntArray.put(R$id.additional_seat_group, 7);
        sparseIntArray.put(R$id.text_additional_seat_description, 8);
        sparseIntArray.put(R$id.text_additional_seat_num, 9);
        sparseIntArray.put(R$id.minus_toggle_image, 10);
        sparseIntArray.put(R$id.text_additional_seat_sum, 11);
        sparseIntArray.put(R$id.plus_toggle_image, 12);
    }

    public C4974i6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 13, f53508K, f53509L));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53512J;
            this.f53512J = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53511I, true);
            N.g(this.f53472A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53512J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53512J = 1L;
        }
        y();
    }

    private C4974i6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (ImageView) objArr[10], (TextView) objArr[2], (ImageView) objArr[12], (RadioGroup) objArr[6], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[11], (OlcToolbar) objArr[3]);
        this.f53512J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53510H = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53511I = scrollView;
        scrollView.setTag(null);
        this.f53472A.setTag(null);
        B(view);
        r();
    }
}
