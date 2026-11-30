package com.disney.wdpro.sag.common.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.sag.analytics.model.ProductAnalytic;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.datasource.database.orders.OrderPaymentMethod;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.FacilityUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u001b\b'\u0018\u0000 ]2\u00020\u0001:\u0001]B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010$\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001fH\u0000¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020!2\u0006\u0010%\u001a\u00020\b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001fH\u0000¢\u0006\u0004\b&\u0010#J+\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH&¢\u0006\u0004\b*\u0010+JM\u00101\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010.\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u00100J/\u00109\u001a\u00020\b2\u0006\u00103\u001a\u0002022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0004\b7\u00108J1\u0010;\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010:\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bA\u0010BJ+\u0010E\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH&¢\u0006\u0004\bE\u0010FJ3\u0010H\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010G\u001a\u00020\u0006H&¢\u0006\u0004\bH\u0010IJ)\u0010K\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH&¢\u0006\u0004\bM\u0010NJ\u001f\u0010O\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH&¢\u0006\u0004\bO\u0010NJ+\u0010P\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH&¢\u0006\u0004\bP\u0010FJ3\u0010Q\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010.\u001a\u00020\u0006H&¢\u0006\u0004\bQ\u0010IJ\u001f\u0010R\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH&¢\u0006\u0004\bR\u0010NJ\u001f\u0010S\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH&¢\u0006\u0004\bS\u0010NJ7\u0010W\u001a\u00020!2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\bH&¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR\u0014\u0010\\\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/disney/wdpro/sag/common/analytics/MMCPriceCheckBaseAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "friendlyName", "", "isFriendlyNameDisplayed", "(Z)Ljava/lang/String;", "", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;", "paymentMethodsList", "withStored", "getCreditCardAbbreviations", "(Ljava/util/List;Z)Ljava/lang/String;", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "getStoredValueCardsAbbreviations", "(Ljava/util/List;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Z)Ljava/lang/String;", "paymentMethod", "getAbbreviatePaymentMethod", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderPaymentMethod;Z)Ljava/lang/String;", "buildDVICPaymentMethodAbbreviation", "(Ljava/util/List;)Ljava/lang/String;", "", "createAnalyticsMap$scan_and_go_lib_release", "()Ljava/util/Map;", "createAnalyticsMap", "state", "", "context", "", "trackState$scan_and_go_lib_release", "(Ljava/lang/String;Ljava/util/Map;)V", "trackState", "action", "trackAction$scan_and_go_lib_release", "trackAction", "facilityId", "facilityName", "getBaseFacilityContext", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "linkCategory", "searchKeyword", "searchSuccessful", "getFacilityContext$scan_and_go_lib_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/Map;", "getFacilityContext", "Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;", "product", "event", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", ScanAndGoApiPathConstants.PATH_ORDER, "getProductStringFromProductAnalytic$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;Ljava/lang/String;Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;)Ljava/lang/String;", "getProductStringFromProductAnalytic", "withExtraColons", "getPaymentMethodsAnalytics", "(Ljava/util/List;ZZ)Ljava/lang/String;", "getProductDiscount$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;)Ljava/lang/String;", "getProductDiscount", "image", "putImageString", "(Ljava/lang/String;)Ljava/lang/String;", "", "numberOfItemsInCart", "trackStateScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "scanSuccessful", "trackActionScan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toggle", "trackActionFlashlightToggle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "trackActionExitScanner", "(Ljava/lang/String;Ljava/lang/String;)V", "trackActionOpenManualSearch", "trackStateManualSearch", "trackActionManualSearch", "trackActionOnOpenScanner", "trackActionExitManualSearch", "alertTitle", "alertMessage", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "trackEnterBarcodeUserAlert", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/k;", "getTag", "()Ljava/lang/String;", "tag", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMCPriceCheckBaseAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMCPriceCheckBaseAnalytics.kt\ncom/disney/wdpro/sag/common/analytics/MMCPriceCheckBaseAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,368:1\n1#2:369\n827#3:370\n855#3,2:371\n1563#3:376\n1634#3,3:377\n827#3:380\n855#3,2:381\n774#3:383\n865#3,2:384\n774#3:386\n865#3,2:387\n1563#3:389\n1634#3,3:390\n1056#3:393\n1491#3:394\n1516#3,3:395\n1519#3,3:405\n1491#3:409\n1516#3,3:410\n1519#3,3:420\n827#3:425\n855#3,2:426\n774#3:429\n865#3,2:430\n1104#4,3:373\n382#5,7:398\n382#5,7:413\n216#6:408\n216#6,2:423\n217#6:428\n*S KotlinDebug\n*F\n+ 1 MMCPriceCheckBaseAnalytics.kt\ncom/disney/wdpro/sag/common/analytics/MMCPriceCheckBaseAnalytics\n*L\n153#1:370\n153#1:371,2\n167#1:376\n167#1:377,3\n170#1:380\n170#1:381,2\n197#1:383\n197#1:384,2\n211#1:386\n211#1:387,2\n212#1:389\n212#1:390,3\n214#1:393\n216#1:394\n216#1:395,3\n216#1:405,3\n220#1:409\n220#1:410,3\n220#1:420,3\n232#1:425\n232#1:426,2\n264#1:429\n264#1:430,2\n156#1:373,3\n216#1:398,7\n220#1:413,7\n217#1:408\n221#1:423,2\n217#1:428\n*E\n"})
public abstract class MMCPriceCheckBaseAnalytics {

