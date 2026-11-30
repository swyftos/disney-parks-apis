package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView;", "Landroid/widget/LinearLayout;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dateChars", "", "formatExpiryDateContentDescription", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "hide", "handleWalletCardButton", "(Z)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$WalletSummaryViewListener;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$WalletSummaryViewListener;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$WalletSummaryViewListener;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$WalletSummaryViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lrm/a0;", "binding", "Lrm/a0;", "WalletSummaryViewListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletCardSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/WalletCardSummaryView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class WalletCardSummaryView extends LinearLayout implements Serializable {
    private rm.a0 binding;

    @Nullable
    private DisplayCard card;
    public WalletSummaryViewListener summaryViewListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$WalletSummaryViewListener;", "", "onWalletCardSummaryClicked", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCardSummaryEditClicked", "onCardSummaryDeleteClicked", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WalletSummaryViewListener {
        void onCardSummaryDeleteClicked(@NotNull DisplayCard card);

        void onCardSummaryEditClicked(@NotNull DisplayCard card);

        void onWalletCardSummaryClicked(@NotNull DisplayCard card);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IssuerNameEnum.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IssuerNameEnum.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletCardSummaryView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String formatExpiryDateContentDescription(CharSequence dateChars) {
        String str = new DateFormatSymbols().getMonths()[Integer.parseInt(StringsKt.take(dateChars, 2).toString()) - 1];
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PaymentCopyTextKt.paymentCopy(context, "payment_expires") + " " + str + " " + ((Object) StringsKt.takeLast(dateChars, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$1(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().onWalletCardSummaryClicked(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$2(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().onWalletCardSummaryClicked(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$3(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().onCardSummaryEditClicked(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$4$1(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().onCardSummaryDeleteClicked(displayCard);
    }

    @Nullable
    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    @NotNull
    public final WalletSummaryViewListener getSummaryViewListener() {
        WalletSummaryViewListener walletSummaryViewListener = this.summaryViewListener;
        if (walletSummaryViewListener != null) {
            return walletSummaryViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void handleWalletCardButton(boolean hide) {
        String mobileContentByKey;
        String mobileContentByKey2;
        rm.a0 a0Var = this.binding;
        rm.a0 a0Var2 = null;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var = null;
        }
        Button button = a0Var.editWalletCardButton;
        button.setVisibility(hide ? 8 : 0);
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        String str = "";
        if (contentCopyData == null || (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, "edit")) == null) {
            mobileContentByKey = "";
        }
        button.setText(mobileContentByKey);
        rm.a0 a0Var3 = this.binding;
        if (a0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            a0Var2 = a0Var3;
        }
        Button button2 = a0Var2.chooseWalletCardButton;
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 != null && (mobileContentByKey2 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData2, "chooseCard")) != null) {
            str = mobileContentByKey2;
        }
        button2.setText(str);
    }

    public final void setSummaryViewListener(@NotNull WalletSummaryViewListener walletSummaryViewListener) {
        Intrinsics.checkNotNullParameter(walletSummaryViewListener, "<set-?>");
        this.summaryViewListener = walletSummaryViewListener;
    }

    public final void updateView(@NotNull final DisplayCard card) {
        CharSequence issuerName;
        String creditContentByKey;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        rm.a0 a0Var = this.binding;
        String str = null;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var = null;
        }
        int i = 0;
        a0Var.starImageHolder.setVisibility(card.getDetails().isWalletDefault() ? 0 : 8);
        a0Var.cardNameTxtView.setText(card.getDetails().getCardholderName());
        TextView textView = a0Var.tokenTxtView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        TextView textView2 = a0Var.tokenTxtView;
        String str3 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String strReplace = new Regex("[0-9](?!$)").replace(str3, "$0 ");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", PaymentCopyTextKt.paymentCopy(context, "payment_zero"), false, 4, (Object) null));
        IssuerNameEnum issuer = card.getIssuer();
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                str = "payment_credit_card_amex";
                break;
            case 2:
                str = "payment_master_card";
                break;
            case 3:
                str = "payment_discover_card";
                break;
            case 4:
                str = !card.isDisneyVisa() ? "payment_visa_card" : "payment_disney_visa_card";
                break;
            case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                str = "payment_diners_club_card";
                break;
            case 6:
                str = "payment_jcb_card";
                break;
            case 7:
                str = "payment_credit_china_union_pay";
                break;
        }
        AppCompatImageView appCompatImageView = a0Var.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
        if (str != null) {
            AppCompatImageView appCompatImageView2 = a0Var.cardImageHolder;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appCompatImageView2.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, str));
        }
        String exprDate = card.getDetails().getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate, "getExprDate(...)");
        String expiryDate = CardHelperKt.formatExpiryDate(exprDate);
        TextView textView3 = a0Var.expireTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_expires_abbr") + " " + expiryDate);
        a0Var.expireTextView.setContentDescription(formatExpiryDateContentDescription(expiryDate));
        TextView textView4 = a0Var.issuerTxtViewLabel;
        if (card.isDisneyVisa()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            issuerName = PaymentCopyTextKt.paymentCopyAsHtml(context4, "payment_save_dvic_header", new Object[0]);
        } else {
            issuerName = CardHelperKt.getIssuerName(this, card);
        }
        textView4.setText(issuerName);
        if (CardHelperKt.isExpired(card)) {
            a0Var.expireTextView.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_error));
            a0Var.expireCardErrorLabel.setVisibility(0);
            a0Var.editWalletCardButton.setTextAlignment(4);
            a0Var.graySpace4.setVisibility(8);
            a0Var.chooseWalletCardButton.setVisibility(8);
        } else if (card.getDetails().getBillingAddress() == null) {
            a0Var.invalidAddressErrorLabel.setVisibility(0);
            a0Var.editWalletCardButton.setTextAlignment(4);
            a0Var.graySpace4.setVisibility(8);
            a0Var.chooseWalletCardButton.setVisibility(8);
        } else {
            a0Var.cardSummaryInfo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardSummaryView.updateView$lambda$0$1(this.a, card, view);
                }
            });
            a0Var.chooseWalletCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardSummaryView.updateView$lambda$0$2(this.a, card, view);
                }
            });
        }
        a0Var.editWalletCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletCardSummaryView.updateView$lambda$0$3(this.a, card, view);
            }
        });
        AppCompatImageView appCompatImageView3 = a0Var.deleteImageHolder;
        CardDetails details = card.getDetails();
        if (details != null ? Intrinsics.areEqual(details.getRemovable(), Boolean.FALSE) : false) {
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData != null && (creditContentByKey = ContentCopyHelperKt.getCreditContentByKey(contentCopyData, PaymentsConstants.DELETE_WALLET_WARNING)) != null) {
                a0Var.walletDeletePrompt.setText(creditContentByKey);
            }
            a0Var.deleteCardWarningLabel.setVisibility(0);
            i = 4;
        }
        appCompatImageView3.setVisibility(i);
        appCompatImageView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletCardSummaryView.updateView$lambda$0$4$1(this.a, card, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletCardSummaryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.disney.wdpro.l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        rm.a0 a0VarC = rm.a0.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(a0VarC, "inflate(...)");
        this.binding = a0VarC;
        rm.a0 a0Var = null;
        if (a0VarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0VarC = null;
        }
        addView(a0VarC.b());
        rm.a0 a0Var2 = this.binding;
        if (a0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var2 = null;
        }
        a0Var2.walletSummaryDefaultBadgeLabel.setText(PaymentCopyTextKt.paymentCopy(context, "payment_default_text"));
        rm.a0 a0Var3 = this.binding;
        if (a0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var3 = null;
        }
        a0Var3.billingAddressLabelTextView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_billing_address"));
        rm.a0 a0Var4 = this.binding;
        if (a0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var4 = null;
        }
        a0Var4.walletDeletePrompt.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_removable_warning_message"));
        rm.a0 a0Var5 = this.binding;
        if (a0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var5 = null;
        }
        a0Var5.walletSummaryExpireErrorPrimary.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_expired_error_message"));
        rm.a0 a0Var6 = this.binding;
        if (a0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var6 = null;
        }
        a0Var6.walletSummaryExpireErrorSuggestion.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_expired_suggestion_message"));
        rm.a0 a0Var7 = this.binding;
        if (a0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var7 = null;
        }
        a0Var7.walletSummaryAddressErrorPrimary.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_address_error_message"));
        rm.a0 a0Var8 = this.binding;
        if (a0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var8 = null;
        }
        a0Var8.walletSummaryAddressErrorSuggestion.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_address_suggestion_message"));
        rm.a0 a0Var9 = this.binding;
        if (a0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var9 = null;
        }
        a0Var9.editWalletCardButton.setText(PaymentCopyTextKt.paymentCopy(context, "payment_edit_card"));
        rm.a0 a0Var10 = this.binding;
        if (a0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var10 = null;
        }
        a0Var10.chooseWalletCardButton.setText(PaymentCopyTextKt.paymentCopy(context, "payment_choose_card"));
        rm.a0 a0Var11 = this.binding;
        if (a0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            a0Var = a0Var11;
        }
        a0Var.tokenTxtViewPrefix.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_ending_in"));
    }
}
