package com.disney.wdpro.commercecheckout.ui.mvp.presenters.helper;

import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PaymentMethodWrapper;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.model.CreditCardInfo;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.util.CreditCardUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.Sequence;
import p000kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/helper/CreditCardInfoHelper;", "", "commerceCheckoutDataManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "checkoutPaymentMethodsManager", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutPaymentMethodsManager;", "priceHelper", "Lcom/disney/wdpro/bookingservices/helper/PriceHelper;", "resourceProvider", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;Lcom/disney/wdpro/commercecheckout/ui/CheckoutPaymentMethodsManager;Lcom/disney/wdpro/bookingservices/helper/PriceHelper;Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;)V", "getCommerceCheckoutDataManager", "()Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "getCheckoutPaymentMethodsManager", "()Lcom/disney/wdpro/commercecheckout/ui/CheckoutPaymentMethodsManager;", "getPriceHelper", "()Lcom/disney/wdpro/bookingservices/helper/PriceHelper;", "getResourceProvider", "()Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/providers/CommerceCheckoutResourceProvider;", "buildCreditCardInfo", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/model/CreditCardInfo;", "getCreditCardType", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "paymentUsed", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "getProfilePaymentCreditCardType", "getAPPCreditCardType", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardInfoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardInfoHelper.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/helper/CreditCardInfoHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class CreditCardInfoHelper {

    @NotNull
    public static final String BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE = "DV";
    public static final int CARD_NUMBER_DISPLAY_COUNT = 4;

    @NotNull
    private final CheckoutPaymentMethodsManager checkoutPaymentMethodsManager;

    @NotNull
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;

    @NotNull
    private final PriceHelper priceHelper;

    @NotNull
    private final CommerceCheckoutResourceProvider resourceProvider;

    public CreditCardInfoHelper(@NotNull CommerceCheckoutDataManager commerceCheckoutDataManager, @NotNull CheckoutPaymentMethodsManager checkoutPaymentMethodsManager, @NotNull PriceHelper priceHelper, @NotNull CommerceCheckoutResourceProvider commerceCheckoutResourceProvider) {
        Intrinsics.checkNotNullParameter(commerceCheckoutDataManager, "commerceCheckoutDataManager");
        Intrinsics.checkNotNullParameter(checkoutPaymentMethodsManager, "checkoutPaymentMethodsManager");
        Intrinsics.checkNotNullParameter(priceHelper, "priceHelper");
        Intrinsics.checkNotNullParameter(commerceCheckoutResourceProvider, "resourceProvider");
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.checkoutPaymentMethodsManager = checkoutPaymentMethodsManager;
        this.priceHelper = priceHelper;
        this.resourceProvider = commerceCheckoutResourceProvider;
    }

    private final CreditCardUtils.CreditCardType getAPPCreditCardType(ExpressCheckoutModel.PaymentUsed paymentUsed) {
        return Intrinsics.areEqual(BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE, paymentUsed.getCardSubType()) ? CreditCardUtils.CreditCardType.VISA_DISNEY : CreditCardUtils.CreditCardType.Companion.getFromShortName(paymentUsed.getCardSubType());
    }

    private final CreditCardUtils.CreditCardType getCreditCardType(ExpressCheckoutModel.PaymentUsed paymentUsed) {
        return this.commerceCheckoutDataManager.isAppWidgetEnabled() ? getAPPCreditCardType(paymentUsed) : getProfilePaymentCreditCardType();
    }

    private final CreditCardUtils.CreditCardType getProfilePaymentCreditCardType() {
        CreditCardUtils.CreditCardType typeFromCard;
        PaymentMethodWrapper paymentMethodWrapper = this.checkoutPaymentMethodsManager.getPaymentMethodWrapper();
        Card card = paymentMethodWrapper != null ? paymentMethodWrapper.getCard() : null;
        if (card == null || (typeFromCard = CreditCardUtils.CreditCardType.Companion.getTypeFromCard(card)) == null) {
            return null;
        }
        return typeFromCard;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    @Nullable
    public final CreditCardInfo buildCreditCardInfo() {
        String maskedCardNumber;
        String cardSubType;
        ProcessedCards processedCards;
        Map approved;
        Sequence sequenceAsSequence;
        Map.Entry entry;
        BaseCardDetails baseCardDetails;
        IssuerNameEnum issuer;
        ExpressCheckoutModel expressCheckoutModel = this.commerceCheckoutDataManager.getExpressCheckoutModel();
        if (expressCheckoutModel != null) {
            String displayPrice = this.priceHelper.getDisplayPrice(expressCheckoutModel.getPricing().getTotal());
            Price monthlyPaymentAmount = expressCheckoutModel.getMonthlyPaymentAmount();
            String displayPrice2 = monthlyPaymentAmount != null ? this.priceHelper.getDisplayPrice(monthlyPaymentAmount) : null;
            ExpressCheckoutModel.PaymentUsed paymentUsed = expressCheckoutModel.getPaymentUsed();
            if (paymentUsed != null && (maskedCardNumber = paymentUsed.getMaskedCardNumber()) != null) {
                String strSubstring = maskedCardNumber.substring(maskedCardNumber.length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                CreditCardUtils.CreditCardType creditCardType = getCreditCardType(paymentUsed);
                CommerceCheckoutDataManager commerceCheckoutDataManager = this.commerceCheckoutDataManager;
                if (commerceCheckoutDataManager == null || (processedCards = commerceCheckoutDataManager.getProcessedCards()) == null || (approved = processedCards.getApproved()) == null || (sequenceAsSequence = MapsKt.asSequence(approved)) == null || (entry = (Map.Entry) SequencesKt.firstOrNull(sequenceAsSequence)) == null || (baseCardDetails = (BaseCardDetails) entry.getValue()) == null || (issuer = baseCardDetails.getIssuer()) == null) {
                    cardSubType = paymentUsed.getCardSubType();
                } else {
                    cardSubType = IssuerNameEnum.VIS != issuer ? issuer.name() : paymentUsed.getCardSubType();
                    if (cardSubType == null) {
                        cardSubType = paymentUsed.getCardSubType();
                    }
                }
                String str = cardSubType;
                String priceAndPaymentInfoCreditCard = this.resourceProvider.getPriceAndPaymentInfoCreditCard();
                if (BookingStatus.PENDED == expressCheckoutModel.getBookingStatus()) {
                    priceAndPaymentInfoCreditCard = expressCheckoutModel.getMonthlyPaymentAmount() != null ? this.resourceProvider.getPriceAndPaymentInfoCreditCardMonthlyPended() : this.resourceProvider.getPriceAndPaymentInfoCreditCardPended();
                }
                String str2 = priceAndPaymentInfoCreditCard;
                Intrinsics.checkNotNull(str2);
                return new CreditCardInfo(str2, creditCardType, str, displayPrice, displayPrice2, strSubstring);
            }
        }
        return null;
    }

    @NotNull
    public final CheckoutPaymentMethodsManager getCheckoutPaymentMethodsManager() {
        return this.checkoutPaymentMethodsManager;
    }

    @NotNull
    public final CommerceCheckoutDataManager getCommerceCheckoutDataManager() {
        return this.commerceCheckoutDataManager;
    }

    @NotNull
    public final PriceHelper getPriceHelper() {
        return this.priceHelper;
    }

    @NotNull
    public final CommerceCheckoutResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }
}
