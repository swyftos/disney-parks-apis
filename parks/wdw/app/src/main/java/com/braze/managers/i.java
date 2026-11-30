package com.braze.managers;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.BannersUpdatedEvent;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.Banner;
import com.braze.models.k;
import com.braze.storage.BannersDataStoreProvider;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class i {
    public static f2 j;
    public final String a;
    public final com.braze.events.e b;
    public final p1 c;
    public final q d;
    public final BannersDataStoreProvider e;
    public List f;
    public final AtomicInteger g;
    public static final f h = new f();
    public static final LinkedHashMap i = new LinkedHashMap();
    public static final ReentrantLock k = new ReentrantLock();
    public static final ArrayList l = new ArrayList();
    public static final ReentrantLock m = new ReentrantLock();
    public static final ArrayList n = new ArrayList();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public i(Context context, String str, String str2, com.braze.events.e eVar, com.braze.events.e eVar2, p1 p1Var, q qVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        this.a = str2;
        this.b = eVar2;
        this.c = p1Var;
        this.d = qVar;
        this.e = new BannersDataStoreProvider(context, str2, str);
        this.f = CollectionsKt.emptyList();
        this.g = new AtomicInteger(0);
        e();
        com.braze.events.d dVar = (com.braze.events.d) eVar;
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: lf.x3
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.i.a(this.a, (com.braze.events.internal.q) obj);
            }
        });
        dVar.c(com.braze.events.internal.c.class, new IEventSubscriber() { // from class: lf.y3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.i.a(this.a, (com.braze.events.internal.c) obj);
            }
        });
        dVar.c(com.braze.events.internal.b.class, new IEventSubscriber() { // from class: lf.z3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.i.a(this.a, (com.braze.events.internal.b) obj);
            }
        });
        dVar.d(BrazeUserChangeEvent.class, new IEventSubscriber() { // from class: lf.a4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.i.a(this.a, (BrazeUserChangeEvent) obj);
            }
        });
        dVar.c(com.braze.events.internal.d.class, new IEventSubscriber() { // from class: lf.b4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.i.a(this.a, (com.braze.events.internal.d) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(i iVar, com.braze.events.internal.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if (!dVar.a.F || dVar.b.F) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) iVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.h3
            public final Object invoke() {
                return com.braze.managers.i.d();
            }
        }, 7, (Object) null);
        iVar.getClass();
        iVar.f = CollectionsKt.emptyList();
        iVar.e.clearData(DataStoreKey.BANNERS);
        iVar.j();
    }

    public static final String b(BrazeUserChangeEvent brazeUserChangeEvent) {
        return "Done updating banners because of user change to " + brazeUserChangeEvent.getCurrentUserId() + ".";
    }

    public static final String c() {
        return "Refreshing Banners on forced internal refresh.";
    }

    public static final String d() {
        return "Banners have moved to disabled. Clearing banners data.";
    }

    public static final String g(String str) {
        return "Not logging a Banner impression for Banner with placement id " + str + ". The Banner was not present in cache.";
    }

    public static final String h(String str) {
        return "Logging impression for Banner with placement id " + str + ".";
    }

    public static final String i() {
        return "Resetting BannersManager for new session.";
    }

    public static final String k() {
        return "View is not an IBannerView. Cannot update banner data.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        List<String> arrayList;
        List listEmptyList;
        BannersDataStoreProvider bannersDataStoreProvider = this.e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.f0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = bannersDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (StringsKt.isBlank(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str) || Intrinsics.areEqual(StringsKt.trim(str).toString(), "null")) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            Json.Default r0 = Json.Default;
                            r0.getSerializersModule();
                            listEmptyList = (List) r0.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str);
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.toMutableList(listEmptyList);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new com.braze.storage.g0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.c4
                public final Object invoke() {
                    return com.braze.managers.i.f();
                }
            }, 7, (Object) null);
            this.f = CollectionsKt.emptyList();
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        for (final String str2 : arrayList) {
            try {
                if (StringsKt.isBlank(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.d4
                        public final Object invoke() {
                            return com.braze.managers.i.g();
                        }
                    }, 6, (Object) null);
                } else {
                    Banner bannerA = Banner.Companion.a(new JSONObject(str2));
                    if (bannerA != null) {
                        arrayList2.add(bannerA);
                    }
                }
            } catch (Exception e3) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e3, false, new Function0() { // from class: lf.f3
                    public final Object invoke() {
                        return com.braze.managers.i.d(str2);
                    }
                }, 4, (Object) null);
            }
        }
        this.f = arrayList2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.g3
            public final Object invoke() {
                return com.braze.managers.i.a(arrayList2);
            }
        }, 7, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean f(final String str) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapEmptyMap;
        KSerializer kSerializerMapSerializer;
        Map linkedHashMap2;
        Map mapEmptyMap2;
        KSerializer kSerializerMapSerializer2;
        String strEncodeToString;
        Object next;
        Intrinsics.checkNotNullParameter(str, "id");
        Banner banner = (Banner) i.get(str);
        if (banner == null) {
            Iterator it = this.f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(str, ((Banner) next).getPlacementId()));
            banner = (Banner) next;
        }
        final Banner banner2 = banner;
        if (banner2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.e3
                public final Object invoke() {
                    return com.braze.managers.i.g(str);
                }
            }, 6, (Object) null);
            return false;
        }
        String trackingId = banner2.getTrackingId();
        Intrinsics.checkNotNullParameter(trackingId, "id");
        BannersDataStoreProvider bannersDataStoreProvider = this.e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS_IMPRESSION_MAP;
        DataStoreValueType type = dataStoreKey.getType();
        DataStoreValueType dataStoreValueType = DataStoreValueType.MAP;
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Boolean.TYPE;
        Class cls5 = Long.TYPE;
        if (type != dataStoreValueType) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.i0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = bannersDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) data;
                if (StringsKt.isBlank(str2)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str2) || Intrinsics.areEqual(StringsKt.trim(str2).toString(), "null")) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        try {
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(stringCompanionObject), BuiltinSerializersKt.serializer(stringCompanionObject));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls5))) {
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(DoubleCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                kSerializerMapSerializer = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Function0) h.a, 6, (Object) null);
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                            Object objDecodeFromString = Json.Default.decodeFromString(kSerializerMapSerializer, str2);
                            Intrinsics.checkNotNull(objDecodeFromString, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                            mapEmptyMap = (Map) objDecodeFromString;
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.g(str2), 4, (Object) null);
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                    }
                    Map mutableMap = MapsKt.toMutableMap(mapEmptyMap);
                    Intrinsics.checkNotNull(mutableMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = TypeIntrinsics.asMutableMap(mutableMap);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new com.braze.storage.j0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        if (Intrinsics.areEqual(linkedHashMap.get(trackingId), Boolean.TRUE)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.w3
                public final Object invoke() {
                    return com.braze.managers.i.b(banner2);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.p3
            public final Object invoke() {
                return com.braze.managers.i.h(str);
            }
        }, 7, (Object) null);
        k kVarA = com.braze.models.outgoing.event.b.g.a(banner2.getTrackingId());
        if (kVarA != null) {
            this.d.a(kVarA);
        }
        Intrinsics.checkNotNullParameter(trackingId, "id");
        BannersDataStoreProvider bannersDataStoreProvider2 = this.e;
        DataStoreKey dataStoreKey2 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.i0(dataStoreKey2), 12, (Object) null);
            linkedHashMap2 = new LinkedHashMap();
        } else {
            try {
                Object data2 = bannersDataStoreProvider2.readData(dataStoreKey2, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) data2;
                if (StringsKt.isBlank(str3)) {
                    linkedHashMap2 = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str3) || Intrinsics.areEqual(StringsKt.trim(str3).toString(), "null")) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        try {
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(stringCompanionObject2), BuiltinSerializersKt.serializer(stringCompanionObject2));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls5))) {
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(BooleanCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(IntCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(DoubleCompanionObject.INSTANCE));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                kSerializerMapSerializer2 = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
                            } else {
                                BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) null, false, (Function0) g.a, 6, (Object) null);
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                            Object objDecodeFromString2 = Json.Default.decodeFromString(kSerializerMapSerializer2, str3);
                            Intrinsics.checkNotNull(objDecodeFromString2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                            mapEmptyMap2 = (Map) objDecodeFromString2;
                        } catch (Exception e3) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e3, false, (Function0) new com.braze.support.g(str3), 4, (Object) null);
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                    }
                    Map mutableMap2 = MapsKt.toMutableMap(mapEmptyMap2);
                    Intrinsics.checkNotNull(mutableMap2, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap2 = TypeIntrinsics.asMutableMap(mutableMap2);
                }
            } catch (Exception e4) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e4, false, (Function0) new com.braze.storage.j0(dataStoreKey2), 8, (Object) null);
                linkedHashMap2 = new LinkedHashMap();
            }
        }
        linkedHashMap2.put(trackingId, Boolean.TRUE);
        BannersDataStoreProvider bannersDataStoreProvider3 = this.e;
        DataStoreKey dataStoreKey3 = DataStoreKey.BANNERS_IMPRESSION_MAP;
        if (dataStoreKey3.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.o0(dataStoreKey3), 12, (Object) null);
            return true;
        }
        try {
            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
            try {
                Json.Default r3 = Json.Default;
                r3.getSerializersModule();
                strEncodeToString = r3.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BooleanSerializer.INSTANCE), linkedHashMap2);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e5, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = "{}";
            }
            bannersDataStoreProvider3.writeData(dataStoreKey3, strEncodeToString);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Function0) new com.braze.storage.p0(dataStoreKey3), 8, (Object) null);
            return true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j() throws NoWhenBranchMatchedException {
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = k;
        reentrantLock.lock();
        try {
            List<c> list = CollectionsKt.toList(l);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            for (final c cVar : list) {
                try {
                    KeyEvent.Callback callback = (View) cVar.b.get();
                    if (callback == null) {
                        arrayList.add(cVar);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.q3
                            public final Object invoke() {
                                return com.braze.managers.i.a(cVar);
                            }
                        }, 7, (Object) null);
                    } else if (callback instanceof IBannerView) {
                        ((IBannerView) callback).initBanner(cVar.a);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: lf.r3
                            public final Object invoke() {
                                return com.braze.managers.i.k();
                            }
                        }, 6, (Object) null);
                        arrayList.add(cVar);
                    }
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: lf.s3
                        public final Object invoke() {
                            return com.braze.managers.i.b(cVar);
                        }
                    }, 4, (Object) null);
                    arrayList.add(cVar);
                }
            }
            ReentrantLock reentrantLock2 = k;
            reentrantLock2.lock();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    l.remove((c) it.next());
                }
                Unit unit2 = Unit.INSTANCE;
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l() throws NoWhenBranchMatchedException {
        final long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: lf.k3
            public final Object invoke() {
                return com.braze.managers.i.a(jNowInSeconds);
            }
        }, 6, (Object) null);
        this.e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(jNowInSeconds));
    }

    public static final String b() {
        return "Cached Banners placement IDs are empty. Not refreshing Banners on forced internal call.";
    }

    public static final String c(Banner banner) {
        return "Error converting Banner to JSON: " + banner;
    }

    public static final String d(String str) {
        return "Encountered unexpected exception while parsing stored banner: " + str;
    }

    public static final String g() {
        return "Received blank serialized Banner string from DataStore. Not parsing.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: lf.t3
            public final Object invoke() {
                return com.braze.managers.i.i();
            }
        }, 6, (Object) null);
        this.e.clearData(DataStoreKey.BANNERS_IMPRESSION_MAP);
        f.a();
    }

    public static final String c(List list) {
        return "Added " + list.size() + " new Banners to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean b(final List list) throws NoWhenBranchMatchedException {
        String trackingId;
        Object next;
        Intrinsics.checkNotNullParameter(list, "ids");
        if (this.g.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.u3
                public final Object invoke() {
                    return com.braze.managers.i.a(this.a);
                }
            }, 7, (Object) null);
            return false;
        }
        if (list.size() > this.c.p()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.v3
                public final Object invoke() {
                    return com.braze.managers.i.a(this.a, list);
                }
            }, 7, (Object) null);
        }
        this.g.incrementAndGet();
        List<String> listTake = CollectionsKt.take(list, this.c.p());
        Intrinsics.checkNotNullParameter(listTake, "ids");
        ArrayList arrayList = new ArrayList();
        for (String str : listTake) {
            Iterator it = this.f.iterator();
            do {
                trackingId = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Banner) next).getPlacementId(), str));
            Banner banner = (Banner) next;
            if (banner != null) {
                trackingId = banner.getTrackingId();
            }
            arrayList.add(new Pair(str, trackingId));
        }
        this.d.a(arrayList);
        return true;
    }

    public static final void a(i iVar, com.braze.events.internal.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "it");
        if (qVar.a instanceof com.braze.requests.a) {
            iVar.g.decrementAndGet();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(i iVar, com.braze.events.internal.c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "it");
        iVar.l();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(i iVar, com.braze.events.internal.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "it");
        ((com.braze.events.d) iVar.b).b(bVar, com.braze.events.internal.b.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(i iVar, final BrazeUserChangeEvent brazeUserChangeEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUserChangeEvent, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) iVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.i3
            public final Object invoke() {
                return com.braze.managers.i.a(brazeUserChangeEvent);
            }
        }, 7, (Object) null);
        iVar.j();
        BrazeLogger.brazelog$default(brazeLogger, (Object) iVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.j3
            public final Object invoke() {
                return com.braze.managers.i.b(brazeUserChangeEvent);
            }
        }, 7, (Object) null);
    }

    public static final String b(Banner banner) {
        return "Not logging a Banner impression for Banner " + banner + ". The Banner already had an impression logged in the current session";
    }

    public static final String a(BrazeUserChangeEvent brazeUserChangeEvent) {
        return "Updating banners because of user change to " + brazeUserChangeEvent.getCurrentUserId() + ".";
    }

    public static final String b(c cVar) {
        return "Error checking banner visibility for " + cVar.a() + ".Removing banner from visibility monitoring.";
    }

    public final void a() {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            List mutableList = CollectionsKt.toMutableList(n);
            reentrantLock.unlock();
            if (mutableList.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.n3
                    public final Object invoke() {
                        return com.braze.managers.i.b();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.o3
                    public final Object invoke() {
                        return com.braze.managers.i.c();
                    }
                }, 7, (Object) null);
                b(mutableList);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(i iVar) {
        return "Not refreshing Banners since another " + iVar.g.get() + " request is currently in-flight.";
    }

    public static final String a(i iVar, List list) {
        return "The number of Banner placements requested exceeds the maximum allowed by the server. The server allows a maximum of " + iVar.c.p() + " placements, but " + list.size() + " were requested. Truncating request to fit.\nPlacements that will be requested: " + CollectionsKt.take(list, iVar.c.p()) + "\nTruncated placements not requested: " + list.subList(iVar.c.p(), list.size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final BannersUpdatedEvent a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "bannerData");
        Banner.Companion.getClass();
        Intrinsics.checkNotNullParameter(jSONObject, "bannersJson");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            Banner bannerA = Banner.Companion.a(jSONObject.optJSONObject(itKeys.next()));
            if (bannerA != null) {
                arrayList.add(bannerA);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Banner) obj).getIsTestSend()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List<Banner> list = (List) pair.component1();
        List list2 = (List) pair.component2();
        for (Banner banner : list) {
            i.put(banner.getPlacementId(), banner);
        }
        this.f = list2;
        ArrayList<Banner> arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            if (!((Banner) obj2).isExpired()) {
                arrayList4.add(obj2);
            }
        }
        final ArrayList arrayList5 = new ArrayList();
        for (final Banner banner2 : arrayList4) {
            try {
                JSONObject key = banner2.getKey();
                string = key == null ? key.toString() : JSONObjectInstrumentation.toString(key);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: lf.l3
                    public final Object invoke() {
                        return com.braze.managers.i.c(banner2);
                    }
                }, 4, (Object) null);
                string = null;
            }
            if (string != null) {
                arrayList5.add(string);
            }
        }
        BannersDataStoreProvider bannersDataStoreProvider = this.e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new com.braze.storage.m0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), arrayList5);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = arrayList5 instanceof Map ? "{}" : "[]";
                }
                bannersDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
            } catch (Exception e3) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e3, false, (Function0) new com.braze.storage.n0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.m3
            public final Object invoke() {
                return com.braze.managers.i.c(arrayList5);
            }
        }, 7, (Object) null);
        j();
        List list3 = this.f;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList6.add(((Banner) it.next()).deepcopy$android_sdk_base_release());
        }
        return new BannersUpdatedEvent(arrayList6);
    }

    public static final String f() {
        return "Did not find stored Banners in DataStore.";
    }

    public static final String a(long j2) {
        return "Updating last Banners refresh time: " + j2;
    }

    public static final String a(List list) {
        return "Loaded " + list.size() + " banners from DataStore.";
    }

    public static final String a(c cVar) {
        return "Banner " + cVar.a() + " removed because view is null";
    }
}
