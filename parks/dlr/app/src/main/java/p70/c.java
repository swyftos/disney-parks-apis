package p70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import h70.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class c implements z9.a {
    public final LinearLayout bannerContent;
    public final TextView bannerMessage;
    public final TextView bannerTitle;
    public final LinearLayout buttonContainer;
    public final ImageButton dismissBannerButton;
    public final ImageButton refreshBannerButton;
    private final RelativeLayout rootView;

    private c(RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, ImageButton imageButton, ImageButton imageButton2) {
        this.rootView = relativeLayout;
        this.bannerContent = linearLayout;
        this.bannerMessage = textView;
        this.bannerTitle = textView2;
        this.buttonContainer = linearLayout2;
        this.dismissBannerButton = imageButton;
        this.refreshBannerButton = imageButton2;
    }

    public static c a(View view) {
        int i = h70.g.banner_content;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = h70.g.banner_message;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = h70.g.banner_title;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = h70.g.button_container;
                    LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout2 != null) {
                        i = h70.g.dismiss_banner_button;
                        ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                        if (imageButton != null) {
                            i = h70.g.refresh_banner_button;
                            ImageButton imageButton2 = (ImageButton) z9.b.a(view, i);
                            if (imageButton2 != null) {
                                return new c((RelativeLayout) view, linearLayout, textView, textView2, linearLayout2, imageButton, imageButton2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.fragment_error_banner, viewGroup, false);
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
