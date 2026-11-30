package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements z9.a {
    public final LinearLayout addBillingAddressLayout;
    public final RelativeLayout addCreditCardInputLayout;
    public final LinearLayout addCreditCardLayout;
    public final LinearLayout addNewAddressButton;
    public final TextView addNewAddressText;
    public final ImageButton addressSlideRightButton;
    public final TextView billingButtonLineOne;
    public final TextView billingButtonLineTwo;
    public final ShopDisneyFloatLabelTextField cardHolderNameField;
    public final ImageView cardIssuerImage;
    public final TextView cardMergeErrorLabel;
    public final ShopDisneyContentAwareTextField creditCardNumberField;
    public final LinearLayout creditCardSaveToProfileLayout;
    public final CheckBox creditSaveCardToProfile;
    public final TextView creditSaveCardToProfileDisclaimer;
    public final TextView creditSaveCardToProfileHint;
    public final TextView creditSaveCardToProfileTnC;
    public final Button creditSavePaymentCard;
    public final ShopDisneyContentAwareTextField creditSecurityCodeField;
    public final LinearLayout displayBillingAddressLayout;
    public final ShopDisneyFloatLabelTextField expDateField;
    public final ImageView plusIcon;
    public final TextView removeCardButton;
    private final ScrollView rootView;
    public final ImageView scanCardImage;
    public final TextView storedCardTandC;
    public final TextView storedCardTandcError;
    public final TextView walletDeletePrompt;
    public final TextView walletLimitPrompt;
    public final ImageView walletLogo;

    private h(ScrollView scrollView, LinearLayout linearLayout, RelativeLayout relativeLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, ImageButton imageButton, TextView textView2, TextView textView3, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField, ImageView imageView, TextView textView4, ShopDisneyContentAwareTextField shopDisneyContentAwareTextField, LinearLayout linearLayout4, CheckBox checkBox, TextView textView5, TextView textView6, TextView textView7, Button button, ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2, LinearLayout linearLayout5, ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2, ImageView imageView2, TextView textView8, ImageView imageView3, TextView textView9, TextView textView10, TextView textView11, TextView textView12, ImageView imageView4) {
        this.rootView = scrollView;
        this.addBillingAddressLayout = linearLayout;
        this.addCreditCardInputLayout = relativeLayout;
        this.addCreditCardLayout = linearLayout2;
        this.addNewAddressButton = linearLayout3;
        this.addNewAddressText = textView;
        this.addressSlideRightButton = imageButton;
        this.billingButtonLineOne = textView2;
        this.billingButtonLineTwo = textView3;
        this.cardHolderNameField = shopDisneyFloatLabelTextField;
        this.cardIssuerImage = imageView;
        this.cardMergeErrorLabel = textView4;
        this.creditCardNumberField = shopDisneyContentAwareTextField;
        this.creditCardSaveToProfileLayout = linearLayout4;
        this.creditSaveCardToProfile = checkBox;
        this.creditSaveCardToProfileDisclaimer = textView5;
        this.creditSaveCardToProfileHint = textView6;
        this.creditSaveCardToProfileTnC = textView7;
        this.creditSavePaymentCard = button;
        this.creditSecurityCodeField = shopDisneyContentAwareTextField2;
        this.displayBillingAddressLayout = linearLayout5;
        this.expDateField = shopDisneyFloatLabelTextField2;
        this.plusIcon = imageView2;
        this.removeCardButton = textView8;
        this.scanCardImage = imageView3;
        this.storedCardTandC = textView9;
        this.storedCardTandcError = textView10;
        this.walletDeletePrompt = textView11;
        this.walletLimitPrompt = textView12;
        this.walletLogo = imageView4;
    }

    public static h a(View view) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextFieldA;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextFieldA2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextFieldA2;
        int i = com.disney.wdpro.f.addBillingAddressLayout;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout != null) {
            i = com.disney.wdpro.f.addCreditCardInputLayout;
            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(view, i);
            if (relativeLayout != null) {
                i = com.disney.wdpro.f.addCreditCardLayout;
                LinearLayout linearLayout2 = (LinearLayout) z9.b.a(view, i);
                if (linearLayout2 != null) {
                    i = com.disney.wdpro.f.addNewAddressButton;
                    LinearLayout linearLayout3 = (LinearLayout) z9.b.a(view, i);
                    if (linearLayout3 != null) {
                        i = com.disney.wdpro.f.addNewAddressText;
                        TextView textView = (TextView) z9.b.a(view, i);
                        if (textView != null) {
                            i = com.disney.wdpro.f.addressSlideRightButton;
                            ImageButton imageButton = (ImageButton) z9.b.a(view, i);
                            if (imageButton != null) {
                                i = com.disney.wdpro.f.billingButtonLineOne;
                                TextView textView2 = (TextView) z9.b.a(view, i);
                                if (textView2 != null) {
                                    i = com.disney.wdpro.f.billingButtonLineTwo;
                                    TextView textView3 = (TextView) z9.b.a(view, i);
                                    if (textView3 != null && (shopDisneyFloatLabelTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.cardHolderNameField))) != null) {
                                        i = com.disney.wdpro.f.cardIssuerImage;
                                        ImageView imageView = (ImageView) z9.b.a(view, i);
                                        if (imageView != null) {
                                            i = com.disney.wdpro.f.cardMergeErrorLabel;
                                            TextView textView4 = (TextView) z9.b.a(view, i);
                                            if (textView4 != null && (shopDisneyContentAwareTextFieldA = z9.b.a(view, (i = com.disney.wdpro.f.creditCardNumberField))) != null) {
                                                i = com.disney.wdpro.f.creditCardSaveToProfileLayout;
                                                LinearLayout linearLayout4 = (LinearLayout) z9.b.a(view, i);
                                                if (linearLayout4 != null) {
                                                    i = com.disney.wdpro.f.creditSaveCardToProfile;
                                                    CheckBox checkBox = (CheckBox) z9.b.a(view, i);
                                                    if (checkBox != null) {
                                                        i = com.disney.wdpro.f.creditSaveCardToProfileDisclaimer;
                                                        TextView textView5 = (TextView) z9.b.a(view, i);
                                                        if (textView5 != null) {
                                                            i = com.disney.wdpro.f.creditSaveCardToProfileHint;
                                                            TextView textView6 = (TextView) z9.b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = com.disney.wdpro.f.creditSaveCardToProfileTnC;
                                                                TextView textView7 = (TextView) z9.b.a(view, i);
                                                                if (textView7 != null) {
                                                                    i = com.disney.wdpro.f.creditSavePaymentCard;
                                                                    Button button = (Button) z9.b.a(view, i);
                                                                    if (button != null && (shopDisneyContentAwareTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.creditSecurityCodeField))) != null) {
                                                                        i = com.disney.wdpro.f.displayBillingAddressLayout;
                                                                        LinearLayout linearLayout5 = (LinearLayout) z9.b.a(view, i);
                                                                        if (linearLayout5 != null && (shopDisneyFloatLabelTextFieldA2 = z9.b.a(view, (i = com.disney.wdpro.f.expDateField))) != null) {
                                                                            i = com.disney.wdpro.f.plusIcon;
                                                                            ImageView imageView2 = (ImageView) z9.b.a(view, i);
                                                                            if (imageView2 != null) {
                                                                                i = com.disney.wdpro.f.removeCardButton;
                                                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                                                if (textView8 != null) {
                                                                                    i = com.disney.wdpro.f.scanCardImage;
                                                                                    ImageView imageView3 = (ImageView) z9.b.a(view, i);
                                                                                    if (imageView3 != null) {
                                                                                        i = com.disney.wdpro.f.storedCardTandC;
                                                                                        TextView textView9 = (TextView) z9.b.a(view, i);
                                                                                        if (textView9 != null) {
                                                                                            i = com.disney.wdpro.f.storedCardTandcError;
                                                                                            TextView textView10 = (TextView) z9.b.a(view, i);
                                                                                            if (textView10 != null) {
                                                                                                i = com.disney.wdpro.f.walletDeletePrompt;
                                                                                                TextView textView11 = (TextView) z9.b.a(view, i);
                                                                                                if (textView11 != null) {
                                                                                                    i = com.disney.wdpro.f.walletLimitPrompt;
                                                                                                    TextView textView12 = (TextView) z9.b.a(view, i);
                                                                                                    if (textView12 != null) {
                                                                                                        i = com.disney.wdpro.f.walletLogo;
                                                                                                        ImageView imageView4 = (ImageView) z9.b.a(view, i);
                                                                                                        if (imageView4 != null) {
                                                                                                            return new h((ScrollView) view, linearLayout, relativeLayout, linearLayout2, linearLayout3, textView, imageButton, textView2, textView3, shopDisneyFloatLabelTextFieldA, imageView, textView4, shopDisneyContentAwareTextFieldA, linearLayout4, checkBox, textView5, textView6, textView7, button, shopDisneyContentAwareTextFieldA2, linearLayout5, shopDisneyFloatLabelTextFieldA2, imageView2, textView8, imageView3, textView9, textView10, textView11, textView12, imageView4);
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

    public static h c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.h.fragment_add_edit_credit_compact, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.rootView;
    }
}
