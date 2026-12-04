package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoKeyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2044k0 extends AbstractC2035j0 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final ScrollView C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.qr_code_layout, 4);
        sparseIntArray.put(R$id.qr_image, 5);
        sparseIntArray.put(R$id.photo_key, 6);
    }

    public C2044k0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, E, F));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
            M.h(this.C, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.D = 1L;
        }
        y();
    }

    private C2044k0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[6], (CardView) objArr[4], (ImageView) objArr[5], (OlcToolbar) objArr[3]);
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.C = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
