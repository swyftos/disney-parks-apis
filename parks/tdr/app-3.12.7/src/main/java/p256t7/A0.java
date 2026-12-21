package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: compiled from: ActivitySpotlightDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A0 extends AbstractC5119z0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f51902C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f51903D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final G6 f51904A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f51905B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51903D = sparseIntArray;
        sparseIntArray.put(R$id.close_button, 4);
    }

    public A0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f51902C, f51903D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51905B;
            this.f51905B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f54410x, true);
            N.g(this.f54411y, true);
            N.g(this.f54412z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51905B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51905B = 1L;
        }
        y();
    }

    private A0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[4], (ConstraintLayout) objArr[0], (TextView) objArr[2], (WebView) objArr[1]);
        this.f51905B = -1L;
        this.f54410x.setTag(null);
        Object obj = objArr[3];
        this.f51904A = obj != null ? G6.a((View) obj) : null;
        this.f54411y.setTag(null);
        this.f54412z.setTag(null);
        B(view);
        r();
    }
}
