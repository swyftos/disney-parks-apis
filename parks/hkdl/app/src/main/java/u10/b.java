package u10;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import w00.k6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements s9.a {
    public final ImageView avatarImgvw;
    public final LottieAnimationView badge1;
    public final LottieAnimationView badge2;
    public final LottieAnimationView centerImageView;
    public final TextView contextualMessage;
    public final LottieAnimationView headerImgvw;
    public final LottieAnimationView headerLogo;
    public final LottieAnimationView loading;
    public final FrameLayout mapClick;
    public final FrameLayout mapContainer;
    public final RelativeLayout mapWrapper;
    private final View rootView;
    public final View salutationAccessibility;
    public final View salutationBg;
    public final Group salutationGroup;
    public final TextView salutationHeader;
    public final TextView salutationName;
    public final ConstraintLayout themeableHeaderContainer;

    private b(View view, ImageView imageView, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, LottieAnimationView lottieAnimationView3, TextView textView, LottieAnimationView lottieAnimationView4, LottieAnimationView lottieAnimationView5, LottieAnimationView lottieAnimationView6, FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, View view2, View view3, Group group, TextView textView2, TextView textView3, ConstraintLayout constraintLayout) {
        this.rootView = view;
        this.avatarImgvw = imageView;
        this.badge1 = lottieAnimationView;
        this.badge2 = lottieAnimationView2;
        this.centerImageView = lottieAnimationView3;
        this.contextualMessage = textView;
        this.headerImgvw = lottieAnimationView4;
        this.headerLogo = lottieAnimationView5;
        this.loading = lottieAnimationView6;
        this.mapClick = frameLayout;
        this.mapContainer = frameLayout2;
        this.mapWrapper = relativeLayout;
        this.salutationAccessibility = view2;
        this.salutationBg = view3;
        this.salutationGroup = group;
        this.salutationHeader = textView2;
        this.salutationName = textView3;
        this.themeableHeaderContainer = constraintLayout;
    }

    public static b a(View view) {
        LottieAnimationView lottieAnimationViewA;
        LottieAnimationView lottieAnimationViewA2;
        LottieAnimationView lottieAnimationViewA3;
        LottieAnimationView lottieAnimationViewA4;
        LottieAnimationView lottieAnimationViewA5;
        LottieAnimationView lottieAnimationViewA6;
        View viewA;
        View viewA2;
        Group groupA;
        ConstraintLayout constraintLayoutA;
        int i = k6.avatar_imgvw;
        ImageView imageView = (ImageView) s9.b.a(view, i);
        if (imageView != null && (lottieAnimationViewA = s9.b.a(view, (i = k6.badge1))) != null && (lottieAnimationViewA2 = s9.b.a(view, (i = k6.badge2))) != null && (lottieAnimationViewA3 = s9.b.a(view, (i = k6.centerImageView))) != null) {
            i = k6.contextualMessage;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (lottieAnimationViewA4 = s9.b.a(view, (i = k6.header_imgvw))) != null && (lottieAnimationViewA5 = s9.b.a(view, (i = k6.headerLogo))) != null && (lottieAnimationViewA6 = s9.b.a(view, (i = k6.loading))) != null) {
                i = k6.mapClick;
                FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                if (frameLayout != null) {
                    i = k6.mapContainer;
                    FrameLayout frameLayout2 = (FrameLayout) s9.b.a(view, i);
                    if (frameLayout2 != null) {
                        i = k6.mapWrapper;
                        RelativeLayout relativeLayout = (RelativeLayout) s9.b.a(view, i);
                        if (relativeLayout != null && (viewA = s9.b.a(view, (i = k6.salutation_accessibility))) != null && (viewA2 = s9.b.a(view, (i = k6.salutation_bg))) != null && (groupA = s9.b.a(view, (i = k6.salutation_group))) != null) {
                            i = k6.salutation_header;
                            TextView textView2 = (TextView) s9.b.a(view, i);
                            if (textView2 != null) {
                                i = k6.salutation_name;
                                TextView textView3 = (TextView) s9.b.a(view, i);
                                if (textView3 != null && (constraintLayoutA = s9.b.a(view, (i = k6.themeableHeaderContainer))) != null) {
                                    return new b(view, imageView, lottieAnimationViewA, lottieAnimationViewA2, lottieAnimationViewA3, textView, lottieAnimationViewA4, lottieAnimationViewA5, lottieAnimationViewA6, frameLayout, frameLayout2, relativeLayout, viewA, viewA2, groupA, textView2, textView3, constraintLayoutA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public View getRoot() {
        return this.rootView;
    }
}
