package com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/c;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "Lcom/disney/wdpro/async_messaging/auth/d;", "jwt", "<init>", "(Lcom/disney/wdpro/async_messaging/auth/d;)V", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken;", "userVerificationChallenge", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/disney/wdpro/async_messaging/auth/d;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class c implements UserVerificationProvider {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.async_messaging.auth.d jwt;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserVerificationProvider.ChallengeReason.values().length];
            try {
                iArr[UserVerificationProvider.ChallengeReason.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserVerificationProvider.ChallengeReason.RENEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserVerificationProvider.ChallengeReason.EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UserVerificationProvider.ChallengeReason.MALFORMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.UserVerification", f = "UserVerification.kt", i = {0}, l = {30}, m = "authenticate$suspendImpl", n = {"$this"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.b(c.this, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.UserVerification", f = "UserVerification.kt", i = {0}, l = {36}, m = "renewAuthentication$suspendImpl", n = {"$this"}, s = {"L$0"}, v = 1)
    static final class C0024c extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C0024c(Continuation<? super C0024c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.d(c.this, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.UserVerification", f = "UserVerification.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {16, 17, 18, 22}, m = "userVerificationChallenge$suspendImpl", n = {"$this", UXProxyConstants.Telemetry.REASON_KEY, "$this", UXProxyConstants.Telemetry.REASON_KEY, "$this", UXProxyConstants.Telemetry.REASON_KEY, "$this", UXProxyConstants.Telemetry.REASON_KEY}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.e(c.this, null, this);
        }
    }

    public c(@NotNull com.disney.wdpro.async_messaging.auth.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "jwt");
        this.jwt = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object b(c cVar, Continuation<? super String> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = cVar.new b(continuation);
            }
        } else {
            bVar = cVar.new b(continuation);
        }
        Object objA = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.async_messaging.auth.d dVar = cVar.jwt;
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
            bVar.label = 1;
            objA = dVar.a(bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        String str = (String) objA;
        return str == null ? "fake token" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object d(c cVar, Continuation<? super String> continuation) {
        C0024c c0024c;
        if (continuation instanceof C0024c) {
            c0024c = (C0024c) continuation;
            int i = c0024c.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0024c.label = i - Integer.MIN_VALUE;
            } else {
                c0024c = cVar.new C0024c(continuation);
            }
        } else {
            c0024c = cVar.new C0024c(continuation);
        }
        Object objB = c0024c.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0024c.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            com.disney.wdpro.async_messaging.auth.d dVar = cVar.jwt;
            c0024c.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
            c0024c.label = 1;
            objB = dVar.b(c0024c);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        String str = (String) objB;
        return str == null ? "renewedToken" : str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r9 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r9 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
    
        if (r9 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dc, code lost:
    
        if (r9 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object e(c cVar, UserVerificationProvider.ChallengeReason challengeReason, Continuation<? super UserVerificationToken> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        String str;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = cVar.new d(continuation);
            }
        } else {
            dVar = cVar.new d(continuation);
        }
        Object objA = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            int i3 = a.$EnumSwitchMapping$0[challengeReason.ordinal()];
            if (i3 == 1) {
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(challengeReason);
                dVar.label = 1;
                objA = cVar.a(dVar);
            } else if (i3 == 2) {
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(challengeReason);
                dVar.label = 2;
                objA = cVar.c(dVar);
            } else if (i3 == 3) {
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(challengeReason);
                dVar.label = 3;
                objA = cVar.c(dVar);
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(challengeReason);
                dVar.label = 4;
                objA = cVar.a(dVar);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objA);
            str = (String) objA;
        } else if (i2 == 2) {
            ResultKt.throwOnFailure(objA);
            str = (String) objA;
        } else if (i2 == 3) {
            ResultKt.throwOnFailure(objA);
            str = (String) objA;
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            str = (String) objA;
        }
        return new UserVerificationToken(UserVerificationToken.UserVerificationType.JWT, str, (String) null, 4, (DefaultConstructorMarker) null);
    }

    @Nullable
    public Object a(@NotNull Continuation<? super String> continuation) {
        return b(this, continuation);
    }

    @Nullable
    public Object c(@NotNull Continuation<? super String> continuation) {
        return d(this, continuation);
    }

    @Nullable
    public Object userVerificationChallenge(@NotNull UserVerificationProvider.ChallengeReason challengeReason, @NotNull Continuation<? super UserVerificationToken> continuation) {
        return e(this, challengeReason, continuation);
    }
}
