package q70;

import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0004\b\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0004\b\u001d\u0010\u0019J\u001d\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140%¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00101R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101¨\u00068"}, d2 = {"Lq70/t;", "Landroidx/lifecycle/r1;", "Lq70/h;", "badgeCounterRepository", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lq70/h;Lkotlinx/coroutines/l0;)V", "Landroidx/lifecycle/p0;", "", "", "h0", "(Landroidx/lifecycle/p0;)V", "Lq70/g;", "badgeCounterEntity", "", "f0", "(Lq70/g;)Z", "c0", "(Lq70/g;)I", "", "b0", "(Lq70/g;)Ljava/lang/String;", "Landroidx/lifecycle/m0;", "X", "()Landroidx/lifecycle/m0;", "a0", "V", "Y", "W", "subscriberId", "U", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lq70/a;", "badgeCounter", "g0", "(Lq70/a;)V", "", "subscribers", "e0", "([Ljava/lang/String;)V", "subscriber", "Z", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "()V", "Lq70/h;", "Lkotlinx/coroutines/l0;", "badgeInBottomBar", "Landroidx/lifecycle/m0;", "totalBadgeCount", "badgeForAsyncMessages", "badgeForAsyncMessagesLivePerson", "badgeForVPW", "badgeStringForVPWFeatureMenu", "badgeForNotificationCenter", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t extends r1 {
    private final h badgeCounterRepository;
    private m0<Integer> badgeForAsyncMessages;
    private m0<Integer> badgeForAsyncMessagesLivePerson;
    private m0<Integer> badgeForNotificationCenter;
    private m0<Integer> badgeForVPW;
    private m0<Boolean> badgeInBottomBar;
    private m0<String> badgeStringForVPWFeatureMenu;
    private final l0 ioDispatcher;
    private m0<Integer> totalBadgeCount;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.badging.BadgeCounterViewModel", f = "BadgeCounterViewModel.kt", i = {0}, l = {151}, m = "getMessages", n = {"subscriber"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.Z(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)I"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.badging.BadgeCounterViewModel$getMessages$2", f = "BadgeCounterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Integer>, Object> {
        final /* synthetic */ String $subscriber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new b(this.$subscriber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return t.this.badgeCounterRepository.d(this.$subscriber).get();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Integer> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public t(h hVar, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(hVar, "badgeCounterRepository");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.badgeCounterRepository = hVar;
        this.ioDispatcher = l0Var;
        this.badgeInBottomBar = new r0();
        this.totalBadgeCount = new r0();
        this.badgeForAsyncMessages = new r0();
        this.badgeForAsyncMessagesLivePerson = new r0();
        this.badgeForVPW = new r0();
        this.badgeStringForVPWFeatureMenu = new r0();
        this.badgeForNotificationCenter = new r0();
        this.badgeInBottomBar = q1.g(hVar.a("BADGE_IN_BOTTOM_BAR"), new Function1() { // from class: q70.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t.N(this.a, (g) obj));
            }
        });
        this.badgeForAsyncMessages = q1.g(hVar.a("BADGE_IN_ASYNC_MESSAGES"), new Function1() { // from class: q70.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.O(this.a, (g) obj));
            }
        });
        this.badgeForAsyncMessagesLivePerson = q1.g(hVar.a("BADGE_IN_LIVE_CHAT"), new Function1() { // from class: q70.m
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.P(this.a, (g) obj));
            }
        });
        this.badgeForVPW = q1.g(hVar.a("BADGE_IN_VPW"), new Function1() { // from class: q70.n
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.Q(this.a, (g) obj));
            }
        });
        this.badgeStringForVPWFeatureMenu = q1.g(hVar.a("BADGE_IN_VPW"), new Function1() { // from class: q70.o
            public final Object invoke(Object obj) {
                return t.R(this.a, (g) obj);
            }
        });
        this.badgeForNotificationCenter = q1.g(hVar.a("BADGE_IN_NOTIFICATION_CENTER"), new Function1() { // from class: q70.p
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.S(this.a, (g) obj));
            }
        });
        final androidx.lifecycle.p0 p0Var = new androidx.lifecycle.p0();
        p0Var.setValue(0);
        p0Var.addSource(this.badgeForAsyncMessagesLivePerson, new c(new Function1() { // from class: q70.q
            public final Object invoke(Object obj) {
                return t.M(this.a, p0Var, (Integer) obj);
            }
        }));
        p0Var.addSource(this.badgeForVPW, new c(new Function1() { // from class: q70.r
            public final Object invoke(Object obj) {
                return t.E(this.a, p0Var, (Integer) obj);
            }
        }));
        p0Var.addSource(this.badgeForNotificationCenter, new c(new Function1() { // from class: q70.s
            public final Object invoke(Object obj) {
                return t.G(this.a, p0Var, (Integer) obj);
            }
        }));
        this.totalBadgeCount = p0Var;
    }

    public static Unit E(t tVar, androidx.lifecycle.p0 p0Var, Integer num) {
        tVar.h0(p0Var);
        return Unit.INSTANCE;
    }

    public static Unit G(t tVar, androidx.lifecycle.p0 p0Var, Integer num) {
        tVar.h0(p0Var);
        return Unit.INSTANCE;
    }

    public static Unit M(t tVar, androidx.lifecycle.p0 p0Var, Integer num) {
        tVar.h0(p0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N(t tVar, g gVar) {
        return tVar.f0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int O(t tVar, g gVar) {
        return tVar.c0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int P(t tVar, g gVar) {
        return tVar.c0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(t tVar, g gVar) {
        return tVar.c0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R(t tVar, g gVar) {
        return tVar.b0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int S(t tVar, g gVar) {
        return tVar.c0(gVar);
    }

    private final String b0(g badgeCounterEntity) {
        String badgeMessageString;
        return (badgeCounterEntity == null || (badgeMessageString = badgeCounterEntity.getBadgeMessageString()) == null) ? "" : badgeMessageString;
    }

    private final int c0(g badgeCounterEntity) {
        if (badgeCounterEntity != null) {
            return badgeCounterEntity.getMessages();
        }
        return 0;
    }

    private final boolean f0(g badgeCounterEntity) {
        return badgeCounterEntity != null && badgeCounterEntity.getMessages() > 0;
    }

    private final void h0(androidx.lifecycle.p0<Integer> p0Var) {
        Integer num = (Integer) this.badgeForAsyncMessagesLivePerson.getValue();
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) this.badgeForVPW.getValue();
        int iIntValue2 = iIntValue + (num2 != null ? num2.intValue() : 0);
        Integer num3 = (Integer) this.badgeForNotificationCenter.getValue();
        p0Var.setValue(Integer.valueOf(iIntValue2 + (num3 != null ? num3.intValue() : 0)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final m0<Integer> U(String subscriberId) {
        Intrinsics.checkNotNullParameter(subscriberId, "subscriberId");
        switch (subscriberId.hashCode()) {
            case -494270389:
                if (subscriberId.equals("BADGE_IN_NOTIFICATION_CENTER")) {
                    return this.badgeForNotificationCenter;
                }
                return null;
            case -293250305:
                if (subscriberId.equals("BADGE_IN_VPW")) {
                    return this.badgeForVPW;
                }
                return null;
            case 328476781:
                if (subscriberId.equals("BADGE_IN_ASYNC_MESSAGES")) {
                    return this.badgeForAsyncMessages;
                }
                return null;
            case 2102180717:
                if (subscriberId.equals("BADGE_IN_LIVE_CHAT")) {
                    return this.badgeForAsyncMessagesLivePerson;
                }
                return null;
            default:
                return null;
        }
    }

    public final m0<Integer> V() {
        return this.badgeForAsyncMessagesLivePerson;
    }

    public final m0<Integer> W() {
        return this.badgeForNotificationCenter;
    }

    public final m0<Boolean> X() {
        return this.badgeInBottomBar;
    }

    public final m0<Integer> Y() {
        return this.badgeForVPW;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(String str, Continuation<? super Integer> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            b bVar = new b(str, null);
            aVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
            aVar.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, bVar, aVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        Intrinsics.checkNotNullExpressionValue(objG, "withContext(...)");
        return objG;
    }

    public final m0<Integer> a0() {
        return this.totalBadgeCount;
    }

    public final void d0() {
        e0(new String[]{"BADGE_IN_ASYNC_MESSAGES", "BADGE_IN_LIVE_CHAT", "BADGE_IN_VPW", "BADGE_IN_BOTTOM_BAR", "BADGE_IN_NOTIFICATION_CENTER"});
    }

    public final void e0(String[] subscribers) {
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        this.badgeCounterRepository.b(subscribers);
    }

    public final void g0(BadgeCounter badgeCounter) {
        Intrinsics.checkNotNullParameter(badgeCounter, "badgeCounter");
        this.badgeCounterRepository.c(badgeCounter);
    }
}
