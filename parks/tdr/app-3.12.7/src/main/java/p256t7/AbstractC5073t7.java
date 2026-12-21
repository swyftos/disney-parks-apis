package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: renamed from: t7.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyDataUtilizationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5073t7 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f54129w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ScrollingPagerIndicator f54130x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f54131y;

    protected AbstractC5073t7(Object obj, View view, int i10, RecyclerView recyclerView, ScrollingPagerIndicator scrollingPagerIndicator, TextView textView) {
        super(obj, view, i10);
        this.f54129w = recyclerView;
        this.f54130x = scrollingPagerIndicator;
        this.f54131y = textView;
    }
}
