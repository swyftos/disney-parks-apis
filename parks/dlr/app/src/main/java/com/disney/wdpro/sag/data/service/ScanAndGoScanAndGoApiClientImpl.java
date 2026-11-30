package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.di.ScanAndGoDataModule;
import com.disney.wdpro.sag.data.service.model.AddToCartRequest;
import com.disney.wdpro.sag.data.service.model.AddToCartResponse;
import com.disney.wdpro.sag.data.service.model.CalculatedCartRequest;
import com.disney.wdpro.sag.data.service.model.CalculatedCartResponse;
import com.disney.wdpro.sag.data.service.model.CalculatedCartResponseWithError;
import com.disney.wdpro.sag.data.service.model.CancelOrderRequest;
import com.disney.wdpro.sag.data.service.model.CancelOrderResponse;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.sag.data.service.model.CheckoutCartRequest;
import com.disney.wdpro.sag.data.service.model.CheckoutResponse;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBanner;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.data.service.model.ProductItemResponse;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.data.service.model.StoreStatus;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelperErrorDesc;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DBC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0004\b,\u0010-J\"\u00102\u001a\u0004\u0018\u0001012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.H\u0096@¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u0004\u0018\u0001042\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0004\b5\u00106J\u001a\u00107\u001a\u0004\u0018\u00010&2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0004\b7\u00106J \u0010;\u001a\u00020:2\u0006\u0010/\u001a\u00020.2\u0006\u00109\u001a\u000208H\u0096@¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/sag/data/service/ScanAndGoScanAndGoApiClientImpl;", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "scanAndGoApiConfiguration", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;Lyp/b;)V", "", "throwable", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "cartItems", "", "handleCheckoutError", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lcom/disney/wdpro/sag/data/service/model/AddToCartRequest;", "addToCartRequest", "Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "addToCart", "(Lcom/disney/wdpro/sag/data/service/model/AddToCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartRequest;", "calculatedCartRequest", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponseWithError;", "calculateCart", "(Lcom/disney/wdpro/sag/data/service/model/CalculatedCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/data/service/model/CancelOrderRequest;", "cancelOrderRequest", "", "cancelOrder", "(Lcom/disney/wdpro/sag/data/service/model/CancelOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/data/service/model/CheckoutCartRequest;", "checkoutCartRequest", "Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "checkoutProducts", "(Lcom/disney/wdpro/sag/data/service/model/CheckoutCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "idStore", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse;", "getItemByStoreAndSku", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "getLocationSettings", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStoreStatus", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "pageId", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "getDvicBanner", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "Lyp/b;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoScanAndGoApiClientImpl implements ScanAndGoApiClient {
    private static final int LONG_READ_TIMEOUT = 30000;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final ScanAndGoCrashHelper crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @NotNull
    private final ScanAndGoApiConfiguration scanAndGoApiConfiguration;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$addToCart$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$addToCart$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super AddToCartResponse>, Object> {
        final /* synthetic */ AddToCartRequest $addToCartRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AddToCartRequest addToCartRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$addToCartRequest = addToCartRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new AnonymousClass2(this.$addToCartRequest, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0 f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.d(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), AddToCartResponse.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_FACILITY).g(this.$addToCartRequest.getFacilityId()).g(ScanAndGoApiPathConstants.PATH_CART).p(this.$addToCartRequest).m().r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
                if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                    return null;
                }
                return (AddToCartResponse) f0VarI.c();
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super AddToCartResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$calculateCart$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponseWithError;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponseWithError;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$calculateCart$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00682 extends SuspendLambda implements Function2<p0, Continuation<? super CalculatedCartResponseWithError>, Object> {
        final /* synthetic */ CalculatedCartRequest $calculatedCartRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00682(CalculatedCartRequest calculatedCartRequest, Continuation<? super C00682> continuation) {
            super(2, continuation);
            this.$calculatedCartRequest = calculatedCartRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00682(this.$calculatedCartRequest, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            f0 f0VarI;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.d(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), CalculatedCartResponse.class), (List) null, 1, (Object) null).o().g(ScanAndGoApiPathConstants.PATH_VERSION_4).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_ORDER_TOTAL).p(this.$calculatedCartRequest).m().r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
                exc = null;
            } catch (Exception e) {
                e.getLocalizedMessage();
                exc = e;
                f0VarI = null;
            }
            return (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) ? new CalculatedCartResponseWithError(null, exc) : new CalculatedCartResponseWithError((CalculatedCartResponse) f0VarI.c(), null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super CalculatedCartResponseWithError> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$cancelOrder$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$cancelOrder$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00692 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CancelOrderRequest $cancelOrderRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00692(CancelOrderRequest cancelOrderRequest, Continuation<? super C00692> continuation) {
            super(2, continuation);
            this.$cancelOrderRequest = cancelOrderRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00692(this.$cancelOrderRequest, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            f0 f0VarI;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.d(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), CancelOrderResponse.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_REJECT_ORDER).p(this.$cancelOrderRequest).m().r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
            } catch (Exception e) {
                e.getLocalizedMessage();
                f0VarI = null;
            }
            if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                return null;
            }
            return Boxing.boxBoolean(((CancelOrderResponse) f0VarI.c()).getOrderCancelled());
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$checkoutProducts$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/CheckoutResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$checkoutProducts$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nScanAndGoApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoApiClient.kt\ncom/disney/wdpro/sag/data/service/ScanAndGoScanAndGoApiClientImpl$checkoutProducts$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
    static final class C00702 extends SuspendLambda implements Function2<p0, Continuation<? super CheckoutResponse>, Object> {
        final /* synthetic */ CheckoutCartRequest $checkoutCartRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00702(CheckoutCartRequest checkoutCartRequest, Continuation<? super C00702> continuation) {
            super(2, continuation);
            this.$checkoutCartRequest = checkoutCartRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00702(this.$checkoutCartRequest, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0 f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.d(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), CheckoutResponse.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_3).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_ORDER).p(this.$checkoutCartRequest).m().r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
                if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                    return null;
                }
                return (CheckoutResponse) f0VarI.c();
            } catch (Exception e) {
                ScanAndGoScanAndGoApiClientImpl.this.handleCheckoutError(e, this.$checkoutCartRequest.getItems());
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super CheckoutResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getDvicBanner$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getDvicBanner$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00712 extends SuspendLambda implements Function2<p0, Continuation<? super DvicBannerResponse>, Object> {
        final /* synthetic */ String $idStore;
        final /* synthetic */ DviBannerPage $pageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00712(String str, DviBannerPage dviBannerPage, Continuation<? super C00712> continuation) {
            super(2, continuation);
            this.$idStore = str;
            this.$pageId = dviBannerPage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00712(this.$idStore, this.$pageId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            f0 f0VarI;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            l.d dVarG = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.c(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), DvicBanner.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_FACILITY).g(this.$idStore).g(ScanAndGoApiPathConstants.PATH_DVIC_BANNER);
            String lowerCase = this.$pageId.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            try {
                f0VarI = dVarG.u(ScanAndGoApiPathConstants.QUERY_DVIC_BANNER_PAGE, lowerCase).m().v(30000).r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
                exc = null;
            } catch (Exception e) {
                e.getLocalizedMessage();
                exc = e;
                f0VarI = null;
            }
            return (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) ? new DvicBannerResponse(null, exc) : new DvicBannerResponse(((DvicBanner) f0VarI.c()).getBanner(), null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super DvicBannerResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getItemByStoreAndSku$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getItemByStoreAndSku$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00722 extends SuspendLambda implements Function2<p0, Continuation<? super ProductItemResponse>, Object> {
        final /* synthetic */ String $idStore;
        final /* synthetic */ String $sku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00722(String str, String str2, Continuation<? super C00722> continuation) {
            super(2, continuation);
            this.$idStore = str;
            this.$sku = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00722(this.$idStore, this.$sku, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0 f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.c(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), ProductItemResponse.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_2).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_FACILITY).g(this.$idStore).g(ScanAndGoApiPathConstants.PATH_ITEM).g(this.$sku).m().v(30000).r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
                if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                    return null;
                }
                return (ProductItemResponse) f0VarI.c();
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super ProductItemResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getLocationSettings$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/data/service/model/StoreSettings;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getLocationSettings$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00732 extends SuspendLambda implements Function2<p0, Continuation<? super StoreSettings>, Object> {
        final /* synthetic */ String $idStore;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00732(String str, Continuation<? super C00732> continuation) {
            super(2, continuation);
            this.$idStore = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00732(this.$idStore, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            f0 f0VarI;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.c(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), StoreSettings.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g(ScanAndGoApiPathConstants.PATH_LOCATIONS).g(this.$idStore).g(ScanAndGoApiPathConstants.PATH_CLIENT_SETTINGS).m().v(30000).r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
            } catch (Exception e) {
                e.getLocalizedMessage();
                f0VarI = null;
            }
            if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                return null;
            }
            return (StoreSettings) f0VarI.c();
        }

        public final Object invoke(p0 p0Var, Continuation<? super StoreSettings> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getStoreStatus$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl$getStoreStatus$2", f = "ScanAndGoApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00742 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $idStore;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00742(String str, Continuation<? super C00742> continuation) {
            super(2, continuation);
            this.$idStore = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanAndGoScanAndGoApiClientImpl.this.new C00742(this.$idStore, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            f0 f0VarI;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0VarI = y.a.d(ScanAndGoScanAndGoApiClientImpl.this.httpApiClient.c(ScanAndGoScanAndGoApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), StoreStatus.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_DESTINATIONS).g(ScanAndGoScanAndGoApiClientImpl.this.profileEnvironment.getSite()).g("guests").g(a.a(ScanAndGoScanAndGoApiClientImpl.this.authenticationManager)).g(ScanAndGoApiPathConstants.PATH_FACILITY).g(this.$idStore).m().v(30000).r(i0.class).y(ScanAndGoScanAndGoApiClientImpl.this.decoder).i();
            } catch (Exception e) {
                e.getLocalizedMessage();
                f0VarI = null;
            }
            if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                return null;
            }
            return Boxing.boxBoolean(((StoreStatus) f0VarI.c()).getOpen());
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ScanAndGoScanAndGoApiClientImpl(@NotNull f fVar, @NotNull y yVar, @Named(ScanAndGoDataModule.SCAN_AND_GO_GSON_DECODER) @NotNull h.a aVar, @NotNull ScanAndGoApiConfiguration scanAndGoApiConfiguration, @NotNull ProfileEnvironment profileEnvironment, @NotNull ScanAndGoCrashHelper scanAndGoCrashHelper, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(scanAndGoApiConfiguration, "scanAndGoApiConfiguration");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.authenticationManager = fVar;
        this.httpApiClient = yVar;
        this.decoder = aVar;
        this.scanAndGoApiConfiguration = scanAndGoApiConfiguration;
        this.profileEnvironment = profileEnvironment;
        this.crashHelper = scanAndGoCrashHelper;
        this.dispatcherProvider = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCheckoutError(Throwable throwable, List<CartItem> cartItems) {
        String str;
        ServiceError serviceError = new ServiceError(throwable);
        if (serviceError.isTimeout()) {
            str = ScanAndGoCrashHelperErrorDesc.SUBMIT_ORDER_SERVICE_TIMEOUT;
        } else {
            str = serviceError.isServerDownError() ? ScanAndGoCrashHelperErrorDesc.SUBMIT_ORDER_SERVICE_FAILED : ScanAndGoCrashHelperErrorDesc.SUBMIT_ORDER_NOT_SUBMITTED;
        }
        this.crashHelper.recordSubmitOrderError(str, cartItems, throwable);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object addToCart(@NotNull AddToCartRequest addToCartRequest, @NotNull Continuation<? super AddToCartResponse> continuation) {
        return i.g(this.dispatcherProvider.io(), new AnonymousClass2(addToCartRequest, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object calculateCart(@NotNull CalculatedCartRequest calculatedCartRequest, @NotNull Continuation<? super CalculatedCartResponseWithError> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00682(calculatedCartRequest, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object cancelOrder(@NotNull CancelOrderRequest cancelOrderRequest, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00692(cancelOrderRequest, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object checkoutProducts(@NotNull CheckoutCartRequest checkoutCartRequest, @NotNull Continuation<? super CheckoutResponse> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00702(checkoutCartRequest, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object getDvicBanner(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerResponse> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00712(str, dviBannerPage, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object getItemByStoreAndSku(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super ProductItemResponse> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00722(str, str2, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object getLocationSettings(@NotNull String str, @NotNull Continuation<? super StoreSettings> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00732(str, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.service.ScanAndGoApiClient
    @Nullable
    public Object getStoreStatus(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00742(str, null), continuation);
    }
}
