package com.urbanairship.messagecenter;

import com.urbanairship.util.TaskSleeper;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class Inbox$setupRefreshOnMessageExpiresJob$1 extends SuspendLambda implements Function2 {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Inbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Inbox$setupRefreshOnMessageExpiresJob$1(Inbox inbox, Continuation continuation) {
        super(2, continuation);
        this.this$0 = inbox;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Inbox$setupRefreshOnMessageExpiresJob$1 inbox$setupRefreshOnMessageExpiresJob$1 = new Inbox$setupRefreshOnMessageExpiresJob$1(this.this$0, continuation);
        inbox$setupRefreshOnMessageExpiresJob$1.L$0 = obj;
        return inbox$setupRefreshOnMessageExpiresJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Inbox$setupRefreshOnMessageExpiresJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2;
        MutableStateFlow mutableStateFlow;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            long jCurrentTimeMillis = this.this$0.clock.currentTimeMillis();
            Inbox inbox = this.this$0;
            this.L$0 = coroutineScope3;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            Object messages$default = Inbox.getMessages$default(inbox, null, this, 1, null);
            if (messages$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
            coroutineScope = coroutineScope3;
            obj = messages$default;
        } else {
            if (i == 1) {
                j = this.J$0;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (CoroutineScopeKt.isActive(coroutineScope2)) {
                mutableStateFlow = this.this$0.expiryRefresh;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UUID.randomUUID().toString()));
                this.this$0.getRefreshResults$urbanairship_message_center_release().tryEmit(Inbox.RefreshResult.LOCAL);
            }
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            Date expirationDate = ((Message) it.next()).getExpirationDate();
            if (expirationDate != null) {
                arrayList.add(expirationDate);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Date) obj2).getTime() > j) {
                arrayList2.add(obj2);
            }
        }
        Date date = (Date) CollectionsKt.minOrNull(arrayList2);
        if (date == null) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(date.getTime() - this.this$0.clock.currentTimeMillis(), DurationUnit.MILLISECONDS);
        TaskSleeper taskSleeper = this.this$0.taskSleeper;
        this.L$0 = coroutineScope;
        this.label = 2;
        if (taskSleeper.m255sleepVtjQ1oo(duration, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        coroutineScope2 = coroutineScope;
        if (CoroutineScopeKt.isActive(coroutineScope2)) {
            mutableStateFlow = this.this$0.expiryRefresh;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, UUID.randomUUID().toString()));
            this.this$0.getRefreshResults$urbanairship_message_center_release().tryEmit(Inbox.RefreshResult.LOCAL);
        }
        return Unit.INSTANCE;
    }
}
