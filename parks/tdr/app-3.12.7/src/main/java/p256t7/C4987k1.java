package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: t7.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomContentFacilityViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4987k1 extends AbstractC4978j1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53613E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53614F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final FrameLayout f53615C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53616D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53614F = sparseIntArray;
        sparseIntArray.put(R$id.attraction_icon, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.status_message, 3);
        sparseIntArray.put(R$id.height_limit, 4);
        sparseIntArray.put(R$id.show_running_time_text, 5);
        sparseIntArray.put(R$id.available_fastpass, 6);
    }

    public C4987k1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53613E, f53614F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53616D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53616D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53616D = 1L;
        }
        y();
    }

    private C4987k1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (BoldTimeTextView) objArr[3], (TextView) objArr[2]);
        this.f53616D = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f53615C = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
