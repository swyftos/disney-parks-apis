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
import kotlinx.coroutines.v1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0003*\u00020\f2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003*\u00020\f2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u000f\u001a#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003*\u00020\u00122\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0003*\u00020\u00162\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\n\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/couchbase/lite/Collection;", "Ljava/util/concurrent/Executor;", "executor", "Lln0/i;", "Lcom/couchbase/lite/CollectionChange;", "collectionChangeFlow", "(Lcom/couchbase/lite/Collection;Ljava/util/concurrent/Executor;)Lln0/i;", C4Constants.LogDomain.DEFAULT, "documentId", "Lcom/couchbase/lite/DocumentChange;", "documentChangeFlow", "(Lcom/couchbase/lite/Collection;Ljava/lang/String;Ljava/util/concurrent/Executor;)Lln0/i;", "Lcom/couchbase/lite/Replicator;", "Lcom/couchbase/lite/ReplicatorChange;", "replicatorChangesFlow", "(Lcom/couchbase/lite/Replicator;Ljava/util/concurrent/Executor;)Lln0/i;", "Lcom/couchbase/lite/DocumentReplication;", "documentReplicationFlow", "Lcom/couchbase/lite/Query;", "Lcom/couchbase/lite/QueryChange;", "queryChangeFlow", "(Lcom/couchbase/lite/Query;Ljava/util/concurrent/Executor;)Lln0/i;", "Lcom/couchbase/lite/Database;", "Lcom/couchbase/lite/DatabaseChange;", "databaseChangeFlow", "(Lcom/couchbase/lite/Database;Ljava/util/concurrent/Executor;)Lln0/i;", "(Lcom/couchbase/lite/Database;Ljava/lang/String;Ljava/util/concurrent/Executor;)Lln0/i;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CommonFlowsKt {

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$collectionChangeFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/CollectionChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$collectionChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kn0.v<? super CollectionChange>, Continuation<? super Unit>, Object> {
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

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Collection collection = this.$this_collectionChangeFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = collection.addChangeListener(executorA, new CollectionChangeListener() { // from class: com.couchbase.lite.r0
                    @Override // com.couchbase.lite.ChangeListener
                    public final void changed(CollectionChange collectionChange) {
                        vVar.d(collectionChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.collectionChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m0invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m0invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super CollectionChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$databaseChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/DatabaseChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$databaseChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class C01661 extends SuspendLambda implements Function2<kn0.v<? super DatabaseChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Database $this_databaseChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01661(Database database, Executor executor, Continuation<? super C01661> continuation) {
            super(2, continuation);
            this.$this_databaseChangeFlow = database;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01661 c01661 = new C01661(this.$this_databaseChangeFlow, this.$executor, continuation);
            c01661.L$0 = obj;
            return c01661;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Database database = this.$this_databaseChangeFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = database.addChangeListener(executorA, new DatabaseChangeListener() { // from class: com.couchbase.lite.s0
                    @Override // com.couchbase.lite.ChangeListener
                    public final void changed(DatabaseChange databaseChange) {
                        vVar.d(databaseChange);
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
                        m1invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1invoke() {
                        database2.removeChangeListener(listenerTokenAddChangeListener);
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super DatabaseChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/DocumentChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class C01671 extends SuspendLambda implements Function2<kn0.v<? super DocumentChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $documentId;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Collection $this_documentChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01671(Collection collection, String str, Executor executor, Continuation<? super C01671> continuation) {
            super(2, continuation);
            this.$this_documentChangeFlow = collection;
            this.$documentId = str;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01671 c01671 = new C01671(this.$this_documentChangeFlow, this.$documentId, this.$executor, continuation);
            c01671.L$0 = obj;
            return c01671;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Collection collection = this.$this_documentChangeFlow;
                String str = this.$documentId;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddDocumentChangeListener = collection.addDocumentChangeListener(str, executorA, new DocumentChangeListener() { // from class: com.couchbase.lite.t0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.DocumentChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(DocumentChange documentChange) {
                        vVar.d(documentChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddDocumentChangeListener, "addDocumentChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.documentChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2invoke() {
                        listenerTokenAddDocumentChangeListener.remove();
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super DocumentChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentChangeFlow$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/DocumentChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentChangeFlow$2", f = "CommonFlows.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kn0.v<? super DocumentChange>, Continuation<? super Unit>, Object> {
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

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Database database = this.$this_documentChangeFlow;
                String str = this.$documentId;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddDocumentChangeListener = database.addDocumentChangeListener(str, executorA, new DocumentChangeListener() { // from class: com.couchbase.lite.u0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.DocumentChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(DocumentChange documentChange) {
                        vVar.d(documentChange);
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
                        m3invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m3invoke() {
                        database2.removeChangeListener(listenerTokenAddDocumentChangeListener);
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super DocumentChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$documentReplicationFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/DocumentReplication;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$documentReplicationFlow$1", f = "CommonFlows.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class C01681 extends SuspendLambda implements Function2<kn0.v<? super DocumentReplication>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Replicator $this_documentReplicationFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01681(Replicator replicator, Executor executor, Continuation<? super C01681> continuation) {
            super(2, continuation);
            this.$this_documentReplicationFlow = replicator;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01681 c01681 = new C01681(this.$this_documentReplicationFlow, this.$executor, continuation);
            c01681.L$0 = obj;
            return c01681;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Replicator replicator = this.$this_documentReplicationFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddDocumentReplicationListener = replicator.addDocumentReplicationListener(executorA, new DocumentReplicationListener() { // from class: com.couchbase.lite.v0
                    @Override // com.couchbase.lite.DocumentReplicationListener
                    public final void replication(DocumentReplication documentReplication) {
                        vVar.d(documentReplication);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddDocumentReplicationListener, "addDocumentReplicationListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.documentReplicationFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m4invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m4invoke() {
                        listenerTokenAddDocumentReplicationListener.remove();
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super DocumentReplication> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$queryChangeFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/QueryChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$queryChangeFlow$1", f = "CommonFlows.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C01691 extends SuspendLambda implements Function2<kn0.v<? super QueryChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Query $this_queryChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01691(Query query, Executor executor, Continuation<? super C01691> continuation) {
            super(2, continuation);
            this.$this_queryChangeFlow = query;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01691 c01691 = new C01691(this.$this_queryChangeFlow, this.$executor, continuation);
            c01691.L$0 = obj;
            return c01691;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Query query = this.$this_queryChangeFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = query.addChangeListener(executorA, new QueryChangeListener() { // from class: com.couchbase.lite.w0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.QueryChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(QueryChange queryChange) {
                        vVar.d(queryChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.queryChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m5invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m5invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super QueryChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.CommonFlowsKt$replicatorChangesFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Lcom/couchbase/lite/ReplicatorChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.CommonFlowsKt$replicatorChangesFlow$1", f = "CommonFlows.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class C01701 extends SuspendLambda implements Function2<kn0.v<? super ReplicatorChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ Replicator $this_replicatorChangesFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01701(Replicator replicator, Executor executor, Continuation<? super C01701> continuation) {
            super(2, continuation);
            this.$this_replicatorChangesFlow = replicator;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01701 c01701 = new C01701(this.$this_replicatorChangesFlow, this.$executor, continuation);
            c01701.L$0 = obj;
            return c01701;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.L$0;
                Replicator replicator = this.$this_replicatorChangesFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = replicator.addChangeListener(executorA, new ReplicatorChangeListener() { // from class: com.couchbase.lite.x0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.ReplicatorChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(ReplicatorChange replicatorChange) {
                        vVar.d(replicatorChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.CommonFlowsKt.replicatorChangesFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m6invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m6invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super ReplicatorChange> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final ln0.i<CollectionChange> collectionChangeFlow(Collection collection, Executor executor) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return ln0.k.f(new AnonymousClass1(collection, executor, null));
    }

    public static /* synthetic */ ln0.i collectionChangeFlow$default(Collection collection, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return collectionChangeFlow(collection, executor);
    }

    @Deprecated(message = "Use Database.getCollection(String, String?).collectionChangeFlow(executor)", replaceWith = @ReplaceWith(expression = "Database.getCollection(String, String?).collectionChangeFlow(executor)", imports = {}))
    public static final ln0.i<DatabaseChange> databaseChangeFlow(Database database, Executor executor) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        return ln0.k.f(new C01661(database, executor, null));
    }

    public static /* synthetic */ ln0.i databaseChangeFlow$default(Database database, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return databaseChangeFlow(database, executor);
    }

    public static final ln0.i<DocumentChange> documentChangeFlow(Collection collection, String str, Executor executor) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(str, "documentId");
        return ln0.k.f(new C01671(collection, str, executor, null));
    }

    public static /* synthetic */ ln0.i documentChangeFlow$default(Collection collection, String str, Executor executor, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = null;
        }
        return documentChangeFlow(collection, str, executor);
    }

    public static final ln0.i<DocumentReplication> documentReplicationFlow(Replicator replicator, Executor executor) {
        Intrinsics.checkNotNullParameter(replicator, "<this>");
        return ln0.k.f(new C01681(replicator, executor, null));
    }

    public static /* synthetic */ ln0.i documentReplicationFlow$default(Replicator replicator, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return documentReplicationFlow(replicator, executor);
    }

    public static final ln0.i<QueryChange> queryChangeFlow(Query query, Executor executor) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        return ln0.k.f(new C01691(query, executor, null));
    }

    public static /* synthetic */ ln0.i queryChangeFlow$default(Query query, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return queryChangeFlow(query, executor);
    }

    public static final ln0.i<ReplicatorChange> replicatorChangesFlow(Replicator replicator, Executor executor) {
        Intrinsics.checkNotNullParameter(replicator, "<this>");
        return ln0.k.f(new C01701(replicator, executor, null));
    }

    public static /* synthetic */ ln0.i replicatorChangesFlow$default(Replicator replicator, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return replicatorChangesFlow(replicator, executor);
    }

    @Deprecated(message = "Use Database.getCollection(String, String?).documentChangeFlow(documentId, executor)", replaceWith = @ReplaceWith(expression = "Database.getCollection(String, String?).documentChangeFlow(documentId, executor)", imports = {}))
    public static final ln0.i<DocumentChange> documentChangeFlow(Database database, String str, Executor executor) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        Intrinsics.checkNotNullParameter(str, "documentId");
        return ln0.k.f(new AnonymousClass2(database, str, executor, null));
    }

    public static /* synthetic */ ln0.i documentChangeFlow$default(Database database, String str, Executor executor, int i, Object obj) {
        if ((i & 2) != 0) {
            executor = null;
        }
        return documentChangeFlow(database, str, executor);
    }
}
