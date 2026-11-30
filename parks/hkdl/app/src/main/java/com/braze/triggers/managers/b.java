package com.braze.triggers.managers;

import android.content.Context;
import android.net.Uri;
import com.braze.storage.TriggerAssetDataStoreProvider;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.WebContentUtils;
import com.braze.support.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static final a e = new a();
    public final TriggerAssetDataStoreProvider a;
    public final ConcurrentHashMap b;
    public final LinkedHashMap c;
    public final File d;

    public b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        TriggerAssetDataStoreProvider triggerAssetDataStoreProvider = new TriggerAssetDataStoreProvider(context, str);
        this.a = triggerAssetDataStoreProvider;
        this.b = e.a(triggerAssetDataStoreProvider);
        this.c = new LinkedHashMap();
        this.d = new File(context.getCacheDir().getPath() + "/ab_triggers");
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return "Prefetch is turned off for this triggered action. Not retrieving local asset paths. Action id: " + ((com.braze.triggers.actions.g) aVar).b();
    }

    public static final String c(String str, String str2) {
        return "Adding new local path '" + str + "' for remote path '" + str2 + "' to cache.";
    }

    public static final String d(String str) {
        return "Could not find local asset for remote path " + str;
    }

    public static final String e(String str) {
        return "Failed to add new local path for remote path " + str;
    }

    public static final String f(String str) {
        return "Removed from DataStore: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String a(com.braze.triggers.utils.a aVar) throws NoWhenBranchMatchedException {
        Long lA;
        Intrinsics.checkNotNullParameter(aVar, "remotePath");
        final String str = aVar.b;
        int iOrdinal = aVar.a.ordinal();
        if (iOrdinal == 0) {
            final String localHtmlUrlFromRemoteUrl = WebContentUtils.getLocalHtmlUrlFromRemoteUrl(this.d, str);
            if (localHtmlUrlFromRemoteUrl == null || StringsKt.isBlank(localHtmlUrlFromRemoteUrl)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.n
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.c(str);
                    }
                }, 7, (Object) null);
                return null;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ag.m
                public final Object invoke() {
                    return com.braze.triggers.managers.b.a(localHtmlUrlFromRemoteUrl, str);
                }
            }, 6, (Object) null);
            return localHtmlUrlFromRemoteUrl;
        }
        if (iOrdinal != 1 && iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String strB = e.b(str);
        try {
            String string = this.d.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Pair pairDownloadFileToPath$default = BrazeFileUtils.downloadFileToPath$default(string, str, strB, null, 8, null);
            File file = (File) pairDownloadFileToPath$default.component1();
            final Map map = (Map) pairDownloadFileToPath$default.component2();
            String str2 = (String) map.get("expires");
            if (str2 != null && (lA = p.a(str2)) != null && lA.longValue() <= 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.w
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.a(str, map);
                    }
                }, 7, (Object) null);
                return null;
            }
            final Uri uriFromFile = Uri.fromFile(file);
            if (uriFromFile != null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ag.x
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.a(uriFromFile, str);
                    }
                }, 6, (Object) null);
                return uriFromFile.getPath();
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.y
                public final Object invoke() {
                    return com.braze.triggers.managers.b.b(str);
                }
            }, 7, (Object) null);
            return null;
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.z
                public final Object invoke() {
                    return com.braze.triggers.managers.b.a(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String b(String str, String str2) {
        return "Found local asset at path " + str + " for remote asset at path: " + str2;
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "No local assets found for action id: " + ((com.braze.triggers.actions.g) aVar).b();
    }

    public static final String d(String str, String str2) {
        return "Added to DataStore: " + str + " -> " + str2;
    }

    public static final String b(String str) {
        return "Failed to store asset for remote path " + str + ". Not storing local asset";
    }

    public static final String c(String str) {
        return "Failed to store html zip asset for remote path " + str + ". Not storing local asset";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(List list) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        a aVar = e;
        Pair pairA = aVar.a(list);
        Set set = (Set) pairA.component1();
        LinkedHashSet linkedHashSetA = aVar.a(this.b, (Set) pairA.component2(), this.c);
        aVar.a(this.d, this.b, this.c);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<com.braze.triggers.utils.a> arrayList = new ArrayList();
        for (Object obj : set) {
            if (!this.b.containsKey(((com.braze.triggers.utils.a) obj).b)) {
                arrayList.add(obj);
            }
        }
        for (com.braze.triggers.utils.a aVar2 : arrayList) {
            final String str = aVar2.b;
            try {
                final String strA = a(aVar2);
                if (strA != null && !StringsKt.isBlank(strA)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.u
                        public final Object invoke() {
                            return com.braze.triggers.managers.b.c(strA, str);
                        }
                    }, 7, (Object) null);
                    this.b.put(str, strA);
                    linkedHashMap.put(str, strA);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.v
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.e(str);
                    }
                }, 4, (Object) null);
            }
        }
        a(linkedHashMap, linkedHashSetA);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Map a(final com.braze.triggers.actions.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "triggeredAction");
        if (!((com.braze.triggers.actions.g) aVar).c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.l
                public final Object invoke() {
                    return com.braze.triggers.managers.b.b(aVar);
                }
            }, 7, (Object) null);
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = aVar.a().iterator();
        while (it.hasNext()) {
            final String str = ((com.braze.triggers.utils.a) it.next()).b;
            final String str2 = (String) this.b.get(str);
            if (str2 != null) {
                Intrinsics.checkNotNullParameter(str2, "path");
                if (new File(str2).exists()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.r
                        public final Object invoke() {
                            return com.braze.triggers.managers.b.b(str2, str);
                        }
                    }, 7, (Object) null);
                    this.c.put(str, str2);
                    linkedHashMap.put(str, str2);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ag.s
                public final Object invoke() {
                    return com.braze.triggers.managers.b.d(str);
                }
            }, 6, (Object) null);
        }
        if (linkedHashMap.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ag.t
                public final Object invoke() {
                    return com.braze.triggers.managers.b.c(aVar);
                }
            }, 6, (Object) null);
        }
        return linkedHashMap;
    }

    public static final String a(String str, String str2) {
        return "Storing local triggered action html zip asset at local path " + str + " for remote path " + str2;
    }

    public static final String a(String str) {
        return "Could not download " + str;
    }

    public static final String a(String str, Map map) {
        return "Not caching " + str + " due to headers " + map;
    }

    public static final String a(Uri uri, String str) {
        return "Storing local triggered action asset at local path " + uri.getPath() + " for remote path " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(linkedHashMap, "assetsToAdd");
        Intrinsics.checkNotNullParameter(linkedHashSet, "remoteUrlsToRemove");
        if (linkedHashMap.isEmpty() && linkedHashSet.isEmpty()) {
            return;
        }
        try {
            this.a.batchUpdate(linkedHashMap, linkedHashSet);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                final String str = (String) entry.getKey();
                final String str2 = (String) entry.getValue();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.o
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.d(str, str2);
                    }
                }, 7, (Object) null);
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                final String str3 = (String) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.p
                    public final Object invoke() {
                        return com.braze.triggers.managers.b.f(str3);
                    }
                }, 7, (Object) null);
            }
        } catch (Exception e2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: ag.q
                public final Object invoke() {
                    return com.braze.triggers.managers.b.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a() {
        return "Failed to update DataStore";
    }
}
