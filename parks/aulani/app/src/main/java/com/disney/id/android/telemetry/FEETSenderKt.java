package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: FEETSender.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032#\b\u0002\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0080H¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"withSenderRetry", "Lcom/disney/id/android/telemetry/Sender$SenderResponse;", "times", "", "delay", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "response", "", "block", "Lkotlin/Function0;", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FEETSenderKt {

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.FEETSenderKt$withSenderRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: FEETSender.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.id.android.telemetry.FEETSenderKt", f = "FEETSender.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {75}, m = "withSenderRetry", n = {"predicate", "block", "result$iv", "times", "delay", "$i$f$withSenderRetry", "times$iv", "delay$iv", "$i$f$withRetry", "attempt$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FEETSenderKt.withSenderRetry(0, 0, null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:20:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00bf -> B:22:0x00c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object withSenderRetry(int r17, int r18, kotlin.jvm.functions.Function1<? super com.disney.id.android.telemetry.Sender.SenderResponse, java.lang.Boolean> r19, kotlin.jvm.functions.Function0<? extends com.disney.id.android.telemetry.Sender.SenderResponse> r20, kotlin.coroutines.Continuation<? super com.disney.id.android.telemetry.Sender.SenderResponse> r21) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.FEETSenderKt.withSenderRetry(int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object withSenderRetry$default(int i, int i2, Function1 function1, Function0 function0, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 3;
        }
        if ((i3 & 2) != 0) {
            i2 = 2;
        }
        if ((i3 & 4) != 0) {
            function1 = new Function1<Sender.SenderResponse, Boolean>() { // from class: com.disney.id.android.telemetry.FEETSenderKt.withSenderRetry.2
                public final Boolean invoke(Sender.SenderResponse senderResponse) {
                    Intrinsics.checkNotNullParameter(senderResponse, "result");
                    return Boolean.valueOf((senderResponse instanceof Sender.SenderResponse.Failure) && ((Sender.SenderResponse.Failure) senderResponse).getCode() == -1);
                }
            };
        }
        int i4 = i - 1;
        int i5 = 0;
        while (i5 < i4) {
            Object objInvoke = function0.invoke();
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                return objInvoke;
            }
            Duration.Companion companion = Duration.Companion;
            i5++;
            DelayKt.delay-VtjQ1oo(DurationKt.toDuration(Math.pow(i2, i5), DurationUnit.SECONDS), (Continuation) null);
        }
        return function0.invoke();
    }

    private static final Object withSenderRetry$$forInline(int i, int i2, Function1<? super Sender.SenderResponse, Boolean> function1, Function0<? extends Sender.SenderResponse> function0, Continuation<? super Sender.SenderResponse> continuation) {
        int i3 = i - 1;
        for (int i4 = 0; i4 < i3; i4++) {
            int iIntValue = Integer.valueOf(i4).intValue();
            Object objInvoke = function0.invoke();
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                return objInvoke;
            }
            Duration.Companion companion = Duration.Companion;
            DelayKt.delay-VtjQ1oo(DurationKt.toDuration(Math.pow(i2, iIntValue + 1), DurationUnit.SECONDS), (Continuation) null);
            Unit unit = Unit.INSTANCE;
        }
        return function0.invoke();
    }
}
