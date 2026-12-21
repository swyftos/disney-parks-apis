package p256t7;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import p262u0.a;

/* JADX INFO: compiled from: ListItemPhotoListHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class K7 extends J7 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f52323G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f52324H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ConstraintLayout f52325E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f52326F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52324H = sparseIntArray;
        sparseIntArray.put(R$id.view_border, 4);
    }

    public K7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52323G, f52324H));
    }

    @Override // p256t7.J7
    public void D(Boolean bool) {
        this.f52283D = bool;
        synchronized (this) {
            this.f52326F |= 2;
        }
        a(1);
        super.y();
    }

    @Override // p256t7.J7
    public void E(String str) {
        this.f52281B = str;
        synchronized (this) {
            this.f52326F |= 8;
        }
        a(2);
        super.y();
    }

    @Override // p256t7.J7
    public void F(Boolean bool) {
        this.f52282C = bool;
        synchronized (this) {
            this.f52326F |= 4;
        }
        a(4);
        super.y();
    }

    @Override // p256t7.J7
    public void G(String str) {
        this.f52280A = str;
        synchronized (this) {
            this.f52326F |= 1;
        }
        a(5);
        super.y();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        String string;
        Resources resources;
        int i10;
        synchronized (this) {
            j10 = this.f52326F;
            this.f52326F = 0L;
        }
        String str = this.f52280A;
        Boolean bool = this.f52283D;
        Boolean bool2 = this.f52282C;
        String str2 = this.f52281B;
        long j11 = j10 & 18;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.z(bool);
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                resources = this.f52286y.getResources();
                i10 = R$string.label_photo_list_deselect;
            } else {
                resources = this.f52286y.getResources();
                i10 = R$string.label_photo_list_select;
            }
            string = resources.getString(i10);
        } else {
            string = null;
        }
        long j12 = j10 & 20;
        int i11 = 0;
        if (j12 != 0) {
            boolean z11 = ViewDataBinding.z(bool2);
            if (j12 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            if (!z11) {
                i11 = 8;
            }
        }
        if ((24 & j10) != 0) {
            a.b(this.f52284w, str2);
        }
        if ((17 & j10) != 0) {
            a.b(this.f52285x, str);
        }
        if ((j10 & 18) != 0) {
            a.b(this.f52286y, string);
        }
        if ((j10 & 20) != 0) {
            this.f52286y.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52326F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52326F = 16L;
        }
        y();
    }

    private K7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[3], (View) objArr[4]);
        this.f52326F = -1L;
        this.f52284w.setTag(null);
        this.f52285x.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52325E = constraintLayout;
        constraintLayout.setTag(null);
        this.f52286y.setTag(null);
        B(view);
        r();
    }
}
