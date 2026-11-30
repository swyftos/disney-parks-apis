package com.disney.wdpro.recommender.domain.genie_day.reminder;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.genie_day.reminder.RecommenderVASReminderRepository", f = "RecommenderReminderRepository.kt", i = {0, 0, 0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS}, m = "removeReminder-0E7RQCE", n = {RecommenderThemerConstants.TYPE, "genieDate", "$i$a$-runCatching-RecommenderVASReminderRepository$removeReminder$2"}, s = {"L$0", "L$1", "I$0"}, v = 1)
final class RecommenderVASReminderRepository$removeReminder$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderVASReminderRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderVASReminderRepository$removeReminder$1(RecommenderVASReminderRepository recommenderVASReminderRepository, Continuation<? super RecommenderVASReminderRepository$removeReminder$1> continuation) {
        super(continuation);
        this.this$0 = recommenderVASReminderRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo272removeReminder0E7RQCE = this.this$0.mo272removeReminder0E7RQCE(null, null, this);
        return objMo272removeReminder0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo272removeReminder0E7RQCE : Result.box-impl(objMo272removeReminder0E7RQCE);
    }
}
