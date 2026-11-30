package p70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import h70.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class d implements z9.a {
    public final View confirmationBackground;
    public final TextView confirmationLabel;
    public final ConstraintLayout grayConfirmationContainer;
    public final FrameLayout grayRectangle;
    public final TextView iconConfirmation;
    public final TextView lookingTextView;
    private final ConstraintLayout rootView;
    public final LinearLayout scannerFragmentContainer;
    public final FrameLayout scannerFrameLayout;

    private d(ConstraintLayout constraintLayout, View view, TextView textView, ConstraintLayout constraintLayout2, FrameLayout frameLayout, TextView textView2, TextView textView3, LinearLayout linearLayout, FrameLayout frameLayout2) {
        this.rootView = constraintLayout;
        this.confirmationBackground = view;
        this.confirmationLabel = textView;
        this.grayConfirmationContainer = constraintLayout2;
        this.grayRectangle = frameLayout;
        this.iconConfirmation = textView2;
        this.lookingTextView = textView3;
        this.scannerFragmentContainer = linearLayout;
        this.scannerFrameLayout = frameLayout2;
    }

    public static d a(View view) {
        ConstraintLayout constraintLayoutA;
        int i = h70.g.confirmationBackground;
        View viewA = z9.b.a(view, i);
        if (viewA != null) {
            i = h70.g.confirmationLabel;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (constraintLayoutA = z9.b.a(view, (i = h70.g.grayConfirmationContainer))) != null) {
                i = h70.g.grayRectangle;
                FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                if (frameLayout != null) {
                    i = h70.g.iconConfirmation;
                    TextView textView2 = (TextView) z9.b.a(view, i);
                    if (textView2 != null) {
                        i = h70.g.lookingTextView;
                        TextView textView3 = (TextView) z9.b.a(view, i);
                        if (textView3 != null) {
                            i = h70.g.scannerFragmentContainer;
                            LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                            if (linearLayout != null) {
                                i = h70.g.scanner_frame_layout;
                                FrameLayout frameLayout2 = (FrameLayout) z9.b.a(view, i);
                                if (frameLayout2 != null) {
                                    return new d((ConstraintLayout) view, viewA, textView, constraintLayoutA, frameLayout, textView2, textView3, linearLayout, frameLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.fragment_scan_linking_hub, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
