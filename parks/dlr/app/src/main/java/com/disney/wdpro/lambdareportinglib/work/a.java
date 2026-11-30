package com.disney.wdpro.lambdareportinglib.work;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.w0;
import androidx.work.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/work/a;", "Landroidx/work/w0;", "Lry/a;", "analyticsRepository", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lry/a;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Landroid/content/Context;", "appContext", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/z;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/z;", "Lry/a;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/httpclient/authentication/f;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends w0 {

    @NotNull
    private final ry.a analyticsRepository;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    @Inject
    public a(@NotNull ry.a aVar, @Named("LambdaCoroutineContext") @NotNull CoroutineContext coroutineContext, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsRepository");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.analyticsRepository = aVar;
        this.coroutineContext = coroutineContext;
        this.authenticationManager = fVar;
    }

    @Nullable
    public z a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        if (Intrinsics.areEqual(workerClassName, AnalyticEnqueueWorker.class.getName())) {
            return new AnalyticEnqueueWorker(appContext, workerParameters, this.analyticsRepository);
        }
        if (Intrinsics.areEqual(workerClassName, AnalyticsUploadWorker.class.getName())) {
            return new AnalyticsUploadWorker(appContext, workerParameters, this.analyticsRepository, this.coroutineContext, this.authenticationManager);
        }
        return null;
    }
}
