package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: compiled from: DialogContentSelectionConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U3 extends T3 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f52898G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f52899H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final FrameLayout f52900E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f52901F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52899H = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.title, 3);
        sparseIntArray.put(R$id.description_container, 4);
        sparseIntArray.put(R$id.description, 5);
        sparseIntArray.put(R$id.buttons_layout, 6);
        sparseIntArray.put(R$id.button_confirm, 7);
        sparseIntArray.put(R$id.button_continue, 8);
    }

    public U3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f52898G, f52899H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52901F;
            this.f52901F = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f52853w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52901F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52901F = 1L;
        }
        y();
    }

    private U3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[1], (Button) objArr[7], (Button) objArr[8], (LinearLayout) objArr[6], (RealtimeBlurView) objArr[2], (TextView) objArr[5], (ScrollView) objArr[4], (TextView) objArr[3]);
        this.f52901F = -1L;
        this.f52853w.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f52900E = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
