package kotlin.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineScope;
import kotlin.coroutines.channels.ProduceKt;
import kotlin.coroutines.channels.ReceiveChannel;
import kotlin.coroutines.flow.internal.NullSurrogateKt;
import kotlin.coroutines.internal.Symbol;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.selects.OnTimeoutKt;
import kotlin.coroutines.selects.SelectImplementation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, d2 = {"<anonymous>", HttpUrl.FRAGMENT_ENCODE_SET, "T", "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {215, 415}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n14#2:408\n14#2:410\n1#3:409\n54#4,5:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n212#1:408\n215#1:410\n222#1:411,5\n*E\n"})
final class FlowKt__DelayKt$debounceInternal$1<T> extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow<T> $this_debounceInternal;
    final /* synthetic */ Function1<T, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__DelayKt$debounceInternal$1(Function1<? super T, Long> function1, Flow<? extends T> flow, Continuation<? super FlowKt__DelayKt$debounceInternal$1> continuation) {
        super(3, continuation);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = flow;
    }

    public final Object invoke(CoroutineScope coroutineScope, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, continuation);
        flowKt__DelayKt$debounceInternal$1.L$0 = coroutineScope;
        flowKt__DelayKt$debounceInternal$1.L$1 = flowCollector;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
  0x00a4: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r6v2 kotlinx.coroutines.channels.ReceiveChannel) = 
  (r6v4 kotlinx.coroutines.channels.ReceiveChannel)
  (r6v5 kotlinx.coroutines.channels.ReceiveChannel)
  (r6v5 kotlinx.coroutines.channels.ReceiveChannel)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r7v2 ??) = (r7v11 ??), (r7v12 ??), (r7v13 ??) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        if (r15 == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
    
        if (r7.doSelect(r14) == r0) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        ?? r7;
        ReceiveChannel receiveChannel;
        ?? r8;
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        Ref.ObjectRef objectRef2;
        ReceiveChannel receiveChannel2;
        ?? r6;
        SelectImplementation selectImplementation;
        ?? r9;
        Object obj2;
        Symbol symbol;
        long jLongValue;
        Object obj3;
        ?? r10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            FlowCollector flowCollector = (FlowCollector) this.L$1;
            ReceiveChannel receiveChannelProduce$default = ProduceKt.produce$default(coroutineScope, null, 0, new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, null), 3, null);
            objectRef = new Ref.ObjectRef();
            r7 = flowCollector;
            receiveChannel = receiveChannelProduce$default;
            if (objectRef.element != NullSurrogateKt.DONE) {
                longRef = new Ref.LongRef();
                obj2 = objectRef.element;
                if (obj2 != null) {
                    r8 = r7;
                    r8 = r7;
                    longRef2 = longRef;
                    objectRef2 = objectRef;
                    receiveChannel2 = receiveChannel;
                    r6 = r8;
                    selectImplementation = new SelectImplementation(getContext());
                    if (objectRef2.element != null) {
                        OnTimeoutKt.onTimeout(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r6, objectRef2, null));
                    }
                    selectImplementation.invoke(receiveChannel2.getOnReceiveCatching(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, r6, null));
                    this.L$0 = r6;
                    this.L$1 = receiveChannel2;
                    this.L$2 = objectRef2;
                    this.L$3 = null;
                    this.label = 2;
                    r10 = r6;
                } else {
                    Function1<T, Long> function1 = this.$timeoutMillisSelector;
                    symbol = NullSurrogateKt.NULL;
                    if (obj2 == symbol) {
                        r8 = r7;
                        obj2 = null;
                    }
                    r8 = r7;
                    jLongValue = ((Number) function1.invoke(obj2)).longValue();
                    longRef.element = jLongValue;
                    if (jLongValue < 0) {
                        throw new IllegalArgumentException("Debounce timeout should not be negative");
                    }
                    if (jLongValue != 0) {
                        r8 = r7;
                        r8 = r7;
                        longRef2 = longRef;
                        objectRef2 = objectRef;
                        receiveChannel2 = receiveChannel;
                        r6 = r8;
                        selectImplementation = new SelectImplementation(getContext());
                        if (objectRef2.element != null) {
                            OnTimeoutKt.onTimeout(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r6, objectRef2, null));
                        }
                        selectImplementation.invoke(receiveChannel2.getOnReceiveCatching(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, r6, null));
                        this.L$0 = r6;
                        this.L$1 = receiveChannel2;
                        this.L$2 = objectRef2;
                        this.L$3 = null;
                        this.label = 2;
                        r10 = r6;
                    } else {
                        obj3 = objectRef.element;
                        if (obj3 == symbol) {
                            r8 = r7;
                            obj3 = null;
                        }
                        r8 = r7;
                        this.L$0 = r7;
                        this.L$1 = receiveChannel;
                        this.L$2 = objectRef;
                        this.L$3 = longRef;
                        this.label = 1;
                        Object objEmit = r7.emit(obj3, this);
                        r9 = r7;
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            longRef = (Ref.LongRef) this.L$3;
            objectRef = (Ref.ObjectRef) this.L$2;
            receiveChannel = (ReceiveChannel) this.L$1;
            FlowCollector flowCollector2 = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
            r9 = flowCollector2;
            objectRef.element = null;
            r8 = r9;
            r8 = r7;
            r8 = r7;
            longRef2 = longRef;
            objectRef2 = objectRef;
            receiveChannel2 = receiveChannel;
            r6 = r8;
            selectImplementation = new SelectImplementation(getContext());
            if (objectRef2.element != null) {
                OnTimeoutKt.onTimeout(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r6, objectRef2, null));
            }
            selectImplementation.invoke(receiveChannel2.getOnReceiveCatching(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, r6, null));
            this.L$0 = r6;
            this.L$1 = receiveChannel2;
            this.L$2 = objectRef2;
            this.L$3 = null;
            this.label = 2;
            r10 = r6;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) this.L$2;
            receiveChannel2 = (ReceiveChannel) this.L$1;
            FlowCollector flowCollector3 = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
            r10 = flowCollector3;
        }
        r7 = r10;
        receiveChannel = receiveChannel2;
        objectRef = objectRef2;
        if (objectRef.element != NullSurrogateKt.DONE) {
            longRef = new Ref.LongRef();
            obj2 = objectRef.element;
            if (obj2 != null) {
                r8 = r7;
                r8 = r7;
                longRef2 = longRef;
                objectRef2 = objectRef;
                receiveChannel2 = receiveChannel;
                r6 = r8;
                selectImplementation = new SelectImplementation(getContext());
                if (objectRef2.element != null) {
                    OnTimeoutKt.onTimeout(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r6, objectRef2, null));
                }
                selectImplementation.invoke(receiveChannel2.getOnReceiveCatching(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, r6, null));
                this.L$0 = r6;
                this.L$1 = receiveChannel2;
                this.L$2 = objectRef2;
                this.L$3 = null;
                this.label = 2;
                r10 = r6;
            } else {
                Function1<T, Long> function2 = this.$timeoutMillisSelector;
                symbol = NullSurrogateKt.NULL;
                if (obj2 == symbol) {
                    r8 = r7;
                    obj2 = null;
                }
                r8 = r7;
                jLongValue = ((Number) function2.invoke(obj2)).longValue();
                longRef.element = jLongValue;
                if (jLongValue < 0) {
                    throw new IllegalArgumentException("Debounce timeout should not be negative");
                }
                if (jLongValue != 0) {
                    r8 = r7;
                    r8 = r7;
                    longRef2 = longRef;
                    objectRef2 = objectRef;
                    receiveChannel2 = receiveChannel;
                    r6 = r8;
                    selectImplementation = new SelectImplementation(getContext());
                    if (objectRef2.element != null) {
                        OnTimeoutKt.onTimeout(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(r6, objectRef2, null));
                    }
                    selectImplementation.invoke(receiveChannel2.getOnReceiveCatching(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, r6, null));
                    this.L$0 = r6;
                    this.L$1 = receiveChannel2;
                    this.L$2 = objectRef2;
                    this.L$3 = null;
                    this.label = 2;
                    r10 = r6;
                } else {
                    obj3 = objectRef.element;
                    if (obj3 == symbol) {
                        r8 = r7;
                        obj3 = null;
                    }
                    r8 = r7;
                    this.L$0 = r7;
                    this.L$1 = receiveChannel;
                    this.L$2 = objectRef;
                    this.L$3 = longRef;
                    this.label = 1;
                    Object objEmit2 = r7.emit(obj3, this);
                    r9 = r7;
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
