package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class CustomExpandableContentParagraphBinding implements a {
    public final TextView allParksIcon;
    public final TextView allParksIconTwo;
    public final TextView expandText;
    public final ConstraintLayout expandableCopyTxt;
    public final TextView iconFriendsFamily;
    public final TextView iconLinkExistingReservation;
    private final ConstraintLayout rootView;
    public final GlueTextView tvDisclaimerBullet1;
    public final GlueTextView tvDisclaimerBullet2;
    public final GlueTextView tvDisclaimerBullet3;
    public final GlueTextView tvDisclaimerBullet4;
    public final GlueTextView tvDisclaimerBullet5;
    public final GlueTextView tvQrDisclaimer1;
    public final GlueTextView tvQrDisclaimer2;
    public final GlueTextView tvQrDisclaimer3;
    public final GlueTextView tvQrDisclaimer4;
    public final GlueTextView tvQrDisclaimer5;
    public final GlueTextView tvQrDisclamer6;

    private CustomExpandableContentParagraphBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, TextView textView4, TextView textView5, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, GlueTextView glueTextView4, GlueTextView glueTextView5, GlueTextView glueTextView6, GlueTextView glueTextView7, GlueTextView glueTextView8, GlueTextView glueTextView9, GlueTextView glueTextView10, GlueTextView glueTextView11) {
        this.rootView = constraintLayout;
        this.allParksIcon = textView;
        this.allParksIconTwo = textView2;
        this.expandText = textView3;
        this.expandableCopyTxt = constraintLayout2;
        this.iconFriendsFamily = textView4;
        this.iconLinkExistingReservation = textView5;
        this.tvDisclaimerBullet1 = glueTextView;
        this.tvDisclaimerBullet2 = glueTextView2;
        this.tvDisclaimerBullet3 = glueTextView3;
        this.tvDisclaimerBullet4 = glueTextView4;
        this.tvDisclaimerBullet5 = glueTextView5;
        this.tvQrDisclaimer1 = glueTextView6;
        this.tvQrDisclaimer2 = glueTextView7;
        this.tvQrDisclaimer3 = glueTextView8;
        this.tvQrDisclaimer4 = glueTextView9;
        this.tvQrDisclaimer5 = glueTextView10;
        this.tvQrDisclamer6 = glueTextView11;
    }

    public static CustomExpandableContentParagraphBinding bind(View view) {
        int i = R.id.all_parks_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.all_parks_icon_two;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.expand_text;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.icon_friends_family;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.icon_link_existing_reservation;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.tv_disclaimer_bullet_1;
                            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                            if (glueTextView != null) {
                                i = R.id.tv_disclaimer_bullet_2;
                                GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                                if (glueTextView2 != null) {
                                    i = R.id.tv_disclaimer_bullet_3;
                                    GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                                    if (glueTextView3 != null) {
                                        i = R.id.tv_disclaimer_bullet_4;
                                        GlueTextView glueTextView4 = (GlueTextView) b.a(view, i);
                                        if (glueTextView4 != null) {
                                            i = R.id.tv_disclaimer_bullet_5;
                                            GlueTextView glueTextView5 = (GlueTextView) b.a(view, i);
                                            if (glueTextView5 != null) {
                                                i = R.id.tv_qr_disclaimer1;
                                                GlueTextView glueTextView6 = (GlueTextView) b.a(view, i);
                                                if (glueTextView6 != null) {
                                                    i = R.id.tv_qr_disclaimer2;
                                                    GlueTextView glueTextView7 = (GlueTextView) b.a(view, i);
                                                    if (glueTextView7 != null) {
                                                        i = R.id.tv_qr_disclaimer3;
                                                        GlueTextView glueTextView8 = (GlueTextView) b.a(view, i);
                                                        if (glueTextView8 != null) {
                                                            i = R.id.tv_qr_disclaimer4;
                                                            GlueTextView glueTextView9 = (GlueTextView) b.a(view, i);
                                                            if (glueTextView9 != null) {
                                                                i = R.id.tv_qr_disclaimer5;
                                                                GlueTextView glueTextView10 = (GlueTextView) b.a(view, i);
                                                                if (glueTextView10 != null) {
                                                                    i = R.id.tv_qr_disclamer6;
                                                                    GlueTextView glueTextView11 = (GlueTextView) b.a(view, i);
                                                                    if (glueTextView11 != null) {
                                                                        return new CustomExpandableContentParagraphBinding(constraintLayout, textView, textView2, textView3, constraintLayout, textView4, textView5, glueTextView, glueTextView2, glueTextView3, glueTextView4, glueTextView5, glueTextView6, glueTextView7, glueTextView8, glueTextView9, glueTextView10, glueTextView11);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomExpandableContentParagraphBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomExpandableContentParagraphBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_expandable_content_paragraph, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
