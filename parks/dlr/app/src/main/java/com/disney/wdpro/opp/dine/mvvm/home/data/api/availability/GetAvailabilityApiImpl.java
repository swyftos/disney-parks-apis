package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.BaseApiRequest;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;Lyp/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "next", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiResponse;", "getAvailability", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "Lcom/disney/wdpro/httpclient/h$a;", "Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetAvailabilityApiImpl extends BaseApiRequest implements GetAvailabilityApi {
    public static final int $stable = 8;

    @NotNull
    private final String appVersionName;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final MooUrlBuilder urlBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetAvailabilityApiImpl(@NotNull MooUrlBuilder mooUrlBuilder, @NotNull y yVar, @Named("MobileOrderCustomDecoderInjectName") @NotNull h.a aVar, @Named("MobileOrderCurrentAppVersionName") @NotNull String str, @NotNull o oVar, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        super(yVar, aVar, str, oVar, bVar);
        Intrinsics.checkNotNullParameter(mooUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.urlBuilder = mooUrlBuilder;
        this.decoder = aVar;
        this.appVersionName = str;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.GetAvailabilityApi
    @Nullable
    public Object getAvailability(boolean z, @NotNull Continuation<? super OppResponse<AvailabilityApiResponse>> continuation) {
        return makeRequest(new BaseApiRequest.ApiRequestParams.Builder(this.urlBuilder.buildGetAvailabilityUrl(Boxing.boxBoolean(z)), AvailabilityApiResponse.class).build(), continuation);
    }
}
