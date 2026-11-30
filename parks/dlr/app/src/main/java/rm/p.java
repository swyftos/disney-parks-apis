package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements z9.a {
    public final ImageView amxCardIconView;
    public final TextView cardLimitWarningLabel;
    public final LinearLayout cardLimitWarningLayout;
    public final LinearLayout cardLogoLayout;
    public final LinearLayout creditCardOuterLayout;
    public final LinearLayout creditCardSelectionLayout;
    public final ImageButton creditCardSlideRightButton;
    public final TextView creditCardSummaryDescription;
    public final ImageView dinersCardIconView;
    public final ImageView disVisaCardIconView;
    public final ImageView discoverCardIconView;
    public final ImageView dvicCardIconView;
    public final LinearLayout dvicCardOuterLayout;
    public final LinearLayout dvicCardSelectionLayout;
    public final ImageButton dvicCardSlideRightButton;
    public final TextView dvicCardSummaryDescription;
    public final ImageView giftCardIconView;
    public final LinearLayout giftCardOuterLayout;
    public final LinearLayout giftCardSelectionLayout;
    public final ImageButton giftCardSlideRightButton;
    public final TextView giftCardSummaryDescription;
    public final TextView giftCardSummaryHint;
    public final ImageView masCardIconView;
    public final LinearLayout payMethodSelectLayout;
    public final ImageView rewardsCardIconView;
    public final LinearLayout rewardsCardOuterLayout;
    public final LinearLayout rewardsCardSelectionLayout;
    public final ImageButton rewardsCardSlideRightButton;
    public final TextView rewardsCardSummaryDescription;
    private final FrameLayout rootView;
    public final ImageView visaCardIconView;

    private p(FrameLayout frameLayout, ImageView imageView, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ImageButton imageButton, TextView textView2, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout5, LinearLayout linearLayout6, ImageButton imageButton2, TextView textView3, ImageView imageView6, LinearLayout linearLayout7, LinearLayout linearLayout8, ImageButton imageButton3, TextView textView4, TextView textView5, ImageView imageView7, LinearLayout linearLayout9, ImageView imageView8, LinearLayout linearLayout10, LinearLayout linearLayout11, ImageButton imageButton4, TextView textView6, ImageView imageView9) {
        this.rootView = frameLayout;
        this.amxCardIconView = imageView;
        this.cardLimitWarningLabel = textView;
        this.cardLimitWarningLayout = linearLayout;
        this.cardLogoLayout = linearLayout2;
        this.creditCardOuterLayout = linearLayout3;
        this.creditCardSelectionLayout = linearLayout4;
        this.creditCardSlideRightButton = imageButton;
        this.creditCardSummaryDescription = textView2;
        this.dinersCardIconView = imageView2;
        this.disVisaCardIconView = imageView3;
        this.discoverCardIconView = imageView4;
        this.dvicCardIconView = imageView5;
        this.dvicCardOuterLayout = linearLayout5;
        this.dvicCardSelectionLayout = linearLayout6;
        this.dvicCardSlideRightButton = imageButton2;
        this.dvicCardSummaryDescription = textView3;
        this.giftCardIconView = imageView6;
        this.giftCardOuterLayout = linearLayout7;
        this.giftCardSelectionLayout = linearLayout8;
        this.giftCardSlideRightButton = imageButton3;
        this.giftCardSummaryDescription = textView4;
        this.giftCardSummaryHint = textView5;
        this.masCardIconView = imageView7;
        this.payMethodSelectLayout = linearLayout9;
        this.rewardsCardIconView = imageView8;
        this.rewardsCardOuterLayout = linearLayout10;
        this.rewardsCardSelectionLayout = linearLayout11;
        this.rewardsCardSlideRightButton = imageButton4;
        this.rewardsCardSummaryDescription = textView6;
        this.visaCardIconView = imageView9;
    }

    public static p a(View view) {
        int i = com.disney.wdpro.f.amxCardIconView;
        ImageView imageView = (ImageView) z9.b.a(view, i);
        if (imageView != null) {
            i = com.disney.wdpro.f.cardLimitWarningLabel;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = com.disney.wdpro.f.cardLimitWarningLayout;
                LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                if (linearLayout != null) {
                    i = com.disney.wdpro.f.cardLogoLayout;
                    LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout2 != null) {
                        i = com.disney.wdpro.f.creditCardOuterLayout;
                        LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                        if (linearLayout3 != null) {
                            i = com.disney.wdpro.f.creditCardSelectionLayout;
                            LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                            if (linearLayout4 != null) {
                                i = com.disney.wdpro.f.creditCardSlideRightButton;
                                ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                                if (imageButton != null) {
                                    i = com.disney.wdpro.f.creditCardSummaryDescription;
                                    TextView textView2 = (TextView) z9.b.a(view, i);
                                    if (textView2 != null) {
                                        i = com.disney.wdpro.f.dinersCardIconView;
                                        ImageView imageView2 = (ImageView) z9.b.a(view, i);
                                        if (imageView2 != null) {
                                            i = com.disney.wdpro.f.disVisaCardIconView;
                                            ImageView imageView3 = (ImageView) z9.b.a(view, i);
                                            if (imageView3 != null) {
                                                i = com.disney.wdpro.f.discoverCardIconView;
                                                ImageView imageView4 = (ImageView) z9.b.a(view, i);
                                                if (imageView4 != null) {
                                                    i = com.disney.wdpro.f.dvicCardIconView;
                                                    ImageView imageView5 = (ImageView) z9.b.a(view, i);
                                                    if (imageView5 != null) {
                                                        i = com.disney.wdpro.f.dvicCardOuterLayout;
                                                        LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                        if (linearLayout5 != null) {
                                                            i = com.disney.wdpro.f.dvicCardSelectionLayout;
                                                            LinearLayout linearLayout6 = (LinearLayout) z9.b.a(view, i);
                                                            if (linearLayout6 != null) {
                                                                i = com.disney.wdpro.f.dvicCardSlideRightButton;
                                                                ImageButton imageButton2 = (ImageButton) z9.b.a(view, i);
                                                                if (imageButton2 != null) {
                                                                    i = com.disney.wdpro.f.dvicCardSummaryDescription;
                                                                    TextView textView3 = (TextView) z9.b.a(view, i);
                                                                    if (textView3 != null) {
                                                                        i = com.disney.wdpro.f.giftCardIconView;
                                                                        ImageView imageView6 = (ImageView) z9.b.a(view, i);
                                                                        if (imageView6 != null) {
                                                                            i = com.disney.wdpro.f.giftCardOuterLayout;
                                                                            LinearLayout linearLayout7 = (LinearLayout) z9.b.a(view, i);
                                                                            if (linearLayout7 != null) {
                                                                                i = com.disney.wdpro.f.giftCardSelectionLayout;
                                                                                LinearLayout linearLayout8 = (LinearLayout) z9.b.a(view, i);
                                                                                if (linearLayout8 != null) {
                                                                                    i = com.disney.wdpro.f.giftCardSlideRightButton;
                                                                                    ImageButton imageButton3 = (ImageButton) z9.b.a(view, i);
                                                                                    if (imageButton3 != null) {
                                                                                        i = com.disney.wdpro.f.giftCardSummaryDescription;
                                                                                        TextView textView4 = (TextView) z9.b.a(view, i);
                                                                                        if (textView4 != null) {
                                                                                            i = com.disney.wdpro.f.giftCardSummaryHint;
                                                                                            TextView textView5 = (TextView) z9.b.a(view, i);
                                                                                            if (textView5 != null) {
                                                                                                i = com.disney.wdpro.f.masCardIconView;
                                                                                                ImageView imageView7 = (ImageView) z9.b.a(view, i);
                                                                                                if (imageView7 != null) {
                                                                                                    i = com.disney.wdpro.f.payMethodSelectLayout;
                                                                                                    LinearLayout linearLayout9 = (LinearLayout) z9.b.a(view, i);
                                                                                                    if (linearLayout9 != null) {
                                                                                                        i = com.disney.wdpro.f.rewardsCardIconView;
                                                                                                        ImageView imageView8 = (ImageView) z9.b.a(view, i);
                                                                                                        if (imageView8 != null) {
                                                                                                            i = com.disney.wdpro.f.rewardsCardOuterLayout;
                                                                                                            LinearLayout linearLayout10 = (LinearLayout) z9.b.a(view, i);
                                                                                                            if (linearLayout10 != null) {
                                                                                                                i = com.disney.wdpro.f.rewardsCardSelectionLayout;
                                                                                                                LinearLayout linearLayout11 = (LinearLayout) z9.b.a(view, i);
                                                                                                                if (linearLayout11 != null) {
                                                                                                                    i = com.disney.wdpro.f.rewardsCardSlideRightButton;
                                                                                                                    ImageButton imageButton4 = (ImageButton) z9.b.a(view, i);
                                                                                                                    if (imageButton4 != null) {
                                                                                                                        i = com.disney.wdpro.f.rewardsCardSummaryDescription;
                                                                                                                        TextView textView6 = (TextView) z9.b.a(view, i);
                                                                                                                        if (textView6 != null) {
                                                                                                                            i = com.disney.wdpro.f.visaCardIconView;
                                                                                                                            ImageView imageView9 = (ImageView) z9.b.a(view, i);
                                                                                                                            if (imageView9 != null) {
                                                                                                                                return new p((FrameLayout) view, imageView, textView, linearLayout, linearLayout2, linearLayout3, linearLayout4, imageButton, textView2, imageView2, imageView3, imageView4, imageView5, linearLayout5, linearLayout6, imageButton2, textView3, imageView6, linearLayout7, linearLayout8, imageButton3, textView4, textView5, imageView7, linearLayout9, imageView8, linearLayout10, linearLayout11, imageButton4, textView6, imageView9);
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

    public static p c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_payment_options, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
