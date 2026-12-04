package com.braze.storage;

import android.content.Context;
import com.braze.enums.CardKey;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.models.cards.Card;
import com.braze.storage.p;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.collections.U;
import kotlin.jvm.internal.N;
import lb.W0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p implements ICardStorageProvider {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Set f15251k = U.g(new String[]{CardKey.VIEWED.getKey(), CardKey.DISMISSED.getKey()});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.managers.r f15253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f15254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f15257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f15258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f15259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map f15260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.braze.analytics.a f15261j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public p(Context context, String str, String str2, com.braze.managers.r rVar, final String str3) throws NoWhenBranchMatchedException {
        List arrayList;
        List listK;
        List arrayList2;
        List listK2;
        List arrayList3;
        List listK3;
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "userId");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        kotlin.jvm.internal.t.f(str3, "currentSdkVersion");
        this.f15252a = str;
        this.f15253b = rVar;
        m mVar = new m(context, str, str2);
        this.f15254c = mVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f15257f = linkedHashSet;
        this.f15258g = new LinkedHashSet();
        this.f15259h = new LinkedHashSet();
        this.f15260i = new LinkedHashMap();
        this.f15261j = new com.braze.analytics.a();
        c();
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = mVar.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) data;
                if (Ua.s.i0(str4)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str4) || kotlin.jvm.internal.t.a(Ua.s.d1(str4).toString(), "null")) {
                        listK = kotlin.collections.q.k();
                    } else {
                        try {
                            mb.b.a aVar = mb.b.d;
                            aVar.d();
                            listK = (List) aVar.a(new lb.f(W0.a), str4);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.e(str4), 4, (Object) null);
                            listK = kotlin.collections.q.k();
                        }
                    }
                    arrayList = kotlin.collections.q.e1(listK);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        linkedHashSet.addAll(arrayList);
        LinkedHashSet linkedHashSet2 = this.f15259h;
        m mVar2 = this.f15254c;
        DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
        if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey2), 12, (Object) null);
            arrayList2 = new ArrayList();
        } else {
            try {
                Object data2 = mVar2.readData(dataStoreKey2, "");
                kotlin.jvm.internal.t.d(data2, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) data2;
                if (Ua.s.i0(str5)) {
                    arrayList2 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str5) || kotlin.jvm.internal.t.a(Ua.s.d1(str5).toString(), "null")) {
                        listK2 = kotlin.collections.q.k();
                    } else {
                        try {
                            mb.b.a aVar2 = mb.b.d;
                            aVar2.d();
                            listK2 = (List) aVar2.a(new lb.f(W0.a), str5);
                        } catch (Exception e7) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) new com.braze.support.e(str5), 4, (Object) null);
                            listK2 = kotlin.collections.q.k();
                        }
                    }
                    arrayList2 = kotlin.collections.q.e1(listK2);
                }
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new i0(dataStoreKey2), 8, (Object) null);
                arrayList2 = new ArrayList();
            }
        }
        linkedHashSet2.addAll(arrayList2);
        LinkedHashSet linkedHashSet3 = this.f15258g;
        m mVar3 = this.f15254c;
        DataStoreKey dataStoreKey3 = DataStoreKey.TEST_CARDS;
        if (dataStoreKey3.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey3), 12, (Object) null);
            arrayList3 = new ArrayList();
        } else {
            try {
                Object data3 = mVar3.readData(dataStoreKey3, "");
                kotlin.jvm.internal.t.d(data3, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) data3;
                if (Ua.s.i0(str6)) {
                    arrayList3 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str6) || kotlin.jvm.internal.t.a(Ua.s.d1(str6).toString(), "null")) {
                        listK3 = kotlin.collections.q.k();
                    } else {
                        try {
                            mb.b.a aVar3 = mb.b.d;
                            aVar3.d();
                            listK3 = (List) aVar3.a(new lb.f(W0.a), str6);
                        } catch (Exception e9) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) new com.braze.support.e(str6), 4, (Object) null);
                            listK3 = kotlin.collections.q.k();
                        }
                    }
                    arrayList3 = kotlin.collections.q.e1(listK3);
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new i0(dataStoreKey3), 8, (Object) null);
                arrayList3 = new ArrayList();
            }
        }
        linkedHashSet3.addAll(arrayList3);
        m mVar4 = this.f15254c;
        DataStoreKey dataStoreKey4 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        Object data4 = mVar4.readData(dataStoreKey4, "");
        kotlin.jvm.internal.t.d(data4, "null cannot be cast to non-null type kotlin.String");
        final String str7 = (String) data4;
        if (!kotlin.jvm.internal.t.a(str3, str7)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.y2
                public final Object invoke() {
                    return p.a(str7, str3);
                }
            }, 6, (Object) null);
            this.f15254c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
            this.f15254c.writeData(dataStoreKey4, str3);
        }
        Object data5 = this.f15254c.readData(DataStoreKey.LAST_CARD_UPDATED_AT, 0L);
        kotlin.jvm.internal.t.d(data5, "null cannot be cast to non-null type kotlin.Long");
        this.f15255d = ((Long) data5).longValue();
        Object data6 = this.f15254c.readData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
        kotlin.jvm.internal.t.d(data6, "null cannot be cast to non-null type kotlin.Long");
        this.f15256e = ((Long) data6).longValue();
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
        kotlin.jvm.internal.t.f(str, "cardId");
        final String str2 = (String) this.f15260i.get(str);
        if (str2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.D2
                public final Object invoke() {
                    return p.g(str);
                }
            }, 7, (Object) null);
            return null;
        }
        try {
            return new JSONObject(str2);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.E2
                public final Object invoke() {
                    return p.h(str2);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(final String str) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(str, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.B2
            public final Object invoke() {
                return p.j(str);
            }
        }, 6, (Object) null);
        LinkedHashSet linkedHashSet = this.f15258g;
        linkedHashSet.remove(str);
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List listC1 = kotlin.collections.q.c1(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            mVar.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsClicked(String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "cardId");
        a(str, CardKey.CLICKED);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsDismissed(String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "cardId");
        a(str);
        a(str, (JSONObject) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsViewed(String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "cardId");
        a(str, CardKey.VIEWED);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsVisuallyRead(String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "cardId");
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
        String strB;
        Set setG1 = kotlin.collections.q.g1(this.f15257f);
        Set setG2 = kotlin.collections.q.g1(this.f15259h);
        final String string = jSONObject.getString(CardKey.ID.getKey());
        kotlin.jvm.internal.t.c(string);
        final JSONObject jSONObjectF = f(string);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.o2
            public final Object invoke() {
                return p.b(jSONObject);
            }
        }, 7, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.p2
            public final Object invoke() {
                return p.c(jSONObjectF);
            }
        }, 7, (Object) null);
        kotlin.jvm.internal.t.f(jSONObject, "serverCard");
        if (jSONObjectF != null) {
            String key = CardKey.CREATED.getKey();
            if (jSONObjectF.has(key) && jSONObject.has(key) && jSONObjectF.getLong(key) > jSONObject.getLong(key)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.q2
                    public final Object invoke() {
                        return p.d();
                    }
                }, 6, (Object) null);
                return;
            }
        }
        CardKey cardKey = CardKey.REMOVED;
        kotlin.jvm.internal.t.f(jSONObject, "json");
        kotlin.jvm.internal.t.f(cardKey, "cardKey");
        String key2 = cardKey.getKey();
        if (jSONObject.has(key2) ? jSONObject.getBoolean(key2) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.r2
                public final Object invoke() {
                    return p.l(string);
                }
            }, 7, (Object) null);
            kotlin.jvm.internal.t.f(string, "cardId");
            this.f15257f.remove(string);
            m mVar = this.f15254c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List listC1 = kotlin.collections.q.c1(this.f15257f);
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar = mb.b.d;
                        aVar.d();
                        strB = aVar.b(new lb.f(W0.a), listC1);
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                    }
                    mVar.writeData(dataStoreKey, strB);
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
                }
            }
            i(string);
            a(string, (JSONObject) null);
            return;
        }
        if (setG1.contains(string)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.t2
                public final Object invoke() {
                    return p.d(jSONObject);
                }
            }, 7, (Object) null);
            return;
        }
        if (setG2.contains(string)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.u2
                public final Object invoke() {
                    return p.e(jSONObject);
                }
            }, 7, (Object) null);
            return;
        }
        CardKey cardKey2 = CardKey.DISMISSED;
        kotlin.jvm.internal.t.f(jSONObject, "json");
        kotlin.jvm.internal.t.f(cardKey2, "cardKey");
        String key3 = cardKey2.getKey();
        if (jSONObject.has(key3) ? jSONObject.getBoolean(key3) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.v2
                public final Object invoke() {
                    return p.m(string);
                }
            }, 7, (Object) null);
            a(string);
            a(string, (JSONObject) null);
            return;
        }
        kotlin.jvm.internal.t.f(jSONObject, "serverCard");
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
                if (f15251k.contains(next2)) {
                    jSONObject2.put(next2, jSONObjectF.getBoolean(next2) || jSONObject.getBoolean(next2));
                } else {
                    jSONObject2.put(next2, jSONObject.get(next2));
                }
            }
        }
        a(string, jSONObject2);
        CardKey cardKey3 = CardKey.IS_TEST;
        kotlin.jvm.internal.t.f(jSONObject, "json");
        kotlin.jvm.internal.t.f(cardKey3, "cardKey");
        String key4 = cardKey3.getKey();
        if (jSONObject.has(key4) ? jSONObject.getBoolean(key4) : false) {
            b(string);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final String str) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(str, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.w2
            public final Object invoke() {
                return p.c(str);
            }
        }, 6, (Object) null);
        LinkedHashSet linkedHashSet = this.f15258g;
        linkedHashSet.add(str);
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List listC1 = kotlin.collections.q.c1(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            mVar.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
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
        List listK;
        p pVar;
        za.q qVarA;
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = mVar.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || kotlin.jvm.internal.t.a(Ua.s.d1(str).toString(), "null")) {
                        listK = kotlin.collections.q.k();
                    } else {
                        try {
                            mb.b.a aVar = mb.b.d;
                            aVar.d();
                            listK = (List) aVar.a(new lb.f(W0.a), str);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                            listK = kotlin.collections.q.k();
                        }
                    }
                    arrayList = kotlin.collections.q.e1(listK);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (final String str2 : arrayList) {
            try {
                qVarA = za.w.a(new JSONObject(str2).getString(CardKey.ID.getKey()), str2);
                pVar = this;
            } catch (JSONException e7) {
                pVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: b3.C2
                    public final Object invoke() {
                        return p.d(str2);
                    }
                }, 4, (Object) null);
                qVarA = null;
            }
            if (qVarA != null) {
                arrayList2.add(qVarA);
            }
            this = pVar;
        }
        this.f15260i = M.u(M.q(arrayList2));
    }

    public static final String b() {
        return "Clearing content card storage.";
    }

    public final ContentCardsUpdatedEvent a(com.braze.models.response.c cVar, String str) {
        final p pVar;
        String strB;
        kotlin.jvm.internal.t.f(cVar, "contentCardsResponse");
        final N n5 = new N();
        n5.a = str;
        if (str == null) {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.i2
                public final Object invoke() {
                    return p.e();
                }
            }, 7, (Object) null);
            n5.a = "";
        } else {
            pVar = this;
        }
        if (!kotlin.jvm.internal.t.a(pVar.f15252a, n5.a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.j2
                public final Object invoke() {
                    return p.a(n5, pVar);
                }
            }, 6, (Object) null);
            return null;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.k2
            public final Object invoke() {
                return p.a(n5);
            }
        }, 6, (Object) null);
        kotlin.jvm.internal.t.f(cVar, "contentCardsResponse");
        long j5 = cVar.f14844a;
        if (j5 != -1) {
            this.f15255d = j5;
            this.f15254c.writeData(DataStoreKey.LAST_CARD_UPDATED_AT, Long.valueOf(j5));
        }
        long j6 = cVar.f14845b;
        if (j6 != -1) {
            this.f15256e = j6;
            this.f15254c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, Long.valueOf(j6));
        }
        this.f15254c.writeData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, Long.valueOf(DateTimeUtils.nowInSeconds()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArray = cVar.f14847d;
        if (jSONArray != null && jSONArray.length() != 0) {
            for (JSONObject jSONObject : Ta.m.I(Ta.m.y(kotlin.collections.q.Y(Pa.f.k(0, jSONArray.length())), new n(jSONArray)), new o(jSONArray))) {
                a(jSONObject);
                String string = jSONObject.getString(CardKey.ID.getKey());
                kotlin.jvm.internal.t.e(string, "getString(...)");
                linkedHashSet.add(string);
            }
        }
        if (cVar.f14846c) {
            kotlin.jvm.internal.t.f(linkedHashSet, "cardIdsToRetain");
            this.f15257f.retainAll(linkedHashSet);
            m mVar = this.f15254c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List listC1 = kotlin.collections.q.c1(this.f15257f);
            String strB2 = "[]";
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar = mb.b.d;
                        aVar.d();
                        strB = aVar.b(new lb.f(W0.a), listC1);
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                    }
                    mVar.writeData(dataStoreKey, strB);
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
                }
            }
            kotlin.jvm.internal.t.f(linkedHashSet, "cardIdsToRetain");
            LinkedHashSet linkedHashSet2 = this.f15259h;
            linkedHashSet2.retainAll(linkedHashSet);
            m mVar2 = this.f15254c;
            DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
            List listC2 = kotlin.collections.q.c1(linkedHashSet2);
            if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar2 = mb.b.d;
                        aVar2.d();
                        strB2 = aVar2.b(new lb.f(W0.a), listC2);
                    } catch (Exception e7) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        if ((listC2 instanceof Map) || listC2 == null) {
                            strB2 = "{}";
                        }
                    }
                    mVar2.writeData(dataStoreKey2, strB2);
                } catch (Exception e8) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new p0(dataStoreKey2), 8, (Object) null);
                }
            }
            linkedHashSet.addAll(this.f15258g);
            a(linkedHashSet);
        }
        return a(false, (Long) null);
    }

    public static final String a(N n5, p pVar) {
        return "The received cards are for user " + n5.a + " and the current user is " + pVar.f15252a + " , the cards will be discarded and no changes will be made.";
    }

    public static final String a(N n5) {
        return "Updating offline Content Cards for user with id: " + n5.a;
    }

    public final ContentCardsUpdatedEvent a(boolean z4, Long l5) {
        long jLongValue;
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f15260i.values().iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        List listA = com.braze.models.h.a(jSONArray, this.f15253b, this, this.f15261j);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA) {
            if (((Card) obj).isExpired()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        za.q qVar = new za.q(arrayList, arrayList2);
        List list = (List) qVar.a();
        List list2 = (List) qVar.b();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            a((Card) it2.next());
        }
        String str = this.f15252a;
        if (l5 != null) {
            jLongValue = l5.longValue();
        } else {
            Object data = this.f15254c.readData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, 0L);
            kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.Long");
            jLongValue = ((Long) data).longValue();
        }
        return new ContentCardsUpdatedEvent(list2, str, jLongValue, z4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(Card card) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(card, "card");
        final String id = card.getId();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.h2
            public final Object invoke() {
                return p.e(id);
            }
        }, 7, (Object) null);
        a(id, (JSONObject) null);
        kotlin.jvm.internal.t.f(id, "cardId");
        this.f15259h.add(id);
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.EXPIRED_CARDS;
        List listC1 = kotlin.collections.q.c1(this.f15259h);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new lb.f(W0.a), listC1);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                }
                mVar.writeData(dataStoreKey, strB);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
            }
        }
        i(id);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, final CardKey cardKey) throws NoWhenBranchMatchedException {
        final Boolean bool = Boolean.TRUE;
        kotlin.jvm.internal.t.f(str, "cardId");
        kotlin.jvm.internal.t.f(cardKey, "cardKey");
        kotlin.jvm.internal.t.f(bool, "value");
        JSONObject jSONObjectF = f(str);
        if (jSONObjectF == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.z2
                public final Object invoke() {
                    return p.n(str);
                }
            }, 7, (Object) null);
            return;
        }
        try {
            jSONObjectF.put(cardKey.getKey(), bool);
            a(str, jSONObjectF);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.A2
                public final Object invoke() {
                    return p.a(bool, cardKey);
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(Object obj, CardKey cardKey) {
        return "Failed to update card json field to " + obj + " with key: " + cardKey;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, JSONObject jSONObject) throws NoWhenBranchMatchedException {
        p pVar;
        String strB;
        kotlin.jvm.internal.t.f(str, "cardId");
        if (jSONObject == null) {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.s2
                public final Object invoke() {
                    return p.o(str);
                }
            }, 7, (Object) null);
            pVar.f15260i.remove(str);
        } else {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.x2
                public final Object invoke() {
                    return p.p(str);
                }
            }, 7, (Object) null);
            pVar.f15260i.put(str, jSONObject.toString());
        }
        List listC1 = kotlin.collections.q.c1(pVar.f15260i.values());
        m mVar = pVar.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            mVar.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(str, "cardId");
        this.f15257f.add(str);
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        List listC1 = kotlin.collections.q.c1(this.f15257f);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            mVar.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final LinkedHashSet linkedHashSet) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(linkedHashSet, "cardIdsToRetain");
        final Set setKeySet = this.f15260i.keySet();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.m2
            public final Object invoke() {
                return p.a(linkedHashSet, setKeySet);
            }
        }, 7, (Object) null);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!linkedHashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (final String str : arrayList) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.n2
                public final Object invoke() {
                    return p.k(str);
                }
            }, 7, (Object) null);
            this.f15260i.remove(str);
        }
        List listC1 = kotlin.collections.q.c1(this.f15260i.values());
        m mVar = this.f15254c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.f(W0.a), listC1);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
            }
            mVar.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(Set set, Set set2) {
        return "Retaining card ids: " + set + " among cached card ids: " + set2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.l2
            public final Object invoke() {
                return p.b();
            }
        }, 7, (Object) null);
        this.f15260i.clear();
        this.f15259h.clear();
        this.f15254c.clearAllData();
    }
}
