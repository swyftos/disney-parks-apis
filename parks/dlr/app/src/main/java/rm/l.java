package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements z9.a {
    public final Button addCreditCardToWalletButton;
    public final Button addStoredValueCardButton;
    public final ImageView amxCardIconView;
    public final TextView appliedBalanceAmountText;
    public final LinearLayout appliedBalanceSummaryLayout;
    public final TextView appliedBalanceSummaryText;
    public final ImageView chnaUnPyCardIconView;
    public final LinearLayout creditCardContainer;
    public final LinearLayout creditCardLayout;
    public final LinearLayout creditCardOuterLayout;
    public final TextView creditCardSummaryDescription;
    public final TextView creditDvicMatchWarning;
    public final RadioButton creditRadioButton;
    public final ImageView dinersCardIconView;
    public final ImageView disVisaCardIconView;
    public final ImageView discoverCardIconView;
    public final ImageView disneyGiftCardIcon;
    public final ImageView disneyRewardsCardIcon;
    public final LinearLayout displayCreditCardLayout;
    public final LinearLayout displayWalletCardsLayout;
    public final LinearLayout dvicCardContainer;
    public final LinearLayout dvicCardOuterLayout;
    public final LinearLayout dvicDisplayLayout;
    public final TextView dvicExplanationLabel;
    public final LinearLayout dvicGraySpace;
    public final ImageView dvicIconView;
    public final RadioButton dvicRadioButton;
    public final LinearLayout dvicRadioButtonLayout;
    public final TextView dvicSaveCardToProfileDisclaimer;
    public final TextView dvicSaveCardToProfileHint;
    public final TextView dvicSaveCardToProfileTnC;
    public final DpayHyperionCheckBox dvicSaveToProfile;
    public final TextView dvicUsageHeader;
    public final LinearLayout graySpace;
    public final LinearLayout issuerIconLayout;
    public final ImageView jpCtyBnkCardIconView;
    public final Loader loadingCardSpinner;
    public final ImageView masCardIconView;
    public final TextView remainingBalanceAmountText;
    public final LinearLayout remainingBalanceSummaryLayout;
    public final TextView remainingBalanceSummaryText;
    private final LinearLayout rootView;
    public final LinearLayout saveToProfileLayout;
    public final TextView selectWalletCardLabel;
    public final LinearLayout storedValueCardContainer;
    public final LinearLayout storedValueLayout;
    public final TextView storedValueSummaryDescription;
    public final LinearLayout storedValueSummaryHeader;
    public final LinearLayout svCardImageLayout;
    public final TextView unsupportedSvCardMessage;
    public final ImageView visaCardIconView;
    public final LinearLayout walletCardDisplayContainer;
    public final FrameLayout walletConsentContainer;
    public final LinearLayout walletErrorLayout;
    public final TextView walletErrorMessage;
    public final TextView walletLimitPrompt;
    public final ImageView walletLogo;
    public final ImageView walletPartialFailureIndicator;
    public final TextView walletPartialFailureLabel;
    public final LinearLayout walletPartialFailureLayout;
    public final TextView walletReloadConfirmLabel;
    public final LinearLayout walletReloadIndicator;

    private l(LinearLayout linearLayout, Button button, Button button2, ImageView imageView, TextView textView, LinearLayout linearLayout2, TextView textView2, ImageView imageView2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView3, TextView textView4, RadioButton radioButton, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, TextView textView5, LinearLayout linearLayout11, ImageView imageView8, RadioButton radioButton2, LinearLayout linearLayout12, TextView textView6, TextView textView7, TextView textView8, DpayHyperionCheckBox dpayHyperionCheckBox, TextView textView9, LinearLayout linearLayout13, LinearLayout linearLayout14, ImageView imageView9, Loader loader, ImageView imageView10, TextView textView10, LinearLayout linearLayout15, TextView textView11, LinearLayout linearLayout16, TextView textView12, LinearLayout linearLayout17, LinearLayout linearLayout18, TextView textView13, LinearLayout linearLayout19, LinearLayout linearLayout20, TextView textView14, ImageView imageView11, LinearLayout linearLayout21, FrameLayout frameLayout, LinearLayout linearLayout22, TextView textView15, TextView textView16, ImageView imageView12, ImageView imageView13, TextView textView17, LinearLayout linearLayout23, TextView textView18, LinearLayout linearLayout24) {
        this.rootView = linearLayout;
        this.addCreditCardToWalletButton = button;
        this.addStoredValueCardButton = button2;
        this.amxCardIconView = imageView;
        this.appliedBalanceAmountText = textView;
        this.appliedBalanceSummaryLayout = linearLayout2;
        this.appliedBalanceSummaryText = textView2;
        this.chnaUnPyCardIconView = imageView2;
        this.creditCardContainer = linearLayout3;
        this.creditCardLayout = linearLayout4;
        this.creditCardOuterLayout = linearLayout5;
        this.creditCardSummaryDescription = textView3;
        this.creditDvicMatchWarning = textView4;
        this.creditRadioButton = radioButton;
        this.dinersCardIconView = imageView3;
        this.disVisaCardIconView = imageView4;
        this.discoverCardIconView = imageView5;
        this.disneyGiftCardIcon = imageView6;
        this.disneyRewardsCardIcon = imageView7;
        this.displayCreditCardLayout = linearLayout6;
        this.displayWalletCardsLayout = linearLayout7;
        this.dvicCardContainer = linearLayout8;
        this.dvicCardOuterLayout = linearLayout9;
        this.dvicDisplayLayout = linearLayout10;
        this.dvicExplanationLabel = textView5;
        this.dvicGraySpace = linearLayout11;
        this.dvicIconView = imageView8;
        this.dvicRadioButton = radioButton2;
        this.dvicRadioButtonLayout = linearLayout12;
        this.dvicSaveCardToProfileDisclaimer = textView6;
        this.dvicSaveCardToProfileHint = textView7;
        this.dvicSaveCardToProfileTnC = textView8;
        this.dvicSaveToProfile = dpayHyperionCheckBox;
        this.dvicUsageHeader = textView9;
        this.graySpace = linearLayout13;
        this.issuerIconLayout = linearLayout14;
        this.jpCtyBnkCardIconView = imageView9;
        this.loadingCardSpinner = loader;
        this.masCardIconView = imageView10;
        this.remainingBalanceAmountText = textView10;
        this.remainingBalanceSummaryLayout = linearLayout15;
        this.remainingBalanceSummaryText = textView11;
        this.saveToProfileLayout = linearLayout16;
        this.selectWalletCardLabel = textView12;
        this.storedValueCardContainer = linearLayout17;
        this.storedValueLayout = linearLayout18;
        this.storedValueSummaryDescription = textView13;
        this.storedValueSummaryHeader = linearLayout19;
        this.svCardImageLayout = linearLayout20;
        this.unsupportedSvCardMessage = textView14;
        this.visaCardIconView = imageView11;
        this.walletCardDisplayContainer = linearLayout21;
        this.walletConsentContainer = frameLayout;
        this.walletErrorLayout = linearLayout22;
        this.walletErrorMessage = textView15;
        this.walletLimitPrompt = textView16;
        this.walletLogo = imageView12;
        this.walletPartialFailureIndicator = imageView13;
        this.walletPartialFailureLabel = textView17;
        this.walletPartialFailureLayout = linearLayout23;
        this.walletReloadConfirmLabel = textView18;
        this.walletReloadIndicator = linearLayout24;
    }

    public static l a(View view) {
        DpayHyperionCheckBox dpayHyperionCheckBoxA;
        Loader loaderA;
        int i = com.disney.wdpro.f.addCreditCardToWalletButton;
        Button button = (Button) z9.b.a(view, i);
        if (button != null) {
            i = com.disney.wdpro.f.addStoredValueCardButton;
            Button button2 = (Button) z9.b.a(view, i);
            if (button2 != null) {
                i = com.disney.wdpro.f.amxCardIconView;
                ImageView imageView = (ImageView) z9.b.a(view, i);
                if (imageView != null) {
                    i = com.disney.wdpro.f.appliedBalanceAmountText;
                    TextView textView = (TextView) z9.b.a(view, i);
                    if (textView != null) {
                        i = com.disney.wdpro.f.appliedBalanceSummaryLayout;
                        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
                        if (linearLayout != null) {
                            i = com.disney.wdpro.f.appliedBalanceSummaryText;
                            TextView textView2 = (TextView) z9.b.a(view, i);
                            if (textView2 != null) {
                                i = com.disney.wdpro.f.chnaUnPyCardIconView;
                                ImageView imageView2 = (ImageView) z9.b.a(view, i);
                                if (imageView2 != null) {
                                    i = com.disney.wdpro.f.creditCardContainer;
                                    LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                                    if (linearLayout2 != null) {
                                        i = com.disney.wdpro.f.creditCardLayout;
                                        LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                                        if (linearLayout3 != null) {
                                            i = com.disney.wdpro.f.creditCardOuterLayout;
                                            LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                            if (linearLayout4 != null) {
                                                i = com.disney.wdpro.f.creditCardSummaryDescription;
                                                TextView textView3 = (TextView) z9.b.a(view, i);
                                                if (textView3 != null) {
                                                    i = com.disney.wdpro.f.creditDvicMatchWarning;
                                                    TextView textView4 = (TextView) z9.b.a(view, i);
                                                    if (textView4 != null) {
                                                        i = com.disney.wdpro.f.creditRadioButton;
                                                        RadioButton radioButton = (RadioButton) z9.b.a(view, i);
                                                        if (radioButton != null) {
                                                            i = com.disney.wdpro.f.dinersCardIconView;
                                                            ImageView imageView3 = (ImageView) z9.b.a(view, i);
                                                            if (imageView3 != null) {
                                                                i = com.disney.wdpro.f.disVisaCardIconView;
                                                                ImageView imageView4 = (ImageView) z9.b.a(view, i);
                                                                if (imageView4 != null) {
                                                                    i = com.disney.wdpro.f.discoverCardIconView;
                                                                    ImageView imageView5 = (ImageView) z9.b.a(view, i);
                                                                    if (imageView5 != null) {
                                                                        i = com.disney.wdpro.f.disneyGiftCardIcon;
                                                                        ImageView imageView6 = (ImageView) z9.b.a(view, i);
                                                                        if (imageView6 != null) {
                                                                            i = com.disney.wdpro.f.disneyRewardsCardIcon;
                                                                            ImageView imageView7 = (ImageView) z9.b.a(view, i);
                                                                            if (imageView7 != null) {
                                                                                i = com.disney.wdpro.f.displayCreditCardLayout;
                                                                                LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                                                if (linearLayout5 != null) {
                                                                                    i = com.disney.wdpro.f.displayWalletCardsLayout;
                                                                                    LinearLayout linearLayout6 = (LinearLayout) z9.b.a(view, i);
                                                                                    if (linearLayout6 != null) {
                                                                                        i = com.disney.wdpro.f.dvicCardContainer;
                                                                                        LinearLayout linearLayout7 = (LinearLayout) z9.b.a(view, i);
                                                                                        if (linearLayout7 != null) {
                                                                                            i = com.disney.wdpro.f.dvicCardOuterLayout;
                                                                                            LinearLayout linearLayout8 = (LinearLayout) z9.b.a(view, i);
                                                                                            if (linearLayout8 != null) {
                                                                                                i = com.disney.wdpro.f.dvicDisplayLayout;
                                                                                                LinearLayout linearLayout9 = (LinearLayout) z9.b.a(view, i);
                                                                                                if (linearLayout9 != null) {
                                                                                                    i = com.disney.wdpro.f.dvicExplanationLabel;
                                                                                                    TextView textView5 = (TextView) z9.b.a(view, i);
                                                                                                    if (textView5 != null) {
                                                                                                        i = com.disney.wdpro.f.dvicGraySpace;
                                                                                                        LinearLayout linearLayout10 = (LinearLayout) z9.b.a(view, i);
                                                                                                        if (linearLayout10 != null) {
                                                                                                            i = com.disney.wdpro.f.dvicIconView;
                                                                                                            ImageView imageView8 = (ImageView) z9.b.a(view, i);
                                                                                                            if (imageView8 != null) {
                                                                                                                i = com.disney.wdpro.f.dvicRadioButton;
                                                                                                                RadioButton radioButton2 = (RadioButton) z9.b.a(view, i);
                                                                                                                if (radioButton2 != null) {
                                                                                                                    i = com.disney.wdpro.f.dvicRadioButtonLayout;
                                                                                                                    LinearLayout linearLayout11 = (LinearLayout) z9.b.a(view, i);
                                                                                                                    if (linearLayout11 != null) {
                                                                                                                        i = com.disney.wdpro.f.dvicSaveCardToProfileDisclaimer;
                                                                                                                        TextView textView6 = (TextView) z9.b.a(view, i);
                                                                                                                        if (textView6 != null) {
                                                                                                                            i = com.disney.wdpro.f.dvicSaveCardToProfileHint;
                                                                                                                            TextView textView7 = (TextView) z9.b.a(view, i);
                                                                                                                            if (textView7 != null) {
                                                                                                                                i = com.disney.wdpro.f.dvicSaveCardToProfileTnC;
                                                                                                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                                                                                                if (textView8 != null && (dpayHyperionCheckBoxA = z9.b.a(view, (i = com.disney.wdpro.f.dvicSaveToProfile))) != null) {
                                                                                                                                    i = com.disney.wdpro.f.dvicUsageHeader;
                                                                                                                                    TextView textView9 = (TextView) z9.b.a(view, i);
                                                                                                                                    if (textView9 != null) {
                                                                                                                                        i = com.disney.wdpro.f.graySpace;
                                                                                                                                        LinearLayout linearLayout12 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                        if (linearLayout12 != null) {
                                                                                                                                            i = com.disney.wdpro.f.issuerIconLayout;
                                                                                                                                            LinearLayout linearLayout13 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                            if (linearLayout13 != null) {
                                                                                                                                                i = com.disney.wdpro.f.jpCtyBnkCardIconView;
                                                                                                                                                ImageView imageView9 = (ImageView) z9.b.a(view, i);
                                                                                                                                                if (imageView9 != null && (loaderA = z9.b.a(view, (i = com.disney.wdpro.f.loadingCardSpinner))) != null) {
                                                                                                                                                    i = com.disney.wdpro.f.masCardIconView;
                                                                                                                                                    ImageView imageView10 = (ImageView) z9.b.a(view, i);
                                                                                                                                                    if (imageView10 != null) {
                                                                                                                                                        i = com.disney.wdpro.f.remainingBalanceAmountText;
                                                                                                                                                        TextView textView10 = (TextView) z9.b.a(view, i);
                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                            i = com.disney.wdpro.f.remainingBalanceSummaryLayout;
                                                                                                                                                            LinearLayout linearLayout14 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                            if (linearLayout14 != null) {
                                                                                                                                                                i = com.disney.wdpro.f.remainingBalanceSummaryText;
                                                                                                                                                                TextView textView11 = (TextView) z9.b.a(view, i);
                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                    i = com.disney.wdpro.f.saveToProfileLayout;
                                                                                                                                                                    LinearLayout linearLayout15 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                    if (linearLayout15 != null) {
                                                                                                                                                                        i = com.disney.wdpro.f.selectWalletCardLabel;
                                                                                                                                                                        TextView textView12 = (TextView) z9.b.a(view, i);
                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                            i = com.disney.wdpro.f.storedValueCardContainer;
                                                                                                                                                                            LinearLayout linearLayout16 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                            if (linearLayout16 != null) {
                                                                                                                                                                                i = com.disney.wdpro.f.storedValueLayout;
                                                                                                                                                                                LinearLayout linearLayout17 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                if (linearLayout17 != null) {
                                                                                                                                                                                    i = com.disney.wdpro.f.storedValueSummaryDescription;
                                                                                                                                                                                    TextView textView13 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                        i = com.disney.wdpro.f.storedValueSummaryHeader;
                                                                                                                                                                                        LinearLayout linearLayout18 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                        if (linearLayout18 != null) {
                                                                                                                                                                                            i = com.disney.wdpro.f.svCardImageLayout;
                                                                                                                                                                                            LinearLayout linearLayout19 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                            if (linearLayout19 != null) {
                                                                                                                                                                                                i = com.disney.wdpro.f.unsupportedSvCardMessage;
                                                                                                                                                                                                TextView textView14 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                    i = com.disney.wdpro.f.visaCardIconView;
                                                                                                                                                                                                    ImageView imageView11 = (ImageView) z9.b.a(view, i);
                                                                                                                                                                                                    if (imageView11 != null) {
                                                                                                                                                                                                        i = com.disney.wdpro.f.walletCardDisplayContainer;
                                                                                                                                                                                                        LinearLayout linearLayout20 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                                        if (linearLayout20 != null) {
                                                                                                                                                                                                            i = com.disney.wdpro.f.walletConsentContainer;
                                                                                                                                                                                                            FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i);
                                                                                                                                                                                                            if (frameLayout != null) {
                                                                                                                                                                                                                i = com.disney.wdpro.f.walletErrorLayout;
                                                                                                                                                                                                                LinearLayout linearLayout21 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                                                if (linearLayout21 != null) {
                                                                                                                                                                                                                    i = com.disney.wdpro.f.walletErrorMessage;
                                                                                                                                                                                                                    TextView textView15 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                                        i = com.disney.wdpro.f.walletLimitPrompt;
                                                                                                                                                                                                                        TextView textView16 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                                            i = com.disney.wdpro.f.walletLogo;
                                                                                                                                                                                                                            ImageView imageView12 = (ImageView) z9.b.a(view, i);
                                                                                                                                                                                                                            if (imageView12 != null) {
                                                                                                                                                                                                                                i = com.disney.wdpro.f.walletPartialFailureIndicator;
                                                                                                                                                                                                                                ImageView imageView13 = (ImageView) z9.b.a(view, i);
                                                                                                                                                                                                                                if (imageView13 != null) {
                                                                                                                                                                                                                                    i = com.disney.wdpro.f.walletPartialFailureLabel;
                                                                                                                                                                                                                                    TextView textView17 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                                                                        i = com.disney.wdpro.f.walletPartialFailureLayout;
                                                                                                                                                                                                                                        LinearLayout linearLayout22 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                                                                        if (linearLayout22 != null) {
                                                                                                                                                                                                                                            i = com.disney.wdpro.f.walletReloadConfirmLabel;
                                                                                                                                                                                                                                            TextView textView18 = (TextView) z9.b.a(view, i);
                                                                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                                                                i = com.disney.wdpro.f.walletReloadIndicator;
                                                                                                                                                                                                                                                LinearLayout linearLayout23 = (LinearLayout) z9.b.a(view, i);
                                                                                                                                                                                                                                                if (linearLayout23 != null) {
                                                                                                                                                                                                                                                    return new l((LinearLayout) view, button, button2, imageView, textView, linearLayout, textView2, imageView2, linearLayout2, linearLayout3, linearLayout4, textView3, textView4, radioButton, imageView3, imageView4, imageView5, imageView6, imageView7, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, textView5, linearLayout10, imageView8, radioButton2, linearLayout11, textView6, textView7, textView8, dpayHyperionCheckBoxA, textView9, linearLayout12, linearLayout13, imageView9, loaderA, imageView10, textView10, linearLayout14, textView11, linearLayout15, textView12, linearLayout16, linearLayout17, textView13, linearLayout18, linearLayout19, textView14, imageView11, linearLayout20, frameLayout, linearLayout21, textView15, textView16, imageView12, imageView13, textView17, linearLayout22, textView18, linearLayout23);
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

    public static l c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_payment, viewGroup, false);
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
