package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.main.buy.RecommendGoodsCardView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: CustomRecommendGoodsCardListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class G2 extends F2 {
    private static final ViewDataBinding.i A = null;
    private static final SparseIntArray B = null;
    private long z;

    public G2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, A, B));
    }

    protected void h() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.z = 1L;
        }
        y();
    }

    private G2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ScrollingPagerIndicator) objArr[2], (RecommendGoodsCardView) objArr[1], (RecyclerView) objArr[0]);
        this.z = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        C(viewArr);
        r();
    }
}
