package e50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c50.j;
import c50.k;

/* JADX INFO: loaded from: classes22.dex */
public final class d implements z9.a {
    public final TextView allParksIcon;
    public final TextView allParksIconTwo;
    public final TextView expandIconLeft;
    public final TextView expandIconRight;
    public final TextView expandText;
    public final TextView iconFriendsFamily;
    public final TextView iconLinkExistingReservation;
    private final ConstraintLayout rootView;
    public final TextView tvDisclaimerBullet1;
    public final TextView tvDisclaimerBullet2;
    public final TextView tvDisclaimerBullet3;
    public final TextView tvDisclaimerBullet4;
    public final TextView tvDisclaimerBullet5;
    public final TextView tvQrDisclaimer1;
    public final TextView tvQrDisclaimer2;
    public final TextView tvQrDisclaimer3;
    public final TextView tvQrDisclaimer4;
    public final TextView tvQrDisclaimer5;
    public final TextView tvQrDisclamer6;

    private d(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18) {
        this.rootView = constraintLayout;
        this.allParksIcon = textView;
        this.allParksIconTwo = textView2;
        this.expandIconLeft = textView3;
        this.expandIconRight = textView4;
        this.expandText = textView5;
        this.iconFriendsFamily = textView6;
        this.iconLinkExistingReservation = textView7;
        this.tvDisclaimerBullet1 = textView8;
        this.tvDisclaimerBullet2 = textView9;
        this.tvDisclaimerBullet3 = textView10;
        this.tvDisclaimerBullet4 = textView11;
        this.tvDisclaimerBullet5 = textView12;
        this.tvQrDisclaimer1 = textView13;
        this.tvQrDisclaimer2 = textView14;
        this.tvQrDisclaimer3 = textView15;
        this.tvQrDisclaimer4 = textView16;
        this.tvQrDisclaimer5 = textView17;
        this.tvQrDisclamer6 = textView18;
    }

    public static d a(View view) {
        int i = j.all_parks_icon;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = j.all_parks_icon_two;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = j.expand_icon_left;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = j.expand_icon_right;
                    TextView textView4 = (TextView) z9.b.a(view, i);
                    if (textView4 != null) {
                        i = j.expand_text;
                        TextView textView5 = (TextView) z9.b.a(view, i);
                        if (textView5 != null) {
                            i = j.icon_friends_family;
                            TextView textView6 = (TextView) z9.b.a(view, i);
                            if (textView6 != null) {
                                i = j.icon_link_existing_reservation;
                                TextView textView7 = (TextView) z9.b.a(view, i);
                                if (textView7 != null) {
                                    i = j.tv_disclaimer_bullet_1;
                                    TextView textView8 = (TextView) z9.b.a(view, i);
                                    if (textView8 != null) {
                                        i = j.tv_disclaimer_bullet_2;
                                        TextView textView9 = (TextView) z9.b.a(view, i);
                                        if (textView9 != null) {
                                            i = j.tv_disclaimer_bullet_3;
                                            TextView textView10 = (TextView) z9.b.a(view, i);
                                            if (textView10 != null) {
                                                i = j.tv_disclaimer_bullet_4;
                                                TextView textView11 = (TextView) z9.b.a(view, i);
                                                if (textView11 != null) {
                                                    i = j.tv_disclaimer_bullet_5;
                                                    TextView textView12 = (TextView) z9.b.a(view, i);
                                                    if (textView12 != null) {
                                                        i = j.tv_qr_disclaimer1;
                                                        TextView textView13 = (TextView) z9.b.a(view, i);
                                                        if (textView13 != null) {
                                                            i = j.tv_qr_disclaimer2;
                                                            TextView textView14 = (TextView) z9.b.a(view, i);
                                                            if (textView14 != null) {
                                                                i = j.tv_qr_disclaimer3;
                                                                TextView textView15 = (TextView) z9.b.a(view, i);
                                                                if (textView15 != null) {
                                                                    i = j.tv_qr_disclaimer4;
                                                                    TextView textView16 = (TextView) z9.b.a(view, i);
                                                                    if (textView16 != null) {
                                                                        i = j.tv_qr_disclaimer5;
                                                                        TextView textView17 = (TextView) z9.b.a(view, i);
                                                                        if (textView17 != null) {
                                                                            i = j.tv_qr_disclamer6;
                                                                            TextView textView18 = (TextView) z9.b.a(view, i);
                                                                            if (textView18 != null) {
                                                                                return new d((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(k.expandable_text_view_icons, viewGroup, false);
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
