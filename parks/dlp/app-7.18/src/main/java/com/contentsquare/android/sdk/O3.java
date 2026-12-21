package com.contentsquare.android.sdk;

import ch.qos.logback.core.net.SyslogConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class O3 implements InterfaceC0132a7 {

    @NotNull
    public final Q3<Float> a;

    @NotNull
    public final InterfaceC0301r7<StatisticRecord> b;

    @NotNull
    public final CoroutineScope c;

    @Nullable
    public Job d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final Lazy f;
    public boolean g;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent", f = "PerformanceAgent.kt", i = {0, 1}, l = {72, 74}, m = "collect", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class a extends ContinuationImpl {
        public O3 a;
        public JSONObject b;
        public String c;
        public /* synthetic */ Object d;
        public int f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return O3.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent$reset$1", f = "PerformanceAgent.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return O3.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return O3.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC0301r7<StatisticRecord> interfaceC0301r7 = O3.this.b;
                this.a = 1;
                if (interfaceC0301r7.clear() == coroutine_suspended) {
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

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent$start$1", f = "PerformanceAgent.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public /* synthetic */ class a extends AdaptedFunctionReference implements Function2<Float, Continuation<? super Unit>, Object>, SuspendFunction {
            public a(InterfaceC0132a7 interfaceC0132a7) {
                super(2, interfaceC0132a7, O3.class, DatabaseConstants.STORE_TABLE_NAME, "store(F)V", 4);
            }

            public final Object invoke(Object obj, Object obj2) {
                float fFloatValue = ((Number) obj).floatValue();
                O3 o3 = (O3) ((AdaptedFunctionReference) this).receiver;
                if (fFloatValue == 0.0f) {
                    o3.getClass();
                } else if (o3.e.size() < 300) {
                    o3.e.add(Float.valueOf(fFloatValue));
                } else {
                    o3.e.set(Random.Default.nextInt(o3.e.size() - 1), Float.valueOf(fFloatValue));
                }
                return Unit.INSTANCE;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return O3.this.new c(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return O3.this.new c((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowOnEach = FlowKt.onEach(O3.this.a.a(), new a(O3.this));
                this.a = 1;
                if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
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

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent", f = "PerformanceAgent.kt", i = {0}, l = {95}, m = "stop", n = {"this"}, s = {"L$0"})
    public static final class d extends ContinuationImpl {
        public O3 a;
        public /* synthetic */ Object b;
        public int d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return O3.this.a(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent", f = "PerformanceAgent.kt", i = {0}, l = {SyslogConstants.LOG_CLOCK}, m = "storeOnDisk", n = {"this"}, s = {"L$0"})
    public static final class e extends ContinuationImpl {
        public O3 a;
        public /* synthetic */ Object b;
        public int d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return O3.this.c(this);
        }
    }

    public O3() {
        throw null;
    }

    public O3(Q3 q3, C0292q7 c0292q7) {
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(q3, "performanceCollector");
        Intrinsics.checkNotNullParameter(c0292q7, "storage");
        this.a = q3;
        this.b = c0292q7;
        this.c = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
        this.e = new ArrayList();
        this.f = LazyKt.lazy(P3.a);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final int a() {
        return this.g ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) throws JSONException {
        a aVar;
        JSONObject jSONObject;
        O3 o3;
        String str;
        StatisticRecord statisticRecord;
        JSONObject jSONObject2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        if (i2 != 0) {
            if (i2 == 1) {
                this = aVar.a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = aVar.c;
                jSONObject = aVar.b;
                o3 = aVar.a;
                ResultKt.throwOnFailure(obj);
            }
            statisticRecord = (StatisticRecord) obj;
            if (statisticRecord != null) {
                jSONObject2 = new JSONObject();
                jSONObject2.put("median", statisticRecord.a);
                jSONObject2.put("min", Float.valueOf(statisticRecord.b));
                jSONObject2.put("p10", Float.valueOf(statisticRecord.c));
                jSONObject2.put("count", statisticRecord.d);
                jSONObject2.put("avg", statisticRecord.e);
                jSONObject2.put("p90", Float.valueOf(statisticRecord.f));
                jSONObject2.put("max", Float.valueOf(statisticRecord.g));
            } else {
                jSONObject2 = null;
            }
            JSONObject jSONObjectPut = jSONObject.put(str, jSONObject2);
            ((Logger) o3.f.getValue()).d(o3.a.getName() + " insight collected : " + jSONObjectPut);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "collected");
            return jSONObjectPut;
        }
        ResultKt.throwOnFailure(obj);
        if (this.g) {
            aVar.a = this;
            aVar.f = 1;
            if (a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        String name = this.a.getName();
        InterfaceC0301r7<StatisticRecord> interfaceC0301r7 = this.b;
        aVar.a = this;
        aVar.b = jSONObject3;
        aVar.c = name;
        aVar.f = 2;
        Object objA = interfaceC0301r7.a(aVar);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        jSONObject = jSONObject3;
        obj = objA;
        o3 = this;
        str = name;
        statisticRecord = (StatisticRecord) obj;
        if (statisticRecord != null) {
            jSONObject2 = new JSONObject();
            jSONObject2.put("median", statisticRecord.a);
            jSONObject2.put("min", Float.valueOf(statisticRecord.b));
            jSONObject2.put("p10", Float.valueOf(statisticRecord.c));
            jSONObject2.put("count", statisticRecord.d);
            jSONObject2.put("avg", statisticRecord.e);
            jSONObject2.put("p90", Float.valueOf(statisticRecord.f));
            jSONObject2.put("max", Float.valueOf(statisticRecord.g));
        } else {
            jSONObject2 = null;
        }
        JSONObject jSONObjectPut2 = jSONObject.put(str, jSONObject2);
        ((Logger) o3.f.getValue()).d(o3.a.getName() + " insight collected : " + jSONObjectPut2);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "collected");
        return jSONObjectPut2;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void c() {
        this.e.clear();
        BuildersKt.launch$default(this.c, (CoroutineContext) null, (CoroutineStart) null, new b(null), 3, (Object) null);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void start() {
        if (this.g) {
            return;
        }
        ((Logger) this.f.getValue()).d("Start collecting " + this.a.getName() + " usage");
        this.d = BuildersKt.launch$default(this.c, (CoroutineContext) null, (CoroutineStart) null, new c(null), 3, (Object) null);
        this.g = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.d = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.g) {
                Job job = this.d;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                dVar.a = this;
                dVar.d = 1;
                if (c(dVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = dVar.a;
        ResultKt.throwOnFailure(obj);
        this.g = false;
        ((Logger) this.f.getValue()).d("Stop collecting " + this.a.getName() + " usage");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Continuation<? super Unit> continuation) {
        e eVar;
        StatisticRecord statisticRecord;
        double dDoubleValue;
        Object obj;
        double d2;
        ArrayList arrayList;
        InterfaceC0301r7<StatisticRecord> interfaceC0301r7;
        Object obj2;
        e eVar2;
        double dDoubleValue2;
        Number numberValueOf;
        Number numberValueOf2;
        ArrayList arrayList2;
        double d3;
        float f;
        float f2;
        int i;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        Number numberValueOf3;
        Number numberValueOf4;
        O3 o3 = this;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.d = i2 - Integer.MIN_VALUE;
            } else {
                eVar = o3.new e(continuation);
            }
        } else {
            eVar = o3.new e(continuation);
        }
        Object obj3 = eVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj3);
            if (o3.e.isEmpty()) {
                return Unit.INSTANCE;
            }
            InterfaceC0301r7<StatisticRecord> interfaceC0301r8 = o3.b;
            StatisticRecord.a aVar = StatisticRecord.Companion;
            ArrayList arrayList3 = o3.e;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(arrayList3, "values");
            if (arrayList3.isEmpty()) {
                statisticRecord = new StatisticRecord(0);
                interfaceC0301r7 = interfaceC0301r8;
                obj2 = coroutine_suspended;
            } else {
                int size = arrayList3.size();
                List listSorted = CollectionsKt.sorted(arrayList3);
                if (size == 0) {
                    d2 = 0.0d;
                } else {
                    if (size == 1) {
                        obj = arrayList3.get(0);
                    } else {
                        int i4 = size % 2;
                        int i5 = size / 2;
                        if (i4 == 1) {
                            obj = listSorted.get(i5);
                        } else {
                            dDoubleValue = (((Number) listSorted.get(i5 - 1)).doubleValue() + ((Number) listSorted.get(i5)).doubleValue()) / ((double) 2);
                        }
                        d2 = dDoubleValue;
                    }
                    dDoubleValue = ((Number) obj).doubleValue();
                    d2 = dDoubleValue;
                }
                Float fMinOrNull = CollectionsKt.minOrNull(arrayList3);
                float fFloatValue = fMinOrNull != null ? fMinOrNull.floatValue() : 0.0f;
                if (arrayList3.isEmpty()) {
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Float.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        interfaceC0301r7 = interfaceC0301r8;
                        eVar2 = eVar;
                        obj2 = coroutine_suspended;
                        arrayList = arrayList3;
                        dDoubleValue2 = 0.0d;
                        numberValueOf2 = Integer.valueOf((int) dDoubleValue2);
                        numberValueOf = (Float) numberValueOf2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        interfaceC0301r7 = interfaceC0301r8;
                        eVar2 = eVar;
                        obj2 = coroutine_suspended;
                        arrayList = arrayList3;
                        dDoubleValue2 = 0.0d;
                        numberValueOf2 = Long.valueOf((long) dDoubleValue2);
                        numberValueOf = (Float) numberValueOf2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        interfaceC0301r7 = interfaceC0301r8;
                        eVar2 = eVar;
                        obj2 = coroutine_suspended;
                        arrayList = arrayList3;
                        dDoubleValue2 = 0.0d;
                        numberValueOf = Float.valueOf((float) dDoubleValue2);
                    } else {
                        Class cls = Double.TYPE;
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                            interfaceC0301r7 = interfaceC0301r8;
                            eVar2 = eVar;
                            obj2 = coroutine_suspended;
                            arrayList = arrayList3;
                            dDoubleValue2 = 0.0d;
                            numberValueOf2 = Double.valueOf(dDoubleValue2);
                            numberValueOf = (Float) numberValueOf2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                            interfaceC0301r7 = interfaceC0301r8;
                            eVar2 = eVar;
                            obj2 = coroutine_suspended;
                            arrayList = arrayList3;
                            dDoubleValue2 = 0.0d;
                            numberValueOf2 = Short.valueOf((short) dDoubleValue2);
                            numberValueOf = (Float) numberValueOf2;
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls).getSimpleName());
                            }
                            interfaceC0301r7 = interfaceC0301r8;
                            eVar2 = eVar;
                            obj2 = coroutine_suspended;
                            arrayList = arrayList3;
                            dDoubleValue2 = 0.0d;
                            numberValueOf2 = Byte.valueOf((byte) dDoubleValue2);
                            numberValueOf = (Float) numberValueOf2;
                        }
                    }
                } else if (arrayList3.size() == 1) {
                    numberValueOf = (Number) arrayList3.get(0);
                    interfaceC0301r7 = interfaceC0301r8;
                    eVar2 = eVar;
                    obj2 = coroutine_suspended;
                    arrayList = arrayList3;
                } else {
                    List listSorted2 = CollectionsKt.sorted(arrayList3);
                    int size2 = listSorted2.size();
                    arrayList = arrayList3;
                    double d10 = (((double) (size2 + 1)) * 10.0d) / ((double) 100);
                    int iFloor = (int) Math.floor(d10);
                    interfaceC0301r7 = interfaceC0301r8;
                    double d11 = d10 - ((double) iFloor);
                    if (d10 < 1.0d) {
                        numberValueOf = (Number) listSorted2.get(0);
                        eVar2 = eVar;
                        obj2 = coroutine_suspended;
                    } else {
                        obj2 = coroutine_suspended;
                        eVar2 = eVar;
                        if (d10 >= size2) {
                            numberValueOf = (Number) listSorted2.get(size2 - 1);
                        } else {
                            double dDoubleValue3 = ((Number) listSorted2.get(iFloor - 1)).doubleValue();
                            dDoubleValue2 = ((((Number) listSorted2.get(iFloor)).doubleValue() - dDoubleValue3) * d11) + dDoubleValue3;
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Float.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                numberValueOf2 = Integer.valueOf((int) dDoubleValue2);
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                numberValueOf2 = Long.valueOf((long) dDoubleValue2);
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                numberValueOf = Float.valueOf((float) dDoubleValue2);
                            } else {
                                Class cls2 = Double.TYPE;
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                    numberValueOf2 = Double.valueOf(dDoubleValue2);
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                    numberValueOf2 = Short.valueOf((short) dDoubleValue2);
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls2).getSimpleName());
                                    }
                                    numberValueOf2 = Byte.valueOf((byte) dDoubleValue2);
                                }
                            }
                            numberValueOf = (Float) numberValueOf2;
                        }
                    }
                }
                float fFloatValue2 = numberValueOf.floatValue();
                int size3 = arrayList.size();
                double dAverageOfFloat = CollectionsKt.averageOfFloat(arrayList);
                if (arrayList.isEmpty()) {
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Float.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        i = size3;
                        d3 = dAverageOfFloat;
                        f2 = fFloatValue;
                        arrayList2 = arrayList;
                        d9 = 0.0d;
                        f = fFloatValue2;
                        numberValueOf4 = Integer.valueOf((int) d9);
                        numberValueOf3 = (Float) numberValueOf4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        i = size3;
                        d3 = dAverageOfFloat;
                        f2 = fFloatValue;
                        arrayList2 = arrayList;
                        d8 = 0.0d;
                        f = fFloatValue2;
                        numberValueOf4 = Long.valueOf((long) d8);
                        numberValueOf3 = (Float) numberValueOf4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        i = size3;
                        d3 = dAverageOfFloat;
                        f2 = fFloatValue;
                        arrayList2 = arrayList;
                        d7 = 0.0d;
                        f = fFloatValue2;
                        numberValueOf3 = Float.valueOf((float) d7);
                    } else {
                        Class cls3 = Double.TYPE;
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                            i = size3;
                            d3 = dAverageOfFloat;
                            f2 = fFloatValue;
                            arrayList2 = arrayList;
                            d6 = 0.0d;
                            f = fFloatValue2;
                            numberValueOf4 = Double.valueOf(d6);
                            numberValueOf3 = (Float) numberValueOf4;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                            i = size3;
                            d3 = dAverageOfFloat;
                            f2 = fFloatValue;
                            arrayList2 = arrayList;
                            d5 = 0.0d;
                            f = fFloatValue2;
                            numberValueOf4 = Short.valueOf((short) d5);
                            numberValueOf3 = (Float) numberValueOf4;
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls3).getSimpleName());
                            }
                            i = size3;
                            d3 = dAverageOfFloat;
                            f2 = fFloatValue;
                            arrayList2 = arrayList;
                            d4 = 0.0d;
                            f = fFloatValue2;
                            numberValueOf4 = Byte.valueOf((byte) d4);
                            numberValueOf3 = (Float) numberValueOf4;
                        }
                    }
                } else if (arrayList.size() == 1) {
                    arrayList2 = arrayList;
                    numberValueOf3 = (Number) arrayList2.get(0);
                    i = size3;
                    d3 = dAverageOfFloat;
                    f2 = fFloatValue;
                    f = fFloatValue2;
                } else {
                    arrayList2 = arrayList;
                    List listSorted3 = CollectionsKt.sorted(arrayList2);
                    int size4 = listSorted3.size();
                    d3 = dAverageOfFloat;
                    double d12 = (((double) (size4 + 1)) * 90.0d) / ((double) 100);
                    int iFloor2 = (int) Math.floor(d12);
                    f = fFloatValue2;
                    double d13 = d12 - ((double) iFloor2);
                    if (d12 < 1.0d) {
                        numberValueOf3 = (Number) listSorted3.get(0);
                        f2 = fFloatValue;
                        i = size3;
                    } else {
                        f2 = fFloatValue;
                        i = size3;
                        if (d12 >= size4) {
                            numberValueOf3 = (Number) listSorted3.get(size4 - 1);
                        } else {
                            double dDoubleValue4 = ((Number) listSorted3.get(iFloor2 - 1)).doubleValue();
                            double dDoubleValue5 = ((((Number) listSorted3.get(iFloor2)).doubleValue() - dDoubleValue4) * d13) + dDoubleValue4;
                            KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Float.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                d9 = dDoubleValue5;
                                numberValueOf4 = Integer.valueOf((int) d9);
                                numberValueOf3 = (Float) numberValueOf4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                d8 = dDoubleValue5;
                                numberValueOf4 = Long.valueOf((long) d8);
                                numberValueOf3 = (Float) numberValueOf4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                d7 = dDoubleValue5;
                                numberValueOf3 = Float.valueOf((float) d7);
                            } else {
                                Class cls4 = Double.TYPE;
                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                    d6 = dDoubleValue5;
                                    numberValueOf4 = Double.valueOf(d6);
                                    numberValueOf3 = (Float) numberValueOf4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                    d5 = dDoubleValue5;
                                    numberValueOf4 = Short.valueOf((short) d5);
                                    numberValueOf3 = (Float) numberValueOf4;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls4).getSimpleName());
                                    }
                                    d4 = dDoubleValue5;
                                    numberValueOf4 = Byte.valueOf((byte) d4);
                                    numberValueOf3 = (Float) numberValueOf4;
                                }
                            }
                        }
                    }
                }
                float fFloatValue3 = numberValueOf3.floatValue();
                Float fMaxOrNull = CollectionsKt.maxOrNull(arrayList2);
                statisticRecord = new StatisticRecord(d2, f2, f, i, d3, fFloatValue3, fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f);
                o3 = this;
                eVar = eVar2;
            }
            eVar.a = o3;
            eVar.d = 1;
            Object objA = interfaceC0301r7.a(statisticRecord, eVar);
            Object obj4 = obj2;
            if (objA == obj4) {
                return obj4;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o3 = eVar.a;
            ResultKt.throwOnFailure(obj3);
        }
        o3.e.clear();
        return Unit.INSTANCE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final EnumC0194h b() {
        return EnumC0194h.PERFORMANCE;
    }
}
