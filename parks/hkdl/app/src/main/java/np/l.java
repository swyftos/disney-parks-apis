package np;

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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l implements s9.a {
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
        int i = pm.f.addCreditCardToWalletButton;
        Button button = (Button) s9.b.a(view, i);
        if (button != null) {
            i = pm.f.addStoredValueCardButton;
            Button button2 = (Button) s9.b.a(view, i);
            if (button2 != null) {
                i = pm.f.amxCardIconView;
                ImageView imageView = (ImageView) s9.b.a(view, i);
                if (imageView != null) {
                    i = pm.f.appliedBalanceAmountText;
                    TextView textView = (TextView) s9.b.a(view, i);
                    if (textView != null) {
                        i = pm.f.appliedBalanceSummaryLayout;
                        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout != null) {
                            i = pm.f.appliedBalanceSummaryText;
                            TextView textView2 = (TextView) s9.b.a(view, i);
                            if (textView2 != null) {
                                i = pm.f.chnaUnPyCardIconView;
                                ImageView imageView2 = (ImageView) s9.b.a(view, i);
                                if (imageView2 != null) {
                                    i = pm.f.creditCardContainer;
                                    LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                                    if (linearLayout2 != null) {
                                        i = pm.f.creditCardLayout;
                                        LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                        if (linearLayout3 != null) {
                                            i = pm.f.creditCardOuterLayout;
                                            LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                            if (linearLayout4 != null) {
                                                i = pm.f.creditCardSummaryDescription;
                                                TextView textView3 = (TextView) s9.b.a(view, i);
                                                if (textView3 != null) {
                                                    i = pm.f.creditDvicMatchWarning;
                                                    TextView textView4 = (TextView) s9.b.a(view, i);
                                                    if (textView4 != null) {
                                                        i = pm.f.creditRadioButton;
                                                        RadioButton radioButton = (RadioButton) s9.b.a(view, i);
                                                        if (radioButton != null) {
                                                            i = pm.f.dinersCardIconView;
                                                            ImageView imageView3 = (ImageView) s9.b.a(view, i);
                                                            if (imageView3 != null) {
                                                                i = pm.f.disVisaCardIconView;
                                                                ImageView imageView4 = (ImageView) s9.b.a(view, i);
                                                                if (imageView4 != null) {
                                                                    i = pm.f.discoverCardIconView;
                                                                    ImageView imageView5 = (ImageView) s9.b.a(view, i);
                                                                    if (imageView5 != null) {
                                                                        i = pm.f.disneyGiftCardIcon;
                                                                        ImageView imageView6 = (ImageView) s9.b.a(view, i);
                                                                        if (imageView6 != null) {
                                                                            i = pm.f.disneyRewardsCardIcon;
                                                                            ImageView imageView7 = (ImageView) s9.b.a(view, i);
                                                                            if (imageView7 != null) {
                                                                                i = pm.f.displayCreditCardLayout;
                                                                                LinearLayout linearLayout5 = (LinearLayout) s9.b.a(view, i);
                                                                                if (linearLayout5 != null) {
                                                                                    i = pm.f.displayWalletCardsLayout;
                                                                                    LinearLayout linearLayout6 = (LinearLayout) s9.b.a(view, i);
                                                                                    if (linearLayout6 != null) {
                                                                                        i = pm.f.dvicCardContainer;
                                                                                        LinearLayout linearLayout7 = (LinearLayout) s9.b.a(view, i);
                                                                                        if (linearLayout7 != null) {
                                                                                            i = pm.f.dvicCardOuterLayout;
                                                                                            LinearLayout linearLayout8 = (LinearLayout) s9.b.a(view, i);
                                                                                            if (linearLayout8 != null) {
                                                                                                i = pm.f.dvicDisplayLayout;
                                                                                                LinearLayout linearLayout9 = (LinearLayout) s9.b.a(view, i);
                                                                                                if (linearLayout9 != null) {
                                                                                                    i = pm.f.dvicExplanationLabel;
                                                                                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                                                                                    if (textView5 != null) {
                                                                                                        i = pm.f.dvicGraySpace;
                                                                                                        LinearLayout linearLayout10 = (LinearLayout) s9.b.a(view, i);
                                                                                                        if (linearLayout10 != null) {
                                                                                                            i = pm.f.dvicIconView;
                                                                                                            ImageView imageView8 = (ImageView) s9.b.a(view, i);
                                                                                                            if (imageView8 != null) {
                                                                                                                i = pm.f.dvicRadioButton;
                                                                                                                RadioButton radioButton2 = (RadioButton) s9.b.a(view, i);
                                                                                                                if (radioButton2 != null) {
                                                                                                                    i = pm.f.dvicRadioButtonLayout;
                                                                                                                    LinearLayout linearLayout11 = (LinearLayout) s9.b.a(view, i);
                                                                                                                    if (linearLayout11 != null) {
                                                                                                                        i = pm.f.dvicSaveCardToProfileDisclaimer;
                                                                                                                        TextView textView6 = (TextView) s9.b.a(view, i);
                                                                                                                        if (textView6 != null) {
                                                                                                                            i = pm.f.dvicSaveCardToProfileHint;
                                                                                                                            TextView textView7 = (TextView) s9.b.a(view, i);
                                                                                                                            if (textView7 != null) {
                                                                                                                                i = pm.f.dvicSaveCardToProfileTnC;
                                                                                                                                TextView textView8 = (TextView) s9.b.a(view, i);
                                                                                                                                if (textView8 != null && (dpayHyperionCheckBoxA = s9.b.a(view, (i = pm.f.dvicSaveToProfile))) != null) {
                                                                                                                                    i = pm.f.dvicUsageHeader;
                                                                                                                                    TextView textView9 = (TextView) s9.b.a(view, i);
                                                                                                                                    if (textView9 != null) {
                                                                                                                                        i = pm.f.graySpace;
                                                                                                                                        LinearLayout linearLayout12 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                        if (linearLayout12 != null) {
                                                                                                                                            i = pm.f.issuerIconLayout;
                                                                                                                                            LinearLayout linearLayout13 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                            if (linearLayout13 != null) {
                                                                                                                                                i = pm.f.jpCtyBnkCardIconView;
                                                                                                                                                ImageView imageView9 = (ImageView) s9.b.a(view, i);
                                                                                                                                                if (imageView9 != null && (loaderA = s9.b.a(view, (i = pm.f.loadingCardSpinner))) != null) {
                                                                                                                                                    i = pm.f.masCardIconView;
                                                                                                                                                    ImageView imageView10 = (ImageView) s9.b.a(view, i);
                                                                                                                                                    if (imageView10 != null) {
                                                                                                                                                        i = pm.f.remainingBalanceAmountText;
                                                                                                                                                        TextView textView10 = (TextView) s9.b.a(view, i);
                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                            i = pm.f.remainingBalanceSummaryLayout;
                                                                                                                                                            LinearLayout linearLayout14 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                            if (linearLayout14 != null) {
                                                                                                                                                                i = pm.f.remainingBalanceSummaryText;
                                                                                                                                                                TextView textView11 = (TextView) s9.b.a(view, i);
                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                    i = pm.f.saveToProfileLayout;
                                                                                                                                                                    LinearLayout linearLayout15 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                    if (linearLayout15 != null) {
                                                                                                                                                                        i = pm.f.selectWalletCardLabel;
                                                                                                                                                                        TextView textView12 = (TextView) s9.b.a(view, i);
                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                            i = pm.f.storedValueCardContainer;
                                                                                                                                                                            LinearLayout linearLayout16 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                            if (linearLayout16 != null) {
                                                                                                                                                                                i = pm.f.storedValueLayout;
                                                                                                                                                                                LinearLayout linearLayout17 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                if (linearLayout17 != null) {
                                                                                                                                                                                    i = pm.f.storedValueSummaryDescription;
                                                                                                                                                                                    TextView textView13 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                        i = pm.f.storedValueSummaryHeader;
                                                                                                                                                                                        LinearLayout linearLayout18 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                        if (linearLayout18 != null) {
                                                                                                                                                                                            i = pm.f.svCardImageLayout;
                                                                                                                                                                                            LinearLayout linearLayout19 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                            if (linearLayout19 != null) {
                                                                                                                                                                                                i = pm.f.unsupportedSvCardMessage;
                                                                                                                                                                                                TextView textView14 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                    i = pm.f.visaCardIconView;
                                                                                                                                                                                                    ImageView imageView11 = (ImageView) s9.b.a(view, i);
                                                                                                                                                                                                    if (imageView11 != null) {
                                                                                                                                                                                                        i = pm.f.walletCardDisplayContainer;
                                                                                                                                                                                                        LinearLayout linearLayout20 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                                        if (linearLayout20 != null) {
                                                                                                                                                                                                            i = pm.f.walletConsentContainer;
                                                                                                                                                                                                            FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                                                                                                                                                                                                            if (frameLayout != null) {
                                                                                                                                                                                                                i = pm.f.walletErrorLayout;
                                                                                                                                                                                                                LinearLayout linearLayout21 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                                                if (linearLayout21 != null) {
                                                                                                                                                                                                                    i = pm.f.walletErrorMessage;
                                                                                                                                                                                                                    TextView textView15 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                                        i = pm.f.walletLimitPrompt;
                                                                                                                                                                                                                        TextView textView16 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                                            i = pm.f.walletLogo;
                                                                                                                                                                                                                            ImageView imageView12 = (ImageView) s9.b.a(view, i);
                                                                                                                                                                                                                            if (imageView12 != null) {
                                                                                                                                                                                                                                i = pm.f.walletPartialFailureIndicator;
                                                                                                                                                                                                                                ImageView imageView13 = (ImageView) s9.b.a(view, i);
                                                                                                                                                                                                                                if (imageView13 != null) {
                                                                                                                                                                                                                                    i = pm.f.walletPartialFailureLabel;
                                                                                                                                                                                                                                    TextView textView17 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                                                                        i = pm.f.walletPartialFailureLayout;
                                                                                                                                                                                                                                        LinearLayout linearLayout22 = (LinearLayout) s9.b.a(view, i);
                                                                                                                                                                                                                                        if (linearLayout22 != null) {
                                                                                                                                                                                                                                            i = pm.f.walletReloadConfirmLabel;
                                                                                                                                                                                                                                            TextView textView18 = (TextView) s9.b.a(view, i);
                                                                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                                                                i = pm.f.walletReloadIndicator;
                                                                                                                                                                                                                                                LinearLayout linearLayout23 = (LinearLayout) s9.b.a(view, i);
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
        View viewInflate = layoutInflater.inflate(pm.h.fragment_payment, viewGroup, false);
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
