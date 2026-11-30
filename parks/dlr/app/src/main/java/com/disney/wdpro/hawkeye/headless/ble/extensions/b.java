package com.disney.wdpro.hawkeye.headless.ble.extensions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import zm0.i;
import zm0.j;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/extensions/b;", "T", "K", StringUtils.EMPTY, "Lzm0/i;", "sourceFlow", StringUtils.EMPTY, "periodMs", "Lkotlin/Function1;", "distinct", "<init>", "(Lzm0/i;JLkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "chunkLock", "Ljava/util/concurrent/locks/ReentrantLock;", StringUtils.EMPTY, "chunk", "Ljava/util/List;", StringUtils.EMPTY, "resultFlow", "Lzm0/i;", "d", "()Lzm0/i;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b<T, K> {

    @NotNull
    private List<T> chunk;

    @NotNull
    private final ReentrantLock chunkLock;

    @NotNull
    private final i<List<T>> resultFlow;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lzm0/j;", StringUtils.EMPTY, StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.extensions.TimedChunkFlow$resultFlow$1", f = "FlowExtensions.kt", i = {0}, l = {17}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<j<? super List<? extends T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, K> $distinct;
        final /* synthetic */ i<T> $sourceFlow;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ b<T, K> this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.extensions.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFlowExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExtensions.kt\ncom/disney/wdpro/hawkeye/headless/ble/extensions/TimedChunkFlow$resultFlow$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1669#2,8:33\n*S KotlinDebug\n*F\n+ 1 FlowExtensions.kt\ncom/disney/wdpro/hawkeye/headless/ble/extensions/TimedChunkFlow$resultFlow$1$1\n*L\n21#1:33,8\n*E\n"})
        static final class C0057a<T> implements j {
            final /* synthetic */ j<List<? extends T>> $$this$flow;
            final /* synthetic */ Function1<T, K> $distinct;
            final /* synthetic */ b<T, K> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            C0057a(b<T, K> bVar, j<? super List<? extends T>> jVar, Function1<? super T, ? extends K> function1) {
                this.this$0 = bVar;
                this.$$this$flow = jVar;
                this.$distinct = function1;
            }

            public final Object emit(T t, Continuation<? super Unit> continuation) {
                ReentrantLock reentrantLock = ((b) this.this$0).chunkLock;
                b<T, K> bVar = this.this$0;
                Function1<T, K> function1 = this.$distinct;
                reentrantLock.lock();
                try {
                    ((b) bVar).chunk.add(t);
                    List list = ((b) bVar).chunk;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : list) {
                        if (hashSet.add(function1.invoke(t2))) {
                            arrayList.add(t2);
                        }
                    }
                    reentrantLock.unlock();
                    Object objEmit = this.$$this$flow.emit(arrayList, continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(i<? extends T> iVar, b<T, K> bVar, Function1<? super T, ? extends K> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$sourceFlow = iVar;
            this.this$0 = bVar;
            this.$distinct = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$sourceFlow, this.this$0, this.$distinct, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            j jVar = (j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<T> iVar = this.$sourceFlow;
                C0057a c0057a = new C0057a(this.this$0, jVar, this.$distinct);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (iVar.collect(c0057a, this) == coroutine_suspended) {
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

        public final Object invoke(j<? super List<? extends T>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.extensions.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY, "T", "it", StringUtils.EMPTY}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.extensions.TimedChunkFlow$resultFlow$2", f = "FlowExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0058b extends SuspendLambda implements Function2<List<? extends T>, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ b<T, K> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0058b(b<T, K> bVar, Continuation<? super C0058b> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0058b(this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReentrantLock reentrantLock = ((b) this.this$0).chunkLock;
            b<T, K> bVar = this.this$0;
            reentrantLock.lock();
            try {
                ((b) bVar).chunk = new ArrayList();
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final Object invoke(List<? extends T> list, Continuation<? super Unit> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull i<? extends T> iVar, long j, @NotNull Function1<? super T, ? extends K> function1) {
        Intrinsics.checkNotNullParameter(iVar, "sourceFlow");
        Intrinsics.checkNotNullParameter(function1, "distinct");
        this.chunkLock = new ReentrantLock();
        this.chunk = new ArrayList();
        this.resultFlow = k.U(k.a0(k.K(new a(iVar, this, function1, null)), j), new C0058b(this, null));
    }

    @NotNull
    public final i<List<T>> d() {
        return this.resultFlow;
    }
}
