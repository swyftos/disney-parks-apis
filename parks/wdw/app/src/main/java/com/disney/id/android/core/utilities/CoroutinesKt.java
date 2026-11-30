package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aJ\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00010\tH\u0080H¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"withRetry", "T", "times", C4Constants.LogDomain.DEFAULT, "delay", "predicate", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "block", "Lkotlin/Function0;", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CoroutinesKt {

    /* JADX INFO: renamed from: com.disney.id.android.core.utilities.CoroutinesKt$withRetry$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.id.android.core.utilities.CoroutinesKt", f = "Coroutines.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {18}, m = "withRetry", n = {"predicate", "block", UXProxyConstants.Telemetry.RESULT_KEY, "times", "delay", "$i$f$withRetry", "attempt", "$i$a$-repeat-CoroutinesKt$withRetry$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$5", "I$6"})
    @SourceDebugExtension({"SMAP\nCoroutines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt$withRetry$1\n*L\n1#1,25:1\n*E\n"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CoroutinesKt.withRetry(0, 0, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    /* JADX WARN: Code duplicated, block: B:20:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0097 -> B:21:0x009a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final <T> java.lang.Object withRetry(int r11, int r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends T> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r15) {
        /*
            boolean r0 = r15 instanceof com.disney.id.android.core.utilities.CoroutinesKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            com.disney.id.android.core.utilities.CoroutinesKt$withRetry$1 r0 = (com.disney.id.android.core.utilities.CoroutinesKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.id.android.core.utilities.CoroutinesKt$withRetry$1 r0 = new com.disney.id.android.core.utilities.CoroutinesKt$withRetry$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 != r4) goto L43
            int r11 = r0.I$4
            int r12 = r0.I$3
            int r13 = r0.I$2
            int r14 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r12
            r12 = r2
            r2 = r5
            r5 = r0
            r0 = r13
            r13 = r14
            r14 = r6
            goto L9a
        L43:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L4b:
            kotlin.ResultKt.throwOnFailure(r15)
            int r15 = r11 + (-1)
            r2 = r14
            r5 = r0
            r0 = r3
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r0
        L57:
            if (r11 >= r15) goto L9d
            java.lang.Object r6 = r2.invoke()
            java.lang.Object r7 = r14.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L9c
            kotlin.time.Duration$Companion r7 = kotlin.time.Duration.Companion
            double r7 = (double) r13
            int r9 = r11 + 1
            double r9 = (double) r9
            double r7 = java.lang.Math.pow(r7, r9)
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS
            long r7 = kotlin.time.DurationKt.toDuration(r7, r9)
            r5.L$0 = r14
            r5.L$1 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$2 = r6
            r5.I$0 = r12
            r5.I$1 = r13
            r5.I$2 = r0
            r5.I$3 = r15
            r5.I$4 = r11
            r5.I$5 = r11
            r5.I$6 = r3
            r5.label = r4
            java.lang.Object r6 = kotlinx.coroutines.z0.c(r7, r5)
            if (r6 != r1) goto L9a
            return r1
        L9a:
            int r11 = r11 + r4
            goto L57
        L9c:
            return r6
        L9d:
            java.lang.Object r11 = r2.invoke()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.utilities.CoroutinesKt.withRetry(int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final <T> Object withRetry$$forInline(int i, int i2, Function1<? super T, Boolean> function1, Function0<? extends T> function0, Continuation<? super T> continuation) {
        int i3 = i - 1;
        for (int i4 = 0; i4 < i3; i4++) {
            int iIntValue = Integer.valueOf(i4).intValue();
            Object objInvoke = function0.invoke();
            if (!((Boolean) function1.invoke(objInvoke)).booleanValue()) {
                return objInvoke;
            }
            Duration.Companion companion = Duration.Companion;
            long duration = DurationKt.toDuration(Math.pow(i2, iIntValue + 1), DurationUnit.SECONDS);
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            z0.c(duration, (Continuation) null);
            InlineMarker.mark(1);
            Unit unit = Unit.INSTANCE;
        }
        return function0.invoke();
    }

    public static /* synthetic */ Object withRetry$default(int i, int i2, Function1 function1, Function0 function0, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 3;
        }
        if ((i3 & 2) != 0) {
            i2 = 2;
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
            long duration = DurationKt.toDuration(Math.pow(i2, i5), DurationUnit.SECONDS);
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            z0.c(duration, (Continuation) null);
            InlineMarker.mark(1);
        }
        return function0.invoke();
    }
}
