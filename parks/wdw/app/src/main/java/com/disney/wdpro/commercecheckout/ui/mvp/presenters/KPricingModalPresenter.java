package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.managers.PricingModalAnalyticsManager;
import com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalItem;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commercecheckout.ui.model.TextItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricing;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KSelectedParty;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PreCheckoutFlow;
import com.disney.wdpro.commercecheckout.ui.mvp.model.PriceModalType;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ProductPricing;
import com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView;
import com.disney.wdpro.commercecheckout.util.ModalConstantsKt;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.google.common.base.y;
import com.squareup.otto.Bus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJK\u0010\u001c\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00162\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b(\u0010)J-\u0010*\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010)J'\u0010.\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010)J'\u0010/\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010)J-\u00104\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u001a2\b\u00103\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b4\u00105J-\u0010<\u001a\u00020\r2\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020706j\b\u0012\u0004\u0012\u000207`82\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u001a¢\u0006\u0004\b>\u0010$J\u0017\u0010A\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\rH\u0016¢\u0006\u0004\bE\u0010\u000fJ\r\u0010F\u001a\u00020\r¢\u0006\u0004\bF\u0010\u000fJ\u0017\u0010G\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bG\u0010BJ\r\u0010H\u001a\u00020\r¢\u0006\u0004\bH\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010IR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010JR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010K\u001a\u0004\bL\u0010MR*\u00109\u001a\u0016\u0012\u0004\u0012\u000207\u0018\u000106j\n\u0012\u0004\u0012\u000207\u0018\u0001`88\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010NR\u0016\u0010O\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010QR\u0018\u0010R\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/KPricingModalPresenter;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/BasePresenter;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/KPricingModalView;", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManager;", "pricingModalResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "commerceCheckoutDataManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/squareup/otto/Bus;Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManager;Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;Lcom/disney/wdpro/analytics/k;)V", "", "showContent", "()V", "addPricingModalDescription", "addPricingModalItem", "addPricingModalInformation", "initButtons", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ProductPricing;", "pricing", "", "Lcom/disney/wdpro/commercecheckout/mvp/models/AgeGroupCount;", "partyMixInfo", "Lkotlin/Function3;", "", "priceBreakDownFunction", "getPriceBreakDownString", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ProductPricing;Ljava/util/List;Lkotlin/jvm/functions/Function3;)Ljava/lang/String;", "downPayment", "getDownPaymentBreakdownString", "(Ljava/lang/String;)Ljava/lang/String;", "monthlyPayment", "getMonthlyPaymentBreakdownString", "getMonthlyPaymentBreakdownDisclaimer", "()Ljava/lang/String;", "downPaymentString", "monthlyPaymentString", "disclaimerString", "getCombinedPaymentBreakdownString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getCombinedPaymentBreakdownStringRegular", "quantity", AnalyticsContextData.KEY_PRICE, "ageGroup", "getNewPartyPriceBreakdownString", "getOldPartyPriceBreakdownString", "", "numOfDays", "validityStartDate", "validityEndDate", "getValidOnString", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Lkotlin/collections/ArrayList;", "pricingModalInfoList", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "navigationHandler", "init", "(Ljava/util/ArrayList;Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;)V", "getScreenTitle", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "validationCreateOrderModel", "onAcceptNewPriceButtonSelected", "(Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;)V", "onRemoveItemsButtonSelected", "()Lkotlin/Unit;", "reloadData", "showBackButtonMessage", "handleAcceptNewPrice", "handleRemoveItems", "Lcom/disney/wdpro/commercecheckout/ui/managers/PricingModalResourceManager;", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Ljava/util/ArrayList;", "backCount", "I", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "pricingModalInfo", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Lcom/disney/wdpro/commercecheckout/analytics/managers/PricingModalAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/commercecheckout/analytics/managers/PricingModalAnalyticsManager;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKPricingModalPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPricingModalPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/KPricingModalPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,414:1\n1056#2:415\n1878#2,3:416\n*S KotlinDebug\n*F\n+ 1 KPricingModalPresenter.kt\ncom/disney/wdpro/commercecheckout/ui/mvp/presenters/KPricingModalPresenter\n*L\n206#1:415\n206#1:416,3\n*E\n"})
public final class KPricingModalPresenter extends BasePresenter<KPricingModalView> {

