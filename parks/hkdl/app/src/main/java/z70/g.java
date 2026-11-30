package z70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.airbnb.lottie.LottieAnimationView;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g implements s9.a {
    public final LinearLayout bulletSection;
    public final CardView cardContent;
    public final ConstraintLayout container;
    public final LinearLayout extraSpace;
    public final LottieAnimationView imageView;
    public final View pullUpView;
    public final LinearLayout quoteSection;
    public final TextView quoteTitle;
    private final NestedScrollView rootView;
    public final TextView title;

    private g(NestedScrollView nestedScrollView, LinearLayout linearLayout, CardView cardView, ConstraintLayout constraintLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, View view, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.rootView = nestedScrollView;
        this.bulletSection = linearLayout;
        this.cardContent = cardView;
        this.container = constraintLayout;
        this.extraSpace = linearLayout2;
        this.imageView = lottieAnimationView;
        this.pullUpView = view;
        this.quoteSection = linearLayout3;
        this.quoteTitle = textView;
        this.title = textView2;
    }

    public static g a(View view) {
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        LottieAnimationView lottieAnimationViewA;
        View viewA;
        int i = j70.g.bullet_section;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null && (cardViewA = s9.b.a(view, (i = j70.g.card_content))) != null && (constraintLayoutA = s9.b.a(view, (i = j70.g.container))) != null) {
            i = j70.g.extraSpace;
            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
            if (linearLayout2 != null && (lottieAnimationViewA = s9.b.a(view, (i = j70.g.image_view))) != null && (viewA = s9.b.a(view, (i = j70.g.pull_up_view))) != null) {
                i = j70.g.quote_section;
                LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                if (linearLayout3 != null) {
                    i = j70.g.quoteTitle;
                    TextView textView = (TextView) s9.b.a(view, i);
                    if (textView != null) {
                        i = j70.g.title;
                        TextView textView2 = (TextView) s9.b.a(view, i);
                        if (textView2 != null) {
                            return new g((NestedScrollView) view, linearLayout, cardViewA, constraintLayoutA, linearLayout2, lottieAnimationViewA, viewA, linearLayout3, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static g d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.template_recommendar_why_this, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
