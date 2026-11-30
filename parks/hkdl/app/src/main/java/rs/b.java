package rs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements s9.a {
    public final CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
    public final RelativeLayout menuBar;
    private final RelativeLayout rootView;

    private b(RelativeLayout relativeLayout, CategoryAndFiltersSelectorView categoryAndFiltersSelectorView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.categoryAndFiltersSelectorView = categoryAndFiltersSelectorView;
        this.menuBar = relativeLayout2;
    }

    public static b a(View view) {
        int i = j2.categoryAndFiltersSelectorView;
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView = (CategoryAndFiltersSelectorView) s9.b.a(view, i);
        if (categoryAndFiltersSelectorView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new b(relativeLayout, categoryAndFiltersSelectorView, relativeLayout);
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.finder_header_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
