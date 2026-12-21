package p256t7;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.photo.list.largethumbnail.LargeThumbnailRecyclerView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: ListItemPhotoListLargeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class L7 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ScrollingPagerIndicator f52398w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LargeThumbnailRecyclerView f52399x;

    protected L7(Object obj, View view, int i10, ScrollingPagerIndicator scrollingPagerIndicator, LargeThumbnailRecyclerView largeThumbnailRecyclerView) {
        super(obj, view, i10);
        this.f52398w = scrollingPagerIndicator;
        this.f52399x = largeThumbnailRecyclerView;
    }
}
