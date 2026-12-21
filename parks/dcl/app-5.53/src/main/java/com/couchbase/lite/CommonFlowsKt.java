package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CommonFlows.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001*\u00020\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001*\u00020\u000f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0001*\u00020\u00122\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0001*\u00020\u000f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0015"}, d2 = {"collectionChangeFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/couchbase/lite/CollectionChange;", "Lcom/couchbase/lite/Collection;", "executor", "Ljava/util/concurrent/Executor;", "databaseChangeFlow", "Lcom/couchbase/lite/DatabaseChange;", "Lcom/couchbase/lite/Database;", "documentChangeFlow", "Lcom/couchbase/lite/DocumentChange;", "documentId", "", "documentReplicationFlow", "Lcom/couchbase/lite/DocumentReplication;", "Lcom/couchbase/lite/Replicator;", "queryChangeFlow", "Lcom/couchbase/lite/QueryChange;", "Lcom/couchbase/lite/Query;", "replicatorChangesFlow", "Lcom/couchbase/lite/ReplicatorChange;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CommonFlowsKt {

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$collectionChangeFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/CollectionChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$collectionChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super CollectionChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Collection $this_collectionChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Collection collection, Executor executor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_collectionChangeFlow = collection;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_collectionChangeFlow, this.$executor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(ProducerScope<? super CollectionChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Collection collection = this.$this_collectionChangeFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = collection.addChangeListener(executorAsExecutor, new CollectionChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$collectionChangeFlow$1$$ExternalSyntheticLambda0
                    @Override // com.couchbase.lite.ChangeListener
                    public final void changed(CollectionChange collectionChange) {
                        producerScope.trySend-JP2dKIU(collectionChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.collectionChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m427invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m427invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<CollectionChange> collectionChangeFlow(Collection collection, Executor executor) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return FlowKt.callbackFlow(new AnonymousClass1(collection, executor, null));
    }

    public static /* synthetic */ Flow collectionChangeFlow$default(Collection collection, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return collectionChangeFlow(collection, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/DocumentChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class C02581 extends SuspendLambda implements Function2<ProducerScope<? super DocumentChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $documentId;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Collection $this_documentChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02581(Collection collection, String str, Executor executor, Continuation<? super C02581> continuation) {
            super(2, continuation);
            this.$this_documentChangeFlow = collection;
            this.$documentId = str;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02581 c02581 = new C02581(this.$this_documentChangeFlow, this.$documentId, this.$executor, continuation);
            c02581.L$0 = obj;
            return c02581;
        }

        public final Object invoke(ProducerScope<? super DocumentChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Collection collection = this.$this_documentChangeFlow;
                String str = this.$documentId;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddDocumentChangeListener = collection.addDocumentChangeListener(str, executorAsExecutor, new DocumentChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$1$$ExternalSyntheticLambda0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.DocumentChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(DocumentChange documentChange) {
                        producerScope.trySend-JP2dKIU(documentChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddDocumentChangeListener, "addDocumentChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.documentChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m429invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m429invoke() {
                        listenerTokenAddDocumentChangeListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<DocumentChange> documentChangeFlow(Collection collection, String str, Executor executor) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(str, "documentId");
        return FlowKt.callbackFlow(new C02581(collection, str, executor, null));
    }

    public static /* synthetic */ Flow documentChangeFlow$default(Collection collection, String str, Executor executor, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = null;
        }
        return documentChangeFlow(collection, str, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$replicatorChangesFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/ReplicatorChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$replicatorChangesFlow$1", f = "CommonFlows.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class C02611 extends SuspendLambda implements Function2<ProducerScope<? super ReplicatorChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Replicator $this_replicatorChangesFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02611(Replicator replicator, Executor executor, Continuation<? super C02611> continuation) {
            super(2, continuation);
            this.$this_replicatorChangesFlow = replicator;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02611 c02611 = new C02611(this.$this_replicatorChangesFlow, this.$executor, continuation);
            c02611.L$0 = obj;
            return c02611;
        }

        public final Object invoke(ProducerScope<? super ReplicatorChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Replicator replicator = this.$this_replicatorChangesFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = replicator.addChangeListener(executorAsExecutor, new ReplicatorChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$replicatorChangesFlow$1$$ExternalSyntheticLambda0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.ReplicatorChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(ReplicatorChange replicatorChange) {
                        producerScope.trySend-JP2dKIU(replicatorChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.replicatorChangesFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m434invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m434invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<ReplicatorChange> replicatorChangesFlow(Replicator replicator, Executor executor) {
        Intrinsics.checkNotNullParameter(replicator, "<this>");
        return FlowKt.callbackFlow(new C02611(replicator, executor, null));
    }

    public static /* synthetic */ Flow replicatorChangesFlow$default(Replicator replicator, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return replicatorChangesFlow(replicator, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentReplicationFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/DocumentReplication;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentReplicationFlow$1", f = "CommonFlows.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class C02591 extends SuspendLambda implements Function2<ProducerScope<? super DocumentReplication>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Replicator $this_documentReplicationFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02591(Replicator replicator, Executor executor, Continuation<? super C02591> continuation) {
            super(2, continuation);
            this.$this_documentReplicationFlow = replicator;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02591 c02591 = new C02591(this.$this_documentReplicationFlow, this.$executor, continuation);
            c02591.L$0 = obj;
            return c02591;
        }

        public final Object invoke(ProducerScope<? super DocumentReplication> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Replicator replicator = this.$this_documentReplicationFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddDocumentReplicationListener = replicator.addDocumentReplicationListener(executorAsExecutor, new DocumentReplicationListener() { // from class: com.couchbase.lite.CommonFlowsKt$documentReplicationFlow$1$$ExternalSyntheticLambda0
                    @Override // com.couchbase.lite.DocumentReplicationListener
                    public final void replication(DocumentReplication documentReplication) {
                        producerScope.trySend-JP2dKIU(documentReplication);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddDocumentReplicationListener, "addDocumentReplicationListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.documentReplicationFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m432invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m432invoke() {
                        listenerTokenAddDocumentReplicationListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<DocumentReplication> documentReplicationFlow(Replicator replicator, Executor executor) {
        Intrinsics.checkNotNullParameter(replicator, "<this>");
        return FlowKt.callbackFlow(new C02591(replicator, executor, null));
    }

    public static /* synthetic */ Flow documentReplicationFlow$default(Replicator replicator, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return documentReplicationFlow(replicator, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$queryChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/QueryChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$queryChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C02601 extends SuspendLambda implements Function2<ProducerScope<? super QueryChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Query $this_queryChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02601(Query query, Executor executor, Continuation<? super C02601> continuation) {
            super(2, continuation);
            this.$this_queryChangeFlow = query;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02601 c02601 = new C02601(this.$this_queryChangeFlow, this.$executor, continuation);
            c02601.L$0 = obj;
            return c02601;
        }

        public final Object invoke(ProducerScope<? super QueryChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Query query = this.$this_queryChangeFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = query.addChangeListener(executorAsExecutor, new QueryChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$queryChangeFlow$1$$ExternalSyntheticLambda0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.QueryChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(QueryChange queryChange) {
                        producerScope.trySend-JP2dKIU(queryChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.queryChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m433invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m433invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<QueryChange> queryChangeFlow(Query query, Executor executor) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        return FlowKt.callbackFlow(new C02601(query, executor, null));
    }

    public static /* synthetic */ Flow queryChangeFlow$default(Query query, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return queryChangeFlow(query, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$databaseChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/DatabaseChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$databaseChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class C02571 extends SuspendLambda implements Function2<ProducerScope<? super DatabaseChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Database $this_databaseChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02571(Database database, Executor executor, Continuation<? super C02571> continuation) {
            super(2, continuation);
            this.$this_databaseChangeFlow = database;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02571 c02571 = new C02571(this.$this_databaseChangeFlow, this.$executor, continuation);
            c02571.L$0 = obj;
            return c02571;
        }

        public final Object invoke(ProducerScope<? super DatabaseChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Database database = this.$this_databaseChangeFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = database.addChangeListener(executorAsExecutor, new DatabaseChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$databaseChangeFlow$1$$ExternalSyntheticLambda0
                    @Override // com.couchbase.lite.ChangeListener
                    public final void changed(DatabaseChange databaseChange) {
                        producerScope.trySend-JP2dKIU(databaseChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                final Database database2 = this.$this_databaseChangeFlow;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.databaseChangeFlow.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m428invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m428invoke() {
                        database2.removeChangeListener(listenerTokenAddChangeListener);
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    @Deprecated(message = "Use Database.getCollection(String, String?).collectionChangeFlow(executor)", replaceWith = @ReplaceWith(expression = "Database.getCollection(String, String?).collectionChangeFlow(executor)", imports = {}))
    public static final Flow<DatabaseChange> databaseChangeFlow(Database database, Executor executor) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        return FlowKt.callbackFlow(new C02571(database, executor, null));
    }

    public static /* synthetic */ Flow databaseChangeFlow$default(Database database, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return databaseChangeFlow(database, executor);
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: CommonFlows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/DocumentChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentChangeFlow$2", f = "CommonFlows.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ProducerScope<? super DocumentChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $documentId;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Database $this_documentChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Database database, String str, Executor executor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_documentChangeFlow = database;
            this.$documentId = str;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_documentChangeFlow, this.$documentId, this.$executor, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(ProducerScope<? super DocumentChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Database database = this.$this_documentChangeFlow;
                String str = this.$documentId;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddDocumentChangeListener = database.addDocumentChangeListener(str, executorAsExecutor, new DocumentChangeListener() { // from class: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$2$$ExternalSyntheticLambda0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.DocumentChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(DocumentChange documentChange) {
                        producerScope.trySend-JP2dKIU(documentChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddDocumentChangeListener, "addDocumentChangeListener(...)");
                final Database database2 = this.$this_documentChangeFlow;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.documentChangeFlow.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m430invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m430invoke() {
                        database2.removeChangeListener(listenerTokenAddDocumentChangeListener);
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    @Deprecated(message = "Use Database.getCollection(String, String?).documentChangeFlow(documentId, executor)", replaceWith = @ReplaceWith(expression = "Database.getCollection(String, String?).documentChangeFlow(documentId, executor)", imports = {}))
    public static final Flow<DocumentChange> documentChangeFlow(Database database, String str, Executor executor) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        Intrinsics.checkNotNullParameter(str, "documentId");
        return FlowKt.callbackFlow(new AnonymousClass2(database, str, executor, null));
    }

    public static /* synthetic */ Flow documentChangeFlow$default(Database database, String str, Executor executor, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = null;
        }
        return documentChangeFlow(database, str, executor);
    }
}
