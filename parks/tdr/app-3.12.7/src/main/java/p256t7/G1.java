package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomFacilitySuspentionsDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G1 extends F1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52099A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52100B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final LinearLayout f52101y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52102z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52100B = sparseIntArray;
        sparseIntArray.put(R$id.facility_name_text, 1);
        sparseIntArray.put(R$id.annotations_text, 2);
    }

    public G1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52099A, f52100B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52102z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52102z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52102z = 1L;
        }
        y();
    }

    private G1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (TextView) objArr[1]);
        this.f52102z = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f52101y = linearLayout;
        linearLayout.setTag(null);
        B(view);
        r();
    }
}
