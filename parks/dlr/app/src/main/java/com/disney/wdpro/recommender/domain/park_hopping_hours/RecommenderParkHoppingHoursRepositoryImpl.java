package com.disney.wdpro.recommender.domain.park_hopping_hours;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderIoCoroutineContext;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepositoryImpl;", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepository;", "api", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "ioContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lkotlin/coroutines/CoroutineContext;)V", "get", "Lkotlin/Result;", "params", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursParams;", "get-gIAlu-s", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderParkHoppingHoursRepositoryImpl implements RecommenderParkHoppingHoursRepository {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderGenieVASServiceApi api;

    @NotNull
    private final CoroutineContext ioContext;

    @NotNull
    private final ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> mapper;

    @Inject
    public RecommenderParkHoppingHoursRepositoryImpl(@NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> modelMapper, @RecommenderIoCoroutineContext @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "api");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(coroutineContext, "ioContext");
        this.api = recommenderGenieVASServiceApi;
        this.mapper = modelMapper;
        this.ioContext = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepository
    @Nullable
    /* JADX INFO: renamed from: get-gIAlu-s */
    public Object mo300getgIAlus(@NotNull RecommenderParkHoppingHoursParams recommenderParkHoppingHoursParams, @NotNull Continuation<? super Result<? extends List<ParkHoppingHours>>> continuation) {
        RecommenderParkHoppingHoursRepositoryImpl$get$1 recommenderParkHoppingHoursRepositoryImpl$get$1;
        if (continuation instanceof RecommenderParkHoppingHoursRepositoryImpl$get$1) {
            recommenderParkHoppingHoursRepositoryImpl$get$1 = (RecommenderParkHoppingHoursRepositoryImpl$get$1) continuation;
            int i = recommenderParkHoppingHoursRepositoryImpl$get$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderParkHoppingHoursRepositoryImpl$get$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderParkHoppingHoursRepositoryImpl$get$1 = new RecommenderParkHoppingHoursRepositoryImpl$get$1(this, continuation);
            }
        } else {
            recommenderParkHoppingHoursRepositoryImpl$get$1 = new RecommenderParkHoppingHoursRepositoryImpl$get$1(this, continuation);
        }
        Object objG = recommenderParkHoppingHoursRepositoryImpl$get$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderParkHoppingHoursRepositoryImpl$get$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                CoroutineContext coroutineContext = this.ioContext;
                RecommenderParkHoppingHoursRepositoryImpl$get$2$1 recommenderParkHoppingHoursRepositoryImpl$get$2$1 = new RecommenderParkHoppingHoursRepositoryImpl$get$2$1(this, recommenderParkHoppingHoursParams, null);
                recommenderParkHoppingHoursRepositoryImpl$get$1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderParkHoppingHoursParams);
                recommenderParkHoppingHoursRepositoryImpl$get$1.I$0 = 0;
                recommenderParkHoppingHoursRepositoryImpl$get$1.label = 1;
                objG = i.g(coroutineContext, recommenderParkHoppingHoursRepositoryImpl$get$2$1, recommenderParkHoppingHoursRepositoryImpl$get$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((List) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
