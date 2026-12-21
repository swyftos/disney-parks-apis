package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAssetContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nCssProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CssProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/util/CssProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,96:1\n288#2,2:97\n1238#2,4:101\n1238#2,2:107\n766#2:109\n857#2,2:110\n1549#2:112\n1620#2,3:113\n1241#2:116\n766#2:117\n857#2,2:118\n1179#2,2:120\n1253#2,4:122\n442#3:99\n392#3:100\n442#3:105\n392#3:106\n*S KotlinDebug\n*F\n+ 1 CssProcessor.kt\ncom/contentsquare/android/internal/features/webviewbridge/util/CssProcessor\n*L\n31#1:97,2\n66#1:101,4\n84#1:107,2\n85#1:109\n85#1:110,2\n85#1:112\n85#1:113,3\n84#1:116\n94#1:117\n94#1:118,2\n95#1:120,2\n95#1:122,4\n66#1:99\n66#1:100\n84#1:105\n84#1:106\n*E\n"})
public final class P0 {

    @NotNull
    public static final Logger c = new Logger("CssProcessor");

    @NotNull
    public final Q0 a;

    @NotNull
    public final O0 b;

    public P0(@NotNull Q0 q0, @NotNull O0 o0) {
        Intrinsics.checkNotNullParameter(q0, "cssUtil");
        Intrinsics.checkNotNullParameter(o0, "cssDependencyResolver");
        this.a = q0;
        this.b = o0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    @NotNull
    public final ArrayList a(@NotNull ArrayList arrayList, @NotNull ArrayList arrayList2) {
        Object obj;
        ?? EmptyList;
        Object next;
        String string;
        List<Q0.a> list;
        Q0.a aVarA;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(arrayList, "cssAssets");
        Intrinsics.checkNotNullParameter(arrayList2, "processedDataAssets");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WebViewAsset webViewAsset = (WebViewAsset) it.next();
            String str = webViewAsset.b;
            WebViewAssetContent webViewAssetContent = webViewAsset.d;
            if (webViewAssetContent != null && (bArr = webViewAssetContent.c) != null) {
                mapCreateMapBuilder.put(str, new String(bArr, Charsets.UTF_8));
            }
        }
        Map mapBuild = MapsKt.build(mapCreateMapBuilder);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapBuild.size()));
        Iterator it2 = mapBuild.entrySet().iterator();
        while (true) {
            int i = 0;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            String str2 = (String) entry.getValue();
            this.a.getClass();
            Intrinsics.checkNotNullParameter(str2, "css");
            ArrayList arrayList3 = new ArrayList();
            while (i < str2.length() && ((aVarA = Q0.a(i, str2, "@import ", ";")) != null || (aVarA = Q0.a(i, str2, "url(", ")")) != null)) {
                arrayList3.add(aVarA);
                i = aVarA.c;
            }
            linkedHashMap.put(key, arrayList3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (true) {
            obj = null;
            if (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                Object key2 = entry2.getKey();
                List list2 = (List) entry2.getValue();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if (StringsKt.endsWith$default(((Q0.a) obj2).a, ".css", false, 2, (Object) null)) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((Q0.a) it4.next()).a);
                }
                linkedHashMap2.put(key2, arrayList5);
            } else {
                try {
                    break;
                } catch (IllegalArgumentException e) {
                    Logger logger = c;
                    Q2.a(logger, "Failed to process CSS assets", e);
                    logger.d("Failed to process CSS assets, a circular dependency has been detected.");
                    EmptyList = CollectionsKt.emptyList();
                }
            }
        }
        this.b.getClass();
        Intrinsics.checkNotNullParameter(linkedHashMap2, "dependencyMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EmptyList = new ArrayList();
        for (String str3 : linkedHashMap2.keySet()) {
            if (!linkedHashSet.contains(str3)) {
                O0.a(linkedHashSet, linkedHashMap2, EmptyList, str3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (String str4 : EmptyList) {
            Iterator it5 = arrayList.iterator();
            do {
                if (!it5.hasNext()) {
                    next = obj;
                    break;
                }
                next = it5.next();
            } while (!Intrinsics.areEqual(((WebViewAsset) next).b, str4));
            WebViewAsset webViewAsset2 = (WebViewAsset) next;
            if (webViewAsset2 != null && (string = (String) mapBuild.get(str4)) != null && (list = (List) linkedHashMap.get(str4)) != null) {
                String str5 = webViewAsset2.a;
                List listPlus = CollectionsKt.plus(arrayList2, arrayList6);
                ArrayList<WebViewAsset> arrayList7 = new ArrayList();
                for (Object obj3 : listPlus) {
                    if (Intrinsics.areEqual(((WebViewAsset) obj3).c, str5)) {
                        arrayList7.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList7, 10)), 16));
                for (WebViewAsset webViewAsset3 : arrayList7) {
                    Pair pair = TuplesKt.to(webViewAsset3.b, "cs://resources/" + webViewAsset3.e);
                    linkedHashMap3.put(pair.getFirst(), pair.getSecond());
                }
                this.a.getClass();
                Intrinsics.checkNotNullParameter(string, "css");
                Intrinsics.checkNotNullParameter(linkedHashMap3, "replacements");
                Intrinsics.checkNotNullParameter(list, "urls");
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int i2 = 0;
                    for (Q0.a aVar : list) {
                        String str6 = (String) linkedHashMap3.get(aVar.a);
                        if (str6 == null) {
                            str6 = aVar.a;
                        }
                        String strSubstring = string.substring(i2, aVar.b);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append(str6);
                        i2 = aVar.c;
                    }
                    String strSubstring2 = string.substring(i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring2);
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "replacedCss.toString()");
                }
                WebViewAsset webViewAsset4 = new WebViewAsset(webViewAsset2.a + '#' + webViewAsset2.g, webViewAsset2.b, webViewAsset2.c, new WebViewAssetContent(ExtensionsKt.toBase64(string)));
                webViewAsset4.g = webViewAsset2.g;
                arrayList6.add(webViewAsset4);
                obj = null;
            }
        }
        return arrayList6;
    }
}
