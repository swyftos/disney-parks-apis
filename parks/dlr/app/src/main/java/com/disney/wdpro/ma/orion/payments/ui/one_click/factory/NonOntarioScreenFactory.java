package com.disney.wdpro.ma.orion.payments.ui.one_click.factory;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.ui.one_click.CardOnFile;
import com.disney.wdpro.ma.orion.payments.ui.one_click.ContactInformation;
import com.disney.wdpro.ma.orion.payments.ui.one_click.DifferentPaymentMethodCta;
import com.disney.wdpro.ma.orion.payments.ui.one_click.Disclaimer;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel;
import com.disney.wdpro.ma.orion.payments.ui.one_click.PriceBreakDownSection;
import com.disney.wdpro.ma.orion.payments.ui.one_click.PriceDescriptor;
import com.disney.wdpro.ma.orion.payments.ui.one_click.SupportedCardList;
import com.disney.wdpro.ma.orion.payments.ui.one_click.TextWithIcon;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/NonOntarioScreenFactory;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OneClickScreenStateFactory;", "cardOnFileMapper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/CardOnFileMapper;", "screenContent", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "cardDetails", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "contactInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OrionOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;", "differentPaymentMethodAction", "Lkotlin/Function0;", MAAnalyticsSList.EMPTY, "termsAndConditionsAction", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/CardOnFileMapper;Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/factory/OrionOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "createScreenState", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$ScreenState;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonOntarioScreenFactory implements OneClickScreenStateFactory {

    @NotNull
    private final BasicCardDetails cardDetails;

    @NotNull
    private final CardOnFileMapper cardOnFileMapper;

    @NotNull
    private final OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation contactInformation;

    @NotNull
    private final Function0<Unit> differentPaymentMethodAction;

    @NotNull
    private final OrionOrderInformation orderInformation;

    @NotNull
    private final OrionOneClickPaymentScreenContent screenContent;

    @NotNull
    private final Function0<Unit> termsAndConditionsAction;

    public NonOntarioScreenFactory(@NotNull CardOnFileMapper cardOnFileMapper, @NotNull OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, @NotNull OrionOrderInformation orionOrderInformation, @NotNull BasicCardDetails basicCardDetails, @NotNull OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation guestContactInformation, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(cardOnFileMapper, "cardOnFileMapper");
        Intrinsics.checkNotNullParameter(orionOneClickPaymentScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(orionOrderInformation, "orderInformation");
        Intrinsics.checkNotNullParameter(basicCardDetails, "cardDetails");
        Intrinsics.checkNotNullParameter(guestContactInformation, "contactInformation");
        Intrinsics.checkNotNullParameter(function0, "differentPaymentMethodAction");
        Intrinsics.checkNotNullParameter(function1, "termsAndConditionsAction");
        this.cardOnFileMapper = cardOnFileMapper;
        this.screenContent = orionOneClickPaymentScreenContent;
        this.orderInformation = orionOrderInformation;
        this.cardDetails = basicCardDetails;
        this.contactInformation = guestContactInformation;
        this.differentPaymentMethodAction = function0;
        this.termsAndConditionsAction = function1;
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.factory.OneClickScreenStateFactory
    @NotNull
    public OrionOneClickViewModel.ScreenState createScreenState() {
        CardOnFile map = this.cardOnFileMapper.map(this.screenContent.getCardOnFileSection(), this.cardDetails.getMaskedCardNumber(), this.cardDetails.getIssuer(), this.cardDetails.getCardProductName());
        return new OrionOneClickViewModel.ScreenState.LoadedState.NotOntarioState(this.screenContent.getCloseCtaAccessibility(), this.screenContent.getPageTitle(), new ContactInformation(this.screenContent.getContactInfoTitle(), new TextWithAccessibility(this.contactInformation.getEmail(), (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(this.contactInformation.getPhone(), (String) null, 2, (DefaultConstructorMarker) null)), map, new PriceBreakDownSection(new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getSubTotalLabel(), this.orderInformation.getSubtotal().getDisplayValue(), this.screenContent.getPriceBreakdownSection().getSubTotalAccessibility(this.orderInformation.getSubtotal().getDisplayValue())), new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getSalesTaxLabel(), this.orderInformation.getTaxesDue().getDisplayValue(), this.screenContent.getPriceBreakdownSection().getSalesTaxAccessibility(this.orderInformation.getTaxesDue().getDisplayValue())), new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getTotalLabel(), this.screenContent.getPriceBreakdownSection().formatTotalAmount(this.orderInformation.getTotal().getDisplayValue()), this.screenContent.getPriceBreakdownSection().getTotalAccessibility(this.orderInformation.getTotal().getDisplayValue()))), new TextWithIcon(this.screenContent.getSponsoredCard().getIcon(), this.screenContent.getSponsoredCard().getTextWithAccessibility()), new DifferentPaymentMethodCta(this.screenContent.getOtherPaymentMethodCta(), this.differentPaymentMethodAction), new SupportedCardList(this.screenContent.getSupportedPaymentMethods().getAccessibility(), this.screenContent.getSupportedPaymentMethods().getCardAssets()), new Disclaimer(this.screenContent.getDisclaimer().getNonClickableText(), this.screenContent.getDisclaimer().getClickableText(), this.termsAndConditionsAction, null, 8, null));
    }
}
