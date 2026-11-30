package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.Duration;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer;", "", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/time/LocalDateTime;", "expiryDateTime", "", "warningSeconds", "", "createTimer", "(Ljava/time/LocalDateTime;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState;", "_timerLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "timerLiveData", "Landroidx/lifecycle/m0;", "getTimerLiveData", "()Landroidx/lifecycle/m0;", "TimerState", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickTimer {
    public static final int $stable = 8;

    @NotNull
    private r0<TimerState> _timerLiveData;

    @NotNull
    private final x time;

    @NotNull
    private final m0<TimerState> timerLiveData;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState;", "", "<init>", "()V", "Started", "Warning", "Expired", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Started;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Warning;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class TimerState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Expired extends TimerState {
            public static final int $stable = 0;

            @NotNull
            public static final Expired INSTANCE = new Expired();

            private Expired() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Started;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Started extends TimerState {
            public static final int $stable = 0;

            @NotNull
            public static final Started INSTANCE = new Started();

            private Started() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState$Warning;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimer$TimerState;", "seconds", "", "<init>", "(I)V", "getSeconds", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Warning extends TimerState {
            public static final int $stable = 0;
            private final int seconds;

            public Warning(int i) {
                super(null);
                this.seconds = i;
            }

            public static /* synthetic */ Warning copy$default(Warning warning, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = warning.seconds;
                }
                return warning.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getSeconds() {
                return this.seconds;
            }

            @NotNull
            public final Warning copy(int seconds) {
                return new Warning(seconds);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Warning) && this.seconds == ((Warning) other).seconds;
            }

            public final int getSeconds() {
                return this.seconds;
            }

            public int hashCode() {
                return Integer.hashCode(this.seconds);
            }

            @NotNull
            public String toString() {
                return "Warning(seconds=" + this.seconds + ")";
            }
        }

        public /* synthetic */ TimerState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TimerState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimer$createTimer$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.OrionPamOneClickTimer", f = "OrionPamOneClickTimer.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {37, 43, 49}, m = "createTimer", n = {"expiryDateTime", "warningSeconds", "expiresInMillis", "warningMillis", "millisUntilWarning", "expiryDateTime", "warningSeconds", "expiresInMillis", "warningMillis", "millisUntilWarning", "expiryDateTime", "warningSeconds", "expiresInMillis", "warningMillis"}, s = {"L$0", "I$0", "J$0", "J$1", "J$2", "L$0", "I$0", "J$0", "J$1", "J$2", "L$0", "I$0", "J$0", "J$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionPamOneClickTimer.this.createTimer(null, 0, this);
        }
    }

    @Inject
    public OrionPamOneClickTimer(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
        r0<TimerState> r0Var = new r0<>(TimerState.Started.INSTANCE);
        this._timerLiveData = r0Var;
        this.timerLiveData = r0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cb, code lost:
    
        if (kotlinx.coroutines.z0.b(r8, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e8, code lost:
    
        if (kotlinx.coroutines.z0.b(r10, r3) == r4) goto L35;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createTimer(@NotNull LocalDateTime localDateTime, int i, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        long millis;
        long j;
        LocalDateTime localDateTime2;
        long j2;
        int i2 = i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 != 0) {
            if (i4 == 1) {
                j2 = anonymousClass1.J$2;
                j = anonymousClass1.J$1;
                millis = anonymousClass1.J$0;
                i2 = anonymousClass1.I$0;
                localDateTime2 = (LocalDateTime) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                this._timerLiveData.setValue(new TimerState.Warning((int) (j / ((long) 1000))));
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                anonymousClass1.I$0 = i2;
                anonymousClass1.J$0 = millis;
                anonymousClass1.J$1 = j;
                anonymousClass1.J$2 = j2;
                anonymousClass1.label = 2;
            } else if (i4 == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this._timerLiveData.setValue(TimerState.Expired.INSTANCE);
            }
            this._timerLiveData.setValue(TimerState.Expired.INSTANCE);
        } else {
            ResultKt.throwOnFailure(obj);
            millis = Duration.between(TimeExtensionsKt.toLocalDateTime(this.time), localDateTime).toMillis();
            long j3 = ((long) i2) * 1000;
            if (millis >= 0) {
                if (1 > j3 || j3 >= millis) {
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDateTime);
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.J$0 = millis;
                    anonymousClass1.J$1 = j3;
                    anonymousClass1.label = 3;
                } else {
                    long j4 = millis - j3;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDateTime);
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.J$0 = millis;
                    anonymousClass1.J$1 = j3;
                    anonymousClass1.J$2 = j4;
                    anonymousClass1.label = 1;
                    if (z0.b(j4, anonymousClass1) != coroutine_suspended) {
                        j = j3;
                        localDateTime2 = localDateTime;
                        j2 = j4;
                        this._timerLiveData.setValue(new TimerState.Warning((int) (j / ((long) 1000))));
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                        anonymousClass1.I$0 = i2;
                        anonymousClass1.J$0 = millis;
                        anonymousClass1.J$1 = j;
                        anonymousClass1.J$2 = j2;
                        anonymousClass1.label = 2;
                    }
                }
                return coroutine_suspended;
            }
            this._timerLiveData.setValue(TimerState.Expired.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @NotNull
    public final m0<TimerState> getTimerLiveData() {
        return this.timerLiveData;
    }
}
