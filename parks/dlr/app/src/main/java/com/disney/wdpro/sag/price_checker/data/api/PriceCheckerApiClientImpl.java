package com.disney.wdpro.sag.price_checker.data.api;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.di.ScanAndGoDataModule;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerProductResponse;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClientImpl;", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "scanAndGoApiConfiguration", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;Lyp/b;)V", "", "facilityId", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "getPriceCheckerSettings", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;", "getPriceCheckerProduct", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "Lyp/b;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PriceCheckerApiClientImpl implements PriceCheckerApiClient {
    public static final int $stable = 8;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final ScanAndGoApiConfiguration scanAndGoApiConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl$getPriceCheckerProduct$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl$getPriceCheckerProduct$2", f = "PriceCheckerApiClientImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super PriceCheckerProductResponse>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $sku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$sku = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceCheckerApiClientImpl.this.new AnonymousClass2(this.$facilityId, this.$sku, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0 f0VarI = y.a.g(PriceCheckerApiClientImpl.this.httpApiClient.c(PriceCheckerApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), PriceCheckerProductResponse.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_PUBLIC).g("location").g(com.disney.wdpro.fnb.commons.util.y.e(this.$facilityId)).g(ScanAndGoApiPathConstants.PATH_ITEM).g(this.$sku).m().r(i0.class).y(PriceCheckerApiClientImpl.this.decoder).i();
                if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                    return null;
                }
                return (PriceCheckerProductResponse) f0VarI.c();
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super PriceCheckerProductResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl$getPriceCheckerSettings$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl$getPriceCheckerSettings$2", f = "PriceCheckerApiClientImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00752 extends SuspendLambda implements Function2<p0, Continuation<? super PriceCheckerSettings>, Object> {
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00752(String str, Continuation<? super C00752> continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceCheckerApiClientImpl.this.new C00752(this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0 f0VarI = y.a.g(PriceCheckerApiClientImpl.this.httpApiClient.c(PriceCheckerApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), PriceCheckerSettings.class), (List) null, 1, (Object) null).g(ScanAndGoApiPathConstants.PATH_VERSION_1).g(ScanAndGoApiPathConstants.PATH_PUBLIC).g(ScanAndGoApiPathConstants.PATH_CLIENT_SETTINGS).g("location").g(com.disney.wdpro.fnb.commons.util.y.e(this.$facilityId)).m().r(i0.class).y(PriceCheckerApiClientImpl.this.decoder).i();
                if (f0VarI == null || !ScanAndGoExtensionsKt.isSuccessful(f0VarI)) {
                    return null;
                }
                return (PriceCheckerSettings) f0VarI.c();
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super PriceCheckerSettings> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PriceCheckerApiClientImpl(@NotNull y yVar, @Named(ScanAndGoDataModule.SCAN_AND_GO_GSON_DECODER) @NotNull h.a aVar, @NotNull ScanAndGoApiConfiguration scanAndGoApiConfiguration, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(scanAndGoApiConfiguration, "scanAndGoApiConfiguration");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.httpApiClient = yVar;
        this.decoder = aVar;
        this.scanAndGoApiConfiguration = scanAndGoApiConfiguration;
        this.dispatcherProvider = bVar;
    }

    @Override // com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient
    @Nullable
    public Object getPriceCheckerProduct(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super PriceCheckerProductResponse> continuation) {
        return i.g(this.dispatcherProvider.io(), new AnonymousClass2(str2, str, null), continuation);
    }

    @Override // com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient
    @Nullable
    public Object getPriceCheckerSettings(@NotNull String str, @NotNull Continuation<? super PriceCheckerSettings> continuation) {
        return i.g(this.dispatcherProvider.io(), new C00752(str, null), continuation);
    }
}
