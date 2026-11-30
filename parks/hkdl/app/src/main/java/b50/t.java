package b50;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.ui.utils.LockSwipeViewPager;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class t implements s9.a {
    public final TextView fragmentNameDisplay;
    public final FrameLayout problemFragmentContainer;
    private final ConstraintLayout rootView;
    public final LockSwipeViewPager viewPager;

    private t(ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout, LockSwipeViewPager lockSwipeViewPager) {
        this.rootView = constraintLayout;
        this.fragmentNameDisplay = textView;
        this.problemFragmentContainer = frameLayout;
        this.viewPager = lockSwipeViewPager;
    }

    public static t a(View view) {
        int i = b40.f.fragment_name_display;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = b40.f.problem_fragment_container;
            FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
            if (frameLayout != null) {
                i = b40.f.view_pager;
                LockSwipeViewPager lockSwipeViewPager = (LockSwipeViewPager) s9.b.a(view, i);
                if (lockSwipeViewPager != null) {
                    return new t((ConstraintLayout) view, textView, frameLayout, lockSwipeViewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
