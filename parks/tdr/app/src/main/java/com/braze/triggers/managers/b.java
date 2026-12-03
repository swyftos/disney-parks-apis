package com.braze.triggers.managers;

import Ua.s;
import android.content.Context;
import android.net.Uri;
import com.braze.storage.j3;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.WebContentUtils;
import com.braze.triggers.managers.b;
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
import kotlin.collections.M;
import kotlin.jvm.internal.t;
import za.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15451e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j3 f15452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f15453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f15454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f15455d;

    public b(Context context, String str) {
        t.f(context, "context");
        t.f(str, "apiKey");
        j3 j3Var = new j3(context, str);
        this.f15452a = j3Var;
        this.f15453b = f15451e.a(j3Var);
        this.f15454c = new LinkedHashMap();
        this.f15455d = new File(context.getCacheDir().getPath() + "/ab_triggers");
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return "Prefetch is turned off for this triggered action. Not retrieving local asset paths. Action id: " + ((com.braze.triggers.actions.g) aVar).c();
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
        t.f(aVar, "remotePath");
        final String str = aVar.f15487b;
        int iOrdinal = aVar.f15486a.ordinal();
        if (iOrdinal == 0) {
            final String localHtmlUrlFromRemoteUrl = WebContentUtils.getLocalHtmlUrlFromRemoteUrl(this.f15455d, str);
            if (localHtmlUrlFromRemoteUrl == null || s.i0(localHtmlUrlFromRemoteUrl)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.n
                    public final Object invoke() {
                        return b.c(str);
                    }
                }, 7, (Object) null);
                return null;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: g3.m
                public final Object invoke() {
                    return b.a(localHtmlUrlFromRemoteUrl, str);
                }
            }, 6, (Object) null);
            return localHtmlUrlFromRemoteUrl;
        }
        if (iOrdinal != 1 && iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String strB = f15451e.b(str);
        try {
            String string = this.f15455d.toString();
            t.e(string, "toString(...)");
            q qVarDownloadFileToPath$default = BrazeFileUtils.downloadFileToPath$default(string, str, strB, null, 8, null);
            File file = (File) qVarDownloadFileToPath$default.a();
            final Map map = (Map) qVarDownloadFileToPath$default.b();
            String str2 = (String) map.get("expires");
            if (str2 != null && (lA = com.braze.support.q.a(str2)) != null && lA.longValue() <= 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.w
                    public final Object invoke() {
                        return b.a(str, map);
                    }
                }, 7, (Object) null);
                return null;
            }
            final Uri uriFromFile = Uri.fromFile(file);
            if (uriFromFile != null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: g3.x
                    public final Object invoke() {
                        return b.a(uriFromFile, str);
                    }
                }, 6, (Object) null);
                return uriFromFile.getPath();
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.y
                public final Object invoke() {
                    return b.b(str);
                }
            }, 7, (Object) null);
            return null;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: g3.z
                public final Object invoke() {
                    return b.a(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String b(String str, String str2) {
        return "Found local asset at path " + str + " for remote asset at path: " + str2;
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "No local assets found for action id: " + ((com.braze.triggers.actions.g) aVar).c();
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
        t.f(list, "triggeredActions");
        a aVar = f15451e;
        q qVarA = aVar.a(list);
        Set set = (Set) qVarA.a();
        LinkedHashSet linkedHashSetA = aVar.a(this.f15453b, (Set) qVarA.b(), this.f15454c);
        aVar.a(this.f15455d, this.f15453b, this.f15454c);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<com.braze.triggers.utils.a> arrayList = new ArrayList();
        for (Object obj : set) {
            if (!this.f15453b.containsKey(((com.braze.triggers.utils.a) obj).f15487b)) {
                arrayList.add(obj);
            }
        }
        for (com.braze.triggers.utils.a aVar2 : arrayList) {
            final String str = aVar2.f15487b;
            try {
                final String strA = a(aVar2);
                if (strA != null && !s.i0(strA)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.u
                        public final Object invoke() {
                            return b.c(strA, str);
                        }
                    }, 7, (Object) null);
                    this.f15453b.put(str, strA);
                    linkedHashMap.put(str, strA);
                }
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: g3.v
                    public final Object invoke() {
                        return b.e(str);
                    }
                }, 4, (Object) null);
            }
        }
        a(linkedHashMap, linkedHashSetA);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Map a(final com.braze.triggers.actions.a aVar) throws NoWhenBranchMatchedException {
        t.f(aVar, "triggeredAction");
        if (!((com.braze.triggers.actions.g) aVar).f15400c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.l
                public final Object invoke() {
                    return b.b(aVar);
                }
            }, 7, (Object) null);
            return M.h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = aVar.b().iterator();
        while (it.hasNext()) {
            final String str = ((com.braze.triggers.utils.a) it.next()).f15487b;
            final String str2 = (String) this.f15453b.get(str);
            if (str2 != null) {
                t.f(str2, "path");
                if (new File(str2).exists()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.r
                        public final Object invoke() {
                            return b.b(str2, str);
                        }
                    }, 7, (Object) null);
                    this.f15454c.put(str, str2);
                    linkedHashMap.put(str, str2);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: g3.s
                public final Object invoke() {
                    return b.d(str);
                }
            }, 6, (Object) null);
        }
        if (linkedHashMap.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: g3.t
                public final Object invoke() {
                    return b.c(aVar);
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
        t.f(linkedHashMap, "assetsToAdd");
        t.f(linkedHashSet, "remoteUrlsToRemove");
        if (linkedHashMap.isEmpty() && linkedHashSet.isEmpty()) {
            return;
        }
        try {
            this.f15452a.batchUpdate(linkedHashMap, linkedHashSet);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                final String str = (String) entry.getKey();
                final String str2 = (String) entry.getValue();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.o
                    public final Object invoke() {
                        return b.d(str, str2);
                    }
                }, 7, (Object) null);
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                final String str3 = (String) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.p
                    public final Object invoke() {
                        return b.f(str3);
                    }
                }, 7, (Object) null);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: g3.q
                public final Object invoke() {
                    return b.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a() {
        return "Failed to update DataStore";
    }
}
