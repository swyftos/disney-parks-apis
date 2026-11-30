package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ExperiencesNotFoundMenuFragmentBinding implements a {
    public final LinearLayout calendarErrorBlock;
    public final Button closeButton;
    public final TextView errorDescription;
    public final TextView errorTitle;
    private final LinearLayout rootView;
    public final Button tryAgainButton;

    private ExperiencesNotFoundMenuFragmentBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, TextView textView, TextView textView2, Button button2) {
        this.rootView = linearLayout;
        this.calendarErrorBlock = linearLayout2;
        this.closeButton = button;
        this.errorDescription = textView;
        this.errorTitle = textView2;
        this.tryAgainButton = button2;
    }

    public static ExperiencesNotFoundMenuFragmentBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.close_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.error_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.error_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.try_again_button;
                    Button button2 = (Button) b.a(view, i);
                    if (button2 != null) {
                        return new ExperiencesNotFoundMenuFragmentBinding(linearLayout, linearLayout, button, textView, textView2, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ExperiencesNotFoundMenuFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ExperiencesNotFoundMenuFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.experiences_not_found_menu_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
