package com.twilio.util;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Retrier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a<\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bH\u0086@¢\u0006\u0002\u0010\u000f\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0010"}, d2 = {"logger", "Lcom/twilio/util/TwilioLogger;", "getLogger", "()Lcom/twilio/util/TwilioLogger;", "logger$delegate", "Lkotlin/Lazy;", "retry", "", "config", "Lcom/twilio/util/RetrierConfig;", "onRetrierAttempt", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "", "(Lcom/twilio/util/RetrierConfig;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetrier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Retrier.kt\ncom/twilio/util/RetrierKt\n+ 2 TwilioLogger.kt\ncom/twilio/util/TwilioLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n105#2,5:104\n105#2,5:110\n105#2,5:115\n1#3:109\n*S KotlinDebug\n*F\n+ 1 Retrier.kt\ncom/twilio/util/RetrierKt\n*L\n53#1:104,5\n61#1:110,5\n94#1:115,5\n*E\n"})
public final class RetrierKt {
    private static final Lazy logger$delegate = LazyKt.lazy(new Function0<TwilioLogger>() { // from class: com.twilio.util.RetrierKt$logger$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final TwilioLogger m2378invoke() {
            return TwilioLogger.INSTANCE.getLogger("Retrier");
        }
    });

    /* JADX INFO: renamed from: com.twilio.util.RetrierKt$retry$1, reason: invalid class name */
    /* JADX INFO: compiled from: Retrier.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.util.RetrierKt", f = "Retrier.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {62, 69, 95}, m = "retry", n = {"config", "onRetrierAttempt", "attemptCounter", "startTime", "config", "onRetrierAttempt", "attemptCounter", "nextDelay", "startTime", "prevDelay", "currDelay", "config", "onRetrierAttempt", "attemptCounter", "nextDelay", "startTime", "prevDelay", "currDelay"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "J$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RetrierKt.retry(null, null, this);
        }
    }

    private static final TwilioLogger getLogger() {
        return (TwilioLogger) logger$delegate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0151  */
    /* JADX WARN: Code duplicated, block: B:46:0x0177  */
    /* JADX WARN: Code duplicated, block: B:48:0x0184  */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:52:0x0199  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01db  */
    /* JADX WARN: Code duplicated, block: B:68:0x0229  */
    /* JADX WARN: Code duplicated, block: B:70:0x0233  */
    /* JADX WARN: Code duplicated, block: B:74:0x026f  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x026f -> B:75:0x0271). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object retry(com.twilio.util.RetrierConfig r25, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>>, ? extends java.lang.Object> r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twilio.util.RetrierKt.retry(com.twilio.util.RetrierConfig, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object retry$default(RetrierConfig retrierConfig, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            retrierConfig = new RetrierConfig(0L, 0L, 0L, 0.0d, null, 0L, 63, null);
        }
        return retry(retrierConfig, function1, continuation);
    }
}
