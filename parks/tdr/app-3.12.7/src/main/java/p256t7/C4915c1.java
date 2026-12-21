package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;
import p311xa.N;

/* JADX INFO: renamed from: t7.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAppearAnimationViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4915c1 extends AbstractC4906b1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53212E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53213F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RelativeLayout f53214C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53215D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53213F = sparseIntArray;
        sparseIntArray.put(R$id.list_item_user_name, 4);
        sparseIntArray.put(R$id.marker_animation_view, 5);
        sparseIntArray.put(R$id.tabs, 6);
    }

    public C4915c1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53212E, f53213F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53215D;
            this.f53215D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53170z, true);
            N.g(this.f53165A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53215D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53215D = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C4915c1(e eVar, View view, Object[] objArr) {
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        Object obj = objArr[4];
        super(eVar, view, 0, linearLayout, obj != null ? V7.a((View) obj) : null, (MarkerAppearAnimationView) objArr[5], (ImageButton) objArr[1], (ModeSwitchView) objArr[2], (TabLayout) objArr[6]);
        this.f53215D = -1L;
        this.f53167w.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f53214C = relativeLayout;
        relativeLayout.setTag(null);
        this.f53170z.setTag(null);
        this.f53165A.setTag(null);
        B(view);
        r();
    }
}
