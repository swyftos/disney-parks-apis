package com.disney.wdpro.sag.store_list_uplift.data.api;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.di.ScanAndGoDataModule;
import com.disney.wdpro.sag.store_list_uplift.data.api.model.ParentFacility;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClientImpl;", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "scanAndGoApiConfiguration", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;Lyp/b;)V", "", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/ParentFacility;", "getFacilities", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getFacilitiesEndpoint", "()Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "Lyp/b;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoreListUpliftApiClientImpl implements StoreListUpliftApiClient {
    public static final int $stable = 8;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final ScanAndGoApiConfiguration scanAndGoApiConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClientImpl$getFacilities$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/model/ParentFacility;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClientImpl$getFacilities$2", f = "StoreListUpliftApiClientImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ParentFacility>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoreListUpliftApiClientImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object objC = y.a.d(StoreListUpliftApiClientImpl.this.httpApiClient.c(StoreListUpliftApiClientImpl.this.scanAndGoApiConfiguration.getServicesBaseUrl(), ParentFacility[].class), (List) null, 1, (Object) null).f(StoreListUpliftApiClientImpl.this.getFacilitiesEndpoint()).m().r(i0.class).y(StoreListUpliftApiClientImpl.this.decoder).i().c();
            Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
            return ArraysKt.toList((Object[]) objC);
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<ParentFacility>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public StoreListUpliftApiClientImpl(@NotNull y yVar, @Named(ScanAndGoDataModule.SCAN_AND_GO_GSON_DECODER) @NotNull h.a aVar, @NotNull ScanAndGoApiConfiguration scanAndGoApiConfiguration, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(scanAndGoApiConfiguration, "scanAndGoApiConfiguration");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.httpApiClient = yVar;
        this.decoder = aVar;
        this.scanAndGoApiConfiguration = scanAndGoApiConfiguration;
        this.dispatcherProvider = bVar;
    }

    @Override // com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient
    @Nullable
    public Object getFacilities(@NotNull Continuation<? super List<ParentFacility>> continuation) {
        return i.g(this.dispatcherProvider.io(), new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient
    @NotNull
    public String getFacilitiesEndpoint() {
        return "v1/facilities";
    }
}
