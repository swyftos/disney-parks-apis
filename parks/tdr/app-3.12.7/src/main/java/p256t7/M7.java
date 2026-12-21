package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.photo.list.largethumbnail.LargeThumbnailRecyclerView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: ListItemPhotoListLargeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M7 extends L7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52436A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52437B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f52438y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52439z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52437B = sparseIntArray;
        sparseIntArray.put(R$id.recycler_view, 1);
        sparseIntArray.put(R$id.indicator, 2);
    }

    public M7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52436A, f52437B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52439z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52439z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52439z = 1L;
        }
        y();
    }

    private M7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ScrollingPagerIndicator) objArr[2], (LargeThumbnailRecyclerView) objArr[1]);
        this.f52439z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52438y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
