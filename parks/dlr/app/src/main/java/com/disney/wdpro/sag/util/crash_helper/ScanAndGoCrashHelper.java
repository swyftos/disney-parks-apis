package com.disney.wdpro.sag.util.crash_helper;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.google.common.base.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\"\u0010\u001fJ)\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010$\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00108\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "featureToggles", "<init>", "(Lcom/disney/wdpro/analytics/o;Landroid/content/Context;Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;)V", "", "eventName", "", "attributes", "", "recordEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "failedProductSKU", "newRelicProductsString", "(Ljava/lang/String;)Ljava/lang/String;", "recordAbandonFlow", "()V", "errorTypeAttr", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "cartItems", "", "throwable", "recordSubmitOrderError", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItems", "recordPaymentError", ScanAndGoCrashHelper.SNG_ERROR_DESCRIPTION, ScanAndGoCrashHelper.SNG_ERROR_DETAILS, "recordScannerError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "recordEnterFlow", "Landroid/net/Uri;", "uri", "recordBrokenDeepLinkError", "(Landroid/net/Uri;)V", "recordContentError", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/settings/f;", "genericThrowable$delegate", "Lkotlin/Lazy;", "getGenericThrowable", "()Ljava/lang/Throwable;", "genericThrowable", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoCrashHelper.kt\ncom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1563#2:155\n1634#2,3:156\n*S KotlinDebug\n*F\n+ 1 ScanAndGoCrashHelper.kt\ncom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper\n*L\n92#1:155\n92#1:156,3\n*E\n"})
public final class ScanAndGoCrashHelper {

    @NotNull
    private static final String SNG_CONTENT = "SNGContent";

    @NotNull
    private static final String SNG_DEEPLINK = "SNGDeeplink";

    @NotNull
    private static final String SNG_ENVIRONMENT = "environment";

    @NotNull
    private static final String SNG_ERROR_DESCRIPTION = "errorDescription";

    @NotNull
    private static final String SNG_ERROR_DETAILS = "errorDetails";

    @NotNull
    private static final String SNG_ERROR_EVENT = "Mobile_SNG";

    @NotNull
    private static final String SNG_ERROR_TYPE = "ErrorType";

    @NotNull
    private static final String SNG_ERROR_TYPE_CONTENT = "ContentError";

    @NotNull
    private static final String SNG_ERROR_TYPE_DEEPLINK = "DeeplinkError";

    @NotNull
    private static final String SNG_ERROR_TYPE_PAYMENT_AUTHORIZATION = "PaymentAuthorization";

    @NotNull
    private static final String SNG_ERROR_TYPE_SCAN_ERROR = "ScanError";

    @NotNull
    private static final String SNG_ERROR_TYPE_SUBMIT_ORDER = "SubmitOrder";

    @NotNull
    private static final String SNG_EVENT_TYPE = "EventType";

    @NotNull
    private static final String SNG_FACILITY = "facilityId";

    @NotNull
    private static final String SNG_FLOW_ABANDONED = "SNGFlowAbandoned";

    @NotNull
    private static final String SNG_FLOW_ENTERED = "SNGFlowEntered";

    @NotNull
    private static final String SNG_ORDER_ID = "orderID";

    @NotNull
    private static final String SNG_ORDER_SUMMARY = "SNGOrderSummary";

    @NotNull
    private static final String SNG_PATH = "path";

    @NotNull
    private static final String SNG_PRODUCTS = "products";

    @NotNull
    private static final String SNG_SCANNER = "SNGScanner";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ScanAndGoFeatureToggles featureToggles;

