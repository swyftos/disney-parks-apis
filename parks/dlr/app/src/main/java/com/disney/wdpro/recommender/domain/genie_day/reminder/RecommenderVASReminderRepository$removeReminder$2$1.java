package com.disney.wdpro.recommender.domain.genie_day.reminder;

import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderReminderType;
import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderVASReminderRepository$removeReminder$2$1", f = "RecommenderReminderRepository.kt", i = {0, 0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA}, m = "invokeSuspend", n = {"formatter", "genieDateString"}, s = {"L$0", "L$1"}, v = 1)
final class RecommenderVASReminderRepository$removeReminder$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ LocalDate $genieDate;
    final /* synthetic */ RecommenderReminderType $type;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RecommenderVASReminderRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderVASReminderRepository$removeReminder$2$1(LocalDate localDate, RecommenderVASReminderRepository recommenderVASReminderRepository, RecommenderReminderType recommenderReminderType, Continuation<? super RecommenderVASReminderRepository$removeReminder$2$1> continuation) {
        super(2, continuation);
        this.$genieDate = localDate;
        this.this$0 = recommenderVASReminderRepository;
        this.$type = recommenderReminderType;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderVASReminderRepository$removeReminder$2$1(this.$genieDate, this.this$0, this.$type, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo274removeReminder0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
            String str = this.$genieDate.format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            RemoveReminderService removeReminderService = this.this$0.removeReminderService;
            String value = this.$type.getValue();
            this.L$0 = SpillingKt.nullOutSpilledVariable(dateTimeFormatterOfPattern);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            objMo274removeReminder0E7RQCE = removeReminderService.mo274removeReminder0E7RQCE(value, str, this);
            if (objMo274removeReminder0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo274removeReminder0E7RQCE = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo274removeReminder0E7RQCE);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
