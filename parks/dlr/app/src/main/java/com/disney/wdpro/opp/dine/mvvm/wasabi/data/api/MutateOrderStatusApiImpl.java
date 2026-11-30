package com.disney.wdpro.opp.dine.mvvm.wasabi.data.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.BaseApiRequest;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderStatusRequest;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderStatusResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.MutateOrderTargetStatus;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/api/MutateOrderStatusApi;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;Lyp/b;)V", WasabiAnalyticsHelper.KEY_ORDER_ID, "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;", "targetStatus", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderStatusResponse;", "mutateOrderStatus", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/MutateOrderTargetStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MutateOrderStatusApiImpl extends BaseApiRequest implements MutateOrderStatusApi {
    public static final int $stable = 8;

    @NotNull
    private final MooUrlBuilder urlBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MutateOrderStatusApiImpl(@NotNull MooUrlBuilder mooUrlBuilder, @NotNull y yVar, @Named("MobileOrderCustomDecoderInjectName") @NotNull h.a aVar, @Named("MobileOrderCurrentAppVersionName") @NotNull String str, @NotNull o oVar, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        super(yVar, aVar, str, oVar, bVar);
        Intrinsics.checkNotNullParameter(mooUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.urlBuilder = mooUrlBuilder;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApi
    @Nullable
    public Object mutateOrderStatus(@NotNull String str, @NotNull MutateOrderTargetStatus mutateOrderTargetStatus, @NotNull Continuation<? super OppResponse<MutateOrderStatusResponse>> continuation) {
        return makeRequest(new BaseApiRequest.ApiRequestParams.Builder(this.urlBuilder.buildMutateOrderStatusUrl(str), MutateOrderStatusResponse.class).requestMethod(BaseApiRequest.RequestMethod.PUT).body(new MutateOrderStatusRequest(mutateOrderTargetStatus)).errorModel(i0.class).build(), continuation);
    }
}