    @NotNull
    public static final String ANALYTICS_ACTION_ADD_TO_CART = "AddToCart";

    @NotNull
    public static final String ANALYTICS_ACTION_CANCEL_ADD_TO_BAG = "CancelAddtoBag";

    @NotNull
    public static final String ANALYTICS_ACTION_CLOSE = "Close";

    @NotNull
    public static final String ANALYTICS_ACTION_DISMISS = "Dismiss";

    @NotNull
    public static final String ANALYTICS_ACTION_EXIT_MANUAL_SEARCH = "Exit_Search";

    @NotNull
    public static final String ANALYTICS_ACTION_EXIT_SCANNER = "Exit_Scanner";

    @NotNull
    public static final String ANALYTICS_ACTION_FLASHLIGHT_OFF = "Flashlight_Off";

    @NotNull
    public static final String ANALYTICS_ACTION_FLASHLIGHT_ON = "Flashlight_On";

    @NotNull
    public static final String ANALYTICS_ACTION_MANUAL_SCAN = "Search";

    @NotNull
    public static final String ANALYTICS_ACTION_OPEN_MANUAL_SEARCH = "ManualSearch";

    @NotNull
    public static final String ANALYTICS_ACTION_OPEN_SCAN = "OpenScanner";

    @NotNull
    public static final String ANALYTICS_ACTION_USER_ALERT = "UserAlert";

    @NotNull
    private static final String ANALYTICS_CARD_STATE_NEW = "new";

    @NotNull
    private static final String ANALYTICS_CARD_STATE_STORED = "stored";

    @NotNull
    public static final String ANALYTICS_EVENTS_VALUE_223 = "event223";

    @NotNull
    public static final String ANALYTICS_KEY_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String ANALYTICS_KEY_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String ANALYTICS_KEY_CART_ITEMS = "cartitems";

    @NotNull
    public static final String ANALYTICS_KEY_EVENTS = "&&events";

    @NotNull
    public static final String ANALYTICS_KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String ANALYTICS_KEY_ONESOURCE_ID = "onesourceid";

    @NotNull
    public static final String ANALYTICS_KEY_PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String ANALYTICS_KEY_PRODUCTS = "&&products";

    @NotNull
    public static final String ANALYTICS_KEY_SEARCH_KEYWORD = "search.keyword";

    @NotNull
    public static final String ANALYTICS_KEY_SEARCH_RESULT_NUMBER = "search.results.number";

    @NotNull
    public static final String ANALYTICS_PRODUCT_FLAG_EVAR_131 = "evar131";

    @NotNull
    private static final String ANALYTICS_PRODUCT_FLAG_EVAR_15 = "evar15";

    @NotNull
    public static final String ANALYTICS_PRODUCT_FLAG_EVAR_20 = "evar20";

