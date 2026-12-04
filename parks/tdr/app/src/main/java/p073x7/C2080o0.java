package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2080o0 extends AbstractC2071n0 {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.error_container, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.web_view, 4);
    }

    public C2080o0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.B = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C2080o0(e eVar, View view, Object[] objArr) {
        TextView textView = (TextView) objArr[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        Object obj = objArr[2];
        super(eVar, view, 0, textView, constraintLayout, obj != null ? I6.a((View) obj) : null, (OlcToolbar) objArr[3], (WebView) objArr[4]);
        this.B = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        B(view);
        r();
    }
}