    /* JADX INFO: renamed from: genericThrowable$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy genericThrowable;

    @NotNull
    private final f secretConfig;

    @NotNull
    private final ScanAndGoSession session;
    public static final int $stable = 8;

    @Inject
    public ScanAndGoCrashHelper(@NotNull o oVar, @NotNull Context context, @NotNull ScanAndGoSession scanAndGoSession, @NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "featureToggles");
        this.crashHelper = oVar;
        this.session = scanAndGoSession;
        this.featureToggles = scanAndGoFeatureToggles;
        this.secretConfig = new f(context, (String) null, 2, (DefaultConstructorMarker) null).fetch();
        this.genericThrowable = LazyKt.lazy(new Function0() { // from class: y60.a
            public final Object invoke() {
                return ScanAndGoCrashHelper.genericThrowable_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable genericThrowable_delegate$lambda$0() {
        return new Throwable("No Throwable Found! Adding placeholder Throwable");
    }

    private final Throwable getGenericThrowable() {
        return (Throwable) this.genericThrowable.getValue();
    }

    private final String newRelicProductsString(String failedProductSKU) {
        List<CartItemWithDiscounts> items = this.session.getShoppingBag().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((CartItemWithDiscounts) it.next()).getSku());
        }
        if (failedProductSKU.length() > 0) {
            CollectionsKt.plus(arrayList, failedProductSKU);
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.BAR_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordContentError$lambda$0(CartItemWithDiscounts cartItemWithDiscounts) {
        Intrinsics.checkNotNullParameter(cartItemWithDiscounts, "it");
        return cartItemWithDiscounts.getSku();
    }

    private final void recordEvent(String eventName, Map<String, Object> attributes) {
        if (this.featureToggles.isLegacyNewRelicLogEnabled()) {
            attributes.put(SNG_ENVIRONMENT, this.secretConfig.getSelectedEnvironment());
            this.crashHelper.recordCustomEvent(SNG_ERROR_EVENT, eventName, attributes);
            attributes.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordPaymentError$lambda$0(BagItem bagItem) {
        Intrinsics.checkNotNullParameter(bagItem, "it");
        return bagItem.getSku();
    }

    public static /* synthetic */ void recordScannerError$default(ScanAndGoCrashHelper scanAndGoCrashHelper, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        scanAndGoCrashHelper.recordScannerError(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence recordSubmitOrderError$lambda$0(CartItem cartItem) {
        Intrinsics.checkNotNullParameter(cartItem, "it");
        return cartItem.getSku();
    }

    public final void recordAbandonFlow() {
        Facility facility = this.session.getFacility();
        recordEvent(SNG_FLOW_ABANDONED, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null)}));
    }

    public final void recordBrokenDeepLinkError(@Nullable Uri uri) {
        if (uri == null) {
            return;
        }
        recordEvent(SNG_DEEPLINK, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(SNG_ERROR_TYPE, SNG_ERROR_TYPE_DEEPLINK), TuplesKt.to(SNG_PATH, uri.getPath()), TuplesKt.to("facilityId", uri.getQueryParameter("facilityId"))}));
    }

    public final void recordContentError(@NotNull String errorTypeAttr) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        String strJoinToString$default = CollectionsKt.joinToString$default(this.session.getShoppingBag().getItems(), ScanAndGoConstantsKt.BAR_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: y60.b
            public final Object invoke(Object obj) {
                return ScanAndGoCrashHelper.recordContentError$lambda$0((CartItemWithDiscounts) obj);
            }
        }, 30, (Object) null);
        Pair pair = TuplesKt.to(SNG_ERROR_TYPE, SNG_ERROR_TYPE_CONTENT);
        Pair pair2 = TuplesKt.to(SNG_ERROR_DESCRIPTION, errorTypeAttr);
        Facility facility = this.session.getFacility();
        recordEvent(SNG_CONTENT, MapsKt.hashMapOf(new Pair[]{pair, pair2, TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null), TuplesKt.to("products", strJoinToString$default)}));
    }

    public final void recordEnterFlow() {
        Facility facility = this.session.getFacility();
        recordEvent(SNG_FLOW_ENTERED, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null)}));
    }

    public final void recordPaymentError(@NotNull String errorTypeAttr, @NotNull List<BagItem> bagItems, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        Intrinsics.checkNotNullParameter(bagItems, "bagItems");
        String strJoinToString$default = CollectionsKt.joinToString$default(bagItems, ScanAndGoConstantsKt.BAR_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: y60.d
            public final Object invoke(Object obj) {
                return ScanAndGoCrashHelper.recordPaymentError$lambda$0((BagItem) obj);
            }
        }, 30, (Object) null);
        Pair pair = TuplesKt.to(SNG_ERROR_TYPE, SNG_ERROR_TYPE_PAYMENT_AUTHORIZATION);
        Pair pair2 = TuplesKt.to(SNG_ERROR_DESCRIPTION, errorTypeAttr);
        if (throwable == null) {
            throwable = getGenericThrowable();
        }
        Pair pair3 = TuplesKt.to(SNG_ERROR_DETAILS, c0.e(throwable));
        Pair pair4 = TuplesKt.to(SNG_ORDER_ID, this.session.getOrderId());
        Facility facility = this.session.getFacility();
        recordEvent(SNG_ORDER_SUMMARY, MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null), TuplesKt.to("products", strJoinToString$default)}));
    }

    public final void recordScannerError(@NotNull String errorDescription, @NotNull String failedProductSKU, @NotNull String errorDetails) {
        Intrinsics.checkNotNullParameter(errorDescription, SNG_ERROR_DESCRIPTION);
        Intrinsics.checkNotNullParameter(failedProductSKU, "failedProductSKU");
        Intrinsics.checkNotNullParameter(errorDetails, SNG_ERROR_DETAILS);
        Pair pair = TuplesKt.to(SNG_ERROR_TYPE, SNG_ERROR_TYPE_SCAN_ERROR);
        Pair pair2 = TuplesKt.to(SNG_ERROR_DESCRIPTION, errorDescription);
        Pair pair3 = TuplesKt.to(SNG_ERROR_DETAILS, errorDetails);
        Facility facility = this.session.getFacility();
        recordEvent(SNG_SCANNER, MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null), TuplesKt.to("products", newRelicProductsString(failedProductSKU))}));
    }

    public final void recordSubmitOrderError(@NotNull String errorTypeAttr, @NotNull List<CartItem> cartItems, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(errorTypeAttr, "errorTypeAttr");
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        String strJoinToString$default = CollectionsKt.joinToString$default(cartItems, ScanAndGoConstantsKt.BAR_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: y60.c
            public final Object invoke(Object obj) {
                return ScanAndGoCrashHelper.recordSubmitOrderError$lambda$0((CartItem) obj);
            }
        }, 30, (Object) null);
        Pair pair = TuplesKt.to(SNG_ERROR_TYPE, SNG_ERROR_TYPE_SUBMIT_ORDER);
        Pair pair2 = TuplesKt.to(SNG_ERROR_DESCRIPTION, errorTypeAttr);
        if (throwable == null) {
            throwable = getGenericThrowable();
        }
        Pair pair3 = TuplesKt.to(SNG_ERROR_DETAILS, c0.e(throwable));
        Pair pair4 = TuplesKt.to(SNG_ORDER_ID, this.session.getOrderId());
        Facility facility = this.session.getFacility();
        recordEvent(SNG_ORDER_SUMMARY, MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("facilityId", facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null), TuplesKt.to("products", strJoinToString$default)}));
    }
}
