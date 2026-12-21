package com.contentsquare.android.sdk;

import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.y7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTimeAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TimeAgent\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,87:1\n215#2,2:88\n215#2,2:90\n*S KotlinDebug\n*F\n+ 1 TimeAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TimeAgent\n*L\n63#1:88,2\n77#1:90,2\n*E\n"})
public final class C0368y7 implements InterfaceC0132a7 {

    @NotNull
    public final A7 a;

    @NotNull
    public final C0321t7 b;

    @NotNull
    public final Logger c;

    @NotNull
    public final CoroutineScope d;
    public boolean e;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.y7$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0, 0, 1, 1}, l = {Currencies.BMD, 62}, m = "collect", n = {"this", "timeEventJson", "this", "timeEventJson"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class a extends ContinuationImpl {
        public C0368y7 a;
        public JSONObject b;
        public /* synthetic */ Object c;
        public int e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return C0368y7.this.b(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.y7$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent$reset$1", f = "TimeAgent.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0368y7.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0368y7.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0321t7 c0321t7 = C0368y7.this.b;
                this.a = 1;
                if (c0321t7.clear() == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.y7$c */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0}, l = {45}, m = "stop", n = {"this"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {
        public C0368y7 a;
        public /* synthetic */ Object b;
        public int d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0368y7.this.a(this);
        }
    }

    public C0368y7(A7 a7, C0321t7 c0321t7) {
        CoroutineDispatcher io = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(a7, "timeCollector");
        Intrinsics.checkNotNullParameter(c0321t7, "timeStorage");
        Intrinsics.checkNotNullParameter(io, "dispatcher");
        this.a = a7;
        this.b = c0321t7;
        this.c = new Logger("TimeAgent");
        this.d = CoroutineScopeKt.CoroutineScope(io);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final int a() {
        return this.e ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        a aVar;
        JSONObject jSONObject;
        C0368y7 c0368y7;
        JSONObject jSONObject2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = aVar.b;
                C0368y7 c0368y8 = aVar.a;
                ResultKt.throwOnFailure(obj);
                jSONObject = jSONObject3;
                this = c0368y8;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject2 = aVar.b;
                c0368y7 = aVar.a;
                ResultKt.throwOnFailure(obj);
            }
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                try {
                    String str = (String) entry.getKey();
                    StatisticRecord statisticRecord = (StatisticRecord) entry.getValue();
                    statisticRecord.getClass();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("median", statisticRecord.a);
                    jSONObject4.put("min", Float.valueOf(statisticRecord.b));
                    jSONObject4.put("p10", Float.valueOf(statisticRecord.c));
                    jSONObject4.put("count", statisticRecord.d);
                    jSONObject4.put("avg", statisticRecord.e);
                    jSONObject4.put("p90", Float.valueOf(statisticRecord.f));
                    jSONObject4.put("max", Float.valueOf(statisticRecord.g));
                    jSONObject2.put(str, jSONObject4);
                } catch (JSONException e) {
                    C0215j0.a(e, new StringBuilder("Failed to create Telemetry time event JSONObject: "), c0368y7.c, e);
                }
            }
            c0368y7.c.d("Telemetry time measure collected: " + jSONObject2);
            return jSONObject2;
        }
        ResultKt.throwOnFailure(obj);
        jSONObject = new JSONObject();
        if (this.e) {
            aVar.a = this;
            aVar.b = jSONObject;
            aVar.e = 1;
            if (a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0321t7 c0321t7 = this.b;
        aVar.a = this;
        aVar.b = jSONObject;
        aVar.e = 2;
        Object objA = c0321t7.a(aVar);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        c0368y7 = this;
        jSONObject2 = jSONObject;
        obj = objA;
        while (r9.hasNext()) {
            String str2 = (String) entry.getKey();
            StatisticRecord statisticRecord2 = (StatisticRecord) entry.getValue();
            statisticRecord2.getClass();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("median", statisticRecord2.a);
            jSONObject5.put("min", Float.valueOf(statisticRecord2.b));
            jSONObject5.put("p10", Float.valueOf(statisticRecord2.c));
            jSONObject5.put("count", statisticRecord2.d);
            jSONObject5.put("avg", statisticRecord2.e);
            jSONObject5.put("p90", Float.valueOf(statisticRecord2.f));
            jSONObject5.put("max", Float.valueOf(statisticRecord2.g));
            jSONObject2.put(str2, jSONObject5);
        }
        c0368y7.c.d("Telemetry time measure collected: " + jSONObject2);
        return jSONObject2;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void c() {
        this.a.c.clear();
        BuildersKt.launch$default(this.d, (CoroutineContext) null, (CoroutineStart) null, new b(null), 3, (Object) null);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void start() {
        if (this.e || !C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.TELEMETRY_TIME)) {
            return;
        }
        this.e = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.e) {
                cVar.a = this;
                cVar.d = 1;
                if (c(cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = cVar.a;
        ResultKt.throwOnFailure(obj);
        this.e = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Continuation<? super Unit> continuation) {
        C0377z7 c0377z7;
        C0368y7 c0368y7;
        double dDoubleValue;
        Object obj;
        double d;
        List list;
        Object obj2;
        Iterator it;
        LinkedHashMap linkedHashMap;
        float f;
        double dDoubleValue2;
        Number numberValueOf;
        Number numberValueOf2;
        List list2;
        LinkedHashMap linkedHashMap2;
        double d2;
        Object obj3;
        double dDoubleValue3;
        Number numberValueOf3;
        Number numberValueOf4;
        StatisticRecord statisticRecord;
        Object obj4;
        LinkedHashMap linkedHashMap3;
        C0368y7 c0368y8 = this;
        if (continuation instanceof C0377z7) {
            c0377z7 = (C0377z7) continuation;
            int i = c0377z7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0377z7.d = i - Integer.MIN_VALUE;
            } else {
                c0377z7 = new C0377z7(c0368y8, continuation);
            }
        } else {
            c0377z7 = new C0377z7(c0368y8, continuation);
        }
        Object obj5 = c0377z7.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0377z7.d;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj5);
            if (!c0368y8.a.c.isEmpty()) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                Iterator it2 = c0368y8.a.c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    Object key = entry.getKey();
                    StatisticRecord.a aVar = StatisticRecord.Companion;
                    List list3 = (List) entry.getValue();
                    aVar.getClass();
                    Intrinsics.checkNotNullParameter(list3, "values");
                    if (list3.isEmpty()) {
                        statisticRecord = new StatisticRecord(0);
                        linkedHashMap3 = linkedHashMap4;
                        obj2 = coroutine_suspended;
                        it = it2;
                        obj4 = key;
                    } else {
                        int size = list3.size();
                        List listSorted = CollectionsKt.sorted(list3);
                        if (size == 0) {
                            d = 0.0d;
                        } else {
                            if (size == i3) {
                                obj = list3.get(0);
                            } else {
                                int i4 = size % 2;
                                int i5 = size / 2;
                                if (i4 == i3) {
                                    obj = listSorted.get(i5);
                                } else {
                                    dDoubleValue = (((Number) listSorted.get(i5 - i3)).doubleValue() + ((Number) listSorted.get(i5)).doubleValue()) / ((double) 2);
                                }
                                d = dDoubleValue;
                            }
                            dDoubleValue = ((Number) obj).doubleValue();
                            d = dDoubleValue;
                        }
                        Long l = (Long) CollectionsKt.minOrNull(list3);
                        float fLongValue = l != null ? l.longValue() : 0.0f;
                        if (list3.isEmpty()) {
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                obj2 = coroutine_suspended;
                                it = it2;
                                list = list3;
                                d = d;
                                dDoubleValue2 = 0.0d;
                                linkedHashMap = linkedHashMap4;
                                f = fLongValue;
                                numberValueOf2 = Integer.valueOf((int) dDoubleValue2);
                                numberValueOf = (Long) numberValueOf2;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                obj2 = coroutine_suspended;
                                it = it2;
                                list = list3;
                                d = d;
                                dDoubleValue2 = 0.0d;
                                linkedHashMap = linkedHashMap4;
                                f = fLongValue;
                                numberValueOf = Long.valueOf((long) dDoubleValue2);
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                obj2 = coroutine_suspended;
                                it = it2;
                                list = list3;
                                d = d;
                                dDoubleValue2 = 0.0d;
                                linkedHashMap = linkedHashMap4;
                                f = fLongValue;
                                numberValueOf2 = Float.valueOf((float) dDoubleValue2);
                                numberValueOf = (Long) numberValueOf2;
                            } else {
                                Class cls = Double.TYPE;
                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                    obj2 = coroutine_suspended;
                                    it = it2;
                                    list = list3;
                                    d = d;
                                    dDoubleValue2 = 0.0d;
                                    linkedHashMap = linkedHashMap4;
                                    f = fLongValue;
                                    numberValueOf2 = Double.valueOf(dDoubleValue2);
                                    numberValueOf = (Long) numberValueOf2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                    obj2 = coroutine_suspended;
                                    it = it2;
                                    list = list3;
                                    d = d;
                                    dDoubleValue2 = 0.0d;
                                    linkedHashMap = linkedHashMap4;
                                    f = fLongValue;
                                    numberValueOf2 = Short.valueOf((short) dDoubleValue2);
                                    numberValueOf = (Long) numberValueOf2;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls).getSimpleName());
                                    }
                                    obj2 = coroutine_suspended;
                                    it = it2;
                                    list = list3;
                                    d = d;
                                    dDoubleValue2 = 0.0d;
                                    linkedHashMap = linkedHashMap4;
                                    f = fLongValue;
                                    numberValueOf2 = Byte.valueOf((byte) dDoubleValue2);
                                    numberValueOf = (Long) numberValueOf2;
                                }
                            }
                        } else {
                            if (list3.size() == i3) {
                                numberValueOf = (Number) list3.get(0);
                                obj2 = coroutine_suspended;
                                it = it2;
                                list = list3;
                                linkedHashMap = linkedHashMap4;
                            } else {
                                List listSorted2 = CollectionsKt.sorted(list3);
                                int size2 = listSorted2.size();
                                list = list3;
                                obj2 = coroutine_suspended;
                                it = it2;
                                double d3 = (((double) (size2 + 1)) * 10.0d) / ((double) 100);
                                int iFloor = (int) Math.floor(d3);
                                linkedHashMap = linkedHashMap4;
                                double d4 = d3 - ((double) iFloor);
                                if (d3 < 1.0d) {
                                    numberValueOf = (Number) listSorted2.get(0);
                                } else {
                                    d = d;
                                    f = fLongValue;
                                    if (d3 >= size2) {
                                        numberValueOf = (Number) listSorted2.get(size2 - 1);
                                    } else {
                                        double dDoubleValue4 = ((Number) listSorted2.get(iFloor - 1)).doubleValue();
                                        dDoubleValue2 = ((((Number) listSorted2.get(iFloor)).doubleValue() - dDoubleValue4) * d4) + dDoubleValue4;
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            numberValueOf2 = Integer.valueOf((int) dDoubleValue2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            numberValueOf = Long.valueOf((long) dDoubleValue2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            numberValueOf2 = Float.valueOf((float) dDoubleValue2);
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
                                        numberValueOf = (Long) numberValueOf2;
                                    }
                                }
                            }
                            f = fLongValue;
                        }
                        float fLongValue2 = numberValueOf.longValue();
                        int size3 = list.size();
                        double dAverageOfLong = CollectionsKt.averageOfLong(list);
                        if (list.isEmpty()) {
                            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Long.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                linkedHashMap2 = linkedHashMap;
                                d2 = dAverageOfLong;
                                obj3 = key;
                                list2 = list;
                                dDoubleValue3 = 0.0d;
                                numberValueOf4 = Integer.valueOf((int) dDoubleValue3);
                                numberValueOf3 = (Long) numberValueOf4;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                linkedHashMap2 = linkedHashMap;
                                d2 = dAverageOfLong;
                                obj3 = key;
                                list2 = list;
                                dDoubleValue3 = 0.0d;
                                numberValueOf3 = Long.valueOf((long) dDoubleValue3);
                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                linkedHashMap2 = linkedHashMap;
                                d2 = dAverageOfLong;
                                obj3 = key;
                                list2 = list;
                                dDoubleValue3 = 0.0d;
                                numberValueOf4 = Float.valueOf((float) dDoubleValue3);
                                numberValueOf3 = (Long) numberValueOf4;
                            } else {
                                Class cls3 = Double.TYPE;
                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                                    linkedHashMap2 = linkedHashMap;
                                    d2 = dAverageOfLong;
                                    obj3 = key;
                                    list2 = list;
                                    dDoubleValue3 = 0.0d;
                                    numberValueOf4 = Double.valueOf(dDoubleValue3);
                                    numberValueOf3 = (Long) numberValueOf4;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                    linkedHashMap2 = linkedHashMap;
                                    d2 = dAverageOfLong;
                                    obj3 = key;
                                    list2 = list;
                                    dDoubleValue3 = 0.0d;
                                    numberValueOf4 = Short.valueOf((short) dDoubleValue3);
                                    numberValueOf3 = (Long) numberValueOf4;
                                } else {
                                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls3).getSimpleName());
                                    }
                                    linkedHashMap2 = linkedHashMap;
                                    d2 = dAverageOfLong;
                                    obj3 = key;
                                    list2 = list;
                                    dDoubleValue3 = 0.0d;
                                    numberValueOf4 = Byte.valueOf((byte) dDoubleValue3);
                                    numberValueOf3 = (Long) numberValueOf4;
                                }
                            }
                        } else {
                            if (list.size() == 1) {
                                list2 = list;
                                numberValueOf3 = (Number) list2.get(0);
                                linkedHashMap2 = linkedHashMap;
                                d2 = dAverageOfLong;
                            } else {
                                list2 = list;
                                List listSorted3 = CollectionsKt.sorted(list2);
                                int size4 = listSorted3.size();
                                double d5 = (((double) (size4 + 1)) * 90.0d) / ((double) 100);
                                int iFloor2 = (int) Math.floor(d5);
                                linkedHashMap2 = linkedHashMap;
                                d2 = dAverageOfLong;
                                double d6 = d5 - ((double) iFloor2);
                                if (d5 < 1.0d) {
                                    numberValueOf3 = (Number) listSorted3.get(0);
                                } else {
                                    obj3 = key;
                                    if (d5 >= size4) {
                                        numberValueOf3 = (Number) listSorted3.get(size4 - 1);
                                    } else {
                                        double dDoubleValue5 = ((Number) listSorted3.get(iFloor2 - 1)).doubleValue();
                                        dDoubleValue3 = ((((Number) listSorted3.get(iFloor2)).doubleValue() - dDoubleValue5) * d6) + dDoubleValue5;
                                        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Long.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            numberValueOf4 = Integer.valueOf((int) dDoubleValue3);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            numberValueOf3 = Long.valueOf((long) dDoubleValue3);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            numberValueOf4 = Float.valueOf((float) dDoubleValue3);
                                        } else {
                                            Class cls4 = Double.TYPE;
                                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                                numberValueOf4 = Double.valueOf(dDoubleValue3);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                numberValueOf4 = Short.valueOf((short) dDoubleValue3);
                                            } else {
                                                if (!Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    throw new IllegalArgumentException("Unsupported number type: " + Reflection.getOrCreateKotlinClass(cls4).getSimpleName());
                                                }
                                                numberValueOf4 = Byte.valueOf((byte) dDoubleValue3);
                                            }
                                        }
                                        numberValueOf3 = (Long) numberValueOf4;
                                    }
                                }
                            }
                            obj3 = key;
                        }
                        float fLongValue3 = numberValueOf3.longValue();
                        Long l2 = (Long) CollectionsKt.maxOrNull(list2);
                        statisticRecord = new StatisticRecord(d, f, fLongValue2, size3, d2, fLongValue3, l2 != null ? l2.longValue() : 0.0f);
                        obj4 = obj3;
                        linkedHashMap3 = linkedHashMap2;
                    }
                    linkedHashMap3.put(obj4, statisticRecord);
                    linkedHashMap4 = linkedHashMap3;
                    coroutine_suspended = obj2;
                    it2 = it;
                    i3 = 1;
                    c0368y8 = this;
                }
                Object obj6 = coroutine_suspended;
                LinkedHashMap linkedHashMap5 = linkedHashMap4;
                C0368y7 c0368y9 = c0368y8;
                C0321t7 c0321t7 = c0368y9.b;
                c0377z7.a = c0368y9;
                c0377z7.d = 1;
                if (c0321t7.a((Map<String, StatisticRecord>) linkedHashMap5, (Continuation<? super Unit>) c0377z7) == obj6) {
                    return obj6;
                }
                c0368y7 = c0368y9;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0368y7 = c0377z7.a;
        ResultKt.throwOnFailure(obj5);
        c0368y7.a.c.clear();
        return Unit.INSTANCE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final EnumC0194h b() {
        return EnumC0194h.TIME;
    }
}
