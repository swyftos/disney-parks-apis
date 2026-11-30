package bo;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;

/* JADX INFO: loaded from: classes35.dex */
public final class d implements z9.a {
    public final FrameLayout baymaxListFragmentContainer;
    public final RelativeLayout finderListLoader;
    public final RecyclerView finderListView;
    public final LinearLayout noResultsView;
    private final FrameLayout rootView;
    public final TextView viewNoResultsSubtitle;
    public final TextView viewNoResultsTitle;

    private d(FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, RecyclerView recyclerView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.baymaxListFragmentContainer = frameLayout2;
        this.finderListLoader = relativeLayout;
        this.finderListView = recyclerView;
        this.noResultsView = linearLayout;
        this.viewNoResultsSubtitle = textView;
        this.viewNoResultsTitle = textView2;
    }

    public static d a(View view) {
        RecyclerView recyclerViewA;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = j2.finderListLoader;
        RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
        if (relativeLayout != null && (recyclerViewA = z9.b.a(view, (i = j2.finderListView))) != null) {
            i = j2.noResultsView;
            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
            if (linearLayout != null) {
                i = j2.view_no_results_subtitle;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    i = j2.view_no_results_title;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        return new d(frameLayout, frameLayout, relativeLayout, recyclerViewA, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
