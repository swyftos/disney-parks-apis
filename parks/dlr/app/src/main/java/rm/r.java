package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class r implements z9.a {
    public final TextView dvicApprovalHeader;
    public final TextView dvicApprovalHeaderDisclaimer;
    public final TextView dvicApprovalText;
    public final LinearLayout dvicCardContainer;
    public final TextView dvicCardHolderNmTxtView;
    public final AppCompatImageView dvicCardImageHolder;
    public final TextView dvicCardIssuerTitle;
    public final LinearLayout dvicCardTileLayout;
    public final LinearLayout dvicDisplayOuterLayout;
    public final CheckBox dvicSaveCardToProfile;
    public final Button dvicSavePaymentCard;
    public final TextView dvicTokenTxtView;
    public final TextView dvicTokenTxtViewPrefix;
    public final TextView removeDvicButton;
    private final LinearLayout rootView;
    public final View separatorLine;

    private r(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2, TextView textView4, AppCompatImageView appCompatImageView, TextView textView5, LinearLayout linearLayout3, LinearLayout linearLayout4, CheckBox checkBox, Button button, TextView textView6, TextView textView7, TextView textView8, View view) {
        this.rootView = linearLayout;
        this.dvicApprovalHeader = textView;
        this.dvicApprovalHeaderDisclaimer = textView2;
        this.dvicApprovalText = textView3;
        this.dvicCardContainer = linearLayout2;
        this.dvicCardHolderNmTxtView = textView4;
        this.dvicCardImageHolder = appCompatImageView;
        this.dvicCardIssuerTitle = textView5;
        this.dvicCardTileLayout = linearLayout3;
        this.dvicDisplayOuterLayout = linearLayout4;
        this.dvicSaveCardToProfile = checkBox;
        this.dvicSavePaymentCard = button;
        this.dvicTokenTxtView = textView6;
        this.dvicTokenTxtViewPrefix = textView7;
        this.removeDvicButton = textView8;
        this.separatorLine = view;
    }

    public static r a(View view) {
        AppCompatImageView appCompatImageViewA;
        View viewA;
        int i = com.disney.wdpro.f.dvicApprovalHeader;
        TextView textView = (TextView) z9.b.a(view, i);
        if (textView != null) {
            i = com.disney.wdpro.f.dvicApprovalHeaderDisclaimer;
            TextView textView2 = (TextView) z9.b.a(view, i);
            if (textView2 != null) {
                i = com.disney.wdpro.f.dvicApprovalText;
                TextView textView3 = (TextView) z9.b.a(view, i);
                if (textView3 != null) {
                    i = com.disney.wdpro.f.dvicCardContainer;
                    LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout != null) {
                        i = com.disney.wdpro.f.dvicCardHolderNmTxtView;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null && (appCompatImageViewA = z9.b.a(view, (i = com.disney.wdpro.f.dvicCardImageHolder))) != null) {
                            i = com.disney.wdpro.f.dvicCardIssuerTitle;
                            TextView textView5 = (TextView) z9.b.a(view, i);
                            if (textView5 != null) {
                                i = com.disney.wdpro.f.dvicCardTileLayout;
                                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = com.disney.wdpro.f.dvicDisplayOuterLayout;
                                    LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = com.disney.wdpro.f.dvicSaveCardToProfile;
                                        CheckBox checkBox = (CheckBox) z9.b.a(view, i);
                                        if (checkBox != null) {
                                            i = com.disney.wdpro.f.dvicSavePaymentCard;
                                            Button button = (Button) z9.b.a(view, i);
                                            if (button != null) {
                                                i = com.disney.wdpro.f.dvicTokenTxtView;
                                                TextView textView6 = (TextView) z9.b.a(view, i);
                                                if (textView6 != null) {
                                                    i = com.disney.wdpro.f.dvicTokenTxtViewPrefix;
                                                    TextView textView7 = (TextView) z9.b.a(view, i);
                                                    if (textView7 != null) {
                                                        i = com.disney.wdpro.f.removeDvicButton;
                                                        TextView textView8 = (TextView) z9.b.a(view, i);
                                                        if (textView8 != null && (viewA = z9.b.a(view, (i = com.disney.wdpro.f.separatorLine))) != null) {
                                                            return new r((LinearLayout) view, textView, textView2, textView3, linearLayout, textView4, appCompatImageViewA, textView5, linearLayout2, linearLayout3, checkBox, button, textView6, textView7, textView8, viewA);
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

    public static r c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_save_dvic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
