package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: x7.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyDataUtilizationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2149v7 extends ViewDataBinding {
    public final RecyclerView w;
    public final ScrollingPagerIndicator x;
    public final TextView y;

    protected AbstractC2149v7(Object obj, View view, int i, RecyclerView recyclerView, ScrollingPagerIndicator scrollingPagerIndicator, TextView textView) {
        super(obj, view, i);
        this.w = recyclerView;
        this.x = scrollingPagerIndicator;
        this.y = textView;
    }
}
