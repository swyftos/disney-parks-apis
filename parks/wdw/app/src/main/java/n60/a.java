package n60;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import l60.e;
import l60.f;
import z9.b;

/* JADX INFO: loaded from: classes26.dex */
public final class a implements z9.a {
    public final SnowballHeader header;
    public final Loader loadingProgress;
    public final RecyclerView notificationPreferenceRecycler;
    private final LinearLayout rootView;

    private a(LinearLayout linearLayout, SnowballHeader snowballHeader, Loader loader, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.header = snowballHeader;
        this.loadingProgress = loader;
        this.notificationPreferenceRecycler = recyclerView;
    }

    public static a a(View view) {
        Loader loaderA;
        RecyclerView recyclerViewA;
        int i = e.header;
        SnowballHeader snowballHeaderA = b.a(view, i);
        if (snowballHeaderA == null || (loaderA = b.a(view, (i = e.loading_progress))) == null || (recyclerViewA = b.a(view, (i = e.notification_preference_recycler))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new a((LinearLayout) view, snowballHeaderA, loaderA, recyclerViewA);
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(f.fragment_subscription_lists_preferences, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
