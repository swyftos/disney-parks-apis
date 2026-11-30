package p60;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import n60.c;
import n60.d;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a implements s9.a {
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
        RecyclerView recyclerViewA;
        int i = c.header;
        SnowballHeader snowballHeader = (SnowballHeader) b.a(view, i);
        if (snowballHeader != null) {
            i = c.loading_progress;
            Loader loader = (Loader) b.a(view, i);
            if (loader != null && (recyclerViewA = b.a(view, (i = c.notification_preference_recycler))) != null) {
                return new a((LinearLayout) view, snowballHeader, loader, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(d.fragment_subscription_lists_preferences, viewGroup, false);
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
