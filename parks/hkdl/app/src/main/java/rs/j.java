package rs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements s9.a {
    public final TextView categoriesListCounter;
    public final TextView categoriesListTitle;
    public final LinearLayout categoryHeaderContainer;
    public final RelativeLayout categoryNameAndCounterContainer;
    public final TextView closeButton;
    public final RelativeLayout curatedMapCloseButton;
    public final ImageView curatedMapCloseButtonShadow;
    public final LinearLayout mapListFragmentContainer;
    public final VistaRadialLoader mapListLoader;
    public final RelativeLayout mapListLoaderContainer;
    public final RecyclerView mapListView;
    public final LinearLayout noResultsView;
    private final LinearLayout rootView;
    public final TextView viewNoResultsSubtitle;
    public final TextView viewNoResultsTitle;

    private j(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView3, RelativeLayout relativeLayout2, ImageView imageView, LinearLayout linearLayout3, VistaRadialLoader vistaRadialLoader, RelativeLayout relativeLayout3, RecyclerView recyclerView, LinearLayout linearLayout4, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.categoriesListCounter = textView;
        this.categoriesListTitle = textView2;
        this.categoryHeaderContainer = linearLayout2;
        this.categoryNameAndCounterContainer = relativeLayout;
        this.closeButton = textView3;
        this.curatedMapCloseButton = relativeLayout2;
        this.curatedMapCloseButtonShadow = imageView;
        this.mapListFragmentContainer = linearLayout3;
        this.mapListLoader = vistaRadialLoader;
        this.mapListLoaderContainer = relativeLayout3;
        this.mapListView = recyclerView;
        this.noResultsView = linearLayout4;
        this.viewNoResultsSubtitle = textView4;
        this.viewNoResultsTitle = textView5;
    }

    public static j a(View view) {
        RecyclerView recyclerViewA;
        int i = j2.categoriesListCounter;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = j2.categoriesListTitle;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                i = j2.categoryHeaderContainer;
                LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                if (linearLayout != null) {
                    i = j2.categoryNameAndCounterContainer;
                    RelativeLayout relativeLayout = (RelativeLayout) s9.b.a(view, i);
                    if (relativeLayout != null) {
                        i = j2.closeButton;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = j2.curatedMapCloseButton;
                            RelativeLayout relativeLayout2 = (RelativeLayout) s9.b.a(view, i);
                            if (relativeLayout2 != null) {
                                i = j2.curatedMapCloseButtonShadow;
                                ImageView imageView = (ImageView) s9.b.a(view, i);
                                if (imageView != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) view;
                                    i = j2.mapListLoader;
                                    VistaRadialLoader vistaRadialLoaderA = s9.b.a(view, i);
                                    if (vistaRadialLoaderA != null) {
                                        i = j2.mapListLoaderContainer;
                                        RelativeLayout relativeLayout3 = (RelativeLayout) s9.b.a(view, i);
                                        if (relativeLayout3 != null && (recyclerViewA = s9.b.a(view, (i = j2.mapListView))) != null) {
                                            i = j2.noResultsView;
                                            LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = j2.view_no_results_subtitle;
                                                TextView textView4 = (TextView) s9.b.a(view, i);
                                                if (textView4 != null) {
                                                    i = j2.view_no_results_title;
                                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                                    if (textView5 != null) {
                                                        return new j(linearLayout2, textView, textView2, linearLayout, relativeLayout, textView3, relativeLayout2, imageView, linearLayout2, vistaRadialLoaderA, relativeLayout3, recyclerViewA, linearLayout3, textView4, textView5);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static j c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.fragment_map_list, viewGroup, false);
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
