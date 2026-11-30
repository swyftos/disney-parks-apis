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
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.WalletCardSummaryView;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import np.a0;
import pm.l;
import r30.DisplayCard;
import t30.d0;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView;", "Landroid/widget/LinearLayout;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dateChars", "", "e", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "Lr30/b;", "card", "", "g", "(Lr30/b;)V", "", "hide", "f", "(Z)V", "getDisplayCard", "()Lr30/b;", "Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;)V", "Lr30/b;", "Lnp/a0;", "binding", "Lnp/a0;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletCardSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/WalletCardSummaryView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class WalletCardSummaryView extends LinearLayout implements Serializable {
    private a0 binding;
    private DisplayCard card;
    public a summaryViewListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardSummaryView$a;", "", "Lr30/b;", "card", "", "c", "(Lr30/b;)V", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(DisplayCard card);

        void b(DisplayCard card);

        void c(DisplayCard card);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.b.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g30.b.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g30.b.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g30.b.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g30.b.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[g30.b.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletCardSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        a0 a0VarC = a0.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(a0VarC, "inflate(...)");
        this.binding = a0VarC;
        a0 a0Var = null;
        if (a0VarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0VarC = null;
        }
        addView(a0VarC.b());
        a0 a0Var2 = this.binding;
        if (a0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var2 = null;
        }
        a0Var2.walletSummaryDefaultBadgeLabel.setText(f0.d(context, "payment_default_text"));
        a0 a0Var3 = this.binding;
        if (a0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var3 = null;
        }
        a0Var3.billingAddressLabelTextView.setText(f0.d(context, "payment_billing_address"));
        a0 a0Var4 = this.binding;
        if (a0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var4 = null;
        }
        a0Var4.walletDeletePrompt.setText(f0.d(context, "payment_item_wallet_card_removable_warning_message"));
        a0 a0Var5 = this.binding;
        if (a0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var5 = null;
        }
        a0Var5.walletSummaryExpireErrorPrimary.setText(f0.d(context, "payment_item_wallet_card_expired_error_message"));
        a0 a0Var6 = this.binding;
        if (a0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var6 = null;
        }
        a0Var6.walletSummaryExpireErrorSuggestion.setText(f0.d(context, "payment_item_wallet_card_expired_suggestion_message"));
        a0 a0Var7 = this.binding;
        if (a0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var7 = null;
        }
        a0Var7.walletSummaryAddressErrorPrimary.setText(f0.d(context, "payment_item_wallet_card_address_error_message"));
        a0 a0Var8 = this.binding;
        if (a0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var8 = null;
        }
        a0Var8.walletSummaryAddressErrorSuggestion.setText(f0.d(context, "payment_item_wallet_card_address_suggestion_message"));
        a0 a0Var9 = this.binding;
        if (a0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var9 = null;
        }
        a0Var9.editWalletCardButton.setText(f0.d(context, "payment_edit_card"));
        a0 a0Var10 = this.binding;
        if (a0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var10 = null;
        }
        a0Var10.chooseWalletCardButton.setText(f0.d(context, "payment_choose_card"));
        a0 a0Var11 = this.binding;
        if (a0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            a0Var = a0Var11;
        }
        a0Var.tokenTxtViewPrefix.setContentDescription(f0.d(context, "payment_ending_in"));
    }

    private final String e(CharSequence dateChars) {
        String str = new DateFormatSymbols().getMonths()[Integer.parseInt(StringsKt.take(dateChars, 2).toString()) - 1];
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return f0.d(context, "payment_expires") + " " + str + " " + ((Object) StringsKt.takeLast(dateChars, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().c(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().c(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().a(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(WalletCardSummaryView walletCardSummaryView, DisplayCard displayCard, View view) {
        walletCardSummaryView.getSummaryViewListener().b(displayCard);
    }

    public final void f(boolean hide) {
        a0 a0Var = this.binding;
        a0 a0Var2 = null;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var = null;
        }
        Button button = a0Var.editWalletCardButton;
        button.setVisibility(hide ? 8 : 0);
        t30.e eVar = t30.e.INSTANCE;
        eVar.p();
        button.setText("");
        a0 a0Var3 = this.binding;
        if (a0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            a0Var2 = a0Var3;
        }
        Button button2 = a0Var2.chooseWalletCardButton;
        eVar.p();
        button2.setText("");
    }

    public final void g(final DisplayCard card) {
        CharSequence charSequenceR;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        a0 a0Var = this.binding;
        String str = null;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            a0Var = null;
        }
        int i = 0;
        a0Var.starImageHolder.setVisibility(card.getDetails().D() ? 0 : 8);
        a0Var.cardNameTxtView.setText(card.getDetails().p());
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
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", f0.d(context, "payment_zero"), false, 4, (Object) null));
        g30.b issuer = card.getIssuer();
        switch (issuer == null ? -1 : b.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                str = "payment_credit_card_amex";
                break;
            case 2:
                str = "payment_master_card";
                break;
            case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                str = "payment_discover_card";
                break;
            case 4:
                str = !card.getIsDisneyVisa() ? "payment_visa_card" : "payment_disney_visa_card";
                break;
            case 5:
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
        d0.a(appCompatImageView, t30.d.l(card));
        if (str != null) {
            AppCompatImageView appCompatImageView2 = a0Var.cardImageHolder;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appCompatImageView2.setContentDescription(f0.d(context2, str));
        }
        String strQ = card.getDetails().q();
        Intrinsics.checkNotNullExpressionValue(strQ, "getExprDate(...)");
        String strG = t30.d.g(strQ);
        TextView textView3 = a0Var.expireTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setText(f0.d(context3, "payment_expires_abbr") + " " + strG);
        a0Var.expireTextView.setContentDescription(e(strG));
        TextView textView4 = a0Var.issuerTxtViewLabel;
        if (card.getIsDisneyVisa()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            charSequenceR = f0.j(context4, "payment_save_dvic_header", new Object[0]);
        } else {
            charSequenceR = t30.d.r(this, card);
        }
        textView4.setText(charSequenceR);
        if (t30.d.v(card)) {
            a0Var.expireTextView.setTextColor(getResources().getColor(pm.b.payment_error));
            a0Var.expireCardErrorLabel.setVisibility(0);
            a0Var.editWalletCardButton.setTextAlignment(4);
            a0Var.graySpace4.setVisibility(8);
            a0Var.chooseWalletCardButton.setVisibility(8);
        } else if (card.getDetails().l() == null) {
            a0Var.invalidAddressErrorLabel.setVisibility(0);
            a0Var.editWalletCardButton.setTextAlignment(4);
            a0Var.graySpace4.setVisibility(8);
            a0Var.chooseWalletCardButton.setVisibility(8);
        } else {
            a0Var.cardSummaryInfo.setOnClickListener(new View.OnClickListener() { // from class: u30.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardSummaryView.h(this.a, card, view);
                }
            });
            a0Var.chooseWalletCardButton.setOnClickListener(new View.OnClickListener() { // from class: u30.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardSummaryView.i(this.a, card, view);
                }
            });
        }
        a0Var.editWalletCardButton.setOnClickListener(new View.OnClickListener() { // from class: u30.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletCardSummaryView.j(this.a, card, view);
            }
        });
        AppCompatImageView appCompatImageView3 = a0Var.deleteImageHolder;
        com.disney.wdpro.payments.models.c details = card.getDetails();
        if (details != null ? Intrinsics.areEqual(details.v(), Boolean.FALSE) : false) {
            t30.e.INSTANCE.p();
            a0Var.deleteCardWarningLabel.setVisibility(0);
            i = 4;
        }
        appCompatImageView3.setVisibility(i);
        appCompatImageView3.setOnClickListener(new View.OnClickListener() { // from class: u30.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletCardSummaryView.k(this.a, card, view);
            }
        });
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final a getSummaryViewListener() {
        a aVar = this.summaryViewListener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void setSummaryViewListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.summaryViewListener = aVar;
    }
}
