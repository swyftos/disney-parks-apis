package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.analytics.manager.PricingModalAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalListItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001BS\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J/\u0010!\u001a\u00020\u001f2\u001e\u0010 \u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010'J-\u0010-\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010\u001f2\b\u0010,\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u00172\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001f¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010\u0019J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010\u0019J\r\u0010:\u001a\u00020\u0017¢\u0006\u0004\b:\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010;R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010<R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010CR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010ER\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010FR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010GR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010HR\u0016\u0010I\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KPricingModalPresenter;", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/TicketCommercePresenter;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/KPricingModalView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/ModificationsResourceProvider;", "modificationsResourceProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "crashHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "unifiedCheckoutSecretConfig", "Lcom/disney/wdpro/analytics/a;", "abTestingHelper", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ticketcommerce/ui/util/provider/ModificationsResourceProvider;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;Lcom/disney/wdpro/analytics/a;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)V", "", "showContent", "()V", "addPricingModalDescription", "addPricingModalItem", "addPricingModalInformation", "initButtons", "Lkotlin/Function3;", "", "priceBreakDownFunction", "getPriceBreakDownString", "(Lkotlin/jvm/functions/Function3;)Ljava/lang/String;", "quantity", "price", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "getNewPartyPriceBreakdownString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getOldPartyPriceBreakdownString", "", "numOfDays", "validityStartDate", "validityEndDate", "getValidOnString", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "isProductPHP", "()Z", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "pricingModalInfo", "init", "(Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;)V", "getScreenTitle", "()Ljava/lang/String;", "onAcceptNewPriceButtonSelected", "onRemoveItemsButtonSelected", "showBackButtonMessage", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/ModificationsResourceProvider;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/PricingModalAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/ticketcommerce/analytics/manager/PricingModalAnalyticsManager;", "Lcom/disney/wdpro/ticketsandpasses/service/util/TnPClientServicesNewRelicCrashHelper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "Lcom/disney/wdpro/analytics/a;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "backCount", "I", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKPricingModalPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPricingModalPresenter.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/KPricingModalPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1056#2:254\n1056#2:255\n1878#2,3:256\n*S KotlinDebug\n*F\n+ 1 KPricingModalPresenter.kt\ncom/disney/wdpro/ticketcommerce/mvp/presenters/KPricingModalPresenter\n*L\n135#1:254\n162#1:255\n162#1:256,3\n*E\n"})
public final class KPricingModalPresenter extends TicketCommercePresenter<KPricingModalView> {

    @NotNull
    private final com.disney.wdpro.analytics.a abTestingHelper;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private PricingModalAnalyticsManager analyticsManager;
    private int backCount;

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;

    @NotNull
    private final TnPClientServicesNewRelicCrashHelper crashHelper;

    @NotNull
    private final ModificationsResourceProvider modificationsResourceProvider;

    @Nullable
    private KPricingModalInfo pricingModalInfo;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final x time;

    @NotNull
    private final UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public KPricingModalPresenter(@Nullable Bus bus, @NotNull x xVar, @NotNull ModificationsResourceProvider modificationsResourceProvider, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, @NotNull com.disney.wdpro.analytics.a aVar, @NotNull CouchbaseResourceManager couchbaseResourceManager) {
        super(bus);
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(modificationsResourceProvider, "modificationsResourceProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(tnPClientServicesNewRelicCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(unifiedCheckoutSecretConfig, "unifiedCheckoutSecretConfig");
        Intrinsics.checkNotNullParameter(aVar, "abTestingHelper");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        this.time = xVar;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.analyticsHelper = kVar;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private final void addPricingModalDescription() {
        TextItem textItem = new TextItem(this.couchbaseResourceManager.getMainDescriptionString(CouchbaseResourceConstants.PRICING_MODAL_MAIN_DESCRIPTION), RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM);
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.addPricingModalDescription(textItem);
        }
    }

    private final void addPricingModalInformation() {
        TextItem textItem = new TextItem(this.couchbaseResourceManager.getSecondaryDescriptionString(CouchbaseResourceConstants.PRICING_MODAL_SECONDARY_DESCRIPTION), RecyclerViewConstants.PRICE_CHANGE_INFORMATION_ITEM);
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.addPricingModalInformation(textItem);
        }
    }

