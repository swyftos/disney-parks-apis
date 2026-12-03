package p073x7;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.photo.list.largethumbnail.LargeThumbnailRecyclerView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: ListItemPhotoListLargeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class N7 extends ViewDataBinding {
    public final ScrollingPagerIndicator w;
    public final LargeThumbnailRecyclerView x;

    protected N7(Object obj, View view, int i, ScrollingPagerIndicator scrollingPagerIndicator, LargeThumbnailRecyclerView largeThumbnailRecyclerView) {
        super(obj, view, i);
        this.w = scrollingPagerIndicator;
        this.x = largeThumbnailRecyclerView;
    }
}
