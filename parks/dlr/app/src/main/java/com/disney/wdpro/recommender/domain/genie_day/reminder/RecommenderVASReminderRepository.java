package com.disney.wdpro.recommender.domain.genie_day.reminder;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderReminderType;
import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderVASReminderRepository;", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;", "removeReminderService", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderService;", "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderService;)V", "removeReminder", "Lkotlin/Result;", "", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderReminderType;", "genieDate", "Ljava/time/LocalDate;", "removeReminder-0E7RQCE", "(Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderReminderType;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderVASReminderRepository implements RecommenderReminderRepository {
    public static final int $stable = 8;

    @NotNull
    private final RemoveReminderService removeReminderService;

    @Inject
    public RecommenderVASReminderRepository(@NotNull RemoveReminderService removeReminderService) {
        Intrinsics.checkNotNullParameter(removeReminderService, "removeReminderService");
        this.removeReminderService = removeReminderService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderReminderRepository
    @Nullable
    /* JADX INFO: renamed from: removeReminder-0E7RQCE */
    public Object mo272removeReminder0E7RQCE(@NotNull RecommenderReminderType recommenderReminderType, @NotNull LocalDate localDate, @NotNull Continuation<? super Result<Unit>> continuation) {
        RecommenderVASReminderRepository$removeReminder$1 recommenderVASReminderRepository$removeReminder$1;
        if (continuation instanceof RecommenderVASReminderRepository$removeReminder$1) {
            recommenderVASReminderRepository$removeReminder$1 = (RecommenderVASReminderRepository$removeReminder$1) continuation;
            int i = recommenderVASReminderRepository$removeReminder$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderVASReminderRepository$removeReminder$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderVASReminderRepository$removeReminder$1 = new RecommenderVASReminderRepository$removeReminder$1(this, continuation);
            }
        } else {
            recommenderVASReminderRepository$removeReminder$1 = new RecommenderVASReminderRepository$removeReminder$1(this, continuation);
        }
        Object objG = recommenderVASReminderRepository$removeReminder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderVASReminderRepository$removeReminder$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                RecommenderVASReminderRepository$removeReminder$2$1 recommenderVASReminderRepository$removeReminder$2$1 = new RecommenderVASReminderRepository$removeReminder$2$1(localDate, this, recommenderReminderType, null);
                recommenderVASReminderRepository$removeReminder$1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderReminderType);
                recommenderVASReminderRepository$removeReminder$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate);
                recommenderVASReminderRepository$removeReminder$1.I$0 = 0;
                recommenderVASReminderRepository$removeReminder$1.label = 1;
                objG = i.g(l0VarB, recommenderVASReminderRepository$removeReminder$2$1, recommenderVASReminderRepository$removeReminder$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            ResultKt.throwOnFailure(((Result) objG).unbox-impl());
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
