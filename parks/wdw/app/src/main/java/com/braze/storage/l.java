package com.braze.storage;

import android.content.Context;
import com.braze.enums.CardKey;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.models.cards.Card;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class l implements ICardStorageProvider {
    public static final Set k = SetsKt.setOf(new String[]{CardKey.VIEWED.getKey(), CardKey.DISMISSED.getKey()});
    public final String a;
    public final com.braze.managers.q b;
    public final ContentCardsDataStoreProvider c;
    public long d;
    public long e;
    public final LinkedHashSet f;
    public final LinkedHashSet g;
    public final LinkedHashSet h;
    public Map i;
    public final com.braze.analytics.a j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public l(Context context, String str, String str2, com.braze.managers.q qVar, final String str3) throws NoWhenBranchMatchedException {
        List arrayList;
        List listEmptyList;
        List arrayList2;
        List listEmptyList2;
        List arrayList3;
        List listEmptyList3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(str3, "currentSdkVersion");
        this.a = str;
        this.b = qVar;
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = new ContentCardsDataStoreProvider(context, str, str2);
        this.c = contentCardsDataStoreProvider;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f = linkedHashSet;
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.i = new LinkedHashMap();
        this.j = new com.braze.analytics.a();
        c();
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = contentCardsDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) data;
                if (StringsKt.isBlank(str4)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str4) || Intrinsics.areEqual(StringsKt.trim(str4).toString(), "null")) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            Json.Default r0 = Json.Default;
                            r0.getSerializersModule();
                            listEmptyList = (List) r0.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str4);
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.f(str4), 4, (Object) null);
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.toMutableList(listEmptyList);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new g0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        linkedHashSet.addAll(arrayList);
        LinkedHashSet linkedHashSet2 = this.h;
        ContentCardsDataStoreProvider contentCardsDataStoreProvider2 = this.c;
        DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
        if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey2), 12, (Object) null);
            arrayList2 = new ArrayList();
        } else {
            try {
                Object data2 = contentCardsDataStoreProvider2.readData(dataStoreKey2, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) data2;
                if (StringsKt.isBlank(str5)) {
                    arrayList2 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str5) || Intrinsics.areEqual(StringsKt.trim(str5).toString(), "null")) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        try {
                            Json.Default r1 = Json.Default;
                            r1.getSerializersModule();
                            listEmptyList2 = (List) r1.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str5);
                        } catch (Exception e3) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e3, false, (Function0) new com.braze.support.f(str5), 4, (Object) null);
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                    }
                    arrayList2 = CollectionsKt.toMutableList(listEmptyList2);
                }
            } catch (Exception e4) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e4, false, (Function0) new g0(dataStoreKey2), 8, (Object) null);
                arrayList2 = new ArrayList();
            }
        }
        linkedHashSet2.addAll(arrayList2);
        LinkedHashSet linkedHashSet3 = this.g;
        ContentCardsDataStoreProvider contentCardsDataStoreProvider3 = this.c;
        DataStoreKey dataStoreKey3 = DataStoreKey.TEST_CARDS;
        if (dataStoreKey3.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey3), 12, (Object) null);
            arrayList3 = new ArrayList();
        } else {
            try {
                Object data3 = contentCardsDataStoreProvider3.readData(dataStoreKey3, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) data3;
                if (StringsKt.isBlank(str6)) {
                    arrayList3 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str6) || Intrinsics.areEqual(StringsKt.trim(str6).toString(), "null")) {
                        listEmptyList3 = CollectionsKt.emptyList();
                    } else {
                        try {
                            Json.Default r2 = Json.Default;
                            r2.getSerializersModule();
                            listEmptyList3 = (List) r2.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str6);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e5, false, (Function0) new com.braze.support.f(str6), 4, (Object) null);
                            listEmptyList3 = CollectionsKt.emptyList();
                        }
                    }
                    arrayList3 = CollectionsKt.toMutableList(listEmptyList3);
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Function0) new g0(dataStoreKey3), 8, (Object) null);
                arrayList3 = new ArrayList();
            }
        }
        linkedHashSet3.addAll(arrayList3);
        ContentCardsDataStoreProvider contentCardsDataStoreProvider4 = this.c;
        DataStoreKey dataStoreKey4 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        Object data4 = contentCardsDataStoreProvider4.readData(dataStoreKey4, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type kotlin.String");
        final String str7 = (String) data4;
        if (!Intrinsics.areEqual(str3, str7)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.e3
                public final Object invoke() {
                    return com.braze.storage.l.a(str7, str3);
                }
            }, 6, (Object) null);
            this.c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
            this.c.writeData(dataStoreKey4, str3);
        }
        Object data5 = this.c.readData(DataStoreKey.LAST_CARD_UPDATED_AT, 0L);
        Intrinsics.checkNotNull(data5, "null cannot be cast to non-null type kotlin.Long");
        this.d = ((Long) data5).longValue();
        Object data6 = this.c.readData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
        Intrinsics.checkNotNull(data6, "null cannot be cast to non-null type kotlin.Long");
        this.e = ((Long) data6).longValue();
    }

    public static final String a(String str, String str2) {
        return "Detected SDK update from '" + str + "' -> '" + str2 + "'. Clearing config update time.";
    }

    public static final String b(JSONObject jSONObject) {
        return "Server card json: " + jSONObject;
    }

    public static final String c(JSONObject jSONObject) {
        return "Cached card json: " + jSONObject;
    }

    public static final String d() {
        return "The server card received is older than the cached card. Not updating the cached card.";
    }

    public static final String e(JSONObject jSONObject) {
        return "Server card has expired already. Not adding card to storage. Server card: " + jSONObject;
    }

    public static final String g(String str) {
        return "Card not present in storage for id: " + str;
    }

    public static final String h(String str) {
        return "Failed to read card json from storage. Json: " + str;
    }

    public static final String j(String str) {
        return "Removing card from test cache: " + str;
    }

    public static final String k(String str) {
        return "Removing card from storage with id: " + str;
    }

    public static final String l(String str) {
        return "Server card is marked as removed. Removing from card storage with id: " + str;
    }

    public static final String m(String str) {
        return "Server card is marked as dismissed. Adding to dismissed cached and removing from card storage with id: " + str;
    }

    public static final String n(String str) {
        return "Can't update card field. Json cannot be parsed from disk or is not present. Id: " + str;
    }

    public static final String o(String str) {
        return "Removing card from storage with id: " + str;
    }

    public static final String p(String str) {
        return "Writing card to storage with id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject f(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "cardId");
        final String str2 = (String) this.i.get(str);
        if (str2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.h3
                public final Object invoke() {
                    return com.braze.storage.l.g(str);
                }
            }, 7, (Object) null);
            return null;
        }
        try {
            return new JSONObject(str2);
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.i3
                public final Object invoke() {
                    return com.braze.storage.l.h(str2);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(final String str) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(str, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.j3
            public final Object invoke() {
                return com.braze.storage.l.j(str);
            }
        }, 6, (Object) null);
        LinkedHashSet linkedHashSet = this.g;
        linkedHashSet.remove(str);
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List list = CollectionsKt.toList(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
            }
            contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsClicked(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "cardId");
        a(str, CardKey.CLICKED);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsDismissed(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "cardId");
        a(str);
        a(str, (JSONObject) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsViewed(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "cardId");
        a(str, CardKey.VIEWED);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsVisuallyRead(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "cardId");
        a(str, CardKey.READ);
    }

    public static final String c(String str) {
        return "Adding card to test cache: " + str;
    }

    public static final String d(JSONObject jSONObject) {
        return "Server card was locally dismissed already. Not adding card to storage. Server card: " + jSONObject;
    }

    public static final String e() {
        return "Input user id was null. Defaulting to the empty user id";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final JSONObject jSONObject) throws JSONException, NoWhenBranchMatchedException {
        JSONObject jSONObject2;
        String strEncodeToString;
        Set set = CollectionsKt.toSet(this.f);
        Set set2 = CollectionsKt.toSet(this.h);
        final String string = jSONObject.getString(CardKey.ID.getKey());
        Intrinsics.checkNotNull(string);
        final JSONObject jSONObjectF = f(string);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.r2
            public final Object invoke() {
                return com.braze.storage.l.b(jSONObject);
            }
        }, 7, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.s2
            public final Object invoke() {
                return com.braze.storage.l.c(jSONObjectF);
            }
        }, 7, (Object) null);
        Intrinsics.checkNotNullParameter(jSONObject, "serverCard");
        if (jSONObjectF != null) {
            String key = CardKey.CREATED.getKey();
            if (jSONObjectF.has(key) && jSONObject.has(key) && jSONObjectF.getLong(key) > jSONObject.getLong(key)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ag.t2
                    public final Object invoke() {
                        return com.braze.storage.l.d();
                    }
                }, 6, (Object) null);
                return;
            }
        }
        CardKey cardKey = CardKey.REMOVED;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        String key2 = cardKey.getKey();
        if (jSONObject.has(key2) ? jSONObject.getBoolean(key2) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.u2
                public final Object invoke() {
                    return com.braze.storage.l.l(string);
                }
            }, 7, (Object) null);
            Intrinsics.checkNotNullParameter(string, "cardId");
            this.f.remove(string);
            ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List list = CollectionsKt.toList(this.f);
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        Json.Default r0 = Json.Default;
                        r0.getSerializersModule();
                        strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                    } catch (Exception e) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                        strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                    }
                    contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
                }
            }
            i(string);
            a(string, (JSONObject) null);
            return;
        }
        if (set.contains(string)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.v2
                public final Object invoke() {
                    return com.braze.storage.l.d(jSONObject);
                }
            }, 7, (Object) null);
            return;
        }
        if (set2.contains(string)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.w2
                public final Object invoke() {
                    return com.braze.storage.l.e(jSONObject);
                }
            }, 7, (Object) null);
            return;
        }
        CardKey cardKey2 = CardKey.DISMISSED;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(cardKey2, "cardKey");
        String key3 = cardKey2.getKey();
        if (jSONObject.has(key3) ? jSONObject.getBoolean(key3) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.y2
                public final Object invoke() {
                    return com.braze.storage.l.m(string);
                }
            }, 7, (Object) null);
            a(string);
            a(string, (JSONObject) null);
            return;
        }
        Intrinsics.checkNotNullParameter(jSONObject, "serverCard");
        if (jSONObjectF == null) {
            jSONObject2 = jSONObject;
        } else {
            jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObjectF.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObjectF.get(next));
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                if (k.contains(next2)) {
                    jSONObject2.put(next2, jSONObjectF.getBoolean(next2) || jSONObject.getBoolean(next2));
                } else {
                    jSONObject2.put(next2, jSONObject.get(next2));
                }
            }
        }
        a(string, jSONObject2);
        CardKey cardKey3 = CardKey.IS_TEST;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(cardKey3, "cardKey");
        String key4 = cardKey3.getKey();
        if (jSONObject.has(key4) ? jSONObject.getBoolean(key4) : false) {
            b(string);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final String str) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(str, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.b3
            public final Object invoke() {
                return com.braze.storage.l.c(str);
            }
        }, 6, (Object) null);
        LinkedHashSet linkedHashSet = this.g;
        linkedHashSet.add(str);
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List list = CollectionsKt.toList(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
            }
            contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String d(String str) {
        return "Failed to parse card JSON, skipping: " + str;
    }

    public static final String e(String str) {
        return "Deleting expired card from storage with id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        Iterable<String> arrayList;
        List listEmptyList;
        l lVar;
        Pair pair;
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = contentCardsDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new g0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (final String str2 : arrayList) {
            try {
                pair = TuplesKt.to(new JSONObject(str2).getString(CardKey.ID.getKey()), str2);
                lVar = this;
            } catch (JSONException e3) {
                lVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) lVar, BrazeLogger.Priority.E, (Throwable) e3, false, new Function0() { // from class: ag.g3
                    public final Object invoke() {
                        return com.braze.storage.l.d(str2);
                    }
                }, 4, (Object) null);
                pair = null;
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
            this = lVar;
        }
        this.i = MapsKt.toMutableMap(MapsKt.toMap(arrayList2));
    }

    public static final String b() {
        return "Clearing content card storage.";
    }

    public final ContentCardsUpdatedEvent a(com.braze.models.response.c cVar, String str) {
        final l lVar;
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(cVar, "contentCardsResponse");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (str == null) {
            lVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) lVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.n2
                public final Object invoke() {
                    return com.braze.storage.l.e();
                }
            }, 7, (Object) null);
            objectRef.element = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            lVar = this;
        }
        if (!Intrinsics.areEqual(lVar.a, objectRef.element)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) lVar, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ag.o2
                public final Object invoke() {
                    return com.braze.storage.l.a(objectRef, lVar);
                }
            }, 6, (Object) null);
            return null;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ag.p2
            public final Object invoke() {
                return com.braze.storage.l.a(objectRef);
            }
        }, 6, (Object) null);
        Intrinsics.checkNotNullParameter(cVar, "contentCardsResponse");
        long j = cVar.a;
        if (j != -1) {
            this.d = j;
            this.c.writeData(DataStoreKey.LAST_CARD_UPDATED_AT, Long.valueOf(j));
        }
        long j2 = cVar.b;
        if (j2 != -1) {
            this.e = j2;
            this.c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, Long.valueOf(j2));
        }
        this.c.writeData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, Long.valueOf(DateTimeUtils.nowInSeconds()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArray = cVar.d;
        if (jSONArray != null && jSONArray.length() != 0) {
            for (JSONObject jSONObject : SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new j(jSONArray)), new k(jSONArray))) {
                a(jSONObject);
                String string = jSONObject.getString(CardKey.ID.getKey());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                linkedHashSet.add(string);
            }
        }
        if (cVar.c) {
            Intrinsics.checkNotNullParameter(linkedHashSet, "cardIdsToRetain");
            this.f.retainAll(linkedHashSet);
            ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List list = CollectionsKt.toList(this.f);
            String strEncodeToString2 = "[]";
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        Json.Default r0 = Json.Default;
                        r0.getSerializersModule();
                        strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                    } catch (Exception e) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                        strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                    }
                    contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
                }
            }
            Intrinsics.checkNotNullParameter(linkedHashSet, "cardIdsToRetain");
            LinkedHashSet linkedHashSet2 = this.h;
            linkedHashSet2.retainAll(linkedHashSet);
            ContentCardsDataStoreProvider contentCardsDataStoreProvider2 = this.c;
            DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
            List list2 = CollectionsKt.toList(linkedHashSet2);
            if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        strEncodeToString2 = r1.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list2);
                    } catch (Exception e3) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e3, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                        if ((list2 instanceof Map) || !(list2 instanceof List)) {
                            strEncodeToString2 = "{}";
                        }
                    }
                    contentCardsDataStoreProvider2.writeData(dataStoreKey2, strEncodeToString2);
                } catch (Exception e4) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e4, false, (Function0) new n0(dataStoreKey2), 8, (Object) null);
                }
            }
            linkedHashSet.addAll(this.g);
            a(linkedHashSet);
        }
        return a(false);
    }

    public static final String a(Ref.ObjectRef objectRef, l lVar) {
        return "The received cards are for user " + objectRef.element + " and the current user is " + lVar.a + " , the cards will be discarded and no changes will be made.";
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return "Updating offline Content Cards for user with id: " + objectRef.element;
    }

    public final ContentCardsUpdatedEvent a(boolean z) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        List listA = com.braze.models.h.a(jSONArray, this.b, this, this.j);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA) {
            if (((Card) obj).isExpired()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            a((Card) it2.next());
        }
        String str = this.a;
        Object data = this.c.readData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, 0L);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Long");
        return new ContentCardsUpdatedEvent(list2, str, ((Long) data).longValue(), z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(Card card) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(card, "card");
        final String id = card.getId();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.f3
            public final Object invoke() {
                return com.braze.storage.l.e(id);
            }
        }, 7, (Object) null);
        a(id, (JSONObject) null);
        Intrinsics.checkNotNullParameter(id, "cardId");
        this.h.add(id);
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.EXPIRED_CARDS;
        List list = CollectionsKt.toList(this.h);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    Json.Default r0 = Json.Default;
                    r0.getSerializersModule();
                    strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                    strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
                }
                contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
            }
        }
        i(id);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, final CardKey cardKey) throws NoWhenBranchMatchedException {
        final Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(str, "cardId");
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(bool, "value");
        JSONObject jSONObjectF = f(str);
        if (jSONObjectF == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.m2
                public final Object invoke() {
                    return com.braze.storage.l.n(str);
                }
            }, 7, (Object) null);
            return;
        }
        try {
            jSONObjectF.put(cardKey.getKey(), bool);
            a(str, jSONObjectF);
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.x2
                public final Object invoke() {
                    return com.braze.storage.l.a(bool, cardKey);
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(Object obj, CardKey cardKey) {
        return "Failed to update card json field to " + obj + " with key: " + cardKey;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, JSONObject jSONObject) throws NoWhenBranchMatchedException {
        l lVar;
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(str, "cardId");
        if (jSONObject == null) {
            lVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) lVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.c3
                public final Object invoke() {
                    return com.braze.storage.l.o(str);
                }
            }, 7, (Object) null);
            lVar.i.remove(str);
        } else {
            lVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) lVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.d3
                public final Object invoke() {
                    return com.braze.storage.l.p(str);
                }
            }, 7, (Object) null);
            lVar.i.put(str, JSONObjectInstrumentation.toString(jSONObject));
        }
        List list = CollectionsKt.toList(lVar.i.values());
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = lVar.c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
            }
            contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(str, "cardId");
        this.f.add(str);
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        List list = CollectionsKt.toList(this.f);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
            }
            contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final LinkedHashSet linkedHashSet) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(linkedHashSet, "cardIdsToRetain");
        final Set setKeySet = this.i.keySet();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.z2
            public final Object invoke() {
                return com.braze.storage.l.a(linkedHashSet, setKeySet);
            }
        }, 7, (Object) null);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!linkedHashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (final String str : arrayList) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.a3
                public final Object invoke() {
                    return com.braze.storage.l.k(str);
                }
            }, 7, (Object) null);
            this.i.remove(str);
        }
        List list = CollectionsKt.toList(this.i.values());
        ContentCardsDataStoreProvider contentCardsDataStoreProvider = this.c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), list);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                strEncodeToString = (!(list instanceof Map) && (list instanceof List)) ? "[]" : "{}";
            }
            contentCardsDataStoreProvider.writeData(dataStoreKey, strEncodeToString);
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(Set set, Set set2) {
        return "Retaining card ids: " + set + " among cached card ids: " + set2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.q2
            public final Object invoke() {
                return com.braze.storage.l.b();
            }
        }, 7, (Object) null);
        this.i.clear();
        this.h.clear();
        this.c.clearAllData();
    }
}
