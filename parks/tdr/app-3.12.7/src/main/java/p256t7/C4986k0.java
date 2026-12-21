package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoKeyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4986k0 extends AbstractC4977j0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53609E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53610F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ScrollView f53611C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53612D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53610F = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.qr_code_layout, 4);
        sparseIntArray.put(R$id.qr_image, 5);
        sparseIntArray.put(R$id.photo_key, 6);
    }

    public C4986k0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53609E, f53610F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53612D;
            this.f53612D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53522w, true);
            N.h(this.f53611C, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53612D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53612D = 1L;
        }
        y();
    }

    private C4986k0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[6], (CardView) objArr[4], (ImageView) objArr[5], (OlcToolbar) objArr[3]);
        this.f53612D = -1L;
        this.f53522w.setTag(null);
        this.f53523x.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53611C = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
