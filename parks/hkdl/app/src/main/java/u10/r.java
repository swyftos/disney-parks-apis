package u10;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import w00.k6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r implements s9.a {
    public final Guideline avatarBarrier;
    public final ImageView avatarImage;
    private final RelativeLayout rootView;
    public final ConstraintLayout userDataContainer;
    public final TextView userName;
    public final TextView welcomeText;

    private r(RelativeLayout relativeLayout, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.avatarBarrier = guideline;
        this.avatarImage = imageView;
        this.userDataContainer = constraintLayout;
        this.userName = textView;
        this.welcomeText = textView2;
    }

    public static r a(View view) {
        ConstraintLayout constraintLayoutA;
        int i = k6.avatar_barrier;
        Guideline guidelineA = s9.b.a(view, i);
        if (guidelineA != null) {
            i = k6.avatarImage;
            ImageView imageView = (ImageView) s9.b.a(view, i);
            if (imageView != null && (constraintLayoutA = s9.b.a(view, (i = k6.userDataContainer))) != null) {
                i = k6.userName;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = k6.welcome_text;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        return new r((RelativeLayout) view, guidelineA, imageView, constraintLayoutA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
