package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.views.GlueTextView;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements z9.a {
    public final GlueTextView categorySelectHeader;
    public final RelativeLayout childAnimationContainer;
    public final TextView closeButton;
    public final RecyclerView facilityTypeList;
    public final FrameLayout filterDismissLayout;
    public final LinearLayout listSelectorContainer;
    public final FrameLayout menuBarContainer;
    private final RelativeLayout rootView;

    private e(RelativeLayout relativeLayout, GlueTextView glueTextView, RelativeLayout relativeLayout2, TextView textView, RecyclerView recyclerView, FrameLayout frameLayout, LinearLayout linearLayout, FrameLayout frameLayout2) {
        this.rootView = relativeLayout;
        this.categorySelectHeader = glueTextView;
        this.childAnimationContainer = relativeLayout2;
        this.closeButton = textView;
        this.facilityTypeList = recyclerView;
        this.filterDismissLayout = frameLayout;
        this.listSelectorContainer = linearLayout;
        this.menuBarContainer = frameLayout2;
    }

    public static e a(View view) {
        RecyclerView recyclerViewA;
        int i = j2.categorySelectHeader;
        GlueTextView glueTextViewA = z9.b.a(view, i);
        if (glueTextViewA != null) {
            i = j2.childAnimationContainer;
            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
            if (relativeLayout != null) {
                i = j2.closeButton;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null && (recyclerViewA = z9.b.a(view, (i = j2.facilityTypeList))) != null) {
                    i = j2.filterDismissLayout;
                    FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                    if (frameLayout != null) {
                        i = j2.listSelectorContainer;
                        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                        if (linearLayout != null) {
                            i = j2.menuBarContainer;
                            FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
                            if (frameLayout2 != null) {
                                return new e((RelativeLayout) view, glueTextViewA, relativeLayout, textView, recyclerViewA, frameLayout, linearLayout, frameLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.fragment_category_selection, viewGroup, false);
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
