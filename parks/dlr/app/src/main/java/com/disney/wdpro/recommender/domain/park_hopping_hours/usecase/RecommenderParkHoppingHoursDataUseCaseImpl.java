package com.disney.wdpro.recommender.domain.park_hopping_hours.usecase;

import com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursParams;
import com.disney.wdpro.recommender.domain.park_hopping_hours.RecommenderParkHoppingHoursRepository;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCaseImpl;", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;", "parkHoppingHoursRepository", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepository;", "<init>", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepository;)V", "invoke", "Lkotlin/Result;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "date", "", "guestIds", "invoke-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderParkHoppingHoursDataUseCaseImpl implements RecommenderParkHoppingHoursDataUseCase {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderParkHoppingHoursRepository parkHoppingHoursRepository;

    @Inject
    public RecommenderParkHoppingHoursDataUseCaseImpl(@NotNull RecommenderParkHoppingHoursRepository recommenderParkHoppingHoursRepository) {
        Intrinsics.checkNotNullParameter(recommenderParkHoppingHoursRepository, "parkHoppingHoursRepository");
        this.parkHoppingHoursRepository = recommenderParkHoppingHoursRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursDataUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE */
    public Object mo302invoke0E7RQCE(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super Result<? extends List<ParkHoppingHours>>> continuation) {
        RecommenderParkHoppingHoursDataUseCaseImpl$invoke$1 recommenderParkHoppingHoursDataUseCaseImpl$invoke$1;
        Object objMo300getgIAlus;
        if (continuation instanceof RecommenderParkHoppingHoursDataUseCaseImpl$invoke$1) {
            recommenderParkHoppingHoursDataUseCaseImpl$invoke$1 = (RecommenderParkHoppingHoursDataUseCaseImpl$invoke$1) continuation;
            int i = recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1 = new RecommenderParkHoppingHoursDataUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            recommenderParkHoppingHoursDataUseCaseImpl$invoke$1 = new RecommenderParkHoppingHoursDataUseCaseImpl$invoke$1(this, continuation);
        }
        Object obj = recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.Companion;
                RecommenderParkHoppingHoursRepository recommenderParkHoppingHoursRepository = this.parkHoppingHoursRepository;
                RecommenderParkHoppingHoursParams recommenderParkHoppingHoursParams = new RecommenderParkHoppingHoursParams(str);
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.I$0 = 0;
                recommenderParkHoppingHoursDataUseCaseImpl$invoke$1.label = 1;
                objMo300getgIAlus = recommenderParkHoppingHoursRepository.mo300getgIAlus(recommenderParkHoppingHoursParams, recommenderParkHoppingHoursDataUseCaseImpl$invoke$1);
                if (objMo300getgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo300getgIAlus = ((Result) obj).unbox-impl();
            }
            ResultKt.throwOnFailure(objMo300getgIAlus);
            return Result.constructor-impl((List) objMo300getgIAlus);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
