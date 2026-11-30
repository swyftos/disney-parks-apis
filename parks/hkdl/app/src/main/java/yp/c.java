package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements s9.a {
    public final Button closeButton;
    public final TextView errorIconTextView;
    public final ImageView errorImageView;
    public final TextView headerTextView;
    private final RelativeLayout rootView;
    public final TextView subHeaderTextView;
    public final Button viewMoreRestaurantsButton;

    private c(RelativeLayout relativeLayout, Button button, TextView textView, ImageView imageView, TextView textView2, TextView textView3, Button button2) {
        this.rootView = relativeLayout;
        this.closeButton = button;
        this.errorIconTextView = textView;
        this.errorImageView = imageView;
        this.headerTextView = textView2;
        this.subHeaderTextView = textView3;
        this.viewMoreRestaurantsButton = button2;
    }

    public static c a(View view) {
        int i = op.d.closeButton;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = op.d.errorIconTextView;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = op.d.errorImageView;
                ImageView imageView = (ImageView) s9.b.a(view, i);
                if (imageView != null) {
                    i = op.d.headerTextView;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = op.d.subHeaderTextView;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = op.d.viewMoreRestaurantsButton;
                            Button button2 = (Button) s9.b.a(view, i);
                            if (button2 != null) {
                                return new c((RelativeLayout) view, button, textView, imageView, textView2, textView3, button2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.dine_check_in_error_fragment, viewGroup, false);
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
