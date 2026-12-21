package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5022o0 extends AbstractC5013n0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53822C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53823D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53824B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53823D = sparseIntArray;
        sparseIntArray.put(R$id.error_container, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.web_view, 4);
    }

    public C5022o0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53822C, f53823D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53824B;
            this.f53824B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53760w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53824B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53824B = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C5022o0(e eVar, View view, Object[] objArr) {
        TextView textView = (TextView) objArr[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        Object obj = objArr[2];
        super(eVar, view, 0, textView, constraintLayout, obj != null ? G6.a((View) obj) : null, (OlcToolbar) objArr[3], (WebView) objArr[4]);
        this.f53824B = -1L;
        this.f53760w.setTag(null);
        this.f53761x.setTag(null);
        B(view);
        r();
    }
}
