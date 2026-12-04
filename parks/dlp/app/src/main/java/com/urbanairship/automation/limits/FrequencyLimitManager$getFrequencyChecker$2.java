package com.urbanairship.automation.limits;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class FrequencyLimitManager$getFrequencyChecker$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ List $constraintIds;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FrequencyLimitManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FrequencyLimitManager$getFrequencyChecker$2(FrequencyLimitManager frequencyLimitManager, List list, Continuation continuation) {
        super(1, continuation);
        this.this$0 = frequencyLimitManager;
        this.$constraintIds = list;
    }

    public final Continuation create(Continuation continuation) {
        return new FrequencyLimitManager$getFrequencyChecker$2(this.this$0, this.$constraintIds, continuation);
    }

    public final Object invoke(Continuation continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00cb -> B:32:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.automation.limits.FrequencyLimitManager$getFrequencyChecker$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
