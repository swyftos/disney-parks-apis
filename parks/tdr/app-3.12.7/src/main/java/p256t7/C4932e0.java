package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNotificationSettingsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4932e0 extends AbstractC4923d0 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final ViewDataBinding.i f53322M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final SparseIntArray f53323N;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final NestedScrollView f53324K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f53325L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53323N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.top_space, 3);
        sparseIntArray.put(R$id.device_setting_off_message, 4);
        sparseIntArray.put(R$id.bg_app_permission_message, 5);
        sparseIntArray.put(R$id.app_permission_message, 6);
        sparseIntArray.put(R$id.app_permission_setting, 7);
        sparseIntArray.put(R$id.app_permission_group, 8);
        sparseIntArray.put(R$id.recommend_info_title, 9);
        sparseIntArray.put(R$id.description, 10);
        sparseIntArray.put(R$id.barrier_recommend_switch, 11);
        sparseIntArray.put(R$id.notification_switch, 12);
        sparseIntArray.put(R$id.guideline_start, 13);
        sparseIntArray.put(R$id.guideline_end, 14);
    }

    public C4932e0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, f53322M, f53323N));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53325L;
            this.f53325L = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53324K, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53325L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53325L = 1L;
        }
        y();
    }

    private C4932e0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[8], (TextView) objArr[6], (TextView) objArr[7], (Barrier) objArr[11], (View) objArr[5], (ConstraintLayout) objArr[0], (TextView) objArr[10], (TextView) objArr[4], (Guideline) objArr[14], (Guideline) objArr[13], (SwitchCompat) objArr[12], (TextView) objArr[9], (OlcToolbar) objArr[2], (Space) objArr[3]);
        this.f53325L = -1L;
        this.f53245B.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f53324K = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
