package com.contentsquare.android.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nCssDependencyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CssDependencyResolver.kt\ncom/contentsquare/android/internal/features/webviewbridge/util/CssDependencyResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1855#2,2:50\n1855#2,2:52\n*S KotlinDebug\n*F\n+ 1 CssDependencyResolver.kt\ncom/contentsquare/android/internal/features/webviewbridge/util/CssDependencyResolver\n*L\n41#1:50,2\n35#1:52,2\n*E\n"})
public final class O0 {
    public static final void a(LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, ArrayList arrayList, String str) {
        if (linkedHashSet.contains(str)) {
            throw new IllegalArgumentException("Circular dependency detected for " + str);
        }
        linkedHashSet.add(str);
        List listEmptyList = (List) linkedHashMap.get(str);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            a(linkedHashSet, linkedHashMap, arrayList, (String) it.next());
        }
        arrayList.add(str);
    }
}
