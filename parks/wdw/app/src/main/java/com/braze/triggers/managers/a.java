package com.braze.triggers.managers;

import android.net.Uri;
import com.braze.storage.TriggerAssetDataStoreProvider;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    public static final String b(File file) {
        return "Deleting obsolete asset '" + file.getPath() + "' from filesystem.";
    }

    public final void a(File file, ConcurrentHashMap concurrentHashMap, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(file, "triggeredAssetDirectory");
        Intrinsics.checkNotNullParameter(concurrentHashMap, "remoteToLocalAssetsMap");
        Intrinsics.checkNotNullParameter(linkedHashMap, "preservedLocalAssetMap");
        final File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: fg.f
            public final Object invoke() {
                return com.braze.triggers.managers.a.a(fileArrListFiles);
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b.e, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.g
                    public final Object invoke() {
                        return com.braze.triggers.managers.a.b(file3);
                    }
                }, 7, (Object) null);
                Intrinsics.checkNotNull(file3);
                BrazeFileUtils.deleteFileOrDirectory(file3);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: fg.h
                public final Object invoke() {
                    return com.braze.triggers.managers.a.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String b() {
        return "Failed to retrieve local assets from DataStore";
    }

    public final String b(final String str) {
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(str, "remoteAssetUrl");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ResidentOffersDataFactory.EMPTY_STRING;
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (lastPathSegment != null && lastPathSegment.length() != 0 && (iLastIndexOf$default = StringsKt.lastIndexOf$default(lastPathSegment, '.', 0, false, 6, (Object) null)) > -1) {
            String strSubstring = lastPathSegment.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            objectRef.element = strSubstring;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: fg.k
                public final Object invoke() {
                    return com.braze.triggers.managers.a.a(objectRef, str);
                }
            }, 6, (Object) null);
        }
        int requestCode = IntentUtils.getRequestCode();
        Object obj = objectRef.element;
        StringBuilder sb = new StringBuilder();
        sb.append(requestCode);
        sb.append(obj);
        return sb.toString();
    }

    public static final String a(File[] fileArr) {
        return "Local triggered asset directory contains files: " + ArraysKt.joinToString$default(fileArr, " , ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: fg.b
            public final Object invoke(Object obj) {
                return com.braze.triggers.managers.a.a((File) obj);
            }
        }, 30, (Object) null);
    }

    public static final CharSequence a(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static final String a() {
        return "Exception while deleting obsolete assets from filesystem.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ConcurrentHashMap a(TriggerAssetDataStoreProvider triggerAssetDataStoreProvider) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(triggerAssetDataStoreProvider, "dataStoreProvider");
        try {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Map.Entry<k5.f.a<?>, Object> entry : triggerAssetDataStoreProvider.readAllData().entrySet()) {
                final k5.f.a<?> key = entry.getKey();
                final Object value = entry.getValue();
                if (!StringsKt.isBlank(key.a()) && (value instanceof String) && !StringsKt.isBlank((CharSequence) value)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.a
                        public final Object invoke() {
                            return com.braze.triggers.managers.a.a(value, key);
                        }
                    }, 7, (Object) null);
                    concurrentHashMap.put(key.a(), value);
                }
            }
            return concurrentHashMap;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: fg.c
                public final Object invoke() {
                    return com.braze.triggers.managers.a.b();
                }
            }, 4, (Object) null);
            return new ConcurrentHashMap();
        }
    }

    public static final String a(Object obj, k5.f.a aVar) {
        return "Retrieving trigger local asset path '" + obj + "' from DataStore for remote path '" + aVar.a() + "'";
    }

    public final LinkedHashSet a(ConcurrentHashMap concurrentHashMap, Set set, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "localAssetPaths");
        Intrinsics.checkNotNullParameter(set, "newRemotePathStrings");
        Intrinsics.checkNotNullParameter(linkedHashMap, "preservedLocalAssetPathMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = new HashSet(concurrentHashMap.keySet()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            final String str = (String) it.next();
            if (linkedHashMap.containsKey(str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.i
                    public final Object invoke() {
                        return com.braze.triggers.managers.a.a(str);
                    }
                }, 7, (Object) null);
            } else if (!set.contains(str)) {
                final String str2 = (String) concurrentHashMap.remove(str);
                Intrinsics.checkNotNull(str);
                linkedHashSet.add(str);
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.j
                        public final Object invoke() {
                            return com.braze.triggers.managers.a.a(str2, str);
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

    public final Pair a(List list) {
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
            if (!((com.braze.triggers.actions.g) aVar).c) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.d
                    public final Object invoke() {
                        return com.braze.triggers.managers.a.a(aVar);
                    }
                }, 7, (Object) null);
            } else {
                for (com.braze.triggers.utils.a aVar2 : aVar.a()) {
                    final String str = aVar2.b;
                    if (!StringsKt.isBlank(str)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.e
                            public final Object invoke() {
                                return com.braze.triggers.managers.a.a(aVar, str);
                            }
                        }, 7, (Object) null);
                        linkedHashSet.add(aVar2);
                        linkedHashSet2.add(str);
                    }
                }
            }
        }
        return new Pair(linkedHashSet, linkedHashSet2);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Pre-fetch off for triggered action " + ((com.braze.triggers.actions.g) aVar).b() + ". Not pre-fetching assets.";
    }

    public static final String a(com.braze.triggers.actions.a aVar, String str) {
        return "Received new remote path for triggered action " + ((com.braze.triggers.actions.g) aVar).b() + " at " + str + ".";
    }

    public static final String a(Ref.ObjectRef objectRef, String str) {
        return "Using file extension " + objectRef.element + " for remote asset url: " + str;
    }
}
