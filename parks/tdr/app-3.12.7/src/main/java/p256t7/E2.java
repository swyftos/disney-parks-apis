package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.main.buy.RecommendGoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: CustomRecommendGoodsCardListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E2 extends D2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52045A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52046B = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52047z;

    public E2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f52045A, f52046B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52047z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52047z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52047z = 1L;
        }
        y();
    }

    private E2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ScrollingPagerIndicator) objArr[2], (RecommendGoodsCardView) objArr[1], (RecyclerView) objArr[0]);
        this.f52047z = -1L;
        this.f52003w.setTag(null);
        this.f52004x.setTag(null);
        this.f52005y.setTag(null);
        C(viewArr);
        r();
    }
}