    private final void addPricingModalItem() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy", Locale.US);
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        if (kPricingModalInfo != null) {
            String str = simpleDateFormat.format(kPricingModalInfo.getValidityStartDate());
            String str2 = simpleDateFormat.format(kPricingModalInfo.getValidityEndDate());
            String changeTicketTypeHubIcon = this.modificationsResourceProvider.getChangeTicketTypeHubIcon();
            Intrinsics.checkNotNullExpressionValue(changeTicketTypeHubIcon, "getChangeTicketTypeHubIcon(...)");
            String productName = kPricingModalInfo.getProductName();
            if (productName == null) {
                productName = "";
            }
            String validOnString = getValidOnString(kPricingModalInfo.getNumberOfDays(), str, str2);
            String newPriceString = this.couchbaseResourceManager.getNewPriceString(CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE);
            ProductPricing newPricing = kPricingModalInfo.getNewPricing();
            String str3 = TicketCommerceConstants.DOLLAR_SIGN + (newPricing != null ? newPricing.getSubtotal() : null);
            String priceBreakDownString = getPriceBreakDownString(new Function3() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.p
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return KPricingModalPresenter.addPricingModalItem$lambda$0$0(this.a, (String) obj, (String) obj2, (String) obj3);
                }
            });
            String oldPriceString = this.couchbaseResourceManager.getOldPriceString(CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE);
            ProductPricing oldPricing = kPricingModalInfo.getOldPricing();
            KPricingModalListItem kPricingModalListItem = new KPricingModalListItem(CollectionsKt.sortedWith(CollectionsKt.listOf(new KPricingModalItem(changeTicketTypeHubIcon, productName, validOnString, newPriceString, str3, priceBreakDownString, oldPriceString, TicketCommerceConstants.DOLLAR_SIGN + (oldPricing != null ? oldPricing.getSubtotal() : null), getPriceBreakDownString(new Function3() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return KPricingModalPresenter.addPricingModalItem$lambda$0$1(this.a, (String) obj, (String) obj2, (String) obj3);
                }
            }), 1)), new Comparator() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.KPricingModalPresenter$addPricingModalItem$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((KPricingModalItem) t).getSortingOrder()), Integer.valueOf(((KPricingModalItem) t2).getSortingOrder()));
                }
            }));
            KPricingModalView kPricingModalView = (KPricingModalView) this.view;
            if (kPricingModalView != null) {
                kPricingModalView.addPricingModalListItem(kPricingModalListItem);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addPricingModalItem$lambda$0$0(KPricingModalPresenter kPricingModalPresenter, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, "price");
        Intrinsics.checkNotNullParameter(str3, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        return kPricingModalPresenter.getNewPartyPriceBreakdownString(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addPricingModalItem$lambda$0$1(KPricingModalPresenter kPricingModalPresenter, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, "price");
        Intrinsics.checkNotNullParameter(str3, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        return kPricingModalPresenter.getOldPartyPriceBreakdownString(str, str2, str3);
    }

    private final String getNewPartyPriceBreakdownString(String quantity, String price, String ageGroup) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.couchbaseResourceManager.getNewPriceTemplateString(CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE_BREAKDOWN_TEMPLATE), TicketCommerceConstants.QUANTITY_VARIABLE, quantity, false, 4, (Object) null), "[price]", price, false, 4, (Object) null), TicketCommerceConstants.AGE_GROUP_VARIABLE, ageGroup, false, 4, (Object) null);
    }

    private final String getOldPartyPriceBreakdownString(String quantity, String price, String ageGroup) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.couchbaseResourceManager.getOldPriceTemplateString(CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE_TEMPLATE), TicketCommerceConstants.QUANTITY_VARIABLE, quantity, false, 4, (Object) null), "[price]", price, false, 4, (Object) null), TicketCommerceConstants.AGE_GROUP_VARIABLE, ageGroup, false, 4, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    private final String getPriceBreakDownString(Function3<? super String, ? super String, ? super String, String> priceBreakDownFunction) {
        ProductPricing newPricing;
        Map<String, PartySelectItem> partySelectMap;
        Set<Map.Entry<String, PartySelectItem>> setEntrySet;
        List listSortedWith;
        AgeGroupCount ageGroupCount;
        String ageGroupText;
        List<AgeGroupCount> partyMixList;
        Object next;
        AgeGroupCount ageGroupCount2;
        AgeGroup ageGroup;
        ProductPricing newPricing2;
        Map<String, PartySelectItem> partySelectMap2;
        StringBuilder sb = new StringBuilder();
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        int i = 0;
        int size = (kPricingModalInfo == null || (newPricing2 = kPricingModalInfo.getNewPricing()) == null || (partySelectMap2 = newPricing2.getPartySelectMap()) == null) ? 0 : partySelectMap2.size();
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        if (kPricingModalInfo2 != null && (newPricing = kPricingModalInfo2.getNewPricing()) != null && (partySelectMap = newPricing.getPartySelectMap()) != null && (setEntrySet = partySelectMap.entrySet()) != null && (listSortedWith = CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.KPricingModalPresenter$getPriceBreakDownString$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PartySelectItem) ((Map.Entry) t).getValue()).getAgeGroup(), ((PartySelectItem) ((Map.Entry) t2).getValue()).getAgeGroup());
            }
        })) != null) {
            for (Object obj : listSortedWith) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PartySelectItem partySelectItem = (PartySelectItem) ((Map.Entry) obj).getValue();
                KPricingModalInfo kPricingModalInfo3 = this.pricingModalInfo;
                if (kPricingModalInfo3 == null || (partyMixList = kPricingModalInfo3.getPartyMixList()) == null) {
                    ageGroupCount = null;
                } else {
                    Iterator<T> it = partyMixList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ageGroupCount2 = (AgeGroupCount) next;
                    } while (!StringsKt.equals((ageGroupCount2 == null || (ageGroup = ageGroupCount2.getAgeGroup()) == null) ? null : ageGroup.name(), partySelectItem.getAgeGroup(), true));
                    ageGroupCount = (AgeGroupCount) next;
                }
                KPricingModalView kPricingModalView = (KPricingModalView) this.view;
                if (kPricingModalView != null) {
                    AgeGroup ageGroupFromString = AgeGroup.fromString(partySelectItem.getAgeGroup());
                    Intrinsics.checkNotNullExpressionValue(ageGroupFromString, "fromString(...)");
                    ageGroupText = kPricingModalView.getAgeGroupText(ageGroupFromString);
                    if (ageGroupText == null) {
                        ageGroupText = "";
                    }
                } else {
                    ageGroupText = "";
                }
                String strValueOf = String.valueOf(ageGroupCount != null ? Integer.valueOf(ageGroupCount.getCount()) : null);
                String subtotal = ((Pricing) partySelectItem.getModificationPrice().c()).getSubtotal();
                Intrinsics.checkNotNullExpressionValue(subtotal, "getSubtotal(...)");
                sb.append((String) priceBreakDownFunction.invoke(strValueOf, subtotal, ageGroupText));
                if (i != size - 1) {
                    sb.append(StringUtils.LABEL_SEPARATOR);
                }
                i = i2;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String getValidOnString(Integer numOfDays, String validityStartDate, String validityEndDate) {
        if ((numOfDays != null ? numOfDays.intValue() : 0) != 1) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.couchbaseResourceManager.getValidOnMultipleDayTemplateString(CouchbaseResourceConstants.PRICING_MODAL_VALID_ON_MULTI_DAY_TEMPLATE), TicketCommerceConstants.NUM_OF_DAYS_VARIABLE, String.valueOf(numOfDays), false, 4, (Object) null), TicketCommerceConstants.VALIDITY_START_DATE_VARIABLE, validityStartDate == null ? "" : validityStartDate, false, 4, (Object) null), TicketCommerceConstants.VALIDITY_END_DATE_VARIABLE, validityEndDate == null ? "" : validityEndDate, false, 4, (Object) null);
        }
        if (isProductPHP()) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.couchbaseResourceManager.getValidOnMultipleDayTemplateString(CouchbaseResourceConstants.PRICING_MODAL_VALID_ON_SINGLE_DAY_PHP_TEMPLATE), TicketCommerceConstants.NUM_OF_DAYS_VARIABLE, String.valueOf(numOfDays), false, 4, (Object) null), TicketCommerceConstants.VALIDITY_START_DATE_VARIABLE, validityStartDate == null ? "" : validityStartDate, false, 4, (Object) null), TicketCommerceConstants.VALIDITY_END_DATE_VARIABLE, validityEndDate == null ? "" : validityEndDate, false, 4, (Object) null);
        }
        return StringsKt.replace$default(this.couchbaseResourceManager.getValidOnSingleDayTemplateString(CouchbaseResourceConstants.PRICING_MODAL_VALID_ON_SINGLE_DAY_TEMPLATE), TicketCommerceConstants.DATE_VARIABLE, validityStartDate == null ? "" : validityStartDate, false, 4, (Object) null);
    }

    private final void initButtons() {
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.initButtonLayout(this.couchbaseResourceManager.getAcceptPriceChangesString(CouchbaseResourceConstants.PRICING_MODAL_ACCEPT_PRICE_CHANGES), this.couchbaseResourceManager.getDeclinePriceChangesString(CouchbaseResourceConstants.PRICING_MODAL_DECLINE_PRICE_CHANGES));
        }
    }

    private final boolean isProductPHP() {
        EligibleProduct updatedProduct;
        EligibleProduct.AddOn addOn;
        String id;
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        if (kPricingModalInfo == null || (updatedProduct = kPricingModalInfo.getUpdatedProduct()) == null || (addOn = updatedProduct.getAddOn()) == null || (id = addOn.getId()) == null) {
            return false;
        }
        return StringsKt.contains(id, TicketCommerceConstants.PARK_HOPPER_PLUS, true);
    }

    private final void showContent() {
        addPricingModalDescription();
        addPricingModalItem();
        addPricingModalInformation();
        initButtons();
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.couchbaseResourceManager.getMainTitleString(CouchbaseResourceConstants.PRICING_MODAL_MAIN_TITLE);
    }

    public final void init(@NotNull KPricingModalInfo pricingModalInfo) {
        Intrinsics.checkNotNullParameter(pricingModalInfo, "pricingModalInfo");
        this.pricingModalInfo = pricingModalInfo;
        PricingModalAnalyticsManager pricingModalAnalyticsManager = new PricingModalAnalyticsManager(this.analyticsHelper, pricingModalInfo.getPartyMixList(), pricingModalInfo.getNewPricing(), pricingModalInfo.getOldPricing(), pricingModalInfo.getUpdatedProduct(), pricingModalInfo.getPricingModalOrigin(), pricingModalInfo.getAffiliationMap(), pricingModalInfo.getUserSwid());
        this.analyticsManager = pricingModalAnalyticsManager;
        pricingModalAnalyticsManager.trackStatePriceChange();
        showContent();
    }

    public final void onAcceptNewPriceButtonSelected() {
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        PricingModalAnalyticsManager pricingModalAnalyticsManager = null;
        if (kPricingModalView != null) {
            KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
            kPricingModalView.navigateBack(kPricingModalInfo != null ? kPricingModalInfo.getNagivationLaunchedFrom() : null, false);
        }
        PricingModalAnalyticsManager pricingModalAnalyticsManager2 = this.analyticsManager;
        if (pricingModalAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        } else {
            pricingModalAnalyticsManager = pricingModalAnalyticsManager2;
        }
        pricingModalAnalyticsManager.trackPriceChangeAccept();
    }

    public final void onRemoveItemsButtonSelected() {
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        PricingModalAnalyticsManager pricingModalAnalyticsManager = null;
        if (kPricingModalView != null) {
            KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
            kPricingModalView.navigateBack(kPricingModalInfo != null ? kPricingModalInfo.getNagivationLaunchedFrom() : null, true);
        }
        PricingModalAnalyticsManager pricingModalAnalyticsManager2 = this.analyticsManager;
        if (pricingModalAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        } else {
            pricingModalAnalyticsManager = pricingModalAnalyticsManager2;
        }
        pricingModalAnalyticsManager.trackPriceChangeDecline();
    }

    public final void showBackButtonMessage() {
        KPricingModalView kPricingModalView;
        String backButtonMessage = this.couchbaseResourceManager.getBackButtonMessage(CouchbaseResourceConstants.PRICING_MODAL_BACK_PRESSED_TOAST);
        if (this.backCount == 1 && !StringsKt.isBlank(backButtonMessage) && (kPricingModalView = (KPricingModalView) this.view) != null) {
            kPricingModalView.showToast(backButtonMessage);
        }
        this.backCount++;
    }
}
