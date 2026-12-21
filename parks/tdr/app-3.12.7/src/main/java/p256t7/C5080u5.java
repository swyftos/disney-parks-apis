package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentHowToUseOnlineCheckInBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5080u5 extends AbstractC5071t5 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f54153C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f54154D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final NestedScrollView f54155A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f54156B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f54157z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54154D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.text_title, 3);
        sparseIntArray.put(R$id.layout_explanation, 4);
    }

    public C5080u5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f54153C, f54154D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54156B;
            this.f54156B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f54155A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54156B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54156B = 1L;
        }
        y();
    }

    private C5080u5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[4], (TextView) objArr[3], (OlcToolbar) objArr[2]);
        this.f54156B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54157z = constraintLayout;
        constraintLayout.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f54155A = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
