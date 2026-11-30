package com.disney.wdpro.sag.checkout.util;

import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.CheckoutViewModel;
import com.disney.wdpro.sag.checkout.ext.PaymentExtKt;
import com.disney.wdpro.sag.checkout.model.CalculatedCart;
import com.disney.wdpro.sag.checkout.util.DisneyVisaDiscountHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010(\u001a\u00020'J\u000e\u0010\u0011\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020'2\u0006\u0010)\u001a\u00020\tJ\u0018\u0010*\u001a\u00020'2\u0010\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bJ\u000e\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\tJ\u0006\u0010.\u001a\u00020'J\u0006\u0010/\u001a\u00020\u001eJ\b\u00100\u001a\u0004\u0018\u00010\u001eJ\u0018\u00101\u001a\u00020\t2\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bJ\u0006\u00103\u001a\u000204J\b\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020\tH\u0002J\b\u00108\u001a\u00020\tH\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b$\u0010 ¨\u0006;"}, d2 = {"Lcom/disney/wdpro/sag/checkout/util/DisneyVisaDiscountHelper;", "", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "calculatedCart", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCart;", "disneyVisaDiscountReminderDisplayed", "", "getDisneyVisaDiscountReminderDisplayed$annotations", "()V", "getDisneyVisaDiscountReminderDisplayed", "()Z", "setDisneyVisaDiscountReminderDisplayed", "(Z)V", "disneyVisaDiscountRemovedDisplayed", "canModifyAmount", "paymentSessionLoaded", "userHasInteractedWithPaymentSheet", "equalsPaymentMethods", "currentIsDisneyVisaCardDiscountApplied", "getCurrentIsDisneyVisaCardDiscountApplied$annotations", "getCurrentIsDisneyVisaCardDiscountApplied", "setCurrentIsDisneyVisaCardDiscountApplied", "previousIsDisneyVisaCardDiscountApplied", "basicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "disneyVisaDiscountReminderMessage", "", "getDisneyVisaDiscountReminderMessage", "()Ljava/lang/String;", "disneyVisaDiscountReminderMessage$delegate", "Lkotlin/Lazy;", "disneyVisaDiscountRemovedMessage", "getDisneyVisaDiscountRemovedMessage", "disneyVisaDiscountRemovedMessage$delegate", "setCalculatedCart", "", "guestInteraction", "loaded", "cardDetailsList", "newCardDetails", "setDiscountAppliedFlags", "discountApplied", "resetFlags", "getDiscountReminderMessage", "getAnalyticsAlertMessage", "shouldCallOrderTotal", "newBasicCardDetailsListProcessed", "getDisneyVisaDiscountState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getDisneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$DiscountReminder;", "displayDisneyVisaReminderOnPaymentInitialization", "displayDisneyVisaRemovalPreconditions", "displayDisneyVisaReminderPreconditions", "displayVisaRemoval", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DisneyVisaDiscountHelper {
    public static final int $stable = 8;

    @Nullable
    private List<BasicCardDetails> basicCardDetailsList;

    @Nullable
    private CalculatedCart calculatedCart;
    private boolean canModifyAmount;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;
    private boolean currentIsDisneyVisaCardDiscountApplied;
    private boolean disneyVisaDiscountReminderDisplayed;

    /* JADX INFO: renamed from: disneyVisaDiscountReminderMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy disneyVisaDiscountReminderMessage;
    private boolean disneyVisaDiscountRemovedDisplayed;

    /* JADX INFO: renamed from: disneyVisaDiscountRemovedMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy disneyVisaDiscountRemovedMessage;
    private boolean equalsPaymentMethods;
    private boolean paymentSessionLoaded;
    private boolean previousIsDisneyVisaCardDiscountApplied;
    private boolean userHasInteractedWithPaymentSheet;

    @Inject
    public DisneyVisaDiscountHelper(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.copyProvider = scanAndGoCopyProvider;
        this.canModifyAmount = true;
        this.disneyVisaDiscountReminderMessage = LazyKt.lazy(new Function0() { // from class: i60.a
            public final Object invoke() {
                return DisneyVisaDiscountHelper.disneyVisaDiscountReminderMessage_delegate$lambda$0(this.a);
            }
        });
        this.disneyVisaDiscountRemovedMessage = LazyKt.lazy(new Function0() { // from class: i60.b
            public final Object invoke() {
                return DisneyVisaDiscountHelper.disneyVisaDiscountRemovedMessage_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String disneyVisaDiscountReminderMessage_delegate$lambda$0(DisneyVisaDiscountHelper disneyVisaDiscountHelper) {
        return disneyVisaDiscountHelper.copyProvider.getCheckoutVisaNoSelectedDiscountRemainder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String disneyVisaDiscountRemovedMessage_delegate$lambda$0(DisneyVisaDiscountHelper disneyVisaDiscountHelper) {
        return disneyVisaDiscountHelper.copyProvider.getCheckoutVisaUnSelectedDiscountRemovalReminder();
    }

    private final boolean displayDisneyVisaReminderOnPaymentInitialization() {
        if (this.userHasInteractedWithPaymentSheet || !this.paymentSessionLoaded) {
            return false;
        }
        return displayDisneyVisaReminderPreconditions(false);
    }

    private final boolean displayDisneyVisaReminderPreconditions(boolean displayVisaRemoval) {
        CalculatedCart calculatedCart;
        CalculatedCart calculatedCart2;
        CalculatedCart calculatedCart3;
        return (this.disneyVisaDiscountReminderDisplayed || displayVisaRemoval || (calculatedCart = this.calculatedCart) == null || !calculatedCart.isDisneyVisaCardAffiliation() || (calculatedCart2 = this.calculatedCart) == null || calculatedCart2.isDisneyVisaCardDiscountApplied() || (calculatedCart3 = this.calculatedCart) == null || !calculatedCart3.isDisneyVisaEligible()) ? false : true;
    }

    private final boolean displayDisneyVisaRemovalPreconditions() {
        if (!this.disneyVisaDiscountRemovedDisplayed) {
            return this.previousIsDisneyVisaCardDiscountApplied && !this.currentIsDisneyVisaCardDiscountApplied;
        }
        this.disneyVisaDiscountRemovedDisplayed = false;
        this.previousIsDisneyVisaCardDiscountApplied = false;
        return false;
    }

    public static /* synthetic */ void getCurrentIsDisneyVisaCardDiscountApplied$annotations() {
    }

    private final CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder getDisneyVisaDiscountDisclaimerState() {
        this.disneyVisaDiscountReminderDisplayed = true;
        return new CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder(getDisneyVisaDiscountReminderMessage());
    }

    public static /* synthetic */ void getDisneyVisaDiscountReminderDisplayed$annotations() {
    }

    private final String getDisneyVisaDiscountReminderMessage() {
        return (String) this.disneyVisaDiscountReminderMessage.getValue();
    }

    private final String getDisneyVisaDiscountRemovedMessage() {
        return (String) this.disneyVisaDiscountRemovedMessage.getValue();
    }

    public final void canModifyAmount(boolean canModifyAmount) {
        this.canModifyAmount = canModifyAmount;
    }

    public final void cardDetailsList(@Nullable List<BasicCardDetails> newCardDetails) {
        this.basicCardDetailsList = newCardDetails;
    }

    @Nullable
    public final String getAnalyticsAlertMessage() {
        CalculatedCart calculatedCart = this.calculatedCart;
        if (calculatedCart == null || !calculatedCart.isDisneyVisaCardAffiliation() || !calculatedCart.isDisneyVisaEligible() || calculatedCart.isDisneyVisaCardDiscountApplied()) {
            return null;
        }
        return getDisneyVisaDiscountReminderMessage();
    }

    public final boolean getCurrentIsDisneyVisaCardDiscountApplied() {
        return this.currentIsDisneyVisaCardDiscountApplied;
    }

    @NotNull
    public final String getDiscountReminderMessage() {
        return getDisneyVisaDiscountReminderMessage();
    }

    public final boolean getDisneyVisaDiscountReminderDisplayed() {
        return this.disneyVisaDiscountReminderDisplayed;
    }

    @NotNull
    public final CheckoutViewModel.DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountState() {
        boolean zDisplayDisneyVisaRemovalPreconditions = displayDisneyVisaRemovalPreconditions();
        if (displayDisneyVisaReminderOnPaymentInitialization()) {
            return getDisneyVisaDiscountDisclaimerState();
        }
        if (!this.userHasInteractedWithPaymentSheet || this.equalsPaymentMethods) {
            return CheckoutViewModel.DisneyVisaDiscountDisclaimerState.NoAction.INSTANCE;
        }
        if (!zDisplayDisneyVisaRemovalPreconditions) {
            return displayDisneyVisaReminderPreconditions(zDisplayDisneyVisaRemovalPreconditions) ? getDisneyVisaDiscountDisclaimerState() : CheckoutViewModel.DisneyVisaDiscountDisclaimerState.Hide.INSTANCE;
        }
        this.disneyVisaDiscountRemovedDisplayed = true;
        return new CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountRemoved(getDisneyVisaDiscountRemovedMessage());
    }

    public final void guestInteraction() {
        this.userHasInteractedWithPaymentSheet = true;
    }

    /* JADX INFO: renamed from: paymentSessionLoaded, reason: from getter */
    public final boolean getPaymentSessionLoaded() {
        return this.paymentSessionLoaded;
    }

    public final void resetFlags() {
        this.paymentSessionLoaded = false;
        this.canModifyAmount = true;
    }

    public final void setCalculatedCart(@NotNull CalculatedCart calculatedCart) {
        Intrinsics.checkNotNullParameter(calculatedCart, "calculatedCart");
        this.calculatedCart = calculatedCart;
    }

    public final void setCurrentIsDisneyVisaCardDiscountApplied(boolean z) {
        this.currentIsDisneyVisaCardDiscountApplied = z;
    }

    public final void setDiscountAppliedFlags(boolean discountApplied) {
        this.previousIsDisneyVisaCardDiscountApplied = this.currentIsDisneyVisaCardDiscountApplied;
        this.currentIsDisneyVisaCardDiscountApplied = discountApplied;
    }

    public final void setDisneyVisaDiscountReminderDisplayed(boolean z) {
        this.disneyVisaDiscountReminderDisplayed = z;
    }

    public final boolean shouldCallOrderTotal(@Nullable List<BasicCardDetails> newBasicCardDetailsListProcessed) {
        this.equalsPaymentMethods = PaymentExtKt.paymentListEquals(this.basicCardDetailsList, newBasicCardDetailsListProcessed);
        List<BasicCardDetails> list = this.basicCardDetailsList;
        return (list != null || this.userHasInteractedWithPaymentSheet) && newBasicCardDetailsListProcessed != null && PaymentExtKt.eligiblePaymentMethodChanged(list, newBasicCardDetailsListProcessed) && this.canModifyAmount;
    }

    /* JADX INFO: renamed from: canModifyAmount, reason: from getter */
    public final boolean getCanModifyAmount() {
        return this.canModifyAmount;
    }

    public final void paymentSessionLoaded(boolean loaded) {
        this.paymentSessionLoaded = loaded;
    }
}
