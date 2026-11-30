package com.disney.wdpro.sag.di;

import android.content.Context;
import android.net.Uri;
import androidx.room.x;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.sag.ScanAndGoActivity;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.PaymentWidgetHandler;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProviderImpl;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapperImpl;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.find_merchandise.FindMerchandiseActivity;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapperImpl;
import com.disney.wdpro.sag.scanner.ScannerActivity;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010#\u001a\u00020 H\u0001¢\u0006\u0004\b!\u0010\"J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010-\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/sag/di/ScanAndGoModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getCartNavigationEntry", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getPriceCheckerNavigationEntry", "getFindMerchandiseSearchNavigationEntry", "getFindMerchandiseProductNavigationEntry", "getPurchaseHistoryNavigationEntry", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase;", "provideDatabase$scan_and_go_lib_release", "(Landroid/content/Context;)Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoDatabase;", "provideDatabase", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;", "scanAndGoEnvironment", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "provideScanAndGoEnvironment$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;)Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "provideScanAndGoEnvironment", "Lkotlinx/coroutines/l0;", "provideDefaultCoroutineDispatcher$scan_and_go_lib_release", "()Lkotlinx/coroutines/l0;", "provideDefaultCoroutineDispatcher", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDeepLinkNavigationProvider", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "providePaymentWidgetHandler$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "providePaymentWidgetHandler", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapperImpl;", "orderItemMapperImpl", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;", "provideOrderItemMapperImpl", "(Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapperImpl;)Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderItemMapper;", "Lyp/b;", "providesDispatcherProvider", "()Lyp/b;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProviderImpl;", "impl", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "provideCopyProvider", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProviderImpl;)Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapperImpl;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "provideEventRecordersResourceWrapper", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapperImpl;)Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoModule {
    public static final int $stable = 0;

    private final IntentNavigationEntry getCartNavigationEntry(Context context, Uri uri) {
        return ScanAndGoActivity.Companion.createNavigationEntry$default(ScanAndGoActivity.INSTANCE, context, true, false, false, uri.getQueryParameter("facilityId"), uri, uri.getBooleanQueryParameter(ScanAndGoDeepLinks.DEEP_LINK_QR_CODE_PARAM_KEY, false), null, null, null, 908, null);
    }

    private final IntentNavigationEntry getFindMerchandiseProductNavigationEntry(Context context, Uri uri) {
        return FindMerchandiseActivity.Companion.createNavigationEntry$default(FindMerchandiseActivity.INSTANCE, context, null, uri.getQueryParameter(ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY), 2, null);
    }

    private final IntentNavigationEntry getFindMerchandiseSearchNavigationEntry(Context context, Uri uri) {
        return FindMerchandiseActivity.Companion.createNavigationEntry$default(FindMerchandiseActivity.INSTANCE, context, uri.getQueryParameter(ScanAndGoDeepLinks.DEEP_LINK_SEARCH_QUERY_PARAM_KEY), null, 4, null);
    }

    private final IntentNavigationEntry getPriceCheckerNavigationEntry(Context context, Uri uri) {
        return ScannerActivity.INSTANCE.createNavigationEntry(context, uri.getQueryParameter("facilityId"));
    }

    private final IntentNavigationEntry getPurchaseHistoryNavigationEntry(Context context, Uri uri) {
        return ScanAndGoActivity.Companion.createNavigationEntry$default(ScanAndGoActivity.INSTANCE, context, false, true, false, null, uri, false, null, null, null, 986, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return ScanAndGoActivity.Companion.createNavigationEntry$default(ScanAndGoActivity.INSTANCE, context, false, false, false, null, null, false, null, null, null, 1022, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$1(ScanAndGoModule scanAndGoModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return scanAndGoModule.getCartNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$2(ScanAndGoModule scanAndGoModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return scanAndGoModule.getPurchaseHistoryNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$3(ScanAndGoModule scanAndGoModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return scanAndGoModule.getPriceCheckerNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$4(ScanAndGoModule scanAndGoModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return scanAndGoModule.getFindMerchandiseSearchNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$5(ScanAndGoModule scanAndGoModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return scanAndGoModule.getFindMerchandiseProductNavigationEntry(context, uri);
    }

    @Singleton
    @NotNull
    public final ScanAndGoCopyProvider provideCopyProvider(@NotNull ScanAndGoCopyProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final ScanAndGoDatabase provideDatabase$scan_and_go_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return (ScanAndGoDatabase) x.a(applicationContext, ScanAndGoDatabase.class, "scan_and_go_database").f().e();
    }

    @NotNull
    public final a0 provideDeepLinkNavigationProvider(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_STORE_LIST, new Function1() { // from class: com.disney.wdpro.sag.di.a
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$0(context, (Uri) obj);
            }
        });
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_CART, new Function1() { // from class: com.disney.wdpro.sag.di.b
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$1(this.a, context, (Uri) obj);
            }
        });
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_PURCHASE_HISTORY, new Function1() { // from class: com.disney.wdpro.sag.di.c
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$2(this.a, context, (Uri) obj);
            }
        });
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_PRICE_CHECKER, new Function1() { // from class: com.disney.wdpro.sag.di.d
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$3(this.a, context, (Uri) obj);
            }
        });
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_FIND_MERCHANDISE_SEARCH, new Function1() { // from class: com.disney.wdpro.sag.di.e
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$4(this.a, context, (Uri) obj);
            }
        });
        bVar.register(ScanAndGoDeepLinks.DEEP_LINK_FIND_MERCHANDISE_PRODUCT, new Function1() { // from class: com.disney.wdpro.sag.di.f
            public final Object invoke(Object obj) {
                return ScanAndGoModule.provideDeepLinkNavigationProvider$lambda$5(this.a, context, (Uri) obj);
            }
        });
        return bVar;
    }

    @DefaultCoroutineDispatcher
    @NotNull
    public final l0 provideDefaultCoroutineDispatcher$scan_and_go_lib_release() {
        return g1.a();
    }

    @Singleton
    @NotNull
    public final MobileCheckoutEventRecorderResourceWrapper provideEventRecordersResourceWrapper(@NotNull MobileCheckoutEventRecorderResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrderItemMapper provideOrderItemMapperImpl(@NotNull OrderItemMapperImpl orderItemMapperImpl) {
        Intrinsics.checkNotNullParameter(orderItemMapperImpl, "orderItemMapperImpl");
        return orderItemMapperImpl;
    }

    @Singleton
    @NotNull
    public final PaymentWidgetHandler providePaymentWidgetHandler$scan_and_go_lib_release() {
        return new PaymentWidgetHandler();
    }

    @NotNull
    public final ScanAndGoApiConfiguration provideScanAndGoEnvironment$scan_and_go_lib_release(@NotNull ScanAndGoEnvironment scanAndGoEnvironment) {
        Intrinsics.checkNotNullParameter(scanAndGoEnvironment, "scanAndGoEnvironment");
        return scanAndGoEnvironment.getScanAndGoApiConfiguration();
    }

    @Singleton
    @NotNull
    public final yp.b providesDispatcherProvider() {
        return new yp.a();
    }
}
