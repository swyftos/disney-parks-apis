package com.disney.wdpro.lambdareportinglib.di;

import com.disney.wdpro.lambdareportinglib.repository.db.AnalyticsDatabase;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClient;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class f implements tk0.e<ry.a> {
    private final j<AnalyticsDatabase> analyticsDatabaseProvider;
    private final j<LambdaReportingApiClient> apiClientProvider;
    private final a module;

    private f(a aVar, j<AnalyticsDatabase> jVar, j<LambdaReportingApiClient> jVar2) {
        this.module = aVar;
        this.analyticsDatabaseProvider = jVar;
        this.apiClientProvider = jVar2;
    }

    public static f a(a aVar, j<AnalyticsDatabase> jVar, j<LambdaReportingApiClient> jVar2) {
        return new f(aVar, jVar, jVar2);
    }

    public static ry.a c(a aVar, AnalyticsDatabase analyticsDatabase, LambdaReportingApiClient lambdaReportingApiClient) {
        return (ry.a) i.e(aVar.e(analyticsDatabase, lambdaReportingApiClient));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ry.a get() {
        return c(this.module, (AnalyticsDatabase) this.analyticsDatabaseProvider.get(), (LambdaReportingApiClient) this.apiClientProvider.get());
    }
}