    @NotNull
    private final k analyticsHelper;
    private PricingModalAnalyticsManager analyticsManager;
    private int backCount;

    @NotNull
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;

    @Nullable
    private CheckoutNavigationHandler navigationHandler;

    @Nullable
    private KPricingModalInfo pricingModalInfo;

    @Nullable
    private ArrayList<KPricingModalInfo> pricingModalInfoList;

    @NotNull
    private final PricingModalResourceManager pricingModalResourceManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreCheckoutFlow.values().length];
            try {
                iArr[PreCheckoutFlow.TICKET_TO_AP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreCheckoutFlow.AP_SALES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreCheckoutFlow.AP_RENEWAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public KPricingModalPresenter(@Nullable Bus bus, @NotNull PricingModalResourceManager pricingModalResourceManager, @NotNull CommerceCheckoutDataManager commerceCheckoutDataManager, @NotNull k kVar) {
        super(bus);
        Intrinsics.checkNotNullParameter(pricingModalResourceManager, "pricingModalResourceManager");
        Intrinsics.checkNotNullParameter(commerceCheckoutDataManager, "commerceCheckoutDataManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.pricingModalResourceManager = pricingModalResourceManager;
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.analyticsHelper = kVar;
    }

    private final void addPricingModalDescription() {
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        TextItem textItem = new TextItem(pricingModalResourceManager.getNativeModalBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_MAIN_DESCRIPTION), 6);
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.addPricingModalDescription(textItem);
        }
    }

    private final void addPricingModalInformation() {
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        TextItem textItem = new TextItem(pricingModalResourceManager.getNativeModalBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_SECONDARY_DESCRIPTION), 8);
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.addPricingModalInformation(textItem);
        }
    }

    private final void addPricingModalItem() {
        String validOnString;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(StringUtils.PCM_DATE_PATTERN, Locale.US);
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        if (kPricingModalInfo != null) {
            PriceModalType priceModalType = kPricingModalInfo.getPriceModalType();
            PriceModalType priceModalType2 = PriceModalType.ANNUAL_PASS;
            if (priceModalType == priceModalType2 || kPricingModalInfo.getValidityStartDate() == null || kPricingModalInfo.getValidityEndDate() == null) {
                validOnString = "";
            } else {
                validOnString = getValidOnString(kPricingModalInfo.getNumberOfDays(), simpleDateFormat.format(kPricingModalInfo.getValidityStartDate()), simpleDateFormat.format(kPricingModalInfo.getValidityEndDate()));
            }
            PriceModalType priceModalType3 = kPricingModalInfo.getPriceModalType();
            Intrinsics.checkNotNull(priceModalType3);
            String str = priceModalType3.equals(priceModalType2) ? ModalConstantsKt.ANNUAL_PASS_ICON : ModalConstantsKt.TICKET_ICON;
            ArrayList arrayList = new ArrayList();
            ArrayList<KPricingModalInfo> arrayList2 = this.pricingModalInfoList;
            Intrinsics.checkNotNull(arrayList2);
            Iterator<KPricingModalInfo> it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                KPricingModalInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                KPricingModalInfo kPricingModalInfo2 = next;
                String productName = kPricingModalInfo2.getProductName();
                String str2 = productName == null ? "" : productName;
                String nativeDefaultItemBody = this.pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2.getPriceModalType(), CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE);
                ProductPricing newPricing = kPricingModalInfo2.getNewPricing();
                String str3 = "$" + (newPricing != null ? newPricing.getTotal() : null);
                String str4 = getPriceBreakDownString(kPricingModalInfo2.getNewPricing(), kPricingModalInfo2.getPartyMixList(), new Function3() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return KPricingModalPresenter.addPricingModalItem$lambda$0$0(this.a, (String) obj, (String) obj2, (String) obj3);
                    }
                }) + getCombinedPaymentBreakdownString(getDownPaymentBreakdownString(kPricingModalInfo2.getNewDownPayment()), getMonthlyPaymentBreakdownString(kPricingModalInfo2.getNewMonthlyPayment()), getMonthlyPaymentBreakdownDisclaimer());
                String nativeDefaultItemBody2 = this.pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2.getPriceModalType(), CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE);
                ProductPricing oldPricing = kPricingModalInfo2.getOldPricing();
                Iterator<KPricingModalInfo> it2 = it;
                arrayList.add(new KPricingModalItem(str, str2, validOnString, nativeDefaultItemBody, str3, str4, nativeDefaultItemBody2, "$" + (oldPricing != null ? oldPricing.getTotal() : null), getPriceBreakDownString(kPricingModalInfo2.getOldPricing(), kPricingModalInfo2.getPartyMixList(), new Function3() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return KPricingModalPresenter.addPricingModalItem$lambda$0$1(this.a, (String) obj, (String) obj2, (String) obj3);
                    }
                }) + getCombinedPaymentBreakdownStringRegular(getDownPaymentBreakdownString(kPricingModalInfo2.getOldDownPayment()), getMonthlyPaymentBreakdownString(kPricingModalInfo2.getOldMonthlyPayment()), getMonthlyPaymentBreakdownDisclaimer()), 1));
                it = it2;
            }
            KPricingModalListItem kPricingModalListItem = new KPricingModalListItem(arrayList);
            KPricingModalView kPricingModalView = (KPricingModalView) this.view;
            if (kPricingModalView != null) {
                kPricingModalView.addPricingModalListItem(kPricingModalListItem);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addPricingModalItem$lambda$0$0(KPricingModalPresenter kPricingModalPresenter, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, AnalyticsContextData.KEY_PRICE);
        Intrinsics.checkNotNullParameter(str3, "ageGroup");
        return kPricingModalPresenter.getNewPartyPriceBreakdownString(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addPricingModalItem$lambda$0$1(KPricingModalPresenter kPricingModalPresenter, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "quantity");
        Intrinsics.checkNotNullParameter(str2, AnalyticsContextData.KEY_PRICE);
        Intrinsics.checkNotNullParameter(str3, "ageGroup");
        return kPricingModalPresenter.getOldPartyPriceBreakdownString(str, str2, str3);
    }

    private final String getCombinedPaymentBreakdownString(String downPaymentString, String monthlyPaymentString, String disclaimerString) {
        if (y.b(downPaymentString) && y.b(monthlyPaymentString)) {
            return "";
        }
        return "<br><b>" + downPaymentString + "</b><br><b>" + monthlyPaymentString + "</b><br>" + disclaimerString;
    }

    private final String getCombinedPaymentBreakdownStringRegular(String downPaymentString, String monthlyPaymentString, String disclaimerString) {
        if (y.b(downPaymentString) && y.b(monthlyPaymentString)) {
            return "";
        }
        return StringUtils.NEW_LINE + downPaymentString + StringUtils.NEW_LINE + monthlyPaymentString + StringUtils.NEW_LINE + disclaimerString;
    }

    private final String getDownPaymentBreakdownString(String downPayment) {
        if (y.b(downPayment)) {
            return "";
        }
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        String str = (preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()]) == 1 ? CouchbaseResourceConstants.PRICING_MODAL_DOWN_PAYMENT_TICKET_TO_AP_TEMPLATE : CouchbaseResourceConstants.PRICING_MODAL_DOWN_PAYMENT_TEMPLATE;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        String nativeDefaultItemBody = pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, str);
        Intrinsics.checkNotNull(downPayment);
        return StringsKt.replace$default(nativeDefaultItemBody, ModalConstantsKt.DOWN_PAYMENT_VARIABLE, downPayment, false, 4, (Object) null);
    }

    private final String getMonthlyPaymentBreakdownDisclaimer() {
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        String str = (preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()]) == 1 ? CouchbaseResourceConstants.PRICING_MODAL_MONTHLY_PAYMENT_TICKET_TO_AP_DISCLAIMER_TEMPLATE : CouchbaseResourceConstants.PRICING_MODAL_MONTHLY_PAYMENT_DISCLAIMER_TEMPLATE;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        return pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, str);
    }

    private final String getMonthlyPaymentBreakdownString(String monthlyPayment) {
        if (y.b(monthlyPayment)) {
            return "";
        }
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        String str = (preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()]) == 1 ? CouchbaseResourceConstants.PRICING_MODAL_MONTHLY_PAYMENT_TICKET_TO_AP_TEMPLATE : CouchbaseResourceConstants.PRICING_MODAL_MONTHLY_PAYMENT_TEMPLATE;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        String nativeDefaultItemBody = pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, str);
        Intrinsics.checkNotNull(monthlyPayment);
        return StringsKt.replace$default(nativeDefaultItemBody, ModalConstantsKt.MONTHLY_PAYMENT_VARIABLE, monthlyPayment, false, 4, (Object) null);
    }

    private final String getNewPartyPriceBreakdownString(String quantity, String price, String ageGroup) {
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        String str = (preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()]) == 1 ? CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE_BREAKDOWN_TEMPLATE_TICKET_TO_AP : CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE_BREAKDOWN_TEMPLATE;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, str), ModalConstantsKt.QUANTITY_VARIABLE, quantity, false, 4, (Object) null), ModalConstantsKt.FROM_PRICE_VARIABLE, "$" + price, false, 4, (Object) null), ModalConstantsKt.AGE_GROUP_VARIABLE, ageGroup, false, 4, (Object) null);
    }

    private final String getOldPartyPriceBreakdownString(String quantity, String price, String ageGroup) {
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        String str = (preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()]) == 1 ? CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE_BREAKDOWN_TEMPLATE_TICKET_TO_AP : CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE_TEMPLATE;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, str), ModalConstantsKt.QUANTITY_VARIABLE, quantity, false, 4, (Object) null), ModalConstantsKt.FROM_PRICE_VARIABLE, "$" + price, false, 4, (Object) null), ModalConstantsKt.AGE_GROUP_VARIABLE, ageGroup, false, 4, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    private final String getPriceBreakDownString(ProductPricing pricing, List<? extends AgeGroupCount> partyMixInfo, Function3<? super String, ? super String, ? super String, String> priceBreakDownFunction) {
        Map<String, KSelectedParty> selectedPartyMap;
        Set<Map.Entry<String, KSelectedParty>> setEntrySet;
        List listSortedWith;
        AgeGroupCount ageGroupCount;
        String ageGroupText;
        String subtotal;
        Object next;
        AgeGroupCount ageGroupCount2;
        ModalAgeGroup ageGroup;
        Map<String, KSelectedParty> selectedPartyMap2;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int size = (pricing == null || (selectedPartyMap2 = pricing.getSelectedPartyMap()) == null) ? 0 : selectedPartyMap2.size();
        if (pricing != null && (selectedPartyMap = pricing.getSelectedPartyMap()) != null && (setEntrySet = selectedPartyMap.entrySet()) != null && (listSortedWith = CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.KPricingModalPresenter$getPriceBreakDownString$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((KSelectedParty) ((Map.Entry) t).getValue()).getAgeGroup(), ((KSelectedParty) ((Map.Entry) t2).getValue()).getAgeGroup());
            }
        })) != null) {
            for (Object obj : listSortedWith) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                KSelectedParty kSelectedParty = (KSelectedParty) ((Map.Entry) obj).getValue();
                String str = null;
                str = null;
                if (partyMixInfo != null) {
                    Iterator<T> it = partyMixInfo.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ageGroupCount2 = (AgeGroupCount) next;
                    } while (!StringsKt.equals((ageGroupCount2 == null || (ageGroup = ageGroupCount2.getAgeGroup()) == null) ? null : ageGroup.name(), kSelectedParty.getAgeGroup(), true));
                    ageGroupCount = (AgeGroupCount) next;
                } else {
                    ageGroupCount = null;
                }
                KPricingModalView kPricingModalView = (KPricingModalView) this.view;
                if (kPricingModalView != null) {
                    ModalAgeGroup modalAgeGroupFromString = ModalAgeGroup.fromString(kSelectedParty.getAgeGroup());
                    Intrinsics.checkNotNullExpressionValue(modalAgeGroupFromString, "fromString(...)");
                    ageGroupText = kPricingModalView.getAgeGroupText(modalAgeGroupFromString);
                    if (ageGroupText == null) {
                        ageGroupText = "";
                    }
                } else {
                    ageGroupText = "";
                }
                KPricing pricing2 = kSelectedParty.getPricing();
                if (pricing2 != null && (subtotal = pricing2.getSubtotal()) != null) {
                    str = (String) priceBreakDownFunction.invoke(String.valueOf(ageGroupCount != null ? Integer.valueOf(ageGroupCount.getCount()) : null), subtotal, ageGroupText);
                }
                if (str != null) {
                    sb.append(str);
                    if (i != size - 1) {
                        sb.append(", ");
                    }
                }
                i = i2;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String getValidOnString(Integer numOfDays, String validityStartDate, String validityEndDate) {
        if (numOfDays != null && numOfDays.intValue() == 1) {
            PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
            KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
            return StringsKt.replace$default(pricingModalResourceManager.getNativeDefaultItemBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_VALID_ON_SINGLE_DAY_TEMPLATE), ModalConstantsKt.DATE_VARIABLE, validityStartDate == null ? "" : validityStartDate, false, 4, (Object) null);
        }
        PricingModalResourceManager pricingModalResourceManager2 = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(pricingModalResourceManager2.getNativeDefaultItemBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_VALID_ON_MULTI_DAY_TEMPLATE), ModalConstantsKt.NUM_OF_DAYS_VARIABLE, String.valueOf(numOfDays), false, 4, (Object) null), ModalConstantsKt.VALIDITY_START_DATE_VARIABLE, validityStartDate == null ? "" : validityStartDate, false, 4, (Object) null), ModalConstantsKt.VALIDITY_END_DATE_VARIABLE, validityEndDate == null ? "" : validityEndDate, false, 4, (Object) null);
    }

    private final void initButtons() {
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
            KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
            String nativeModalBody = pricingModalResourceManager.getNativeModalBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_ACCEPT_PRICE_CHANGES);
            PricingModalResourceManager pricingModalResourceManager2 = this.pricingModalResourceManager;
            KPricingModalInfo kPricingModalInfo2 = this.pricingModalInfo;
            kPricingModalView.initButtonLayout(nativeModalBody, pricingModalResourceManager2.getNativeModalBody(kPricingModalInfo2 != null ? kPricingModalInfo2.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_DECLINE_PRICE_CHANGES));
        }
    }

    private final void showContent() {
        addPricingModalDescription();
        addPricingModalItem();
        addPricingModalInformation();
        initButtons();
    }

    @NotNull
    public final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    public final String getScreenTitle() {
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        return pricingModalResourceManager.getNativeModalBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_MAIN_TITLE);
    }

    public final void handleAcceptNewPrice(@Nullable CreateOrderModel validationCreateOrderModel) {
        this.commerceCheckoutDataManager.setValidationCreateOrderModel(validationCreateOrderModel);
        PricingModalAnalyticsManager pricingModalAnalyticsManager = this.analyticsManager;
        if (pricingModalAnalyticsManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
            pricingModalAnalyticsManager = null;
        }
        pricingModalAnalyticsManager.trackPriceChangeAccept();
        CheckoutNavigationHandler checkoutNavigationHandler = this.navigationHandler;
        if (checkoutNavigationHandler != null) {
            checkoutNavigationHandler.navigateOneStepBack();
        }
    }

    public final void handleRemoveItems() {
        PricingModalAnalyticsManager pricingModalAnalyticsManager = null;
        this.commerceCheckoutDataManager.setValidationCreateOrderModel(null);
        PricingModalAnalyticsManager pricingModalAnalyticsManager2 = this.analyticsManager;
        if (pricingModalAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        } else {
            pricingModalAnalyticsManager = pricingModalAnalyticsManager2;
        }
        pricingModalAnalyticsManager.trackPriceChangeDecline();
        CheckoutNavigationHandler checkoutNavigationHandler = this.navigationHandler;
        if (checkoutNavigationHandler != null) {
            checkoutNavigationHandler.finishCheckoutFlowFailure();
        }
    }

    public final void init(@NotNull ArrayList<KPricingModalInfo> pricingModalInfoList, @NotNull CheckoutNavigationHandler navigationHandler) {
        Intrinsics.checkNotNullParameter(pricingModalInfoList, "pricingModalInfoList");
        Intrinsics.checkNotNullParameter(navigationHandler, "navigationHandler");
        this.pricingModalInfoList = pricingModalInfoList;
        this.pricingModalInfo = (KPricingModalInfo) CollectionsKt.first(pricingModalInfoList);
        this.navigationHandler = navigationHandler;
        PricingModalAnalyticsManager pricingModalAnalyticsManager = new PricingModalAnalyticsManager(this.analyticsHelper, pricingModalInfoList);
        this.analyticsManager = pricingModalAnalyticsManager;
        pricingModalAnalyticsManager.trackStatePriceChange();
        showContent();
    }

    public final void onAcceptNewPriceButtonSelected(@Nullable CreateOrderModel validationCreateOrderModel) {
        KPricingModalView kPricingModalView = (KPricingModalView) this.view;
        if (kPricingModalView != null) {
            kPricingModalView.handleAcceptNewPrice(validationCreateOrderModel);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Unit onRemoveItemsButtonSelected() throws NoWhenBranchMatchedException {
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        PreCheckoutFlow preCheckoutFlow = kPricingModalInfo != null ? kPricingModalInfo.getPreCheckoutFlow() : null;
        int i = preCheckoutFlow == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preCheckoutFlow.ordinal()];
        if (i == -1) {
            KPricingModalView kPricingModalView = (KPricingModalView) this.view;
            if (kPricingModalView == null) {
                return null;
            }
            kPricingModalView.handleRemoveItems();
            return Unit.INSTANCE;
        }
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        KPricingModalView kPricingModalView2 = (KPricingModalView) this.view;
        if (kPricingModalView2 == null) {
            return null;
        }
        kPricingModalView2.handleRemoveItems();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void reloadData() {
    }

    public final void showBackButtonMessage() {
        KPricingModalView kPricingModalView;
        PricingModalResourceManager pricingModalResourceManager = this.pricingModalResourceManager;
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        String nativeModalBody = pricingModalResourceManager.getNativeModalBody(kPricingModalInfo != null ? kPricingModalInfo.getPriceModalType() : null, CouchbaseResourceConstants.PRICING_MODAL_BACK_PRESSED_TOAST);
        if (this.backCount > 1 && !StringsKt.isBlank(nativeModalBody) && (kPricingModalView = (KPricingModalView) this.view) != null) {
            kPricingModalView.showToast(nativeModalBody);
        }
        this.backCount++;
    }
}
