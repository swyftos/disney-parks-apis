package f9;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010#\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%¨\u0006'"}, d2 = {"", "type", "", "a", "(Ljava/lang/String;)I", "Lj9/b;", "connection", "tableName", "Lf9/t;", "g", "(Lj9/b;Ljava/lang/String;)Lf9/t;", "", "Lf9/t$c;", com.baidu.mapsdkplatform.comapi.d.a, "(Lj9/b;Ljava/lang/String;)Ljava/util/Set;", "Lj9/d;", "stmt", "", "Lf9/g;", "c", "(Lj9/d;)Ljava/util/List;", "", "Lf9/t$a;", "b", "(Lj9/b;Ljava/lang/String;)Ljava/util/Map;", "Lf9/t$d;", "f", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "", "unique", "e", "(Lj9/b;Ljava/lang/String;Z)Lf9/t$d;", "viewName", "Lf9/w;", "h", "(Lj9/b;Ljava/lang/String;)Lf9/w;", "", "[Ljava/lang/String;", "FTS_OPTIONS", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1869#2,2:382\n1056#2:384\n1563#2:385\n1634#2,3:386\n1056#2:389\n1563#2:390\n1634#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12637#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"})
public final class r {
    private static final String[] a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n256#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t).getKey(), (Integer) ((Map.Entry) t2).getKey());
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n257#2:103\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t).getKey(), (Integer) ((Map.Entry) t2).getKey());
        }
    }

    public static final int a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.contains$default(upperCase, "INT", false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.contains$default(upperCase, "CHAR", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "CLOB", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "TEXT", false, 2, (Object) null)) {
            return 2;
        }
        if (StringsKt.contains$default(upperCase, "BLOB", false, 2, (Object) null)) {
            return 5;
        }
        return (StringsKt.contains$default(upperCase, "REAL", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "FLOA", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "DOUB", false, 2, (Object) null)) ? 4 : 1;
    }

    private static final Map<String, t.a> b(j9.b bVar, String str) {
        j9.d dVarD0 = bVar.D0("PRAGMA table_info(`" + str + "`)");
        try {
            if (!dVarD0.B0()) {
                Map<String, t.a> mapEmptyMap = MapsKt.emptyMap();
                AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
                return mapEmptyMap;
            }
            int iA = o.a(dVarD0, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            int iA2 = o.a(dVarD0, "type");
            int iA3 = o.a(dVarD0, "notnull");
            int iA4 = o.a(dVarD0, "pk");
            int iA5 = o.a(dVarD0, "dflt_value");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            do {
                String strV1 = dVarD0.V1(iA);
                mapCreateMapBuilder.put(strV1, new t.a(strV1, dVarD0.V1(iA2), dVarD0.getLong(iA3) != 0, (int) dVarD0.getLong(iA4), dVarD0.isNull(iA5) ? null : dVarD0.V1(iA5), 2));
            } while (dVarD0.B0());
            Map<String, t.a> mapBuild = MapsKt.build(mapCreateMapBuilder);
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return mapBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    private static final List<g> c(j9.d dVar) {
        int iA = o.a(dVar, "id");
        int iA2 = o.a(dVar, "seq");
        int iA3 = o.a(dVar, "from");
        int iA4 = o.a(dVar, "to");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (dVar.B0()) {
            listCreateListBuilder.add(new g((int) dVar.getLong(iA), (int) dVar.getLong(iA2), dVar.V1(iA3), dVar.V1(iA4)));
        }
        return CollectionsKt.sorted(CollectionsKt.build(listCreateListBuilder));
    }

    private static final Set<t.c> d(j9.b bVar, String str) {
        j9.d dVarD0 = bVar.D0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iA = o.a(dVarD0, "id");
            int iA2 = o.a(dVarD0, "seq");
            int iA3 = o.a(dVarD0, "table");
            int iA4 = o.a(dVarD0, "on_delete");
            int iA5 = o.a(dVarD0, "on_update");
            List<g> listC = c(dVarD0);
            dVarD0.reset();
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            while (dVarD0.B0()) {
                if (dVarD0.getLong(iA2) == 0) {
                    int i = (int) dVarD0.getLong(iA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<g> arrayList3 = new ArrayList();
                    for (Object obj : listC) {
                        if (((g) obj).getId() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    for (g gVar : arrayList3) {
                        arrayList.add(gVar.getFrom());
                        arrayList2.add(gVar.getTo());
                    }
                    setCreateSetBuilder.add(new t.c(dVarD0.V1(iA3), dVarD0.V1(iA4), dVarD0.V1(iA5), arrayList, arrayList2));
                }
            }
            Set<t.c> setBuild = SetsKt.build(setCreateSetBuilder);
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return setBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    private static final t.d e(j9.b bVar, String str, boolean z) {
        j9.d dVarD0 = bVar.D0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = o.a(dVarD0, "seqno");
            int iA2 = o.a(dVarD0, "cid");
            int iA3 = o.a(dVarD0, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            int iA4 = o.a(dVarD0, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (dVarD0.B0()) {
                    if (((int) dVarD0.getLong(iA2)) >= 0) {
                        int i = (int) dVarD0.getLong(iA);
                        String strV1 = dVarD0.V1(iA3);
                        String str2 = dVarD0.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strV1);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List list = CollectionsKt.toList(arrayList);
                List listSortedWith2 = CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
                Iterator it2 = listSortedWith2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                t.d dVar = new t.d(str, z, list, CollectionsKt.toList(arrayList2));
                AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
                return dVar;
            }
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    private static final Set<t.d> f(j9.b bVar, String str) {
        j9.d dVarD0 = bVar.D0("PRAGMA index_list(`" + str + "`)");
        try {
            int iA = o.a(dVarD0, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            int iA2 = o.a(dVarD0, "origin");
            int iA3 = o.a(dVarD0, "unique");
            if (iA != -1 && iA2 != -1 && iA3 != -1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                while (dVarD0.B0()) {
                    if (Intrinsics.areEqual("c", dVarD0.V1(iA2))) {
                        t.d dVarE = e(bVar, dVarD0.V1(iA), dVarD0.getLong(iA3) == 1);
                        if (dVarE == null) {
                            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
                            return null;
                        }
                        setCreateSetBuilder.add(dVarE);
                    }
                }
                Set<t.d> setBuild = SetsKt.build(setCreateSetBuilder);
                AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
                return setBuild;
            }
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }

    public static final t g(j9.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        Intrinsics.checkNotNullParameter(str, "tableName");
        return new t(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    public static final w h(j9.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        Intrinsics.checkNotNullParameter(str, "viewName");
        j9.d dVarD0 = bVar.D0("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + '\'');
        try {
            w wVar = dVarD0.B0() ? new w(dVarD0.V1(0), dVarD0.V1(1)) : new w(str, null);
            AutoCloseableKt.closeFinally(dVarD0, (Throwable) null);
            return wVar;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarD0, th2);
                throw th3;
            }
        }
    }
}
