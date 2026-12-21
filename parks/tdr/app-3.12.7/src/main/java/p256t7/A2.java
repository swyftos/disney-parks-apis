package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.main.eat.RecommendFoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: CustomRecommendFoodsCardListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A2 extends AbstractC5121z2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f51910A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f51911B = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f51912z;

    public A2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f51910A, f51911B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51912z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51912z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51912z = 1L;
        }
        y();
    }

    private A2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ScrollingPagerIndicator) objArr[2], (RecommendFoodsCardView) objArr[1], (RecyclerView) objArr[0]);
        this.f51912z = -1L;
        this.f54419w.setTag(null);
        this.f54420x.setTag(null);
        this.f54421y.setTag(null);
        C(viewArr);
        r();
    }
}
