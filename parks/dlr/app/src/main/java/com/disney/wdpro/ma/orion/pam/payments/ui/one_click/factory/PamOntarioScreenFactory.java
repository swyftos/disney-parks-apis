package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.ContactInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.DifferentPaymentMethodCta;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.PriceBreakDownSection;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.PriceDescriptor;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.SupportedCardList;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.TextWithIcon;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/PamOntarioScreenFactory;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/PamOneClickScreenStateFactory;", "orionPamCardOnFileMapper", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;", "screenContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "cardDetails", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;", "differentPaymentMethodAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;Lkotlin/jvm/functions/Function0;)V", "createScreenState", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$ScreenState;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamOntarioScreenFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamOntarioScreenFactory.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/PamOntarioScreenFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1563#2:82\n1634#2,3:83\n*S KotlinDebug\n*F\n+ 1 PamOntarioScreenFactory.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/PamOntarioScreenFactory\n*L\n29#1:82\n29#1:83,3\n*E\n"})
public final class PamOntarioScreenFactory implements PamOneClickScreenStateFactory {
    public static final int $stable = 8;

    @NotNull
    private final List<BasicCardDetails> cardDetails;

    @NotNull
    private final OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation contactInformation;

    @NotNull
    private final Function0<Unit> differentPaymentMethodAction;

    @NotNull
    private final PlanningOrderDomainModel orderInformation;

    @NotNull
    private final OrionPamCardOnFileMapper orionPamCardOnFileMapper;

    @NotNull
    private final OrionPamOneClickPaymentScreenContent screenContent;

    public PamOntarioScreenFactory(@NotNull OrionPamCardOnFileMapper orionPamCardOnFileMapper, @NotNull OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, @NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull List<BasicCardDetails> list, @NotNull OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation guestContactInformation, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionPamCardOnFileMapper, "orionPamCardOnFileMapper");
        Intrinsics.checkNotNullParameter(orionPamOneClickPaymentScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(planningOrderDomainModel, "orderInformation");
        Intrinsics.checkNotNullParameter(list, "cardDetails");
        Intrinsics.checkNotNullParameter(guestContactInformation, "contactInformation");
        Intrinsics.checkNotNullParameter(function0, "differentPaymentMethodAction");
        this.orionPamCardOnFileMapper = orionPamCardOnFileMapper;
        this.screenContent = orionPamOneClickPaymentScreenContent;
        this.orderInformation = planningOrderDomainModel;
        this.cardDetails = list;
        this.contactInformation = guestContactInformation;
        this.differentPaymentMethodAction = function0;
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.PamOneClickScreenStateFactory
    @NotNull
    public OrionPamOneClickViewModel.ScreenState createScreenState() {
        List<BasicCardDetails> list = this.cardDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BasicCardDetails basicCardDetails : list) {
            arrayList.add(this.orionPamCardOnFileMapper.map(this.screenContent.getCardOnFileSection(), basicCardDetails.getMaskedCardNumber(), basicCardDetails.getIssuer(), basicCardDetails.getCardProductName()));
        }
        List list2 = CollectionsKt.toList(arrayList);
        String closeCtaAccessibility = this.screenContent.getCloseCtaAccessibility();
        TextWithAccessibility pageTitle = this.screenContent.getPageTitle();
        ContactInformation contactInformation = new ContactInformation(this.screenContent.getContactInfoTitle(), new TextWithAccessibility(this.contactInformation.getEmail(), (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(this.contactInformation.getPhone(), (String) null, 2, (DefaultConstructorMarker) null));
        PriceDescriptor priceDescriptor = new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getSubTotalLabel(), String.valueOf(this.orderInformation.getSubtotal()), this.screenContent.getPriceBreakdownSection().getSubTotalAccessibility(String.valueOf(this.orderInformation.getSubtotal())));
        PriceDescriptor priceDescriptor2 = new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getSalesTaxLabel(), String.valueOf(this.orderInformation.getTax()), this.screenContent.getPriceBreakdownSection().getSalesTaxAccessibility(String.valueOf(this.orderInformation.getTax())));
        PriceDescriptor priceDescriptor3 = new PriceDescriptor(this.screenContent.getPriceBreakdownSection().getTotalLabel(), this.screenContent.getPriceBreakdownSection().formatTotalAmount(String.valueOf(this.orderInformation.getTotal())), this.screenContent.getPriceBreakdownSection().getTotalAccessibility(String.valueOf(this.orderInformation.getTotal())));
        String currency = this.screenContent.getPriceBreakdownSection().getCurrency();
        if (currency == null) {
            currency = "USD";
        }
        return new OrionPamOneClickViewModel.ScreenState.LoadedState.OntarioState(closeCtaAccessibility, pageTitle, contactInformation, list2, new PriceBreakDownSection(priceDescriptor, priceDescriptor2, priceDescriptor3, currency), new TextWithIcon(this.screenContent.getSponsoredCard().getIcon(), this.screenContent.getSponsoredCard().getTextWithAccessibility()), new DifferentPaymentMethodCta(this.screenContent.getOtherPaymentMethodCta(), this.differentPaymentMethodAction), new SupportedCardList(this.screenContent.getSupportedPaymentMethods().getAccessibility(), this.screenContent.getSupportedPaymentMethods().getCardAssets()), this.screenContent.getPurchaseCta());
    }
}
