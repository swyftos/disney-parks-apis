package sovran.kotlin;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.picocontainer.paranamer.AnnotationParanamer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
@Metadata(bv = {1, 0, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002FGB\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u001a\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\b\b\u0000\u0010\u001e*\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001e0 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!JA\u0010\"\u001a\u00020\u001b\"\u000e\b\u0000\u0010#*\b\u0012\u0004\u0012\u0002H\u001e0$\"\b\b\u0001\u0010\u001e*\u00020\u000e2\u0006\u0010%\u001a\u0002H#2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u001e0 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010'JM\u0010\"\u001a\u00020\u001b\"\u0014\b\u0000\u0010#*\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u0002H)0(\"\b\b\u0001\u0010\u001e*\u00020\u000e\"\u0004\b\u0002\u0010)2\u0006\u0010%\u001a\u0002H#2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u001e0 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010*J9\u0010+\u001a\u00020\u001b\"\b\b\u0000\u0010\u001e*\u00020\u000e2\u0014\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u001e0\r0-2\u0006\u0010.\u001a\u0002H\u001eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010/J#\u00100\u001a\u00020\u001b\"\b\b\u0000\u0010\u001e*\u00020\u000e2\u0006\u0010.\u001a\u0002H\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u00101J\u0006\u00102\u001a\u00020\u001bJ/\u00103\u001a\b\u0012\u0004\u0012\u00020\t0-\"\b\b\u0000\u00104*\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H40 H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!Jm\u00105\u001a\u000606j\u0002`7\"\b\b\u0000\u0010\u001e*\u00020\u000e2\u0006\u00108\u001a\u0002092\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u001e0 2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=2\"\u0010>\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0@\u0012\u0006\u0012\u0004\u0018\u00010\u00010?H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010AJ7\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0-\"\b\b\u0000\u0010\u001e*\u00020\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u001e0 H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!J\u001d\u0010C\u001a\u00020\u001b2\n\u0010D\u001a\u000606j\u0002`7H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010ER\u0016\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0012\u0010\u0019\u001a\u00060\u0015j\u0002`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lsovran/kotlin/Store;", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "()V", "sovranScope", "Lkotlinx/coroutines/CoroutineScope;", "getSovranScope", "()Lkotlinx/coroutines/CoroutineScope;", "states", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "Lsovran/kotlin/Store$Container;", "getStates$lib", "()Ljava/util/List;", "subscriptions", "Lsovran/kotlin/Store$Subscription;", "Lsovran/kotlin/State;", "getSubscriptions$lib", "syncQueue", "Lkotlin/coroutines/CoroutineContext;", "getSyncQueue", "()Lkotlin/coroutines/CoroutineContext;", "syncQueueDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "updateQueue", "getUpdateQueue", "updateQueueDispatcher", "clean", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentState", "StateT", "clazz", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "ActionT", "Lsovran/kotlin/Action;", "action", "stateClazz", "(Lsovran/kotlin/Action;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsovran/kotlin/AsyncAction;", "ResultT", "(Lsovran/kotlin/AsyncAction;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notify", "subscribers", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "state", "(Ljava/util/List;Lsovran/kotlin/State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "provide", "(Lsovran/kotlin/State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "statesMatching", "T", "subscribe", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "Lsovran/kotlin/SubscriptionID;", "subscriber", "Lsovran/kotlin/Subscriber;", "initialState", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "queue", "Lkotlinx/coroutines/CoroutineDispatcher;", "handler", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lsovran/kotlin/Subscriber;Lkotlin/reflect/KClass;ZLkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribersForState", "unsubscribe", "subscriptionID", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Container", "Subscription", "lib"}, k = 1, mv = {1, 4, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER})
public final class Store {
    private final CoroutineScope sovranScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    private final List states;
    private final List subscriptions;
    private final CoroutineContext syncQueue;
    private final ExecutorCoroutineDispatcher syncQueueDispatcher;
    private final CoroutineContext updateQueue;
    private final ExecutorCoroutineDispatcher updateQueueDispatcher;

    /* JADX INFO: renamed from: sovran.kotlin.Store$currentState$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Store.this.currentState(null, this);
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$dispatch$1, reason: invalid class name and case insensitive filesystem */
    static final class C00041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00041(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Store.this.dispatch((Action) null, (KClass) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$dispatch$3, reason: invalid class name */
    static final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Store.this.dispatch((AsyncAction) null, (KClass) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$provide$1, reason: invalid class name and case insensitive filesystem */
    static final class C00071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00071(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Store.this.provide(null, this);
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$subscribe$1, reason: invalid class name and case insensitive filesystem */
    static final class C00091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00091(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Store.this.subscribe(null, null, false, null, null, this);
        }
    }

    public Store() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        this.syncQueueDispatcher = executorCoroutineDispatcherFrom;
        this.syncQueue = executorCoroutineDispatcherFrom.plus(new CoroutineName("state.sync.sovran.com"));
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor2, "Executors.newSingleThreadExecutor()");
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom2 = ExecutorsKt.from(executorServiceNewSingleThreadExecutor2);
        this.updateQueueDispatcher = executorCoroutineDispatcherFrom2;
        this.updateQueue = executorCoroutineDispatcherFrom2.plus(new CoroutineName("state.update.sovran.com"));
        this.states = new ArrayList();
        this.subscriptions = new ArrayList();
    }

    @NotNull
    public final List<Container> getStates$lib() {
        return this.states;
    }

    @NotNull
    public final List<Subscription<? extends State>> getSubscriptions$lib() {
        return this.subscriptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getSovranScope() {
        return this.sovranScope;
    }

    private final CoroutineContext getSyncQueue() {
        return this.syncQueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineContext getUpdateQueue() {
        return this.updateQueue;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final <StateT extends State> Object subscribe(@NotNull Subscriber subscriber, @NotNull KClass<StateT> kClass, boolean z, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Function2<? super StateT, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Integer> continuation) {
        C00091 c00091;
        Subscription subscription;
        boolean z2;
        Store store;
        Subscription subscription2;
        State state;
        List listListOf;
        Store store2 = this;
        KClass<StateT> kClass2 = kClass;
        if (continuation instanceof C00091) {
            c00091 = (C00091) continuation;
            int i = c00091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00091.label = i - Integer.MIN_VALUE;
            } else {
                c00091 = store2.new C00091(continuation);
            }
        } else {
            c00091 = store2.new C00091(continuation);
        }
        Object obj = c00091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00091.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            subscription = new Subscription(subscriber, function2, kClass2, coroutineDispatcher);
            Job jobLaunch$default = BuildersKt.launch$default(getSovranScope(), getSyncQueue(), (CoroutineStart) null, store2.new C00102(subscription, null), 2, (Object) null);
            c00091.L$0 = store2;
            c00091.L$1 = kClass2;
            c00091.L$2 = subscription;
            z2 = z;
            c00091.Z$0 = z2;
            c00091.label = 1;
            if (jobLaunch$default.join(c00091) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                boolean z3 = c00091.Z$0;
                Subscription subscription3 = (Subscription) c00091.L$2;
                KClass<StateT> kClass3 = (KClass) c00091.L$1;
                Store store3 = (Store) c00091.L$0;
                ResultKt.throwOnFailure(obj);
                z2 = z3;
                subscription = subscription3;
                kClass2 = kClass3;
                store2 = store3;
            } else if (i2 == 2) {
                subscription2 = (Subscription) c00091.L$1;
                store = (Store) c00091.L$0;
                ResultKt.throwOnFailure(obj);
                state = (State) obj;
                if (state != null) {
                    listListOf = CollectionsKt.listOf(subscription2);
                    c00091.L$0 = subscription2;
                    c00091.L$1 = null;
                    c00091.label = 3;
                    if (store.notify(listListOf, state, c00091) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                subscription2 = (Subscription) c00091.L$0;
                ResultKt.throwOnFailure(obj);
            }
            subscription = subscription2;
            return Boxing.boxInt(subscription.getSubscriptionID());
        }
        if (z2) {
            c00091.L$0 = store2;
            c00091.L$1 = subscription;
            c00091.L$2 = null;
            c00091.label = 2;
            Object objCurrentState = store2.currentState(kClass2, c00091);
            if (objCurrentState == coroutine_suspended) {
                return coroutine_suspended;
            }
            store = store2;
            subscription2 = subscription;
            obj = objCurrentState;
            state = (State) obj;
            if (state != null) {
                listListOf = CollectionsKt.listOf(subscription2);
                c00091.L$0 = subscription2;
                c00091.L$1 = null;
                c00091.label = 3;
                if (store.notify(listListOf, state, c00091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            subscription = subscription2;
        }
        return Boxing.boxInt(subscription.getSubscriptionID());
    }

    public static /* synthetic */ Object subscribe$default(Store store, Subscriber subscriber, KClass kClass, boolean z, CoroutineDispatcher coroutineDispatcher, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            coroutineDispatcher = Dispatchers.getDefault();
        }
        return store.subscribe(subscriber, kClass, z2, coroutineDispatcher, function2, continuation);
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$subscribe$2, reason: invalid class name and case insensitive filesystem */
    static final class C00102 extends SuspendLambda implements Function2 {
        final /* synthetic */ Subscription $subscription;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00102(Subscription subscription, Continuation continuation) {
            super(2, continuation);
            this.$subscription = subscription;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return Store.this.new C00102(this.$subscription, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Store.this.getSubscriptions$lib().add(this.$subscription);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$unsubscribe$2, reason: invalid class name and case insensitive filesystem */
    static final class C00112 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $subscriptionID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00112(int i, Continuation continuation) {
            super(2, continuation);
            this.$subscriptionID = i;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return Store.this.new C00112(this.$subscriptionID, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectionsKt.removeAll(Store.this.getSubscriptions$lib(), new Function1() { // from class: sovran.kotlin.Store.unsubscribe.2.1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return Boolean.valueOf(invoke((Subscription) obj2));
                }

                public final boolean invoke(Subscription subscription) {
                    Intrinsics.checkNotNullParameter(subscription, "it");
                    return subscription.getSubscriptionID() == C00112.this.$subscriptionID;
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object unsubscribe(int i, @NotNull Continuation<? super Unit> continuation) {
        Object objJoin = BuildersKt.launch$default(getSovranScope(), getSyncQueue(), (CoroutineStart) null, new C00112(i, null), 2, (Object) null).join(continuation);
        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final <StateT extends State> Object provide(@NotNull StateT statet, @NotNull Continuation<? super Unit> continuation) {
        C00071 c00071;
        if (continuation instanceof C00071) {
            c00071 = (C00071) continuation;
            int i = c00071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00071.label = i - Integer.MIN_VALUE;
            } else {
                c00071 = new C00071(continuation);
            }
        } else {
            c00071 = new C00071(continuation);
        }
        Object objStatesMatching = c00071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00071.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objStatesMatching);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(statet.getClass());
            c00071.L$0 = this;
            c00071.L$1 = statet;
            c00071.label = 1;
            objStatesMatching = statesMatching(orCreateKotlinClass, c00071);
            if (objStatesMatching == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                statet = (StateT) c00071.L$1;
                this = (Store) c00071.L$0;
                ResultKt.throwOnFailure(objStatesMatching);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objStatesMatching);
            }
            return Unit.INSTANCE;
        }
        if (!((List) objStatesMatching).isEmpty()) {
            return Unit.INSTANCE;
        }
        Job jobLaunch$default = BuildersKt.launch$default(this.getSovranScope(), this.getUpdateQueue(), (CoroutineStart) null, this.new C00082(new Container(statet), null), 2, (Object) null);
        c00071.L$0 = null;
        c00071.L$1 = null;
        c00071.label = 2;
        if (jobLaunch$default.join(c00071) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$provide$2, reason: invalid class name and case insensitive filesystem */
    static final class C00082 extends SuspendLambda implements Function2 {
        final /* synthetic */ Container $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00082(Container container, Continuation continuation) {
            super(2, continuation);
            this.$container = container;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return Store.this.new C00082(this.$container, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Store.this.getStates$lib().add(this.$container);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final <ActionT extends Action<StateT>, StateT extends State> Object dispatch(@NotNull ActionT actiont, @NotNull KClass<StateT> kClass, @NotNull Continuation<? super Unit> continuation) {
        C00041 c00041;
        Object objStatesMatching;
        KClass<StateT> kClass2;
        Action action;
        Store store;
        Ref.ObjectRef objectRef;
        State state;
        Store store2 = this;
        if (continuation instanceof C00041) {
            c00041 = (C00041) continuation;
            int i = c00041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00041.label = i - Integer.MIN_VALUE;
            } else {
                c00041 = store2.new C00041(continuation);
            }
        } else {
            c00041 = store2.new C00041(continuation);
        }
        Object objSubscribersForState = c00041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSubscribersForState);
            c00041.L$0 = store2;
            c00041.L$1 = actiont;
            c00041.L$2 = kClass;
            c00041.label = 1;
            objStatesMatching = store2.statesMatching(kClass, c00041);
            if (objStatesMatching == coroutine_suspended) {
                return coroutine_suspended;
            }
            kClass2 = kClass;
            action = actiont;
        } else {
            if (i2 == 1) {
                KClass<StateT> kClass3 = (KClass) c00041.L$2;
                action = (Action) c00041.L$1;
                Store store3 = (Store) c00041.L$0;
                ResultKt.throwOnFailure(objSubscribersForState);
                kClass2 = kClass3;
                store2 = store3;
                objStatesMatching = objSubscribersForState;
            } else if (i2 == 2) {
                objectRef = (Ref.ObjectRef) c00041.L$2;
                KClass<StateT> kClass4 = (KClass) c00041.L$1;
                Store store4 = (Store) c00041.L$0;
                ResultKt.throwOnFailure(objSubscribersForState);
                kClass2 = kClass4;
                store = store4;
                c00041.L$0 = store;
                c00041.L$1 = objectRef;
                c00041.L$2 = null;
                c00041.label = 3;
                objSubscribersForState = store.subscribersForState(kClass2, c00041);
                if (objSubscribersForState == coroutine_suspended) {
                    return coroutine_suspended;
                }
                state = (State) objectRef.element;
                c00041.L$0 = null;
                c00041.L$1 = null;
                c00041.label = 4;
                if (store.notify((List) objSubscribersForState, state, c00041) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i2 == 3) {
                objectRef = (Ref.ObjectRef) c00041.L$1;
                store = (Store) c00041.L$0;
                ResultKt.throwOnFailure(objSubscribersForState);
                state = (State) objectRef.element;
                c00041.L$0 = null;
                c00041.L$1 = null;
                c00041.label = 4;
                if (store.notify((List) objSubscribersForState, state, c00041) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSubscribersForState);
            }
            return Unit.INSTANCE;
        }
        Container container = (Container) CollectionsKt.firstOrNull((List) objStatesMatching);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        State state2 = container != null ? container.getState() : null;
        if (state2 == null) {
            state2 = null;
        }
        if (state2 == null) {
            return Unit.INSTANCE;
        }
        objectRef2.element = state2;
        Job jobLaunch$default = BuildersKt.launch$default(store2.getSovranScope(), store2.getUpdateQueue(), (CoroutineStart) null, new C00052(objectRef2, action, container, null), 2, (Object) null);
        c00041.L$0 = store2;
        c00041.L$1 = kClass2;
        c00041.L$2 = objectRef2;
        c00041.label = 2;
        if (jobLaunch$default.join(c00041) == coroutine_suspended) {
            return coroutine_suspended;
        }
        store = store2;
        objectRef = objectRef2;
        c00041.L$0 = store;
        c00041.L$1 = objectRef;
        c00041.L$2 = null;
        c00041.label = 3;
        objSubscribersForState = store.subscribersForState(kClass2, c00041);
        if (objSubscribersForState == coroutine_suspended) {
            return coroutine_suspended;
        }
        state = (State) objectRef.element;
        c00041.L$0 = null;
        c00041.L$1 = null;
        c00041.label = 4;
        if (store.notify((List) objSubscribersForState, state, c00041) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$dispatch$2, reason: invalid class name and case insensitive filesystem */
    static final class C00052 extends SuspendLambda implements Function2 {
        final /* synthetic */ Action $action;
        final /* synthetic */ Ref.ObjectRef $state;
        final /* synthetic */ Container $target;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00052(Ref.ObjectRef objectRef, Action action, Container container, Continuation continuation) {
            super(2, continuation);
            this.$state = objectRef;
            this.$action = action;
            this.$target = container;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return new C00052(this.$state, this.$action, this.$target, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = this.$state;
            objectRef.element = this.$action.reduce((State) objectRef.element);
            this.$target.setState((State) this.$state.element);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final <ActionT extends AsyncAction<StateT, ResultT>, StateT extends State, ResultT> Object dispatch(@NotNull ActionT actiont, @NotNull KClass<StateT> kClass, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass3 anonymousClass3;
        AsyncAction asyncAction;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object objStatesMatching = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objStatesMatching);
            anonymousClass3.L$0 = this;
            anonymousClass3.L$1 = actiont;
            anonymousClass3.L$2 = kClass;
            anonymousClass3.label = 1;
            objStatesMatching = statesMatching(kClass, anonymousClass3);
            if (objStatesMatching == coroutine_suspended) {
                asyncAction = actiont;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kClass = (KClass) anonymousClass3.L$2;
            ActionT actiont2 = (ActionT) anonymousClass3.L$1;
            this = (Store) anonymousClass3.L$0;
            ResultKt.throwOnFailure(objStatesMatching);
            asyncAction = actiont2;
        }
        asyncAction = actiont;
        Store store = this;
        KClass<StateT> kClass2 = kClass;
        Container container = (Container) CollectionsKt.firstOrNull((List) objStatesMatching);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        State state = container != null ? container.getState() : null;
        State state2 = state != null ? state : null;
        if (state2 == null) {
            return Unit.INSTANCE;
        }
        objectRef.element = state2;
        asyncAction.operation(state2, store.new AnonymousClass4(objectRef, asyncAction, container, kClass2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$dispatch$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ AsyncAction $action;
        final /* synthetic */ Ref.ObjectRef $state;
        final /* synthetic */ KClass $stateClazz;
        final /* synthetic */ Container $target;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Ref.ObjectRef objectRef, AsyncAction asyncAction, Container container, KClass kClass, Continuation continuation) {
            super(2, continuation);
            this.$state = objectRef;
            this.$action = asyncAction;
            this.$target = container;
            this.$stateClazz = kClass;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            AnonymousClass4 anonymousClass4 = Store.this.new AnonymousClass4(this.$state, this.$action, this.$target, this.$stateClazz, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: sovran.kotlin.Store$dispatch$4$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Object obj, Continuation continuation) {
                super(2, continuation);
                this.$result = obj;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                Intrinsics.checkNotNullParameter(continuation, "completion");
                return AnonymousClass4.this.new AnonymousClass1(this.$result, continuation);
            }

            public final Object invoke(Object obj, Object obj2) {
                return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                Ref.ObjectRef objectRef = anonymousClass4.$state;
                objectRef.element = anonymousClass4.$action.reduce((State) objectRef.element, this.$result);
                AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                anonymousClass5.$target.setState((State) anonymousClass5.$state.element);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006b A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            Store store;
            State state;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobLaunch$default = BuildersKt.launch$default(Store.this.getSovranScope(), Store.this.getUpdateQueue(), (CoroutineStart) null, new AnonymousClass1(this.L$0, null), 2, (Object) null);
                this.label = 1;
                if (jobLaunch$default.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    store = Store.this;
                    state = (State) this.$state.element;
                    this.label = 3;
                    if (store.notify((List) obj, state, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            Store store2 = Store.this;
            KClass kClass = this.$stateClazz;
            this.label = 2;
            obj = store2.subscribersForState(kClass, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            store = Store.this;
            state = (State) this.$state.element;
            this.label = 3;
            if (store.notify((List) obj, state, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final <StateT extends State> Object currentState(@NotNull KClass<StateT> kClass, @NotNull Continuation<? super StateT> continuation) {
        AnonymousClass1 anonymousClass1;
        State state;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objStatesMatching = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objStatesMatching);
            anonymousClass1.label = 1;
            objStatesMatching = statesMatching(kClass, anonymousClass1);
            if (objStatesMatching == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objStatesMatching);
        }
        List list = (List) objStatesMatching;
        if (list.isEmpty() || (state = ((Container) list.get(0)).getState()) == null) {
            return null;
        }
        return state;
    }

    public final void shutdown() {
        this.syncQueueDispatcher.close();
        this.updateQueueDispatcher.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object subscribersForState(KClass kClass, Continuation continuation) {
        return BuildersKt.async$default(getSovranScope(), getSyncQueue(), (CoroutineStart) null, new Store$subscribersForState$result$1(this, kClass, null), 2, (Object) null).await(continuation);
    }

    private final Object statesMatching(KClass kClass, Continuation continuation) {
        return BuildersKt.async$default(getSovranScope(), getUpdateQueue(), (CoroutineStart) null, new Store$statesMatching$result$1(this, kClass, null), 2, (Object) null).await(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notify(List list, State state, Continuation continuation) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Subscription subscription = (Subscription) it.next();
            Function2 handler = subscription.getHandler();
            if (!(handler instanceof SuspendFunction ? TypeIntrinsics.isFunctionOfArity(handler, 2) : false)) {
                handler = null;
            }
            if (handler != null && subscription.getOwner().get() != null) {
                BuildersKt.launch$default(getSovranScope(), subscription.getQueue(), (CoroutineStart) null, new C00062(handler, state, null), 2, (Object) null);
            }
        }
        Object objClean = clean(continuation);
        return objClean == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClean : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$notify$2, reason: invalid class name and case insensitive filesystem */
    static final class C00062 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $handler;
        final /* synthetic */ State $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00062(Function2 function2, State state, Continuation continuation) {
            super(2, continuation);
            this.$handler = function2;
            this.$state = state;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return new C00062(this.$handler, this.$state, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = this.$handler;
                State state = this.$state;
                this.label = 1;
                if (function2.invoke(state, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: sovran.kotlin.Store$clean$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "completion");
            return Store.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectionsKt.removeAll(Store.this.getSubscriptions$lib(), new Function1() { // from class: sovran.kotlin.Store.clean.2.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return Boolean.valueOf(invoke((Subscription) obj2));
                }

                public final boolean invoke(Subscription subscription) {
                    Intrinsics.checkNotNullParameter(subscription, "it");
                    return subscription.getOwner().get() == null;
                }
            });
            return Unit.INSTANCE;
        }
    }

    private final Object clean(Continuation continuation) {
        Object objJoin = BuildersKt.launch$default(getSovranScope(), getSyncQueue(), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null).join(continuation);
        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
    }

    @Metadata(bv = {1, 0, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lsovran/kotlin/Store$Container;", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "state", "Lsovran/kotlin/State;", "(Lsovran/kotlin/State;)V", "getState", "()Lsovran/kotlin/State;", "setState", "component1", "copy", "equals", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "other", "hashCode", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "toString", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "lib"}, k = 1, mv = {1, 4, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER})
    public static final /* data */ class Container {
        private State state;

        public static /* synthetic */ Container copy$default(Container container, State state, int i, Object obj) {
            if ((i & 1) != 0) {
                state = container.state;
            }
            return container.copy(state);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        @NotNull
        public final Container copy(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Container(state);
        }

        public boolean equals(@Nullable Object other) {
            if (this != other) {
                return (other instanceof Container) && Intrinsics.areEqual(this.state, ((Container) other).state);
            }
            return true;
        }

        public int hashCode() {
            State state = this.state;
            if (state != null) {
                return state.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Container(state=" + this.state + ")";
        }

        public Container(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
        }

        @NotNull
        public final State getState() {
            return this.state;
        }

        public final void setState(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }
    }

    @Metadata(bv = {1, 0, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001f*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u001fBJ\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\f\u001a\u00020\rø\u0001\u0000¢\u0006\u0002\u0010\u000eR2\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u001a\u001a\u00060\u001bj\u0002`\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"Lsovran/kotlin/Store$Subscription;", "StateT", "Lsovran/kotlin/State;", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "obj", "Lsovran/kotlin/Subscriber;", "handler", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "key", "Lkotlin/reflect/KClass;", "queue", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lsovran/kotlin/Subscriber;Lkotlin/jvm/functions/Function2;Lkotlin/reflect/KClass;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getHandler", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getKey", "()Lkotlin/reflect/KClass;", "owner", "Ljava/lang/ref/WeakReference;", "getOwner", "()Ljava/lang/ref/WeakReference;", "getQueue", "()Lkotlinx/coroutines/CoroutineDispatcher;", "subscriptionID", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "Lsovran/kotlin/SubscriptionID;", "getSubscriptionID", "()I", "Companion", "lib"}, k = 1, mv = {1, 4, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER})
    public static final class Subscription<StateT extends State> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private static int nextSubscriptionID = 1;
        private final Function2 handler;
        private final KClass key;
        private final WeakReference owner;
        private final CoroutineDispatcher queue;
        private final int subscriptionID;

        public Subscription(@NotNull Subscriber subscriber, @NotNull Function2<? super StateT, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull KClass<StateT> kClass, @NotNull CoroutineDispatcher coroutineDispatcher) {
            Intrinsics.checkNotNullParameter(subscriber, "obj");
            Intrinsics.checkNotNullParameter(function2, "handler");
            Intrinsics.checkNotNullParameter(kClass, "key");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "queue");
            this.handler = function2;
            this.key = kClass;
            this.queue = coroutineDispatcher;
            this.subscriptionID = INSTANCE.createNextSubscriptionID();
            this.owner = new WeakReference(subscriber);
        }

        @NotNull
        public final Function2<StateT, Continuation<? super Unit>, Object> getHandler() {
            return this.handler;
        }

        @NotNull
        public final KClass<StateT> getKey() {
            return this.key;
        }

        @NotNull
        public final CoroutineDispatcher getQueue() {
            return this.queue;
        }

        public final int getSubscriptionID() {
            return this.subscriptionID;
        }

        @NotNull
        public final WeakReference<Object> getOwner() {
            return this.owner;
        }

        @Metadata(bv = {1, 0, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u00060\u0004j\u0002`\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lsovran/kotlin/Store$Subscription$Companion;", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "()V", "nextSubscriptionID", AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA, "createNextSubscriptionID", "Lsovran/kotlin/SubscriptionID;", "lib"}, k = 1, mv = {1, 4, WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int createNextSubscriptionID() {
                int i = Subscription.nextSubscriptionID;
                Subscription.nextSubscriptionID++;
                return i;
            }
        }
    }
}
