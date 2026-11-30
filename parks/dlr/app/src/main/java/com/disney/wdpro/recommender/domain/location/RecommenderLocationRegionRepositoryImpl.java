package com.disney.wdpro.recommender.domain.location;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepositoryImpl;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationsRegionMonitor", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;Lcom/disney/wdpro/analytics/o;)V", "Lkotlin/Result;", "", "", "getAll-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderLocationRegionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderLocationRegionRepository.kt\ncom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1#2:49\n1563#3:50\n1634#3,3:51\n*S KotlinDebug\n*F\n+ 1 RecommenderLocationRegionRepository.kt\ncom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepositoryImpl\n*L\n30#1:50\n30#1:51,3\n*E\n"})
public final class RecommenderLocationRegionRepositoryImpl implements RecommenderLocationRegionRepository {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DisneyLocationRegionsMonitor locationsRegionMonitor;

    @Inject
    public RecommenderLocationRegionRepositoryImpl(@NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "locationsRegionMonitor");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.locationsRegionMonitor = disneyLocationRegionsMonitor;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository
    @Nullable
    /* JADX INFO: renamed from: getAll-IoAF18A */
    public Object mo298getAllIoAF18A(@NotNull Continuation<? super Result<? extends List<String>>> continuation) {
        RecommenderLocationRegionRepositoryImpl$getAll$1 recommenderLocationRegionRepositoryImpl$getAll$1;
        Object obj;
        if (continuation instanceof RecommenderLocationRegionRepositoryImpl$getAll$1) {
            recommenderLocationRegionRepositoryImpl$getAll$1 = (RecommenderLocationRegionRepositoryImpl$getAll$1) continuation;
            int i = recommenderLocationRegionRepositoryImpl$getAll$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderLocationRegionRepositoryImpl$getAll$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderLocationRegionRepositoryImpl$getAll$1 = new RecommenderLocationRegionRepositoryImpl$getAll$1(this, continuation);
            }
        } else {
            recommenderLocationRegionRepositoryImpl$getAll$1 = new RecommenderLocationRegionRepositoryImpl$getAll$1(this, continuation);
        }
        RecommenderLocationRegionRepositoryImpl$getAll$1 recommenderLocationRegionRepositoryImpl$getAll$2 = recommenderLocationRegionRepositoryImpl$getAll$1;
        Object enteredRegions$default = recommenderLocationRegionRepositoryImpl$getAll$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderLocationRegionRepositoryImpl$getAll$2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(enteredRegions$default);
                Result.Companion companion = Result.Companion;
                DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.locationsRegionMonitor;
                recommenderLocationRegionRepositoryImpl$getAll$2.I$0 = 0;
                recommenderLocationRegionRepositoryImpl$getAll$2.label = 1;
                enteredRegions$default = DisneyLocationRegionsMonitor.getEnteredRegions$default(disneyLocationRegionsMonitor, 0L, recommenderLocationRegionRepositoryImpl$getAll$2, 1, (Object) null);
                if (enteredRegions$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(enteredRegions$default);
            }
            Objects.toString((com.disney.wdpro.locationservices.location_regions.domain.common.Result) enteredRegions$default);
            com.disney.wdpro.locationservices.location_regions.domain.common.Result.Error error = (com.disney.wdpro.locationservices.location_regions.domain.common.Result) enteredRegions$default;
            if (error instanceof com.disney.wdpro.locationservices.location_regions.domain.common.Result.Error) {
                if (StringsKt.contains$default(((DisneyLocationRegionsMonitorError) error.getError()).toString(), "NoLocationPermission", false, 2, (Object) null)) {
                    throw new NoLocationPermissionErrorWhileObtainingRegionsException(((DisneyLocationRegionsMonitorError) error.getError()).toString());
                }
                throw new RecommenderErrorWhileObtainingRegionsException(((DisneyLocationRegionsMonitorError) error.getError()).toString());
            }
            if (!(error instanceof com.disney.wdpro.locationservices.location_regions.domain.common.Result.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterable iterable = (Iterable) ((com.disney.wdpro.locationservices.location_regions.domain.common.Result.Success) error).getData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Region) it.next()).getId());
            }
            obj = Result.constructor-impl(arrayList);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null && ((th instanceof NoLocationPermissionErrorWhileObtainingRegionsException) || (th instanceof RecommenderErrorWhileObtainingRegionsException))) {
                this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
            }
            return obj;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }
}
