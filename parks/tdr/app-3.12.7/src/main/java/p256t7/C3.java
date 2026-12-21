package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomTicketPagerBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3 extends B3 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f51974C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f51975D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final LinearLayout f51976A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f51977B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51975D = sparseIntArray;
        sparseIntArray.put(R$id.icon_animation, 1);
        sparseIntArray.put(R$id.page_count, 2);
        sparseIntArray.put(R$id.slash, 3);
        sparseIntArray.put(R$id.total_count, 4);
    }

    public C3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 5, f51974C, f51975D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51977B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51977B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51977B = 1L;
        }
        y();
    }

    private C3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[4]);
        this.f51977B = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f51976A = linearLayout;
        linearLayout.setTag(null);
        C(viewArr);
        r();
    }
}