    @NotNull
    private static final String ANALYTICS_PRODUCT_FLAG_EVAR_61 = "evar61";

    @NotNull
    private static final String ANALYTICS_SEARCH_RESULT = "1";

    @NotNull
    public static final String ANALYTICS_VALUE_1 = "1";

    @NotNull
    private static final String ANALYTICS_VALUE_DISNEY_VISA_CARD = "DisneyVisa";

    @NotNull
    public static final String ANALYTICS_VALUE_STORE_MERCH = "merch";

    @NotNull
    private static final String DVIC_CARD_TYPE = "DVIC";

    @NotNull
    private static final String FRIENDLY_NAME_DISPLAYED = "Friendly Name Displayed";

    @NotNull
    private static final String IMAGE_DISPLAYED = "Image Displayed";

    @NotNull
    private static final String ISSUER_NAME_DISNEY_VISA = "DISNEY_VISA";

    @NotNull
    private static final String NON_FRIENDLY_NAME_DISPLAYED = "Non-Friendly Name Displayed";

    @NotNull
    private static final String NO_IMAGE_DISPLAYED = "No Image Displayed";

    @NotNull
    private final k analyticsHelper;
    public static final int $stable = 8;

    @NotNull
    private static final Regex ANALYTICS_DISCOUNTS_SPECIAL_CHARACTERS_REGEX = new Regex("[:,-]");

    public MMCPriceCheckBaseAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final String buildDVICPaymentMethodAbbreviation(List<OrderPaymentMethod> paymentMethodsList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : paymentMethodsList) {
            if (Intrinsics.areEqual(((OrderPaymentMethod) obj).getCardType(), CardTypeEnum.DVIC.toString())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.sag.common.analytics.b
            public final Object invoke(Object obj2) {
                return MMCPriceCheckBaseAnalytics.buildDVICPaymentMethodAbbreviation$lambda$1((OrderPaymentMethod) obj2);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildDVICPaymentMethodAbbreviation$lambda$1(OrderPaymentMethod orderPaymentMethod) {
        Intrinsics.checkNotNullParameter(orderPaymentMethod, "it");
        return "DVIC_" + (Intrinsics.areEqual(orderPaymentMethod.isStored(), Boolean.TRUE) ? ANALYTICS_CARD_STATE_STORED : ANALYTICS_CARD_STATE_NEW);
    }

    private final String getAbbreviatePaymentMethod(OrderPaymentMethod paymentMethod, boolean withStored) {
        String strName;
        if (paymentMethod.getCardIssuer() == IssuerNameEnum.VIS && Intrinsics.areEqual(paymentMethod.getCardName(), ISSUER_NAME_DISNEY_VISA)) {
            strName = ANALYTICS_VALUE_DISNEY_VISA_CARD;
        } else if (paymentMethod.getCardIssuer() == IssuerNameEnum.SV) {
            strName = "RC";
        } else {
            IssuerNameEnum cardIssuer = paymentMethod.getCardIssuer();
            strName = cardIssuer != null ? cardIssuer.name() : null;
        }
        if (!withStored) {
            return strName == null ? "" : strName;
        }
        return strName + "_" + (Intrinsics.areEqual(paymentMethod.isStored(), Boolean.TRUE) ? ANALYTICS_CARD_STATE_STORED : ANALYTICS_CARD_STATE_NEW);
    }

    private final String getCreditCardAbbreviations(List<OrderPaymentMethod> paymentMethodsList, final boolean withStored) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : paymentMethodsList) {
            if (Intrinsics.areEqual(((OrderPaymentMethod) obj).getCardType(), CardTypeEnum.CREDIT_CARD.toString())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.sag.common.analytics.a
            public final Object invoke(Object obj2) {
                return MMCPriceCheckBaseAnalytics.getCreditCardAbbreviations$lambda$1(this.a, withStored, (OrderPaymentMethod) obj2);
            }
        }, 30, (Object) null);
    }

    static /* synthetic */ String getCreditCardAbbreviations$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, List list, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCreditCardAbbreviations");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return mMCPriceCheckBaseAnalytics.getCreditCardAbbreviations(list, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getCreditCardAbbreviations$lambda$1(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, boolean z, OrderPaymentMethod orderPaymentMethod) {
        Intrinsics.checkNotNullParameter(orderPaymentMethod, "it");
        return mMCPriceCheckBaseAnalytics.getAbbreviatePaymentMethod(orderPaymentMethod, z);
    }

