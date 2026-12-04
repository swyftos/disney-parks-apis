package com.braze.triggers.managers;

import Ka.l;
import Ua.s;
import android.net.Uri;
import com.braze.storage.j3;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import com.braze.triggers.managers.a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.j;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import za.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {
    public static final String b(File file) {
        return "Deleting obsolete asset '" + file.getPath() + "' from filesystem.";
    }

    public final void a(File file, ConcurrentHashMap concurrentHashMap, LinkedHashMap linkedHashMap) {
        t.f(file, "triggeredAssetDirectory");
        t.f(concurrentHashMap, "remoteToLocalAssetsMap");
        t.f(linkedHashMap, "preservedLocalAssetMap");
        final File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: g3.f
            public final Object invoke() {
                return a.a(fileArrListFiles);
            }
        }, 6, (Object) null);
        try {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (!concurrentHashMap.containsValue(file2.getPath())) {
                    arrayList.add(file2);
                }
            }
            ArrayList<File> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!linkedHashMap.containsValue(((File) obj).getPath())) {
                    arrayList2.add(obj);
                }
            }
            for (final File file3 : arrayList2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b.f15451e, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.g
                    public final Object invoke() {
                        return a.b(file3);
                    }
                }, 7, (Object) null);
                t.c(file3);
                BrazeFileUtils.deleteFileOrDirectory(file3);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: g3.h
                public final Object invoke() {
                    return a.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String b() {
        return "Failed to retrieve local assets from DataStore";
    }

    public final String b(final String str) {
        int iL0;
        t.f(str, "remoteAssetUrl");
        final N n5 = new N();
        n5.a = "";
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (lastPathSegment != null && lastPathSegment.length() != 0 && (iL0 = s.l0(lastPathSegment, '.', 0, false, 6, (Object) null)) > -1) {
            String strSubstring = lastPathSegment.substring(iL0);
            t.e(strSubstring, "substring(...)");
            n5.a = strSubstring;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: g3.k
                public final Object invoke() {
                    return a.a(n5, str);
                }
            }, 6, (Object) null);
        }
        int requestCode = IntentUtils.getRequestCode();
        Object obj = n5.a;
        StringBuilder sb = new StringBuilder();
        sb.append(requestCode);
        sb.append(obj);
        return sb.toString();
    }

    public static final String a(File[] fileArr) {
        return "Local triggered asset directory contains files: " + j.V(fileArr, " , ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: g3.b
            public final Object invoke(Object obj) {
                return a.a((File) obj);
            }
        }, 30, (Object) null);
    }

    public static final CharSequence a(File file) {
        String name = file.getName();
        t.e(name, "getName(...)");
        return name;
    }

    public static final String a() {
        return "Exception while deleting obsolete assets from filesystem.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ConcurrentHashMap a(j3 j3Var) throws NoWhenBranchMatchedException {
        t.f(j3Var, "dataStoreProvider");
        try {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Map.Entry<A0.f.a<?>, Object> entry : j3Var.readAllData().entrySet()) {
                final A0.f.a<?> key = entry.getKey();
                final Object value = entry.getValue();
                if (!s.i0(key.getName()) && (value instanceof String) && !s.i0((CharSequence) value)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.a
                        public final Object invoke() {
                            return a.a(value, key);
                        }
                    }, 7, (Object) null);
                    concurrentHashMap.put(key.getName(), value);
                }
            }
            return concurrentHashMap;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: g3.c
                public final Object invoke() {
                    return a.b();
                }
            }, 4, (Object) null);
            return new ConcurrentHashMap();
        }
    }

    public static final String a(Object obj, A0.f.a aVar) {
        return "Retrieving trigger local asset path '" + obj + "' from DataStore for remote path '" + aVar.getName() + "'";
    }

    public final LinkedHashSet a(ConcurrentHashMap concurrentHashMap, Set set, LinkedHashMap linkedHashMap) {
        t.f(concurrentHashMap, "localAssetPaths");
        t.f(set, "newRemotePathStrings");
        t.f(linkedHashMap, "preservedLocalAssetPathMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = new HashSet(concurrentHashMap.keySet()).iterator();
        t.e(it, "iterator(...)");
        while (it.hasNext()) {
            final String str = (String) it.next();
            if (linkedHashMap.containsKey(str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.i
                    public final Object invoke() {
                        return a.a(str);
                    }
                }, 7, (Object) null);
            } else if (!set.contains(str)) {
                final String str2 = (String) concurrentHashMap.remove(str);
                t.c(str);
                linkedHashSet.add(str);
                if (str2 != null && !s.i0(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.j
                        public final Object invoke() {
                            return a.a(str2, str);
                        }
                    }, 7, (Object) null);
                    BrazeFileUtils.deleteFileOrDirectory(new File(str2));
                }
            }
        }
        return linkedHashSet;
    }

    public static final String a(String str) {
        return "Not removing local path for remote path " + str + " from cache because it is being preserved until the end of the app run.";
    }

    public static final String a(String str, String str2) {
        return "Removing obsolete local path " + str + " for obsolete remote path " + str2 + " from cache.";
    }

    public final q a(List list) {
        t.f(list, "triggeredActions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
            if (!((com.braze.triggers.actions.g) aVar).f15400c) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.d
                    public final Object invoke() {
                        return a.a(aVar);
                    }
                }, 7, (Object) null);
            } else {
                for (com.braze.triggers.utils.a aVar2 : aVar.b()) {
                    final String str = aVar2.f15487b;
                    if (!s.i0(str)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.e
                            public final Object invoke() {
                                return a.a(aVar, str);
                            }
                        }, 7, (Object) null);
                        linkedHashSet.add(aVar2);
                        linkedHashSet2.add(str);
                    }
                }
            }
        }
        return new q(linkedHashSet, linkedHashSet2);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Pre-fetch off for triggered action " + ((com.braze.triggers.actions.g) aVar).c() + ". Not pre-fetching assets.";
    }

    public static final String a(com.braze.triggers.actions.a aVar, String str) {
        return "Received new remote path for triggered action " + ((com.braze.triggers.actions.g) aVar).c() + " at " + str + ".";
    }

    public static final String a(N n5, String str) {
        return "Using file extension " + n5.a + " for remote asset url: " + str;
    }
}
