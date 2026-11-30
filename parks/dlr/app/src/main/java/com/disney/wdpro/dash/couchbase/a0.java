package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aC\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u0007*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/w;", "", "docId", "", "", "c", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;)Ljava/util/Map;", "T", "id", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/b0;", "deserializer", "Lcom/disney/wdpro/dash/g;", "a", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/b0;)Lcom/disney/wdpro/dash/g;", "Lzm0/i;", "b", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;)Lzm0/i;", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDocumentDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,151:1\n38#1,4:152\n1#2:156\n17#3:157\n19#3:161\n49#3:162\n51#3:166\n46#4:158\n51#4:160\n46#4:163\n51#4:165\n105#5:159\n105#5:164\n*S KotlinDebug\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n48#1:152,4\n138#1:157\n138#1:161\n139#1:162\n139#1:166\n138#1:158\n138#1:160\n139#1:163\n139#1:165\n138#1:159\n139#1:164\n*E\n"})
public final class a0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements zm0.i<List<? extends String>> {
        final /* synthetic */ String $docId$inlined;
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.a0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n1#1,49:1\n18#2:50\n19#2:52\n138#3:51\n*E\n"})
        public static final class C0023a<T> implements zm0.j {
            final /* synthetic */ String $docId$inlined;
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.a0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.DocumentDatabaseKt$getDocumentMapFlowKt$$inlined$filter$1$2", f = "DocumentDatabase.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0024a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0024a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0023a.this.emit(null, this);
                }
            }

            public C0023a(zm0.j jVar, String str) {
                this.$this_unsafeFlow = jVar;
                this.$docId$inlined = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // zm0.j
            public final Object emit(Object obj, Continuation continuation) {
                C0024a c0024a;
                if (continuation instanceof C0024a) {
                    c0024a = (C0024a) continuation;
                    int i = c0024a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0024a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0024a = new C0024a(continuation);
                    }
                } else {
                    c0024a = new C0024a(continuation);
                }
                Object obj2 = c0024a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0024a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.$this_unsafeFlow;
                    if (((List) obj).contains(this.$docId$inlined)) {
                        c0024a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        c0024a.L$1 = SpillingKt.nullOutSpilledVariable(c0024a);
                        c0024a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        c0024a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        c0024a.I$0 = 0;
                        c0024a.label = 1;
                        if (jVar.emit(obj, c0024a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public a(zm0.i iVar, String str) {
            this.$this_unsafeTransform$inlined = iVar;
            this.$docId$inlined = str;
        }

        @Override // zm0.i
        public Object collect(zm0.j<? super List<? extends String>> jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new C0023a(jVar, this.$docId$inlined), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b implements zm0.i<Map<String, Object>> {
        final /* synthetic */ Database $db$inlined;
        final /* synthetic */ String $docId$inlined;
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n1#1,49:1\n50#2:50\n140#3:51\n38#3:52\n141#3:53\n39#3,3:54\n142#3:57\n*S KotlinDebug\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n140#1:52\n140#1:54,3\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ Database $db$inlined;
            final /* synthetic */ String $docId$inlined;
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.a0$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.DocumentDatabaseKt$getDocumentMapFlowKt$$inlined$map$1$2", f = "DocumentDatabase.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0025a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0025a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar, Database database, String str) {
                this.$this_unsafeFlow = jVar;
                this.$db$inlined = database;
                this.$docId$inlined = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zm0.j
            public final Object emit(Object obj, Continuation continuation) {
                C0025a c0025a;
                Object obj2;
                Document document;
                if (continuation instanceof C0025a) {
                    c0025a = (C0025a) continuation;
                    int i = c0025a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0025a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0025a = new C0025a(continuation);
                    }
                } else {
                    c0025a = new C0025a(continuation);
                }
                Object obj3 = c0025a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0025a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj3);
                    zm0.j jVar = this.$this_unsafeFlow;
                    try {
                        Result.Companion companion = Result.Companion;
                        Collection collectionA = com.disney.wdpro.dash.util.g.a(this.$db$inlined);
                        obj2 = Result.constructor-impl((collectionA == null || (document = collectionA.getDocument(this.$docId$inlined)) == null) ? null : document.toMap());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Result.exceptionOrNull-impl(obj2);
                    Object obj4 = Result.isFailure-impl(obj2) ? null : obj2;
                    c0025a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0025a.L$1 = SpillingKt.nullOutSpilledVariable(c0025a);
                    c0025a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0025a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0025a.I$0 = 0;
                    c0025a.label = 1;
                    if (jVar.emit(obj4, c0025a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj3);
                }
                return Unit.INSTANCE;
            }
        }

        public b(zm0.i iVar, Database database, String str) {
            this.$this_unsafeTransform$inlined = iVar;
            this.$db$inlined = database;
            this.$docId$inlined = str;
        }

        @Override // zm0.i
        public Object collect(zm0.j<? super Map<String, Object>> jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(jVar, this.$db$inlined, this.$docId$inlined), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "", "", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.DocumentDatabaseKt$getDocumentMapFlowKt$1", f = "DocumentDatabase.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<zm0.j<? super Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.L$0 = obj;
            return cVar;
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*J\u0012F\u0012D\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lzm0/j;", "", "", "kotlin.jvm.PlatformType", "", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.DocumentDatabaseKt$getDocumentMapFlowKt$4", f = "DocumentDatabase.kt", i = {0, 0}, l = {148}, m = "invokeSuspend", n = {"$this$onStart", "initialValue"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDocumentDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt$getDocumentMapFlowKt$4\n+ 2 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt\n*L\n1#1,151:1\n38#2,4:152\n*S KotlinDebug\n*F\n+ 1 DocumentDatabase.kt\ncom/disney/wdpro/dash/couchbase/DocumentDatabaseKt$getDocumentMapFlowKt$4\n*L\n145#1:152,4\n*E\n"})
    static final class d extends SuspendLambda implements Function2<zm0.j<? super Map<String, Object>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Database $db;
        final /* synthetic */ String $docId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Database database, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$db = database;
            this.$docId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.$db, this.$docId, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Document document;
            zm0.j jVar = (zm0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Database database = this.$db;
                String str = this.$docId;
                try {
                    Result.Companion companion = Result.Companion;
                    Collection collectionA = com.disney.wdpro.dash.util.g.a(database);
                    obj2 = Result.constructor-impl((collectionA == null || (document = collectionA.getDocument(str)) == null) ? null : document.toMap());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.exceptionOrNull-impl(obj2);
                Map map = (Map) (Result.isFailure-impl(obj2) ? null : obj2);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(map);
                this.label = 1;
                if (jVar.emit(map, this) == coroutine_suspended) {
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

        public final Object invoke(zm0.j<? super Map<String, Object>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> com.disney.wdpro.dash.g<T> a(@NotNull w wVar, @NotNull String str, @NotNull Class<T> cls, @Nullable b0<T> b0Var) {
        Object obj;
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Database databaseH = wVar.H();
        if (databaseH == null) {
            com.disney.wdpro.dash.h hVar = new com.disney.wdpro.dash.h();
            hVar.a(false);
            return hVar;
        }
        try {
            Result.Companion companion = Result.Companion;
            Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
            if (com.disney.wdpro.dash.util.f.b(databaseH) && collectionA != null) {
                Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(str)));
                Intrinsics.checkNotNullExpressionValue(where, "where(...)");
                if (b0Var == null) {
                    b0Var = new com.disney.wdpro.dash.util.j<>(cls);
                }
                obj = Result.constructor-impl(new g(where, null, b0Var, null));
                if (Result.exceptionOrNull-impl(obj) != null) {
                    new com.disney.wdpro.dash.h().a(false);
                }
                com.disney.wdpro.dash.h hVar2 = new com.disney.wdpro.dash.h();
                hVar2.a(false);
                if (Result.isFailure-impl(obj)) {
                    obj = hVar2;
                }
                return (com.disney.wdpro.dash.g) obj;
            }
            com.disney.wdpro.dash.h hVar3 = new com.disney.wdpro.dash.h();
            hVar3.a(false);
            return hVar3;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @NotNull
    public static final zm0.i<Map<String, Object>> b(@NotNull w wVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "docId");
        Database databaseH = wVar.H();
        return (databaseH == null || !com.disney.wdpro.dash.util.f.b(databaseH)) ? zm0.k.K(new c(null)) : zm0.k.V(new b(new a(wVar.G().a(), str), databaseH, str), new d(databaseH, str, null));
    }

    @Nullable
    public static final Map<String, Object> c(@NotNull w wVar, @NotNull String str) {
        Object obj;
        Document document;
        Intrinsics.checkNotNullParameter(wVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "docId");
        Database databaseH = wVar.H();
        if (databaseH == null || !com.disney.wdpro.dash.util.f.b(databaseH)) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
            obj = Result.constructor-impl((collectionA == null || (document = collectionA.getDocument(str)) == null) ? null : document.toMap());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        return (Map) (Result.isFailure-impl(obj) ? null : obj);
    }
}
