package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareGroupMemberListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4955g5 extends AbstractC4946f5 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53429E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53430F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final NestedScrollView f53431C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53432D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53430F = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.refresh, 4);
        sparseIntArray.put(R$id.text_description, 5);
        sparseIntArray.put(R$id.recycler_view, 6);
    }

    public C4955g5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, f53429E, f53430F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53432D;
            this.f53432D = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53393x, true);
            N.h(this.f53431C, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53432D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53432D = 1L;
        }
        y();
    }

    private C4955g5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[2], (RecyclerView) objArr[6], (SwipeRefreshLayout) objArr[4], (TextView) objArr[5], (OlcToolbar) objArr[3]);
        this.f53432D = -1L;
        this.f53392w.setTag(null);
        this.f53393x.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f53431C = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
