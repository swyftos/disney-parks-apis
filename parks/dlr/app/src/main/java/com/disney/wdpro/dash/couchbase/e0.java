package com.disney.wdpro.dash.couchbase;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/e0;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "channelName", "docId", "documentType", "Lzm0/i;", "", "b", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lzm0/i;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lzm0/i;", "c", "TAG", "Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReactiveDocumentDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveDocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/ReactiveDocumentDatabase\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,174:1\n49#2:175\n51#2:179\n46#3:176\n51#3:178\n105#4:177\n189#5:180\n189#5:181\n*S KotlinDebug\n*F\n+ 1 ReactiveDocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/ReactiveDocumentDatabase\n*L\n67#1:175\n67#1:179\n67#1:176\n67#1:178\n67#1:177\n124#1:180\n166#1:181\n*E\n"})
public final class e0 {

    @NotNull
    public static final e0 INSTANCE = new e0();

    @NotNull
    private static final String TAG = "ReactiveDocumentDB";

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements zm0.i<Map<String, ? extends Object>> {
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.e0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ReactiveDocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/ReactiveDocumentDatabase\n*L\n1#1,49:1\n50#2:50\n71#3,5:51\n*E\n"})
        public static final class C0028a<T> implements zm0.j {
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.e0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observeDocumentFlow$$inlined$map$1$2", f = "ReactiveDocumentDatabase.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0029a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0029a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0028a.this.emit(null, this);
                }
            }

            public C0028a(zm0.j jVar) {
                this.$this_unsafeFlow = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // zm0.j
            public final Object emit(Object obj, Continuation continuation) {
                Continuation<? super Unit> c0029a;
                if (continuation instanceof C0029a) {
                    c0029a = (C0029a) continuation;
                    int i = c0029a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0029a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0029a = new C0029a(continuation);
                    }
                } else {
                    c0029a = new C0029a(continuation);
                }
                Object obj2 = c0029a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0029a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.$this_unsafeFlow;
                    Map map = (Map) obj;
                    if (map != null) {
                        Object obj3 = map.get(com.disney.wdpro.dash.couchbase.c.SOFT_DELETED);
                        if (Intrinsics.areEqual(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boxing.boxBoolean(true))) {
                            map = null;
                        }
                    }
                    c0029a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0029a.L$1 = SpillingKt.nullOutSpilledVariable(c0029a);
                    c0029a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0029a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0029a.I$0 = 0;
                    c0029a.label = 1;
                    if (jVar.emit(map, c0029a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public a(zm0.i iVar) {
            this.$this_unsafeTransform$inlined = iVar;
        }

        @Override // zm0.i
        public Object collect(zm0.j<? super Map<String, ? extends Object>> jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new C0028a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "", "", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observeDocumentFlow$1", f = "ReactiveDocumentDatabase.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<zm0.j<? super Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (jVar.emit(null, this) == coroutine_suspended) {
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

        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lzm0/j;", "", "", "", "", "e", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observeDocumentFlow$3", f = "ReactiveDocumentDatabase.kt", i = {0, 0}, l = {88}, m = "invokeSuspend", n = {"$this$catch", "e"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends SuspendLambda implements Function3<zm0.j<? super Map<String, ? extends Object>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channelName;
        final /* synthetic */ String $docId;
        final /* synthetic */ String $documentType;
        final /* synthetic */ String $fullDocId;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, String str3, String str4, Continuation<? super c> continuation) {
            super(3, continuation);
            this.$documentType = str;
            this.$channelName = str2;
            this.$docId = str3;
            this.$fullDocId = str4;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            c cVar = new c(this.$documentType, this.$channelName, this.$docId, this.$fullDocId, continuation);
            cVar.L$0 = jVar;
            cVar.L$1 = th;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (jVar.emit(null, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lzm0/j;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observePrivateDocument$$inlined$flatMapLatest$1", f = "ReactiveDocumentDatabase.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 ReactiveDocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/ReactiveDocumentDatabase\n*L\n1#1,189:1\n167#2,4:190\n*E\n"})
    public static final class d extends SuspendLambda implements Function3<zm0.j<? super Map<String, ? extends Object>>, w, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channelName$inlined;
        final /* synthetic */ String $docId$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Continuation continuation, String str, String str2) {
            super(3, continuation);
            this.$channelName$inlined = str;
            this.$docId$inlined = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, w wVar, Continuation<? super Unit> continuation) {
            d dVar = new d(continuation, this.$channelName$inlined, this.$docId$inlined);
            dVar.L$0 = jVar;
            dVar.L$1 = wVar;
            return dVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.j jVar = (zm0.j) this.L$0;
                Object obj2 = this.L$1;
                w wVar = (w) obj2;
                zm0.i iVarK = wVar == null ? zm0.k.K(new e(null)) : e0.INSTANCE.b(wVar, this.$channelName$inlined, this.$docId$inlined, "private document");
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                this.label = 1;
                if (zm0.k.x(jVar, iVarK, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "", "", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observePrivateDocument$1$1", f = "ReactiveDocumentDatabase.kt", i = {0}, l = {168}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<zm0.j<? super Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (jVar.emit(null, this) == coroutine_suspended) {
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

        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lzm0/j;", "it", "", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observePublicDocument$$inlined$flatMapLatest$1", f = "ReactiveDocumentDatabase.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 ReactiveDocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/ReactiveDocumentDatabase\n*L\n1#1,189:1\n125#2,4:190\n*E\n"})
    public static final class f extends SuspendLambda implements Function3<zm0.j<? super Map<String, ? extends Object>>, w, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channelName$inlined;
        final /* synthetic */ String $docId$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Continuation continuation, String str, String str2) {
            super(3, continuation);
            this.$channelName$inlined = str;
            this.$docId$inlined = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, w wVar, Continuation<? super Unit> continuation) {
            f fVar = new f(continuation, this.$channelName$inlined, this.$docId$inlined);
            fVar.L$0 = jVar;
            fVar.L$1 = wVar;
            return fVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.j jVar = (zm0.j) this.L$0;
                Object obj2 = this.L$1;
                w wVar = (w) obj2;
                zm0.i iVarK = wVar == null ? zm0.k.K(new g(null)) : e0.INSTANCE.b(wVar, this.$channelName$inlined, this.$docId$inlined, "public document");
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                this.label = 1;
                if (zm0.k.x(jVar, iVarK, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "", "", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.ReactiveDocumentDatabase$observePublicDocument$1$1", f = "ReactiveDocumentDatabase.kt", i = {0}, l = {126}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<zm0.j<? super Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            zm0.j jVar = (zm0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (jVar.emit(null, this) == coroutine_suspended) {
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

        public final Object invoke(zm0.j<? super Map<String, ? extends Object>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private e0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zm0.i<Map<String, Object>> b(w database, String channelName, String docId, String documentType) {
        String strK = database.K(channelName, docId);
        return strK == null ? zm0.k.K(new b(null)) : zm0.k.h(new a(a0.b(database, strK)), new c(documentType, channelName, docId, strK, null));
    }

    @NotNull
    public final zm0.i<Map<String, Object>> c(@NotNull String channelName, @NotNull String docId) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(docId, "docId");
        return zm0.k.h0(y.INSTANCE.a().b(), new d(null, channelName, docId));
    }

    @NotNull
    public final zm0.i<Map<String, Object>> d(@NotNull String channelName, @NotNull String docId) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(docId, "docId");
        return zm0.k.h0(y.INSTANCE.a().c(), new f(null, channelName, docId));
    }
}
