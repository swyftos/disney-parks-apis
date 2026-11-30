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
public final class VqCreatePartyQueueNameBinding implements a {
    public final View bottomDivider;
    public final TextView heightRestrictions;
    public final LinearLayout howToEnter;
    public final TextView howToEnterDetail;
    public final TextView howToEnterTitle;
    public final TextView locatedAtTextView;
    public final TextView queueName;
    public final TextView queueParkTextView;
    public final TextView queueSubParkTextView;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final LinearLayout subParkContainer;
    public final TextView validOnText;
    public final TextView virtualQ;

    private VqCreatePartyQueueNameBinding(LinearLayout linearLayout, View view, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView8, TextView textView9) {
        this.rootView = linearLayout;
        this.bottomDivider = view;
        this.heightRestrictions = textView;
        this.howToEnter = linearLayout2;
        this.howToEnterDetail = textView2;
        this.howToEnterTitle = textView3;
        this.locatedAtTextView = textView4;
        this.queueName = textView5;
        this.queueParkTextView = textView6;
        this.queueSubParkTextView = textView7;
        this.sectionHeader = linearLayout3;
        this.subParkContainer = linearLayout4;
        this.validOnText = textView8;
        this.virtualQ = textView9;
    }

    public static VqCreatePartyQueueNameBinding bind(View view) {
        int i = R.id.bottomDivider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.heightRestrictions;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.howToEnter;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.howToEnterDetail;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.howToEnterTitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.locatedAtTextView;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.queueName;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.queueParkTextView;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.queueSubParkTextView;
                                        TextView textView7 = (TextView) b.a(view, i);
                                        if (textView7 != null) {
                                            LinearLayout linearLayout2 = (LinearLayout) view;
                                            i = R.id.subParkContainer;
                                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.validOnText;
                                                TextView textView8 = (TextView) b.a(view, i);
                                                if (textView8 != null) {
                                                    i = R.id.virtualQ;
                                                    TextView textView9 = (TextView) b.a(view, i);
                                                    if (textView9 != null) {
                                                        return new VqCreatePartyQueueNameBinding(linearLayout2, viewA, textView, linearLayout, textView2, textView3, textView4, textView5, textView6, textView7, linearLayout2, linearLayout3, textView8, textView9);
                                                    }
                                                }
                                            }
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

    public static VqCreatePartyQueueNameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCreatePartyQueueNameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_create_party_queue_name, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
