package ro;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import com.disney.wdpro.support.widget.DrawerPillButton;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements z9.a {
    public final CoordinatorLayout bottomSheetContainer;
    public final DrawerPillButton buttonShowList;
    public final CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
    public final FrameLayout filterContent;
    public final TextView filterTitle;
    public final FrameLayout finderContent;
    public final FrameLayout listContainer;
    public final RelativeLayout menuBar;
    private final RelativeLayout rootView;

    private h(RelativeLayout relativeLayout, CoordinatorLayout coordinatorLayout, DrawerPillButton drawerPillButton, CategoryAndFiltersSelectorView categoryAndFiltersSelectorView, FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, FrameLayout frameLayout3, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.bottomSheetContainer = coordinatorLayout;
        this.buttonShowList = drawerPillButton;
        this.categoryAndFiltersSelectorView = categoryAndFiltersSelectorView;
        this.filterContent = frameLayout;
        this.filterTitle = textView;
        this.finderContent = frameLayout2;
        this.listContainer = frameLayout3;
        this.menuBar = relativeLayout2;
    }

    public static h a(View view) {
        DrawerPillButton drawerPillButtonA;
        int i = k2.bottomSheetContainer;
        CoordinatorLayout coordinatorLayoutA = z9.b.a(view, i);
        if (coordinatorLayoutA != null && (drawerPillButtonA = z9.b.a(view, (i = k2.button_show_list))) != null) {
            i = k2.categoryAndFiltersSelectorView;
            CategoryAndFiltersSelectorView categoryAndFiltersSelectorView = (CategoryAndFiltersSelectorView) z9.b.a(view, i);
            if (categoryAndFiltersSelectorView != null) {
                i = k2.filterContent;
                FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                if (frameLayout != null) {
                    i = k2.filterTitle;
                    TextView textView = (TextView) z9.b.a(view, i);
                    if (textView != null) {
                        i = k2.finderContent;
                        FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
                        if (frameLayout2 != null) {
                            i = k2.listContainer;
                            FrameLayout frameLayout3 = (FrameLayout) z9.b.a(view, i);
                            if (frameLayout3 != null) {
                                i = k2.menuBar;
                                RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
                                if (relativeLayout != null) {
                                    return new h((RelativeLayout) view, coordinatorLayoutA, drawerPillButtonA, categoryAndFiltersSelectorView, frameLayout, textView, frameLayout2, frameLayout3, relativeLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m2.fragment_finder_home, viewGroup, false);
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
