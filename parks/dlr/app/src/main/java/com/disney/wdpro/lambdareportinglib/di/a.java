package com.disney.wdpro.lambdareportinglib.di;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.lambdareportinglib.repository.db.AnalyticsDatabase;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClient;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClientImpl;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassLambdaReportingURLProvider;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/di/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "a", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlinx/coroutines/p0;", "b", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassEnvironment;", "lambdaReportingEnvironment", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;", "c", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassEnvironment;)Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClientImpl;", "apiClient", "Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;", "f", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "d", "(Landroid/content/Context;)Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "analyticsDatabase", "Lry/a;", "e", "(Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;)Lry/a;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: com.disney.wdpro.lambdareportinglib.di.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/lambdareportinglib/di/a$a", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassLambdaReportingURLProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "photoPassLambdaReportingBaseServiceUrl", "()Ljava/lang/String;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0003a implements PhotoPassLambdaReportingURLProvider {
        final /* synthetic */ PhotoPassEnvironment $lambdaReportingEnvironment;

        C0003a(PhotoPassEnvironment photoPassEnvironment) {
            this.$lambdaReportingEnvironment = photoPassEnvironment;
        }

        public String photoPassLambdaReportingBaseServiceUrl() {
            String photoPassBaseServiceUrl = this.$lambdaReportingEnvironment.getPhotoPassBaseServiceUrl();
            Intrinsics.checkNotNullExpressionValue(photoPassBaseServiceUrl, "getPhotoPassBaseServiceUrl(...)");
            return photoPassBaseServiceUrl;
        }
    }

    @Named("LambdaCoroutineContext")
    @NotNull
    public CoroutineContext a() {
        return g1.b();
    }

    @Named("LambdaCoroutineScope")
    @NotNull
    public p0 b(@Named("LambdaCoroutineContext") @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return q0.a(coroutineContext.plus(b3.b((f2) null, 1, (Object) null)));
    }

    @Singleton
    @NotNull
    public PhotoPassLambdaReportingURLProvider c(@NotNull PhotoPassEnvironment lambdaReportingEnvironment) {
        Intrinsics.checkNotNullParameter(lambdaReportingEnvironment, "lambdaReportingEnvironment");
        return new C0003a(lambdaReportingEnvironment);
    }

    @Singleton
    @NotNull
    public AnalyticsDatabase d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AnalyticsDatabase.INSTANCE.b(context);
    }

    @Singleton
    @NotNull
    public ry.a e(@NotNull AnalyticsDatabase analyticsDatabase, @NotNull LambdaReportingApiClient apiClient) {
        Intrinsics.checkNotNullParameter(analyticsDatabase, "analyticsDatabase");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        return new ry.a(analyticsDatabase, apiClient);
    }

    @NotNull
    public LambdaReportingApiClient f(@NotNull ProxyFactory proxyFactory, @NotNull LambdaReportingApiClientImpl apiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Object objCreateProxy = proxyFactory.createProxy(apiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (LambdaReportingApiClient) objCreateProxy;
    }
}
