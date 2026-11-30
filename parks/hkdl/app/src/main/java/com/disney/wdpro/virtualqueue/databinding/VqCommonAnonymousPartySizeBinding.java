package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqCommonAnonymousPartySizeBinding implements a {
    public final TextView instructionalText;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final TextView totalGuestsHeader;
    public final TextView totalGuestsMinusIcon;
    public final TextView totalGuestsPlusIcon;
    public final TextView totalGuestsText;
    public final LinearLayout totalGuestsWarningContainer;
    public final TextView totalGuestsWarningIcon;
    public final TextView totalGuestsWarningText;
    public final TextView txtAnonQueueName;

    private VqCommonAnonymousPartySizeBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, LinearLayout linearLayout3, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = linearLayout;
        this.instructionalText = textView;
        this.sectionHeader = linearLayout2;
        this.totalGuestsHeader = textView2;
        this.totalGuestsMinusIcon = textView3;
        this.totalGuestsPlusIcon = textView4;
        this.totalGuestsText = textView5;
        this.totalGuestsWarningContainer = linearLayout3;
        this.totalGuestsWarningIcon = textView6;
        this.totalGuestsWarningText = textView7;
        this.txtAnonQueueName = textView8;
    }

    public static VqCommonAnonymousPartySizeBinding bind(View view) {
        int i = R.id.instructionalText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.totalGuestsHeader;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.totalGuestsMinusIcon;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.totalGuestsPlusIcon;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.totalGuestsText;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.totalGuestsWarningContainer;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.totalGuestsWarningIcon;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.totalGuestsWarningText;
                                    TextView textView7 = (TextView) b.a(view, i);
                                    if (textView7 != null) {
                                        i = R.id.txtAnonQueueName;
                                        TextView textView8 = (TextView) b.a(view, i);
                                        if (textView8 != null) {
                                            return new VqCommonAnonymousPartySizeBinding(linearLayout, textView, linearLayout, textView2, textView3, textView4, textView5, linearLayout2, textView6, textView7, textView8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCommonAnonymousPartySizeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonAnonymousPartySizeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_anonymous_party_size, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
