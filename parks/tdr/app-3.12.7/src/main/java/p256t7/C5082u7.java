package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: t7.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyDataUtilizationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5082u7 extends AbstractC5073t7 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f54163B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f54164C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f54165A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f54166z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54164C = sparseIntArray;
        sparseIntArray.put(R$id.title, 1);
        sparseIntArray.put(R$id.data_utilization_recycler_view, 2);
        sparseIntArray.put(R$id.indicator_data_utilization, 3);
    }

    public C5082u7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f54163B, f54164C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54165A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54165A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54165A = 1L;
        }
        y();
    }

    private C5082u7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RecyclerView) objArr[2], (ScrollingPagerIndicator) objArr[3], (TextView) objArr[1]);
        this.f54165A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54166z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