    public static /* synthetic */ Map getFacilityContext$scan_and_go_lib_release$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFacilityContext");
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        return mMCPriceCheckBaseAnalytics.getFacilityContext$scan_and_go_lib_release(str, str2, str3, str4, z);
    }

    public static /* synthetic */ String getPaymentMethodsAnalytics$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, List list, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaymentMethodsAnalytics");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return mMCPriceCheckBaseAnalytics.getPaymentMethodsAnalytics(list, z, z2);
    }

    public static /* synthetic */ String getProductStringFromProductAnalytic$scan_and_go_lib_release$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, ProductAnalytic productAnalytic, String str, Order order, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProductStringFromProductAnalytic");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            order = null;
        }
        return mMCPriceCheckBaseAnalytics.getProductStringFromProductAnalytic$scan_and_go_lib_release(productAnalytic, str, order);
    }

    private final String getStoredValueCardsAbbreviations(List<OrderPaymentMethod> paymentMethodsList, CardTypeEnum cardType, boolean withStored) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : paymentMethodsList) {
            if (Intrinsics.areEqual(((OrderPaymentMethod) obj).getCardType(), cardType.toString())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(getAbbreviatePaymentMethod((OrderPaymentMethod) it.next(), withStored));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics$getStoredValueCardsAbbreviations$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) t, (String) t2);
            }
        });
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listSortedWith) {
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((String) obj2, new String[]{"_"}, false, 0, 6, (Object) null));
            Object arrayList4 = linkedHashMap.get(str);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(str, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            List list = (List) ((Map.Entry) it2.next()).getValue();
            ArrayList arrayList5 = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list) {
                String str2 = (String) obj3;
                Object arrayList6 = linkedHashMap2.get(str2);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                    linkedHashMap2.put(str2, arrayList6);
                }
                ((List) arrayList6).add(obj3);
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                arrayList5.add(((List) entry.getValue()).size() + ((String) entry.getKey()));
            }
            String str3 = withStored ? list.size() + "_" : "";
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : arrayList5) {
                String str4 = (String) obj4;
                if (str4 != null && str4.length() != 0) {
                    arrayList7.add(obj4);
                }
            }
            arrayList3.add(str3 + CollectionsKt.joinToString$default(arrayList7, ScanAndGoConstantsKt.DASH_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        return CollectionsKt.joinToString$default(arrayList3, ScanAndGoConstantsKt.COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    static /* synthetic */ String getStoredValueCardsAbbreviations$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, List list, CardTypeEnum cardTypeEnum, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStoredValueCardsAbbreviations");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return mMCPriceCheckBaseAnalytics.getStoredValueCardsAbbreviations(list, cardTypeEnum, z);
    }

    private final String isFriendlyNameDisplayed(boolean friendlyName) {
        return friendlyName ? FRIENDLY_NAME_DISPLAYED : NON_FRIENDLY_NAME_DISPLAYED;
    }

    public static /* synthetic */ void trackActionManualSearch$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, String str, String str2, String str3, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackActionManualSearch");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        mMCPriceCheckBaseAnalytics.trackActionManualSearch(str, str2, str3, z);
    }

    public static /* synthetic */ void trackActionScan$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, String str, String str2, String str3, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackActionScan");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        mMCPriceCheckBaseAnalytics.trackActionScan(str, str2, str3, z);
    }

    public static /* synthetic */ void trackStateManualSearch$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, String str, String str2, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackStateManualSearch");
        }
        if ((i & 4) != 0) {
            num = null;
        }
        mMCPriceCheckBaseAnalytics.trackStateManualSearch(str, str2, num);
    }

    public static /* synthetic */ void trackStateScan$default(MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics, String str, String str2, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackStateScan");
        }
        if ((i & 4) != 0) {
            num = null;
        }
        mMCPriceCheckBaseAnalytics.trackStateScan(str, str2, num);
    }

    @NotNull
    public final Map<String, String> createAnalyticsMap$scan_and_go_lib_release() {
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNullExpressionValue(mapR, "getDefaultContext(...)");
        return mapR;
    }

    @NotNull
    public abstract Map<String, String> getBaseFacilityContext(@NotNull String facilityId, @NotNull String facilityName);

    @NotNull
    public final Map<String, String> getFacilityContext$scan_and_go_lib_release(@NotNull String facilityId, @NotNull String facilityName, @Nullable String linkCategory, @Nullable String searchKeyword, boolean searchSuccessful) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Map<String, String> mapCreateAnalyticsMap$scan_and_go_lib_release = createAnalyticsMap$scan_and_go_lib_release();
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_PAGE_DETAIL_NAME, facilityName);
        mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_ONESOURCE_ID, FacilityUtils.INSTANCE.getOneSourceId(facilityId));
        if (linkCategory != null) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_LINK_CATEGORY, linkCategory);
        }
        if (searchKeyword != null) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_SEARCH_KEYWORD, searchKeyword);
        }
        if (searchSuccessful) {
            mapCreateAnalyticsMap$scan_and_go_lib_release.put(ANALYTICS_KEY_SEARCH_RESULT_NUMBER, "1");
        }
        return mapCreateAnalyticsMap$scan_and_go_lib_release;
    }

    @NotNull
    public final String getPaymentMethodsAnalytics(@NotNull List<OrderPaymentMethod> paymentMethodsList, boolean withExtraColons, boolean withStored) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(paymentMethodsList, "paymentMethodsList");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getCreditCardAbbreviations(paymentMethodsList, withStored));
        arrayList.add(getStoredValueCardsAbbreviations(paymentMethodsList, CardTypeEnum.GIFT_CARD, withStored));
        arrayList.add(getStoredValueCardsAbbreviations(paymentMethodsList, CardTypeEnum.REWARDS_CARD, withStored));
        arrayList.add(buildDVICPaymentMethodAbbreviation(paymentMethodsList));
        if (withExtraColons) {
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ScanAndGoConstantsKt.COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        int i = 0;
        for (int i2 = 0; i2 < strJoinToString$default.length(); i2++) {
            if (strJoinToString$default.charAt(i2) == ':') {
                i++;
            }
        }
        if (withExtraColons) {
            int i3 = 5 - i;
            for (int i4 = 0; i4 < i3; i4++) {
                strJoinToString$default = ((Object) strJoinToString$default) + ScanAndGoConstantsKt.COLON_CHARACTER;
            }
        }
        return strJoinToString$default;
    }

    @Nullable
    public final String getProductDiscount$scan_and_go_lib_release(@NotNull ProductAnalytic product) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(product, "product");
        List<ProductAnalytic.DiscountAnalytic> discounts = product.getDiscounts();
        if (discounts != null) {
            List<ProductAnalytic.DiscountAnalytic> list = discounts;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ProductAnalytic.DiscountAnalytic discountAnalytic : list) {
                arrayList.add(ScanAndGoExtensionsKt.removeSpecialCharacters(discountAnalytic.getName(), ANALYTICS_DISCOUNTS_SPECIAL_CHARACTERS_REGEX) + ScanAndGoConstantsKt.COLON_CHARACTER + ScanAndGoExtensionsKt.toFormattedPrice$default(Float.valueOf(discountAnalytic.getDiscountValue()), false, 1, null));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, ScanAndGoConstantsKt.DASH_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0088, please report this as an issue */
    @NotNull
    public final String getProductStringFromProductAnalytic$scan_and_go_lib_release(@NotNull ProductAnalytic product, @Nullable String event, @Nullable Order order) {
        MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(product, "product");
        List<ProductAnalytic.DiscountAnalytic> discounts = product.getDiscounts();
        String str3 = "";
        if (discounts != null && !discounts.isEmpty()) {
            String productDiscount$scan_and_go_lib_release = getProductDiscount$scan_and_go_lib_release(product);
            str3 = "|evar131=" + (productDiscount$scan_and_go_lib_release != null ? productDiscount$scan_and_go_lib_release : "");
        }
        String str4 = str3;
        String sku = product.getSku();
        int quantity = product.getQuantity();
        String formattedPrice$default = ScanAndGoExtensionsKt.toFormattedPrice$default(Float.valueOf(product.getCost()), false, 1, null);
        if (order != null) {
            mMCPriceCheckBaseAnalytics = this;
            str = ";;evar15=" + order.getConfirmationId() + "|evar20=" + getPaymentMethodsAnalytics$default(mMCPriceCheckBaseAnalytics, order.getPaymentMethods(), false, false, 6, null) + ScanAndGoConstantsKt.BAR_CHARACTER;
            if (str == null) {
            }
            if (event != null) {
                str2 = event + ScanAndGoConstantsKt.EQUALS_CHARACTER + ScanAndGoExtensionsKt.toFormattedPrice$default(Float.valueOf(product.getCost()), false, 1, null) + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
                if (str2 == null) {
                    str2 = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
                }
            } else {
                str2 = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
            }
            return "merch;" + sku + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER + quantity + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER + formattedPrice$default + str + str2 + "evar61=" + mMCPriceCheckBaseAnalytics.isFriendlyNameDisplayed(product.getFriendlyName()) + ScanAndGoConstantsKt.COLON_CHARACTER + mMCPriceCheckBaseAnalytics.putImageString(product.getImage()) + str4;
        }
        mMCPriceCheckBaseAnalytics = this;
        str = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
        if (event != null) {
            str2 = event + ScanAndGoConstantsKt.EQUALS_CHARACTER + ScanAndGoExtensionsKt.toFormattedPrice$default(Float.valueOf(product.getCost()), false, 1, null) + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
            if (str2 == null) {
                str2 = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
            }
        } else {
            str2 = ScanAndGoConstantsKt.SEMI_COLON_CHARACTER;
        }
        return "merch;" + sku + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER + quantity + ScanAndGoConstantsKt.SEMI_COLON_CHARACTER + formattedPrice$default + str + str2 + "evar61=" + mMCPriceCheckBaseAnalytics.isFriendlyNameDisplayed(product.getFriendlyName()) + ScanAndGoConstantsKt.COLON_CHARACTER + mMCPriceCheckBaseAnalytics.putImageString(product.getImage()) + str4;
    }

    @NotNull
    public abstract String getTag();

    @NotNull
    public final String putImageString(@Nullable String image) {
        return (image == null || image.length() == 0) ? NO_IMAGE_DISPLAYED : IMAGE_DISPLAYED;
    }

    public final void trackAction$scan_and_go_lib_release(@NotNull String action, @NotNull Map<String, String> context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper.b(action, context);
        Objects.toString(context);
    }

    public abstract void trackActionExitManualSearch(@NotNull String facilityId, @NotNull String facilityName);

    public abstract void trackActionExitScanner(@NotNull String facilityId, @NotNull String facilityName);

    public abstract void trackActionFlashlightToggle(@NotNull String facilityId, @NotNull String facilityName, @Nullable Boolean toggle);

    public abstract void trackActionManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean searchSuccessful);

    public abstract void trackActionOnOpenScanner(@NotNull String facilityId, @NotNull String facilityName);

    public abstract void trackActionOpenManualSearch(@NotNull String facilityId, @NotNull String facilityName);

    public abstract void trackActionScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable String searchKeyword, boolean scanSuccessful);

    public abstract void trackEnterBarcodeUserAlert(@NotNull String facilityId, @NotNull String facilityName, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String sku);

    public final void trackState$scan_and_go_lib_release(@NotNull String state, @NotNull Map<String, String> context) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper.d(state, getTag(), context);
        Objects.toString(context);
    }

    public abstract void trackStateManualSearch(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart);

    public abstract void trackStateScan(@NotNull String facilityId, @NotNull String facilityName, @Nullable Integer numberOfItemsInCart);
}
