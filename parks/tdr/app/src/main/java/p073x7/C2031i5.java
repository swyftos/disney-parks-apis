package p073x7;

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
import ya.M;

/* JADX INFO: renamed from: x7.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareGroupMemberListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2031i5 extends AbstractC2022h5 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final NestedScrollView C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.refresh, 4);
        sparseIntArray.put(R$id.text_description, 5);
        sparseIntArray.put(R$id.recycler_view, 6);
    }

    public C2031i5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, E, F));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.x, true);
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

    private C2031i5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[2], (RecyclerView) objArr[6], (SwipeRefreshLayout) objArr[4], (TextView) objArr[5], (OlcToolbar) objArr[3]);
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.C = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
