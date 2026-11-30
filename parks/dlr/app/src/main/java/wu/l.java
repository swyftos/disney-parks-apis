package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class l implements z9.a {
    public final View guestListDividerView;
    public final RecyclerView guestMediaRecyclerView;
    public final TextView guestNameTextView;
    public final FrameLayout productMenuContainer;
    public final ImageView productMenuRoundBackground;
    private final FrameLayout rootView;

    private l(FrameLayout frameLayout, View view, RecyclerView recyclerView, TextView textView, FrameLayout frameLayout2, ImageView imageView) {
        this.rootView = frameLayout;
        this.guestListDividerView = view;
        this.guestMediaRecyclerView = recyclerView;
        this.guestNameTextView = textView;
        this.productMenuContainer = frameLayout2;
        this.productMenuRoundBackground = imageView;
    }

    public static l a(View view) {
        RecyclerView recyclerViewA;
        int i = gu.l.guestListDividerView;
        View viewA = z9.b.a(view, i);
        if (viewA != null && (recyclerViewA = z9.b.a(view, (i = gu.l.guestMediaRecyclerView))) != null) {
            i = gu.l.guestNameTextView;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = gu.l.productMenuRoundBackground;
                ImageView imageView = (ImageView) z9.b.a(view, i);
                if (imageView != null) {
                    return new l(frameLayout, viewA, recyclerViewA, textView, frameLayout, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static l c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_media_type_menu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
